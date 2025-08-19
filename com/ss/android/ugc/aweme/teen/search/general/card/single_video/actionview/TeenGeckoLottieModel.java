package com.ss.android.ugc.aweme.teen.search.general.card.single_video.actionview;

import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenGeckoLottieModel {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TeenGeckoLottieModel) {
            return CheckNpe.checkEqual(((TeenGeckoLottieModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenGeckoLottieModel:%s,%s,%s", LIZ());
    }

    public TeenGeckoLottieModel(String lottieJsonName, String lottieImageName, int i) {
        Intrinsics.checkNotNullParameter(lottieJsonName, "lottieJsonName");
        Intrinsics.checkNotNullParameter(lottieImageName, "lottieImageName");
        this.LIZ = lottieJsonName;
        this.LIZIZ = lottieImageName;
        this.LIZJ = i;
        this.LIZLLL = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 946));
        this.LJ = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 945));
    }
}
