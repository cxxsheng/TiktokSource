package com.bytedance.timon.calendar.impl;

import X.InterfaceC21312018Lr;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.provider.CalendarContract;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.calendar.api.ICalendarLogger;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class TimonCalendarImpl {
    public static Long LIZLLL;
    public static final TimonCalendarImpl LJ = new TimonCalendarImpl();
    public static InterfaceC21312018Lr LIZ = new InterfaceC21312018Lr() { // from class: X.0Az9
        public static SharedPreferences LIZ;

        @Override // X.InterfaceC21312018Lr
        public final Map<String, ?> getAll() {
            Map<String, ?> all;
            SharedPreferences sharedPreferences = LIZ;
            if (sharedPreferences != null && (all = sharedPreferences.getAll()) != null) {
                return all;
            }
            return MapsKt__MapsKt.emptyMap();
        }

        @Override // X.InterfaceC21312018Lr
        public final Boolean LIZ() {
            SharedPreferences sharedPreferences = LIZ;
            if (sharedPreferences != null) {
                return Boolean.valueOf(sharedPreferences.getBoolean("has_create_account", false));
            }
            return null;
        }

        @Override // X.InterfaceC21312018Lr
        public final Long LIZIZ() {
            SharedPreferences sharedPreferences = LIZ;
            if (sharedPreferences != null) {
                return Long.valueOf(sharedPreferences.getLong("timon_calendar_id", -1L));
            }
            return null;
        }

        @Override // X.InterfaceC21312018Lr
        public final void LIZLLL() {
            SharedPreferences sharedPreferences = LIZ;
            if (sharedPreferences != null) {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                Intrinsics.checkExpressionValueIsNotNull(editor, "editor");
                editor.putBoolean("has_create_account", true);
                editor.apply();
            }
        }

        @Override // X.InterfaceC21312018Lr
        public final void LJ(Context context) {
            LIZ = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "timon_calendar_sp_repo", 0);
        }

        @Override // X.InterfaceC21312018Lr
        public final String getString(String str) {
            SharedPreferences sharedPreferences = LIZ;
            if (sharedPreferences != null) {
                return sharedPreferences.getString(str, "");
            }
            return null;
        }

        @Override // X.InterfaceC21312018Lr
        public final boolean LIZJ(long j) {
            SharedPreferences sharedPreferences = LIZ;
            if (sharedPreferences == null) {
                return false;
            }
            SharedPreferences.Editor editor = sharedPreferences.edit();
            Intrinsics.checkExpressionValueIsNotNull(editor, "editor");
            editor.putLong("timon_calendar_id", j);
            editor.apply();
            return true;
        }

        @Override // X.InterfaceC21312018Lr
        public final boolean remove(String str) {
            SharedPreferences sharedPreferences = LIZ;
            if (sharedPreferences == null) {
                return false;
            }
            SharedPreferences.Editor editor = sharedPreferences.edit();
            Intrinsics.checkExpressionValueIsNotNull(editor, "editor");
            editor.remove(str);
            editor.apply();
            return true;
        }

        @Override // X.InterfaceC21312018Lr
        public final boolean putString(String str, String str2) {
            SharedPreferences sharedPreferences = LIZ;
            if (sharedPreferences == null) {
                return false;
            }
            SharedPreferences.Editor editor = sharedPreferences.edit();
            Intrinsics.checkExpressionValueIsNotNull(editor, "editor");
            editor.putString(str, str2);
            editor.apply();
            return true;
        }
    };
    public static ICalendarLogger LIZIZ = new ICalendarLogger() { // from class: X.18MC
        public static final Logger LIZ = Logger.getLogger("TimonLocalCalendarLogger");

        @Override // com.bytedance.timon.calendar.api.ICalendarLogger
        public final void log(String str, JSONObject jSONObject, Throwable th) {
            Logger logger = LIZ;
            Level level = Level.INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(':');
            sb.append(String.valueOf(jSONObject));
            logger.log(level, StringBuilderCache.release(sb), th);
        }
    };
    public static final boolean LIZJ = true;

    public enum ErrorMsg {
        EVENT_IS_BLANK("eventId is blank"),
        NO_CALENDAR_ACCOUNT("no calendar account"),
        FAILED_INSERT_LOCAL("add system calendar success but failed to add local"),
        FAILED_DELETE_LOCAL("remove system calendar event success but delete local event failed"),
        EVENT_NOT_FOUND("event not found");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        ErrorMsg(String str) {
            this.value = str;
        }
    }

    public static String LIZJ() {
        if (Intrinsics.areEqual(LIZ.LIZ(), Boolean.TRUE)) {
            return "custom";
        }
        return "system";
    }

    public static long LIZIZ(Context context) {
        TimeZone timeZone = TimeZone.getDefault();
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", "默认日历");
        contentValues.put("account_name", "默认账户");
        contentValues.put("account_type", "LOCAL");
        contentValues.put("calendar_displayName", "默认日历");
        contentValues.put("visible", (Integer) 1);
        contentValues.put("calendar_color", (Integer) (-16776961));
        contentValues.put("calendar_access_level", (Integer) 800);
        contentValues.put("sync_events", (Integer) 1);
        Intrinsics.checkExpressionValueIsNotNull(timeZone, "timeZone");
        contentValues.put("calendar_timezone", timeZone.getID());
        contentValues.put("ownerAccount", "默认账户");
        contentValues.put("canOrganizerRespond", (Integer) 1);
        contentValues.put("account_name", "默认账户");
        contentValues.put("account_type", "LOCAL");
        contentValues.put("isPrimary", (Integer) 1);
        Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), CalendarContract.Calendars.CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", "默认账户").appendQueryParameter("account_type", "LOCAL").build(), contentValues);
        if (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert != null) {
            return ContentUris.parseId(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert);
        }
        return -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0399, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x039a, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.b.tim.cal.im.TimonCalendarImpl", "getCalendarId", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01d6, code lost:
    
        if (com.bytedance.timon.calendar.impl.TimonCalendarImpl.LIZJ == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01d8, code lost:
    
        r4 = LIZIZ(r27);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01de, code lost:
    
        if (r4 == (-1)) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01e0, code lost:
    
        com.bytedance.timon.calendar.impl.TimonCalendarImpl.LIZ.LIZLLL();
        com.bytedance.timon.calendar.impl.TimonCalendarImpl.LIZ.LIZJ(r4);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r27, com.bytedance.timon.calendar.EventRecord r28, com.bytedance.timon.calendar.ICalendarEventCallback r29) {
        /*
            Method dump skipped, instructions count: 1012
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.calendar.impl.TimonCalendarImpl.LIZ(android.content.Context, com.bytedance.timon.calendar.EventRecord, com.bytedance.timon.calendar.ICalendarEventCallback):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(android.content.Context r19, java.lang.String r20, com.bytedance.timon.calendar.ICalendarEventCallback r21, int r22) {
        /*
            r18 = this;
            r3 = r20
            boolean r2 = kotlin.text.StringsKt.isBlank(r3)
            r0 = 0
            r1 = r21
            if (r2 == 0) goto L17
            com.bytedance.timon.calendar.ResultCode r3 = com.bytedance.timon.calendar.ResultCode.ArgumentError
            com.bytedance.timon.calendar.impl.TimonCalendarImpl$ErrorMsg r2 = com.bytedance.timon.calendar.impl.TimonCalendarImpl.ErrorMsg.EVENT_IS_BLANK
            java.lang.String r2 = r2.getValue()
            r1.onResult(r0, r3, r2)
            return
        L17:
            X.18Lr r2 = com.bytedance.timon.calendar.impl.TimonCalendarImpl.LIZ
            boolean r9 = r2.remove(r3)
            r2 = 1
            java.lang.String[] r7 = new java.lang.String[r2]
            r7[r0] = r3
            android.content.ContentResolver r14 = r19.getContentResolver()
            android.net.Uri r6 = android.provider.CalendarContract.Events.CONTENT_URI
            r8 = 240019(0x3a993, float:3.36338E-40)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r8, r14)
            java.lang.String r5 = "sync_data1=?"
            if (r4 != 0) goto L7e
            r4 = 3
            java.lang.Object[] r15 = new java.lang.Object[r4]
            r15[r0] = r6
            r15[r2] = r5
            r4 = 2
            r15[r4] = r7
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r8, r14, r15)
            if (r4 != 0) goto L7e
            com.bytedance.helios.statichook.api.HeliosApiHook r10 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r10.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r4 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r8 = "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I"
            r4.<init>(r0, r8)
            r8 = 1262413742(0x4b3ee7ae, float:1.251115E7)
            r4.setHashTokenValue(r8)
            r4.psm = r0
            r11 = 240019(0x3a993, float:3.36338E-40)
            java.lang.String r12 = "android/content/ContentResolver"
            java.lang.String r13 = "delete"
            java.lang.String r16 = "int"
            r17 = r4
            com.bytedance.helios.statichook.api.Result r8 = r10.preInvoke(r11, r12, r13, r14, r15, r16, r17)
            boolean r4 = r8.isIntercept()
            if (r4 == 0) goto L7e
            java.lang.Object r4 = r8.getReturnValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
        L76:
            if (r4 <= 0) goto L7c
            r4 = 1
        L79:
            if (r22 != 0) goto L83
            return
        L7c:
            r4 = 0
            goto L79
        L7e:
            int r4 = r14.delete(r6, r5, r7)
            goto L76
        L83:
            if (r9 != 0) goto Lb3
            if (r4 != 0) goto Lb3
            java.lang.String r5 = "delete"
            java.lang.Long r6 = com.bytedance.timon.calendar.impl.TimonCalendarImpl.LIZLLL
            java.lang.String r7 = LIZJ()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            com.bytedance.timon.calendar.ResultCode r4 = com.bytedance.timon.calendar.ResultCode.NotFound
            int r2 = r4.getValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r2)
            com.bytedance.timon.calendar.impl.TimonCalendarImpl$ErrorMsg r2 = com.bytedance.timon.calendar.impl.TimonCalendarImpl.ErrorMsg.EVENT_NOT_FOUND
            java.lang.String r11 = r2.getValue()
            r12 = 0
            r18.getClass()
            r8 = r3
            LIZLLL(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.String r2 = r2.getValue()
            r1.onResult(r0, r4, r2)
            return
        Lb3:
            java.lang.String r4 = "delete"
            java.lang.Long r5 = com.bytedance.timon.calendar.impl.TimonCalendarImpl.LIZLLL
            java.lang.String r6 = LIZJ()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            r9 = 0
            r18.getClass()
            r7 = r3
            r10 = r9
            r11 = r9
            LIZLLL(r4, r5, r6, r7, r8, r9, r10, r11)
            com.bytedance.timon.calendar.ResultCode r3 = com.bytedance.timon.calendar.ResultCode.Success
            java.lang.String r0 = ""
            r1.onResult(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.calendar.impl.TimonCalendarImpl.LJFF(android.content.Context, java.lang.String, com.bytedance.timon.calendar.ICalendarEventCallback, int):void");
    }

    public static void LIZLLL(String str, Long l, String str2, String str3, Integer num, Integer num2, String str4, Throwable th) {
        ICalendarLogger iCalendarLogger = LIZIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("opt", str);
        jSONObject.put("account_id", l);
        jSONObject.put("account_type", str2);
        jSONObject.put("event_id", str3);
        jSONObject.put("succeed", num);
        if (num2 != null) {
            jSONObject.put("error_code", num2.intValue());
            jSONObject.put("error_msg", str4);
        }
        iCalendarLogger.log("timon_calendar_event", jSONObject, th);
    }
}
