package com.bytedance.android.ug.gecko.loader;

import X.C1147880frr;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ug.MaxSizeList;
import com.bytedance.android.ug.gecko.GeckoClient;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S3201100_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ResLoaderExtensionKt {
    public static final void LIZJ(final Function0<Unit> function0) {
        ThreadUtils.LIZLLL(new Runnable() { // from class: X.0JZv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
    }

    public static void LIZ(final LottieAnimationView lottieAnimationView, String channel, String bundle, final Function1 function1) {
        GeckoClient geckoClient = GeckoClient.DY;
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(geckoClient, "geckoClient");
        MaxSizeList<String> maxSizeList = C1147880frr.LIZ;
        String cdnUrl = C1147880frr.LIZ(channel, bundle);
        Function2<Boolean, Integer, Unit> function2 = new Function2<Boolean, Integer, Unit>() { // from class: com.bytedance.android.ug.gecko.loader.ResLoaderExtensionKt$forceLoadGeckoRes$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num) {
                boolean zBooleanValue = bool.booleanValue();
                num.intValue();
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.valueOf(zBooleanValue));
                }
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(cdnUrl, "cdnUrl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(channel);
        sb.append('/');
        sb.append(bundle);
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(lottieAnimationView.getTag(R.id.jw3), strRelease)) {
            function2.invoke(Boolean.TRUE, 1);
            return;
        }
        lottieAnimationView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0frj
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                lottieAnimationView.setTag(R.id.jw3, null);
                lottieAnimationView.removeOnAttachStateChangeListener(this);
            }
        });
        lottieAnimationView.setTag(R.id.jw3, null);
        C1147880frr.LIZJ(channel, bundle, cdnUrl, geckoClient, new ALambdaS0S3201100_20((Function2) function2, (Function2<? super Boolean, ? super Integer, Unit>) channel, bundle, (String) lottieAnimationView, (LottieAnimationView) R.id.jw3, (int) strRelease, (String) System.currentTimeMillis(), 0L), 16);
    }

    public static final void LIZIZ(LottieAnimationView lottieAnimationView, String channel, String bundle, String cdnUrl, GeckoClient geckoClient, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(cdnUrl, "cdnUrl");
        Intrinsics.checkNotNullParameter(geckoClient, "geckoClient");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(channel);
        sb.append('/');
        sb.append(bundle);
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(lottieAnimationView.getTag(R.id.jw3), strRelease)) {
            function1.invoke(Boolean.TRUE);
            return;
        }
        lottieAnimationView.setTag(R.id.jw3, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ALog.i("ResLoader", "loadLynxLottieRes start");
        MaxSizeList<String> maxSizeList = C1147880frr.LIZ;
        C1147880frr.LIZJ(channel, bundle, cdnUrl, geckoClient, new ALambdaS0S3201100_20((Function1) function1, (Function1<? super Boolean, Unit>) channel, (String) lottieAnimationView, (LottieAnimationView) R.id.jw3, (int) strRelease, bundle, (String) jCurrentTimeMillis, 1L), 16);
    }
}
