package com.bytedance.contactsKit.internal.db;

import X.AbstractC194865115o;
import X.C19440410ut;
import X.C194855115e;
import X.C194857115g;
import X.InterfaceC19441010uz;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.contactsKit.internal.util.CommonUtilsKt;
import com.bytedance.contactsKit.service.param.ContactsInitParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS163S1100000_38;
import kotlin.jvm.internal.ALambdaS89S1000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ContactsDao extends AbstractC194865115o implements InterfaceC19441010uz {
    @Override // X.InterfaceC19441010uz
    public final boolean deleteAll() {
        Boolean bool;
        if (!CommonUtilsKt.LIZIZ()) {
            C194855115e.LIZIZ("deleteAll: current in main thread!");
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null) {
                bool = contactsInitParamsLIZ.LIZJ;
            } else {
                bool = null;
            }
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return false;
            }
            throw new RuntimeException("deleteAll: current in main thread!");
        }
        return LIZIZ(new ALambdaS89S1000000_38("delete from contact_related", 0));
    }

    @Override // X.InterfaceC19441010uz
    public final List<C19440410ut> getAll() {
        StringBuilder sb;
        String message;
        Boolean bool;
        Cursor cursor = null;
        if (!CommonUtilsKt.LIZIZ()) {
            C194855115e.LIZIZ("getAll: current in main thread!");
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null) {
                bool = contactsInitParamsLIZ.LIZJ;
            } else {
                bool = null;
            }
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return null;
            }
            throw new RuntimeException("getAll: current in main thread!");
        }
        Object objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(18);
        synchronized (this) {
            try {
                cursor = getReadableDatabase().rawQuery("select * from contact_related", null);
                Intrinsics.checkExpressionValueIsNotNull(cursor, "cursor");
                objEmptyList = aFLambdaS396S0000000_38.invoke(cursor);
                try {
                    cursor.close();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.contactsKit.in.db.bas10", "raq", "java/lang/Throwable", ProfileManager.VERSION);
                    sb = new StringBuilder("BaseDaoHelper.rawQuery: ");
                    message = th.getMessage();
                    sb.append(message);
                    C194855115e.LIZIZ(sb.toString());
                    return (List) objEmptyList;
                }
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.contactsKit.in.db.bas10", "raq", "java/lang/Throwable", ProfileManager.VERSION);
                    C194855115e.LIZIZ("BaseDaoHelper.rawQuery: " + th2.getMessage());
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.contactsKit.in.db.bas10", "raq", "java/lang/Throwable", ProfileManager.VERSION);
                            sb = new StringBuilder("BaseDaoHelper.rawQuery: ");
                            message = th3.getMessage();
                            sb.append(message);
                            C194855115e.LIZIZ(sb.toString());
                            return (List) objEmptyList;
                        }
                    }
                } finally {
                }
            }
        }
        return (List) objEmptyList;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.execSQL("create table contact_related (\n    key text not null primary key,\n    name text,\n    phone_number text);");
            C194855115e.LIZ("create table success");
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.b.contactsKit.in.db.ContactsDao", "oc", "android/database/SQLException", ProfileManager.VERSION);
            C194855115e.LIZIZ("create table failed!");
        }
    }

    @Override // X.InterfaceC19441010uz
    public final boolean LIZ(List<C19440410ut> list) {
        Boolean bool;
        if (!CommonUtilsKt.LIZIZ()) {
            C194855115e.LIZIZ("insertAll: current in main thread!");
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null) {
                bool = contactsInitParamsLIZ.LIZJ;
            } else {
                bool = null;
            }
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return false;
            }
            throw new RuntimeException("insertAll: current in main thread!");
        }
        return LIZIZ(new ALambdaS163S1100000_38("replace into contact_related (key,name,phone_number) values (?,?,?)", list, 0));
    }

    public ContactsDao(Context context, String str) {
        super(context, str);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (i == 1) {
            sQLiteDatabase.execSQL("ALTER TABLE contact_related ADD COLUMN phone_number TEXT;");
            C194855115e.LIZ("success upgrade to version=2");
        } else {
            if (i == 2) {
                return;
            }
            C194855115e.LIZIZ("Failed to upgrade database!");
        }
    }
}
