package com.bytedance.applog.priority.original;

import X.InterfaceC21680819mN;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import com.bytedance.applog.priority.original.Model$EventType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class DatabasePool {
    public static final Lazy<ConcurrentHashMap<Model$PriorityName, InterfaceC21680819mN>> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(2));
    public final Context LIZ;
    public final String LIZIZ;

    public final InterfaceC21680819mN LIZ(final Model$PriorityName priorityName) {
        Intrinsics.checkNotNullParameter(priorityName, "priorityName");
        ConcurrentHashMap<Model$PriorityName, InterfaceC21680819mN> value = LIZJ.getValue();
        InterfaceC21680819mN interfaceC21680819mN = value.get(priorityName);
        if (interfaceC21680819mN == null) {
            final Context context = this.LIZ;
            final String str = this.LIZIZ;
            interfaceC21680819mN = new InterfaceC21680819mN(context, str, priorityName) { // from class: X.19mQ
                public final C0WQG LIZ;

                @Override // X.InterfaceC21680819mN
                public final void destroy() {
                }

                @Override // X.InterfaceC21680819mN
                public final Set<Integer> LJ() {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    try {
                        Cursor cursorRawQuery = getWritableDatabase().rawQuery("select distinct(group_id) from event", null);
                        while (cursorRawQuery.moveToNext()) {
                            try {
                                linkedHashSet.add(Integer.valueOf(cursorRawQuery.getInt(0)));
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.b.app1.pri7.original.SqliteDatabase", "getAllGroupIds", "java/lang/Throwable", ProfileManager.VERSION);
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        CloseableKt.closeFinally(cursorRawQuery, th);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    th = null;
                                }
                            }
                        }
                        CloseableKt.closeFinally(cursorRawQuery, null);
                        return linkedHashSet;
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.app1.pri7.original.SqliteDatabase", "getAllGroupIds", "java/lang/Throwable", ProfileManager.VERSION);
                        C21668519kO.LJIJJ().LJIILL("SqliteDatabase: get all group ids failed", th4, new Object[0]);
                        return linkedHashSet;
                    }
                }

                @Override // X.InterfaceC21680819mN
                public final boolean LIZJ(int i) {
                    if (LIZ(i) == 0) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC21680819mN
                public final int LIZ(int i) {
                    try {
                        Cursor cursorRawQuery = getWritableDatabase().rawQuery("select count(1) from event where group_id = ?", new String[]{String.valueOf(i)});
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                int i2 = cursorRawQuery.getInt(0);
                                CloseableKt.closeFinally(cursorRawQuery, null);
                                return i2;
                            }
                            CloseableKt.closeFinally(cursorRawQuery, null);
                            return 0;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.app1.pri7.original.SqliteDatabase", "cou", "java/lang/Throwable", ProfileManager.VERSION);
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                    CloseableKt.closeFinally(cursorRawQuery, th);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                th = null;
                            }
                        }
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.app1.pri7.original.SqliteDatabase", "cou", "java/lang/Throwable", ProfileManager.VERSION);
                        C21668519kO.LJIJJ().LJIILL("SqliteDatabase: clear failed", th4, new Object[0]);
                        return 0;
                    }
                }

                @Override // X.InterfaceC21680819mN
                public final void LIZIZ(Iterable<C21681819mX> keys) {
                    Intrinsics.checkNotNullParameter(keys, "keys");
                    SQLiteDatabase writableDatabase = getWritableDatabase();
                    try {
                        writableDatabase.beginTransaction();
                        SQLiteStatement sQLiteStatementCompileStatement = writableDatabase.compileStatement("delete from event where id = ?");
                        try {
                            for (C21681819mX c21681819mX : keys) {
                                if (c21681819mX.LIZ >= 0) {
                                    sQLiteStatementCompileStatement.clearBindings();
                                    sQLiteStatementCompileStatement.bindLong(1, c21681819mX.LIZ);
                                    sQLiteStatementCompileStatement.executeUpdateDelete();
                                }
                            }
                            writableDatabase.setTransactionSuccessful();
                            sQLiteStatementCompileStatement.close();
                        } catch (Throwable th) {
                            sQLiteStatementCompileStatement.close();
                            throw th;
                        }
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }

                @Override // X.InterfaceC21680819mN
                public final C21681819mX LIZLLL(C21681819mX key, String value2) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(value2, "value");
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("group_id", Integer.valueOf(key.LIZIZ));
                    contentValues.put("event_type", Integer.valueOf(key.LIZLLL.getType()));
                    contentValues.put("event_stained", Integer.valueOf(key.LJ ? 1 : 0));
                    contentValues.put("monitor_id", key.LJFF);
                    contentValues.put("timestamp", Long.valueOf(key.LIZJ));
                    contentValues.put("event_name", key.LJI);
                    contentValues.put("event_json", value2);
                    long jInsert = getWritableDatabase().insert("event", null, contentValues);
                    if (jInsert < 0) {
                        C21668519kO.LJIJJ().LIZ("SqliteDatabase: insert event: {} to db failed!", key);
                        return null;
                    }
                    key.LIZ = jInsert;
                    return key;
                }

                /* JADX WARN: Type inference failed for: r2v0, types: [X.0WQG] */
                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(str, "appId");
                    Intrinsics.checkNotNullParameter(priorityName, "priorityName");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("applog_priority_db_");
                    sb.append(priorityName.name());
                    sb.append('@');
                    sb.append(str);
                    this.LIZ = new SQLiteOpenHelper(context, StringBuilderCache.release(sb)) { // from class: X.0WQG
                        @Override // android.database.sqlite.SQLiteOpenHelper
                        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
                        }

                        @Override // android.database.sqlite.SQLiteOpenHelper
                        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS event (\nid integer primary key autoincrement, \ngroup_id integer NOT NULL, \nmonitor_id varchar(32) NOT NULL, \nevent_type integer NOT NULL, \nevent_stained integer default 0, \ntimestamp integer NOT NULL, \nevent_name varchar(255) NOT NULL, \nevent_json TEXT NOT NULL \n)");
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.app1.pri7.original.SqliteDbHelper", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                                    C21668519kO.LJIJJ().LJIILL("SqliteDatabase: onCreate failed!", th, new Object[0]);
                                }
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, name, (SQLiteDatabase.CursorFactory) null, 1);
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(name, "name");
                        }
                    };
                }

                @Override // X.InterfaceC21680819mN
                public final Pair LJFF(int i, int i2, long j, long j2) {
                    boolean z;
                    Throwable th;
                    boolean z2;
                    JSONObject jSONObject;
                    HashMap map = new HashMap();
                    HashSet hashSet = new HashSet();
                    long jCurrentTimeMillis = (System.currentTimeMillis() - j2) / 1000;
                    int i3 = 0;
                    try {
                        z = true;
                        Cursor cursorRawQuery = getWritableDatabase().rawQuery("select id, timestamp, group_id, event_type, event_stained, monitor_id, event_name, event_json from event where group_id = ?", new String[]{String.valueOf(i)});
                        long jLIZIZ = 0;
                        int i4 = 0;
                        while (true) {
                            try {
                                try {
                                    if (cursorRawQuery.moveToNext()) {
                                        if (jLIZIZ >= j) {
                                            break;
                                        }
                                        int i5 = i4 + 1;
                                        if (i4 >= i2) {
                                            break;
                                        }
                                        long j3 = cursorRawQuery.getLong(i3);
                                        long j4 = cursorRawQuery.getLong(z ? 1 : 0);
                                        if (j4 < jCurrentTimeMillis) {
                                            try {
                                                hashSet.add(Long.valueOf(j3));
                                                i4 = i5;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                th = null;
                                                try {
                                                    CatcherTrace.reportThrowable(th, "c.b.app1.pri7.original.SqliteDatabase", "getBySizeAndCount", "java/lang/Throwable", ProfileManager.VERSION);
                                                    try {
                                                        throw th;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        CloseableKt.closeFinally(cursorRawQuery, th);
                                                        throw th;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    th = th;
                                                }
                                            }
                                        } else {
                                            int i6 = cursorRawQuery.getInt(2);
                                            C21682819mh c21682819mh = Model$EventType.Companion;
                                            int i7 = cursorRawQuery.getInt(3);
                                            c21682819mh.getClass();
                                            Model$EventType model$EventTypeLIZ = C21682819mh.LIZ(i7);
                                            if (cursorRawQuery.getInt(4) == z) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            String monitorId = cursorRawQuery.getString(5);
                                            String eventName = cursorRawQuery.getString(6);
                                            String eventJson = cursorRawQuery.getString(7);
                                            Intrinsics.checkNotNullExpressionValue(monitorId, "monitorId");
                                            Intrinsics.checkNotNullExpressionValue(eventName, "eventName");
                                            C21681819mX c21681819mX = new C21681819mX(j3, i6, j4, model$EventTypeLIZ, z2, monitorId, eventName);
                                            try {
                                                jSONObject = new JSONObject(eventJson);
                                            } catch (Throwable th5) {
                                                CatcherTrace.reportThrowable(th5, "c.b.app1.pri7.original.SqliteDatabase", "getBySizeAndCount", "java/lang/Throwable", ProfileManager.VERSION);
                                                jSONObject = new JSONObject();
                                            }
                                            map.put(c21681819mX, jSONObject);
                                            Intrinsics.checkNotNullExpressionValue(eventJson, "eventJson");
                                            jLIZIZ += C21681019mP.LIZIZ(eventJson);
                                            i4 = i5;
                                            i3 = 0;
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                        break;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    CatcherTrace.reportThrowable(th, "c.b.app1.pri7.original.SqliteDatabase", "getBySizeAndCount", "java/lang/Throwable", ProfileManager.VERSION);
                                    C21668519kO.LJIJJ().LJIILL("SqliteDatabase: clear failed", th, new Object[0]);
                                    return new Pair(map, Boolean.valueOf(z));
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                th = null;
                                CatcherTrace.reportThrowable(th, "c.b.app1.pri7.original.SqliteDatabase", "getBySizeAndCount", "java/lang/Throwable", ProfileManager.VERSION);
                                throw th;
                            }
                        }
                        CloseableKt.closeFinally(cursorRawQuery, null);
                    } catch (Throwable th8) {
                        th = th8;
                        z = false;
                    }
                    return new Pair(map, Boolean.valueOf(z));
                }
            };
            InterfaceC21680819mN interfaceC21680819mNPutIfAbsent = value.putIfAbsent(priorityName, interfaceC21680819mN);
            if (interfaceC21680819mNPutIfAbsent != null) {
                interfaceC21680819mN = interfaceC21680819mNPutIfAbsent;
            }
        }
        return interfaceC21680819mN;
    }

    public DatabasePool(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ = context;
        this.LIZIZ = appId;
    }
}
