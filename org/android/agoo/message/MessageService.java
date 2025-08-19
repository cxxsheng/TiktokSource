package org.android.agoo.message;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.accs.utl.e;
import com.umeng.ut.device.UTDevice;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.MsgDO;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MessageService {
    public static Context a;
    public static Map<String, Integer> c;
    public volatile SQLiteOpenHelper b;

    /* renamed from: org_android_agoo_message_MessageService_-64325275_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m3629x5dc7180(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-64325275);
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

    public static class a extends SQLiteOpenHelper {
        private String a() {
            return "create table accs_message(id text UNIQUE not null,state text,message text,create_time date);";
        }

        private String b() {
            return "create table message(id text UNIQUE not null,state integer,body_code integer,report long,target_time long,interval integer,type text,message text,notify integer,create_time date);";
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public SQLiteDatabase getWritableDatabase() {
            if (!e.a(super.getWritableDatabase().getPath(), 102400)) {
                return null;
            }
            return super.getWritableDatabase();
        }

        public a(Context context) {
            super(context, "message_accs_db", (SQLiteDatabase.CursorFactory) null, 3);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.execSQL(b());
                    sQLiteDatabase.execSQL("CREATE INDEX id_index ON message(id)");
                    sQLiteDatabase.execSQL("CREATE INDEX body_code_index ON message(body_code)");
                    sQLiteDatabase.execSQL(a());
                } catch (Throwable th) {
                    ALog.e("MessageService", "messagedbhelper create", th, new Object[0]);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.execSQL("delete from message where create_time< date('now','-7 day') and state=1");
                } catch (Throwable th) {
                    try {
                        ALog.e("MessageService", "messagedbhelper create", th, new Object[0]);
                        try {
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accs_message");
                            sQLiteDatabase.execSQL(a());
                            return;
                        } catch (Throwable th2) {
                            ALog.e("MessageService", "MessageService onUpgrade is error", th2, new Object[0]);
                            return;
                        }
                    } catch (Throwable th3) {
                        try {
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accs_message");
                            sQLiteDatabase.execSQL(a());
                            throw th3;
                        } catch (Throwable th4) {
                            ALog.e("MessageService", "MessageService onUpgrade is error", th4, new Object[0]);
                            throw th3;
                        }
                    }
                }
            }
            try {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accs_message");
                sQLiteDatabase.execSQL(a());
            } catch (Throwable th5) {
                ALog.e("MessageService", "MessageService onUpgrade is error", th5, new Object[0]);
            }
        }
    }

    public void a(String str, String str2) {
        if (ALog.isPrintLog(ALog.Level.I)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateAccsMessage sqlite3--->[");
            sb.append(str);
            sb.append(",state=");
            sb.append(str2);
            sb.append("]");
            ALog.i("MessageService", StringBuilderCache.release(sb), new Object[0]);
        }
        SQLiteDatabase writableDatabase = null;
        try {
        } catch (Throwable th) {
            try {
                if (ALog.isPrintLog(ALog.Level.E)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateAccsMessage error,e--->[");
                    sb2.append(th);
                    sb2.append("],ex=");
                    sb2.append(th.getStackTrace().toString());
                    ALog.e("MessageService", StringBuilderCache.release(sb2), new Object[0]);
                }
                if (writableDatabase == null) {
                    return;
                }
            } finally {
                if (writableDatabase != null) {
                    writableDatabase.close();
                }
            }
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (writableDatabase = this.b.getWritableDatabase()) != null) {
            if (TextUtils.equals(str2, ProfileManager.VERSION)) {
                writableDatabase.execSQL("UPDATE accs_message set state = ? where id = ? and state = ?", new Object[]{str2, str, "0"});
            } else {
                writableDatabase.execSQL("UPDATE accs_message set state = ? where id = ?", new Object[]{str2, str});
            }
        }
    }

    public static final boolean a(Context context, String str) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), str, 0) != null;
    }

    public void a() {
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = this.b.getWritableDatabase();
        } catch (Throwable th) {
            try {
                ALog.e("MessageService", "deleteCacheMessage sql Throwable", th, new Object[0]);
                if (writableDatabase == null) {
                    return;
                }
            } catch (Throwable th2) {
                if (writableDatabase != null) {
                    try {
                        writableDatabase.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th2;
            }
        }
        if (writableDatabase == null) {
            return;
        }
        writableDatabase.execSQL("delete from message where create_time< date('now','-7 day') and state=1");
        writableDatabase.execSQL("delete from accs_message where create_time< date('now','-1 day') ");
        try {
            writableDatabase.close();
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ef A[Catch: all -> 0x014d, TryCatch #6 {all -> 0x014d, blocks: (B:45:0x00e7, B:47:0x00ef), top: B:86:0x00e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010c A[Catch: all -> 0x0110, TRY_LEAVE, TryCatch #0 {all -> 0x0110, blocks: (B:49:0x0107, B:51:0x010c), top: B:74:0x0107 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.ArrayList<org.android.agoo.common.MsgDO> b() {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.agoo.message.MessageService.b():java.util.ArrayList");
    }

    public void a(Context context) {
        c = new HashMap();
        a = context;
        this.b = new a(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.String r8) {
        /*
            r7 = this;
            r5 = 0
            r6 = 0
            java.util.Map<java.lang.String, java.lang.Integer> r0 = org.android.agoo.message.MessageService.c     // Catch: java.lang.Throwable -> L67
            boolean r0 = r0.containsKey(r8)     // Catch: java.lang.Throwable -> L67
            r4 = 1
            if (r0 == 0) goto L2c
            com.taobao.accs.utl.ALog$Level r0 = com.taobao.accs.utl.ALog.Level.E     // Catch: java.lang.Throwable -> L67
            boolean r0 = com.taobao.accs.utl.ALog.isPrintLog(r0)     // Catch: java.lang.Throwable -> L67
            if (r0 == 0) goto L2a
            java.lang.String r2 = "MessageService"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L67
            java.lang.String r0 = "hasMessageDuplicate,msgid="
            r1.append(r0)     // Catch: java.lang.Throwable -> L67
            r1.append(r8)     // Catch: java.lang.Throwable -> L67
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L67
            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L67
            com.taobao.accs.utl.ALog.e(r2, r1, r0)     // Catch: java.lang.Throwable -> L67
        L2a:
            r3 = 1
            goto L2d
        L2c:
            r3 = 0
        L2d:
            android.database.sqlite.SQLiteOpenHelper r0 = r7.b     // Catch: java.lang.Throwable -> L5b
            android.database.sqlite.SQLiteDatabase r2 = r0.getReadableDatabase()     // Catch: java.lang.Throwable -> L5b
            if (r2 != 0) goto L36
            return r3
        L36:
            java.lang.String r1 = "select count(1) from message where id = ?"
            java.lang.String[] r0 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L5c
            r0[r6] = r8     // Catch: java.lang.Throwable -> L5c
            android.database.Cursor r5 = r2.rawQuery(r1, r0)     // Catch: java.lang.Throwable -> L5c
            if (r5 == 0) goto L50
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L50
            int r0 = r5.getInt(r6)     // Catch: java.lang.Throwable -> L5c
            if (r0 <= 0) goto L50
            goto L53
        L50:
            r4 = r3
            if (r5 == 0) goto L56
        L53:
            r5.close()     // Catch: java.lang.Throwable -> L5a
        L56:
            r2.close()     // Catch: java.lang.Throwable -> L5a
            return r4
        L5a:
            return r4
        L5b:
            r2 = r5
        L5c:
            r6 = r3
            if (r5 == 0) goto L62
            r5.close()     // Catch: java.lang.Throwable -> L67
        L62:
            if (r2 == 0) goto L67
            r2.close()     // Catch: java.lang.Throwable -> L67
        L67:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.agoo.message.MessageService.a(java.lang.String):boolean");
    }

    public static Bundle a(long j, MsgDO msgDO) {
        Bundle bundle = new Bundle();
        try {
            char[] charArray = Long.toBinaryString(j).toCharArray();
            if (charArray != null && 8 <= charArray.length) {
                if (8 <= charArray.length) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("");
                    sb2.append(charArray[1]);
                    sb2.append(charArray[2]);
                    sb2.append(charArray[3]);
                    sb2.append(charArray[4]);
                    sb.append(Integer.parseInt(StringBuilderCache.release(sb2), 2));
                    bundle.putString("encrypted", StringBuilderCache.release(sb));
                    if (charArray[6] == '1') {
                        bundle.putString("report", ProfileManager.VERSION);
                        msgDO.reportStr = ProfileManager.VERSION;
                    }
                    if (charArray[7] == '1') {
                        bundle.putString("notify", ProfileManager.VERSION);
                    }
                }
                if (9 <= charArray.length && charArray[8] == '1') {
                    bundle.putString("has_test", ProfileManager.VERSION);
                }
                if (10 <= charArray.length && charArray[9] == '1') {
                    bundle.putString("duplicate", ProfileManager.VERSION);
                }
                if (11 <= charArray.length && charArray[10] == '1') {
                    bundle.putInt("popup", 1);
                }
            }
        } catch (Throwable unused) {
        }
        return bundle;
    }

    private MsgDO b(String str, String str2) {
        boolean z;
        ALog.Level level = ALog.Level.I;
        if (ALog.isPrintLog(level)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msgRecevie,message--->[");
            sb.append(str);
            sb.append("],utdid=");
            sb.append(UTDevice.getUtdid(a));
            ALog.i("MessageService", StringBuilderCache.release(sb), new Object[0]);
        }
        String string = null;
        if (TextUtils.isEmpty(str)) {
            if (ALog.isPrintLog(level)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleMessage message==null,utdid=");
                sb2.append(UTDevice.getUtdid(a));
                ALog.i("MessageService", StringBuilderCache.release(sb2), new Object[0]);
            }
            return null;
        }
        MsgDO msgDO = new MsgDO();
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            new Bundle();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                if (jSONObject != null) {
                    String string2 = JSONObjectProtectorUtils.getString(jSONObject, "p");
                    String string3 = JSONObjectProtectorUtils.getString(jSONObject, "i");
                    String string4 = JSONObjectProtectorUtils.getString(jSONObject, "b");
                    long j = JSONObjectProtectorUtils.getLong(jSONObject, "f");
                    if (!jSONObject.isNull("ext")) {
                        string = JSONObjectProtectorUtils.getString(jSONObject, "ext");
                    }
                    msgDO.msgIds = string3;
                    msgDO.extData = string;
                    msgDO.messageSource = "accs";
                    msgDO.type = "cache";
                    if (TextUtils.isEmpty(string4)) {
                        msgDO.errorCode = "11";
                    } else if (TextUtils.isEmpty(string2)) {
                        msgDO.errorCode = "12";
                    } else if (j == -1) {
                        msgDO.errorCode = "13";
                    } else if (!a(a, string2)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ondata checkpackage is del,pack=");
                        sb3.append(string2);
                        ALog.d("MessageService", StringBuilderCache.release(sb3), new Object[0]);
                        msgDO.removePacks = string2;
                    } else {
                        String string5 = a(j, msgDO).getString("encrypted");
                        if (a.getPackageName().equals(string2)) {
                            if (!TextUtils.equals(Integer.toString(0), string5) && !TextUtils.equals(Integer.toString(4), string5)) {
                                msgDO.errorCode = "15";
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("error encrypted: ");
                                sb4.append(string5);
                                ALog.e("MessageService", StringBuilderCache.release(sb4), new Object[0]);
                            } else {
                                z = false;
                            }
                        } else {
                            z = true;
                        }
                        msgDO.agooFlag = z;
                        if (!TextUtils.isEmpty(str2)) {
                            msgDO.msgStatus = str2;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            if (ALog.isPrintLog(ALog.Level.E)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("createMsg is error,e: ");
                sb5.append(th);
                ALog.e("MessageService", StringBuilderCache.release(sb5), new Object[0]);
            }
        }
        return msgDO;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.String r10, int r11) {
        /*
            r9 = this;
            r6 = 0
            r7 = 0
            java.util.Map<java.lang.String, java.lang.Integer> r0 = org.android.agoo.message.MessageService.c     // Catch: java.lang.Throwable -> L86
            boolean r0 = r0.containsKey(r10)     // Catch: java.lang.Throwable -> L86
            r8 = 1
            if (r0 == 0) goto L38
            java.util.Map<java.lang.String, java.lang.Integer> r1 = org.android.agoo.message.MessageService.c     // Catch: java.lang.Throwable -> L86
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Throwable -> L86
            boolean r0 = r1.containsValue(r0)     // Catch: java.lang.Throwable -> L86
            if (r0 == 0) goto L38
            com.taobao.accs.utl.ALog$Level r0 = com.taobao.accs.utl.ALog.Level.I     // Catch: java.lang.Throwable -> L86
            boolean r0 = com.taobao.accs.utl.ALog.isPrintLog(r0)     // Catch: java.lang.Throwable -> L86
            if (r0 == 0) goto L36
            java.lang.String r2 = "MessageService"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = "addMessage,messageStores hasMessageDuplicate,msgid="
            r1.append(r0)     // Catch: java.lang.Throwable -> L86
            r1.append(r10)     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L86
            java.lang.Object[] r0 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L86
            com.taobao.accs.utl.ALog.i(r2, r1, r0)     // Catch: java.lang.Throwable -> L86
        L36:
            r5 = 1
            goto L39
        L38:
            r5 = 0
        L39:
            android.database.sqlite.SQLiteOpenHelper r0 = r9.b     // Catch: java.lang.Throwable -> L7a
            android.database.sqlite.SQLiteDatabase r4 = r0.getReadableDatabase()     // Catch: java.lang.Throwable -> L7a
            if (r4 != 0) goto L42
            return r5
        L42:
            java.lang.String r3 = "select count(1) from message where id = ? and body_code=? create_time< date('now','-1 day')"
            r0 = 2
            java.lang.String[] r2 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L7b
            r2[r7] = r10     // Catch: java.lang.Throwable -> L7b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r0 = ""
            r1.append(r0)     // Catch: java.lang.Throwable -> L7b
            r1.append(r11)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L7b
            r2[r8] = r0     // Catch: java.lang.Throwable -> L7b
            android.database.Cursor r6 = r4.rawQuery(r3, r2)     // Catch: java.lang.Throwable -> L7b
            if (r6 == 0) goto L6f
            boolean r0 = r6.moveToFirst()     // Catch: java.lang.Throwable -> L7b
            if (r0 == 0) goto L6f
            int r0 = r6.getInt(r7)     // Catch: java.lang.Throwable -> L7b
            if (r0 <= 0) goto L6f
            goto L72
        L6f:
            r8 = r5
            if (r6 == 0) goto L75
        L72:
            r6.close()     // Catch: java.lang.Throwable -> L79
        L75:
            r4.close()     // Catch: java.lang.Throwable -> L79
            return r8
        L79:
            return r8
        L7a:
            r4 = r6
        L7b:
            r7 = r5
            if (r6 == 0) goto L81
            r6.close()     // Catch: java.lang.Throwable -> L86
        L81:
            if (r4 == 0) goto L86
            r4.close()     // Catch: java.lang.Throwable -> L86
        L86:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.agoo.message.MessageService.a(java.lang.String, int):boolean");
    }

    public void a(String str, String str2, String str3) {
        Cursor cursor;
        if (ALog.isPrintLog(ALog.Level.I)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addAccsMessage sqlite3--->[");
            sb.append(str);
            sb.append(",message=");
            sb.append(str2);
            sb.append(",state=");
            sb.append(str3);
            sb.append("]");
            ALog.i("MessageService", StringBuilderCache.release(sb), new Object[0]);
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                SQLiteDatabase writableDatabase = this.b.getWritableDatabase();
                if (writableDatabase == null) {
                    return;
                }
                try {
                    Cursor cursorRawQuery = writableDatabase.rawQuery("select count(1) from accs_message where id = ?", new String[]{str});
                    if (cursorRawQuery != null && cursorRawQuery.moveToFirst() && cursorRawQuery.getInt(0) > 0) {
                        cursorRawQuery.close();
                        cursorRawQuery.close();
                        writableDatabase.close();
                    } else {
                        writableDatabase.execSQL("INSERT INTO accs_message VALUES(?,?,?,date('now'))", new Object[]{str, str3, str2});
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        writableDatabase.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = null;
                    sQLiteDatabase = writableDatabase;
                    try {
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("addAccsMessage error,e--->[");
                            sb2.append(th);
                            sb2.append("],ex=");
                            sb2.append(UtilityImpl.a(th));
                            ALog.e("MessageService", StringBuilderCache.release(sb2), new Object[0]);
                        }
                    } finally {
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
    }

    public void a(String str, String str2, String str3, int i) {
        a(str, str2, str3, 1, -1L, -1, i);
    }

    private void a(String str, String str2, String str3, int i, long j, int i2, int i3) {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add sqlite3--->[");
        sb.append(str);
        sb.append("]");
        ALog.d("MessageService", StringBuilderCache.release(sb), new Object[0]);
        SQLiteDatabase writableDatabase = null;
        try {
            String str4 = "";
            if (TextUtils.isEmpty(str2)) {
                iHashCode = -1;
                str2 = "";
            } else {
                iHashCode = str2.hashCode();
            }
            if (!TextUtils.isEmpty(str3)) {
                str4 = str3;
            }
            if (!c.containsKey(str)) {
                c.put(str, Integer.valueOf(iHashCode));
                if (ALog.isPrintLog(ALog.Level.I)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("addMessage,messageId=");
                    sb2.append(str);
                    sb2.append(",messageStores＝");
                    sb2.append(c.toString());
                    ALog.i("MessageService", StringBuilderCache.release(sb2), new Object[0]);
                }
            }
            try {
                writableDatabase = this.b.getWritableDatabase();
                if (writableDatabase == null) {
                    return;
                }
                writableDatabase.execSQL("INSERT INTO message VALUES(?,?,?,?,?,?,?,?,?,date('now'))", new Object[]{str, Integer.valueOf(i), Integer.valueOf(iHashCode), 0, Long.valueOf(j), Integer.valueOf(i2), str4, str2, Integer.valueOf(i3)});
                try {
                    writableDatabase.close();
                } catch (Throwable th) {
                    if (ALog.isPrintLog(ALog.Level.E)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("addMessage,db.close(),error,e--->[");
                        sb3.append(th);
                        sb3.append("]");
                        ALog.e("MessageService", StringBuilderCache.release(sb3), new Object[0]);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    if (ALog.isPrintLog(ALog.Level.E)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("addMessage error,e--->[");
                        sb4.append(th);
                        sb4.append("]");
                        ALog.e("MessageService", StringBuilderCache.release(sb4), new Object[0]);
                    }
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.close();
                        } catch (Throwable th3) {
                            if (ALog.isPrintLog(ALog.Level.E)) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("addMessage,db.close(),error,e--->[");
                                sb5.append(th3);
                                sb5.append("]");
                                ALog.e("MessageService", StringBuilderCache.release(sb5), new Object[0]);
                            }
                        }
                    }
                } catch (Throwable th4) {
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.close();
                            throw th4;
                        } catch (Throwable th5) {
                            if (ALog.isPrintLog(ALog.Level.E)) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("addMessage,db.close(),error,e--->[");
                                sb6.append(th5);
                                sb6.append("]");
                                ALog.e("MessageService", StringBuilderCache.release(sb6), new Object[0]);
                            }
                            throw th4;
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
