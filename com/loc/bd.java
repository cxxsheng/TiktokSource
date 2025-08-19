package com.loc;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* loaded from: classes41.dex */
public final class bd extends SQLiteOpenHelper {
    public static boolean b = true;
    public static boolean c;
    public az a;

    public bd(Context context, String str, az azVar) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        this.a = azVar;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.a.a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
