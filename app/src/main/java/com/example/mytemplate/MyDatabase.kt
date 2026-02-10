import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class Product(var name:String?,var Id:Int?,var q:Int?){}
class MyDatabase(context: Context):SQLiteOpenHelper(context, DATABASE_NAME,null, DATABASE_VERSION) {
    override fun onCreate(p0: SQLiteDatabase?) {
    p0!!.execSQL(CREATE_TABLE)
    }

    override fun onUpgrade(p0: SQLiteDatabase?, p1: Int, p2: Int) {
        p0!!.execSQL("DROP TABLE IF EXISTS $DATABASE_TABLE_NAME")
    }
    companion object{
        val KEY_ID="_ID"
        val P_NAME="NAME"
        val P_QUANTITY="QUANTITY"
        val DATABASE_TABLE_NAME="product"

        private val DATABASE_VERSION=1
        private val DATABASE_NAME="data.db"
        private val CREATE_TABLE=
            "CREATE TABLE $DATABASE_TABLE_NAME ($KEY_ID INTEGER PRIMARY KEY , " +
                    "$P_NAME TEXT NOT NULL , " + "$P_QUANTITY INTEGER) ;"
    }
    fun addProduct(p:Product){
        val db=this.writableDatabase
        val values=ContentValues()
        values.put(P_NAME,p.name)
        values.put(KEY_ID,p.Id)
        values.put(P_QUANTITY,p.q)
        db.insert(DATABASE_TABLE_NAME,null,values)
        db.close()

    }
    fun deleteProduct(p:Product){
        val db=writableDatabase
        db.execSQL("delete from $DATABASE_TABLE_NAME where $P_NAME=\"${p.name}\";")
    }
    @SuppressLint("Range")
    fun findProduct(p:Product):Array<Array<String>>{
        var dbString : Array<Array<String>>

        val db=writableDatabase
        val query="SELECT * FROM $DATABASE_TABLE_NAME WHERE $P_NAME= \"${p.name}\";"
        val c=db.rawQuery(query,null)
         dbString=Array(c.count){Array(3){""}}
        c.moveToFirst()
        var i = 0

        while (!c.isAfterLast) {


            dbString[i][0] = c.getString(c.getColumnIndex(KEY_ID))
            dbString[i][1] = c.getString(c.getColumnIndex(P_NAME))
            dbString[i][2] = c.getString(c.getColumnIndex(P_QUANTITY))
            i++
            c.moveToNext()




        }
        c.close()
        return dbString
    }
    @SuppressLint("Range")
    fun ToString():Array<Array<String>>{
        val db=writableDatabase
        val query="SELECT * FROM $DATABASE_TABLE_NAME;"
        val c=db.rawQuery(query,null)
      val dbString=Array(c.count){ Array(3){""}}
        var i=0

        if(c.moveToFirst()){
        while (!c.isAfterLast){
                    dbString[i][0]=c.getString(c.getColumnIndex(KEY_ID))
         dbString[i][1]=c.getString(c.getColumnIndex(P_NAME))
            dbString[i][2]=c.getString(c.getColumnIndex(P_QUANTITY))
            i++
            c.moveToNext()

        }
        }
        c.close()
        return dbString
    }
}
