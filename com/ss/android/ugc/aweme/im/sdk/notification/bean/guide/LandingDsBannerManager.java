package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C14PK;
import X.C1849320y7D;
import X.C1866710yZG;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLandingDSBannerSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class LandingDsBannerManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(418));

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static void LIZLLL() {
        LIZ().storeLong("key_last_exit_time", System.currentTimeMillis());
        LIZ().storeInt("key_cur_show_time", 0);
    }

    public static boolean LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZ().getLong("key_last_exit_time", 0L);
        Lazy lazy = ImLandingDSBannerSettings.LIZIZ;
        if (jCurrentTimeMillis < ((C14PK) lazy.getValue()).LIZJ() * 86400000) {
            return false;
        }
        if (LIZ().getInt("key_cur_show_time", 0) > ((C14PK) lazy.getValue()).LIZLLL()) {
            LIZLLL();
            return false;
        }
        return true;
    }

    public static void LIZJ(String eventType, String guideType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("event_type", eventType);
        c1849320y7D.LJJIFFI("enter_from", "message");
        c1849320y7D.LJJIFFI("guide_type", guideType);
        C1866710yZG.LJFF("duoshan_notify_guide", c1849320y7D.builder());
    }
}
