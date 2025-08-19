package com.ss.android.ugc.campaign.log;

import O.O;
import X.C1546710qF8;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.monitor.BulletTracert;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class UGAllLinksManager {
    public static final UGAllLinksManager INSTANCE = new UGAllLinksManager();
    public static final Map<ID, Long> LIZ = new LinkedHashMap();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ID {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ID[] $VALUES;
        public static final ID DYLITE_PENDANT;
        public static final ID DY_PENDANT;
        public static final ID TOP_VIEW;
        public static final ID XTAB;
        public final String value;

        public static EnumEntries<ID> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ID[] values() {
            return (ID[]) $VALUES.clone();
        }

        static {
            ID id = new ID("DYLITE_PENDANT", 0, "dylite_pendant");
            DYLITE_PENDANT = id;
            ID id2 = new ID("DY_PENDANT", 1, "dy_pendant");
            DY_PENDANT = id2;
            ID id3 = new ID("TOP_VIEW", 2, "top_view");
            TOP_VIEW = id3;
            ID id4 = new ID("XTAB", 3, "xtab");
            XTAB = id4;
            ID[] idArr = {id, id2, id3, id4};
            $VALUES = idArr;
            $ENTRIES = EnumEntriesKt.enumEntries(idArr);
        }

        public static ID valueOf(String str) {
            return (ID) Enum.valueOf(ID.class, str);
        }

        public ID(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static long LIZ(ID id) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(id, "id");
        Map<ID, Long> map = LIZ;
        Long l = (Long) ((LinkedHashMap) map).get(id);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        map.remove(id);
        return jLongValue;
    }

    public static String LIZIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (sessionId.length() == 0) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("&__x_session_id=");
        sb.append(sessionId);
        return StringBuilderCache.release(sb);
    }

    public static void LJ(ID id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Map<ID, Long> map = LIZ;
        if (!map.containsKey(id)) {
            map.put(id, Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final String try2InitTimeline(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "__x_session_id", false, 2, (Object) null)) {
            return schema;
        }
        String strLIZLLL = LIZLLL(schema);
        if (!TextUtils.isEmpty(strLIZLLL) && StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "?", false, 2, (Object) null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(schema);
            sb.append(LIZIZ(strLIZLLL));
            return StringBuilderCache.release(sb);
        }
        return schema;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL(java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r3 = "flower"
            java.lang.String r9 = ""
            java.lang.String r4 = "1"
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            android.net.Uri r2 = android.net.Uri.parse(r11)     // Catch: java.lang.Exception -> Lb5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r0 = r2.getHost()     // Catch: java.lang.Exception -> Lb5
            boolean r0 = android.text.TextUtils.equals(r0, r3)     // Catch: java.lang.Exception -> Lb5
            if (r0 != 0) goto L1d
            r3 = r9
        L1d:
            com.bytedance.ies.bullet.core.monitor.BulletTracert r1 = com.bytedance.ies.bullet.core.monitor.BulletTracert.INSTANCE     // Catch: java.lang.Exception -> Lb5
            java.lang.String r0 = LIZJ(r2, r0)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r8 = r1.initTimeline(r11, r0, r3)     // Catch: java.lang.Exception -> Lb5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lb5
            r1.append(r11)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r0 = LIZIZ(r8)     // Catch: java.lang.Exception -> Lb5
            r1.append(r0)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r5 = "boot_to_open"
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lb5
            X.0imc r7 = X.C997103oM.LIZ     // Catch: java.lang.Exception -> Lb5
            long r0 = r7.LJIIIIZZ     // Catch: java.lang.Exception -> Lb5
            long r2 = r2 - r0
            r10.injectMetrics(r6, r5, r2)     // Catch: java.lang.Exception -> Lb5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lb5
            r1.append(r11)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r0 = LIZIZ(r8)     // Catch: java.lang.Exception -> Lb5
            r1.append(r0)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r5 = "home_to_open"
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lb5
            long r0 = r7.LJIILIIL     // Catch: java.lang.Exception -> Lb5
            long r2 = r2 - r0
            r10.injectMetrics(r6, r5, r2)     // Catch: java.lang.Exception -> Lb5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lb5
            r1.append(r11)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r0 = LIZIZ(r8)     // Catch: java.lang.Exception -> Lb5
            r1.append(r0)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r2 = "isColdBoot"
            com.ss.android.ugc.aweme.lego.common.BootStateMachine r1 = com.ss.android.ugc.aweme.lego.common.BootStateMachine.INSTANCE     // Catch: java.lang.Exception -> Lb5
            boolean r0 = r1.isColdBoot()     // Catch: java.lang.Exception -> Lb5
            java.lang.String r3 = "0"
            if (r0 == 0) goto L85
            r0 = r4
            goto L86
        L85:
            r0 = r3
        L86:
            LJFF(r5, r2, r0)     // Catch: java.lang.Exception -> Lb5
            boolean r0 = r1.isColdBoot()     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto L99
            r0 = 0
            X.C1252150ia2.LIZ(r0)     // Catch: java.lang.Exception -> Lb5
            boolean r0 = X.C1252150ia2.LIZ     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto L99
            r2 = 1
            goto L9a
        L99:
            r2 = 0
        L9a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lb5
            r1.append(r11)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r0 = LIZIZ(r8)     // Catch: java.lang.Exception -> Lb5
            r1.append(r0)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lb5
            java.lang.String r0 = "isNewUserFirstBoot"
            if (r2 == 0) goto Lb1
            r3 = r4
        Lb1:
            LJFF(r1, r0, r3)     // Catch: java.lang.Exception -> Lb5
            return r8
        Lb5:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.s.a.u.cam.log.uga1"
            java.lang.String r0 = "intim13"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.log.UGAllLinksManager.LIZLLL(java.lang.String):java.lang.String");
    }

    public final void reportError(String schema, String errorMsg) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "__x_session_id", false, 2, (Object) null)) {
            BulletTracert.INSTANCE.getClass();
            BulletTracert.LIZLLL(schema, errorMsg, false);
        }
    }

    public static void LJI(ID tracerdId, String errorMsg) {
        Intrinsics.checkNotNullParameter(tracerdId, "tracerdId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        BulletTracert bulletTracert = BulletTracert.INSTANCE;
        String tracertId = tracerdId.toString();
        bulletTracert.getClass();
        Intrinsics.checkNotNullParameter(tracertId, "tracertId");
        Regex regex = C1546710qF8.LIZ;
        C1546710qF8.LIZLLL(AbsBulletMonitorCallback.ErrStage.Business, errorMsg, "default_bid");
    }

    public static String LIZJ(Uri uri, boolean z) throws UnsupportedEncodingException {
        try {
            if (z) {
                String queryParameter = uri.getQueryParameter("ug_activity_id");
                if (TextUtils.isEmpty(queryParameter)) {
                    return "flower";
                }
                Intrinsics.checkNotNull(queryParameter);
                return queryParameter;
            }
            String queryParameter2 = uri.getQueryParameter("channel");
            if (!Intrinsics.areEqual(queryParameter2, "")) {
                String queryParameter3 = uri.getQueryParameter("bundle");
                if (!Intrinsics.areEqual(queryParameter3, "")) {
                    new StringBuilder();
                    return O.C(queryParameter2, queryParameter3);
                }
            }
            String strDecode = URLDecoder.decode(uri.getQueryParameter("surl"), "utf-8");
            Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
            return strDecode;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.log.uga1", "gtra1id", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static void LJFF(String schema, String key, String value) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "__x_session_id", false, 2, (Object) null)) {
            BulletTracert.INSTANCE.injectCategory(schema, key, value);
        }
    }

    public final void injectMetrics(String schema, String key, long j) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "__x_session_id", false, 2, (Object) null)) {
            BulletTracert.INSTANCE.getClass();
            BulletTracert.LIZJ(j, schema, key);
        }
    }
}
