package com.ss.android.ugc.aweme.commercialize.utils;

import bolts.Task;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AwemeAdRankUtilsKt {
    public static final boolean isLocalTest() {
        return false;
    }

    public static final void LIZJ(final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Task.callInBackground(new Callable(block) { // from class: X.02iA
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(block, "function");
                this.a = block;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.a.invoke();
            }
        });
    }

    public static final void runOnUIThread(final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Task.call(new Callable() { // from class: X.01mz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                block.invoke();
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public static final boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || !awemeRawAdLIZIZ.isHardAd()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.isAd() && !LIZ(aweme)) {
            return true;
        }
        return false;
    }
}
