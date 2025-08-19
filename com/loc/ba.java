package com.loc;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public final class ba {
    public static Map<Class<? extends az>, az> d = new HashMap();
    public bd a;
    public SQLiteDatabase b;
    public az c;

    public ba(Context context, az azVar) {
        try {
            this.a = new bd(context.getApplicationContext(), azVar.a(), azVar);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        this.c = azVar;
    }

    public static ContentValues a(Object obj, bb bbVar) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        ContentValues contentValues = new ContentValues();
        for (Field field : a(obj.getClass(), bbVar.b())) {
            field.setAccessible(true);
            a(obj, field, contentValues);
        }
        return contentValues;
    }

    private SQLiteDatabase a() {
        try {
            if (this.b == null) {
                this.b = this.a.getReadableDatabase();
            }
        } catch (Throwable th) {
            at.a(th, "dbs", "grd");
        }
        return this.b;
    }

    public static synchronized az a(Class<? extends az> cls) {
        if (d.get(cls) == null) {
            d.put(cls, cls.newInstance());
        }
        return d.get(cls);
    }

    public static <T> T a(Cursor cursor, Class<T> cls, bb bbVar) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object objValueOf;
        Field[] fieldArrA = a((Class<?>) cls, bbVar.b());
        Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
        declaredConstructor.setAccessible(true);
        T tNewInstance = declaredConstructor.newInstance(new Object[0]);
        for (Field field : fieldArrA) {
            field.setAccessible(true);
            Annotation annotation = field.getAnnotation(bc.class);
            if (annotation != null) {
                bc bcVar = (bc) annotation;
                int iB = bcVar.b();
                int iM731com_loc_ba_1846784926_android_database_Cursor_getColumnIndex = m731com_loc_ba_1846784926_android_database_Cursor_getColumnIndex(cursor, bcVar.a());
                switch (iB) {
                    case 1:
                        objValueOf = Short.valueOf(cursor.getShort(iM731com_loc_ba_1846784926_android_database_Cursor_getColumnIndex));
                        break;
                    case 2:
                        objValueOf = Integer.valueOf(cursor.getInt(iM731com_loc_ba_1846784926_android_database_Cursor_getColumnIndex));
                        break;
                    case 3:
                        objValueOf = Float.valueOf(cursor.getFloat(iM731com_loc_ba_1846784926_android_database_Cursor_getColumnIndex));
                        break;
                    case 4:
                        objValueOf = Double.valueOf(cursor.getDouble(iM731com_loc_ba_1846784926_android_database_Cursor_getColumnIndex));
                        break;
                    case 5:
                        objValueOf = Long.valueOf(cursor.getLong(iM731com_loc_ba_1846784926_android_database_Cursor_getColumnIndex));
                        break;
                    case 6:
                        objValueOf = cursor.getString(iM731com_loc_ba_1846784926_android_database_Cursor_getColumnIndex);
                        break;
                    case 7:
                        field.set(tNewInstance, cursor.getBlob(iM731com_loc_ba_1846784926_android_database_Cursor_getColumnIndex));
                        continue;
                }
                field.set(tNewInstance, objValueOf);
            }
        }
        return tNewInstance;
    }

    public static <T> String a(bb bbVar) {
        if (bbVar == null) {
            return null;
        }
        return bbVar.a();
    }

    public static <T> void a(SQLiteDatabase sQLiteDatabase, T t2) {
        bb bbVarB = b((Class) t2.getClass());
        String strA = a(bbVarB);
        if (TextUtils.isEmpty(strA) || sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.insert(strA, null, a(t2, bbVarB));
    }

    private <T> void a(T t2) {
        b((ba) t2);
    }

    public static void a(Object obj, Field field, ContentValues contentValues) throws IllegalAccessException, IllegalArgumentException {
        Annotation annotation = field.getAnnotation(bc.class);
        if (annotation == null) {
        }
        bc bcVar = (bc) annotation;
        try {
            switch (bcVar.b()) {
                case 1:
                    contentValues.put(bcVar.a(), Short.valueOf(field.getShort(obj)));
                    break;
                case 2:
                    contentValues.put(bcVar.a(), Integer.valueOf(field.getInt(obj)));
                    break;
                case 3:
                    contentValues.put(bcVar.a(), Float.valueOf(field.getFloat(obj)));
                    break;
                case 4:
                    contentValues.put(bcVar.a(), Double.valueOf(field.getDouble(obj)));
                    break;
                case 5:
                    contentValues.put(bcVar.a(), Long.valueOf(field.getLong(obj)));
                    break;
                case 6:
                    contentValues.put(bcVar.a(), (String) field.get(obj));
                    break;
                case 7:
                    contentValues.put(bcVar.a(), (byte[]) field.get(obj));
                    break;
            }
        } catch (IllegalAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private <T> void a(String str, Object obj) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            if (obj == null) {
                return;
            }
            bb bbVarB = b((Class) obj.getClass());
            String strA = a(bbVarB);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            ContentValues contentValuesA = a(obj, bbVarB);
            SQLiteDatabase sQLiteDatabaseB = b();
            this.b = sQLiteDatabaseB;
            if (sQLiteDatabaseB == null) {
                return;
            }
            try {
                sQLiteDatabaseB.update(strA, contentValuesA, str, null);
                sQLiteDatabase = this.b;
            } catch (Throwable th) {
                try {
                    at.a(th, "dbs", "udd");
                    SQLiteDatabase sQLiteDatabase2 = this.b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.close();
                    }
                } catch (Throwable th2) {
                    SQLiteDatabase sQLiteDatabase3 = this.b;
                    if (sQLiteDatabase3 != null) {
                        sQLiteDatabase3.close();
                        this.b = null;
                    }
                    throw th2;
                }
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.b = null;
            }
        }
    }

    public static Field[] a(Class<?> cls, boolean z) {
        if (cls == null) {
            return null;
        }
        return z ? cls.getSuperclass().getDeclaredFields() : cls.getDeclaredFields();
    }

    private SQLiteDatabase b() {
        try {
            SQLiteDatabase sQLiteDatabase = this.b;
            if (sQLiteDatabase == null || sQLiteDatabase.isReadOnly()) {
                SQLiteDatabase sQLiteDatabase2 = this.b;
                if (sQLiteDatabase2 != null) {
                    sQLiteDatabase2.close();
                }
                this.b = this.a.getWritableDatabase();
            }
        } catch (Throwable th) {
            at.a(th, "dbs", "gwd");
        }
        return this.b;
    }

    public static <T> bb b(Class<T> cls) {
        Annotation annotation = cls.getAnnotation(bb.class);
        if (annotation != null) {
            return (bb) annotation;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00b9 A[Catch: all -> 0x00bf, TRY_LEAVE, TryCatch #10 {all -> 0x00bf, blocks: (B:57:0x00b5, B:59:0x00b9), top: B:86:0x00b5, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[Catch: all -> 0x00ca, SYNTHETIC, TryCatch #6 {, blocks: (B:4:0x0003, B:6:0x0014, B:7:0x001a, B:9:0x001e, B:22:0x004d, B:21:0x0046, B:50:0x00a4, B:49:0x00a1, B:29:0x0062, B:43:0x008b, B:62:0x00c7, B:61:0x00c0, B:56:0x00ae, B:63:0x00c8, B:27:0x005d, B:17:0x003b, B:19:0x003f, B:39:0x007d, B:41:0x0086, B:54:0x00a9, B:57:0x00b5, B:59:0x00b9), top: B:79:0x0003, inners: #0, #2, #3, #5, #9, #10 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <T> java.util.List<T> b(java.lang.String r14, java.lang.Class<T> r15) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.ba.b(java.lang.String, java.lang.Class):java.util.List");
    }

    private <T> void b(T t2) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (this.c) {
            SQLiteDatabase sQLiteDatabaseB = b();
            this.b = sQLiteDatabaseB;
            if (sQLiteDatabaseB == null) {
                return;
            }
            try {
                a(sQLiteDatabaseB, t2);
                sQLiteDatabase = this.b;
            } catch (Throwable th) {
                try {
                    at.a(th, "dbs", "itd");
                    SQLiteDatabase sQLiteDatabase2 = this.b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.close();
                    }
                } catch (Throwable th2) {
                    SQLiteDatabase sQLiteDatabase3 = this.b;
                    if (sQLiteDatabase3 != null) {
                        sQLiteDatabase3.close();
                        this.b = null;
                    }
                    throw th2;
                }
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.b = null;
            }
        }
    }

    private <T> void b(String str, Object obj) {
        a(str, obj);
    }

    /* renamed from: com_loc_ba_-1846784926_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m731com_loc_ba_1846784926_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1846784926);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public final <T> List<T> a(String str, Class<T> cls) {
        return b(str, (Class) cls);
    }

    public final void a(Object obj, String str) {
        synchronized (this.c) {
            List listA = a(str, (Class) obj.getClass());
            if (listA == null || listA.size() == 0) {
                a((ba) obj);
            } else {
                b(str, obj);
            }
        }
    }
}
