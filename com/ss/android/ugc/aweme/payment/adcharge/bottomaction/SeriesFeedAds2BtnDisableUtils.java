package com.ss.android.ugc.aweme.payment.adcharge.bottomaction;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Calendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes40.dex */
public final class SeriesFeedAds2BtnDisableUtils {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_fresh", "homepage_follow", "homepage_playlet_stream", "playlet_center_page_stream", "homepage_familiar"});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(558));

    public static Keva LIZIZ() {
        return (Keva) LIZIZ.getValue();
    }

    public static boolean LIZ(String str) {
        if (!CollectionsKt___CollectionsKt.contains(LIZ, str) || !SeriesFeedAds2BtnDisableIntervalSetting.LIZ().LIZLLL() || System.currentTimeMillis() - LIZIZ().getLong("disable_start_time", 0L) > SeriesFeedAds2BtnDisableIntervalSetting.LIZ().LIZJ() * 86400000) {
            return true;
        }
        return false;
    }

    public static long LIZJ(long j) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            j = calendar.getTimeInMillis();
            return j;
        } catch (ArrayIndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.ser27", "gtodstti", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
            return j;
        }
    }

    public static void LIZLLL(String str) {
        if (!CollectionsKt___CollectionsKt.contains(LIZ, str) || !SeriesFeedAds2BtnDisableIntervalSetting.LIZ().LIZLLL()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ().getLong("first_click_time", 0L) > SeriesFeedAds2BtnDisableIntervalSetting.LIZ().LIZ() * 86400000) {
            LIZIZ().storeLong("first_click_time", jCurrentTimeMillis);
            if (1 >= SeriesFeedAds2BtnDisableIntervalSetting.LIZ().LIZIZ()) {
                LIZIZ().storeLong("disable_start_time", LIZJ(jCurrentTimeMillis));
            }
            LIZIZ().storeInt("click_count", 1);
            return;
        }
        int i = LIZIZ().getInt("click_count", 0) + 1;
        if (i >= SeriesFeedAds2BtnDisableIntervalSetting.LIZ().LIZIZ()) {
            LIZIZ().storeLong("disable_start_time", LIZJ(jCurrentTimeMillis));
        }
        LIZIZ().storeInt("click_count", i);
    }
}
