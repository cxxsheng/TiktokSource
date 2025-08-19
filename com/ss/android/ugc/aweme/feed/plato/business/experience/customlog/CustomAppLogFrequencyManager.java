package com.ss.android.ugc.aweme.feed.plato.business.experience.customlog;

import X.C03RG;
import X.C03UD;
import X.C03UE;
import X.C8214032r;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CustomAppLogFrequencyManager implements C03RG {
    public static final CustomAppLogFrequencyManager a = new CustomAppLogFrequencyManager();
    public static float b = -1.0f;
    public static final Map<String, ? extends Function1<? super Aweme, Float>> c = MapsKt__MapsKt.mapOf(TuplesKt.to("retention", AFLambdaS353S0000000_1.get$arr$(250)), TuplesKt.to("active_decrease", AFLambdaS356S0000000_4.get$arr$(308)));

    @Override // X.C03RG
    public final void LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.C03RG
    public final void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJFF(aweme);
    }

    @Override // X.C03RG
    public final void LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJFF(aweme);
    }

    @Override // X.C03RG
    public final void LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJFF(aweme);
    }

    public static void LJFF(final Aweme aweme) {
        final C03UD c03ud = (C03UD) C03UE.LIZIZ.getValue();
        if (c03ud.LIZLLL() <= 0) {
            return;
        }
        ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.customlog.CustomAppLogFrequencyManager$checkAndSetAppLogFrequency$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CustomAppLogFrequencyManager customAppLogFrequencyManager = CustomAppLogFrequencyManager.a;
                Function1<? super Aweme, Float> function1 = CustomAppLogFrequencyManager.c.get(c03ud.LIZ());
                if (function1 != null) {
                    float fFloatValue = function1.invoke(aweme).floatValue();
                    if (fFloatValue >= 0.0f && fFloatValue != CustomAppLogFrequencyManager.b) {
                        CustomAppLogFrequencyManager.b = fFloatValue;
                        NoticeSessionUtilsKt.runOnMain(customAppLogFrequencyManager, new ALambdaS832S0100000_1(c03ud, 227));
                    }
                }
            }
        });
    }

    @Override // X.C03RG
    public final void LIZJ(Aweme aweme, FeedPlayProgressParam feedPlayProgressParam) {
        C8214032r.LIZ(aweme, feedPlayProgressParam);
    }
}
