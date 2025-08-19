package com.ss.android.ugc.aweme.search.entrance.sidebar;

import com.bytedance.keva.Keva;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SearchAiSideBarVoiceGuide {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(551));

    public static Keva LIZJ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZ() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Long.valueOf(TimeManager.inst().getCurrentTimeStamp()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static int LIZIZ() {
        if (Intrinsics.areEqual(LIZJ().getString("voice_guide_last_time", ""), LIZ())) {
            return LIZJ().getInt("voice_guide_shown_day_number", 0);
        }
        LIZJ().storeString("voice_guide_last_time", LIZ());
        LIZJ().erase("voice_guide_shown_day_number");
        return 0;
    }
}
