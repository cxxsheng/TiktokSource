package com.ss.android.ugc.aweme.message.redPoint;

import X.C1750190vXK;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class NoticeHideManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS334S0000000_36.get$arr$(785));

    public static Map LIZ() {
        IMKevaConfig.Companion.getClass();
        Map<String, Integer> noticeHideUnreadCountMap = C1750190vXK.LIZ().getNoticeHideUnreadCountMap();
        if (noticeHideUnreadCountMap == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1750190vXK.LIZ().setNoticeHideUnreadCountMap(linkedHashMap);
            return linkedHashMap;
        }
        return noticeHideUnreadCountMap;
    }

    @JvmStatic
    public static final int LIZIZ(int i) {
        Map mapLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_hide_state_unread-");
        sb.append(i);
        Integer num = (Integer) mapLIZ.get(StringBuilderCache.release(sb));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZJ(int r7, boolean r8) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.notification.rips.NoticePopMenuOptSetting.LIZ()
            r6 = 1
            r5 = 0
            if (r0 == 0) goto L50
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.message.redPoint.NoticeHideManager.LIZ
            java.lang.Object r2 = r0.getValue()
            com.bytedance.keva.Keva r2 = (com.bytedance.keva.Keva) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "has_hide_state"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = r2.getBoolean(r0, r5)
            if (r0 == 0) goto L50
            r4 = 1
        L27:
            if (r8 == 0) goto L4f
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.UNREAD
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "group"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r5] = r0
            java.lang.String r1 = "isHide"
            java.lang.String r0 = java.lang.String.valueOf(r4)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r6] = r0
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
            java.lang.String r0 = "NoticeHideManager_isNoticeHide"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r1)
        L4f:
            return r4
        L50:
            r4 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.message.redPoint.NoticeHideManager.LIZJ(int, boolean):boolean");
    }

    @JvmStatic
    public static final void LIZLLL(int i, boolean z) {
        if (!z) {
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "NoticeHideManager_updateHideState", MapsKt__MapsKt.mapOf(TuplesKt.to("groupId", String.valueOf(i)), TuplesKt.to("hide", String.valueOf(z))));
            Map mapLIZ = LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_hide_state_unread-");
            sb.append(i);
            mapLIZ.put(StringBuilderCache.release(sb), 0);
        }
        Keva keva = (Keva) LIZ.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("has_hide_state");
        sb2.append(i);
        keva.storeBoolean(StringBuilderCache.release(sb2), z);
    }
}
