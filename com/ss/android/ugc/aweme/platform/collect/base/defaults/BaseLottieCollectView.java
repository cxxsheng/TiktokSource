package com.ss.android.ugc.aweme.platform.collect.base.defaults;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS140S0110000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes22.dex */
public abstract class BaseLottieCollectView extends BaseCollectView {
    public final String assetDir;
    public IntRange collectFrameRange;
    public volatile boolean haveInit;
    public volatile Boolean isCollect;
    public final String lottieJsonName;
    public IntRange unCollectFrameRange;

    public abstract LottieAnimationView collectAnimView();

    public boolean isSyncLottieComponent() {
        return true;
    }

    public final IntRange getCollectFrameRange() {
        return this.collectFrameRange;
    }

    public final boolean getHaveInit() {
        return this.haveInit;
    }

    public final IntRange getUnCollectFrameRange() {
        return this.unCollectFrameRange;
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseCollectView, X.InterfaceC1340780ksz
    public void onBind() {
        initLottieAsset();
    }

    public final void initLottieAsset() {
        if (this.haveInit) {
            return;
        }
        this.haveInit = true;
        getRunOnUI().invoke(new ALambdaS859S0100000_28(this, 540));
    }

    public final void setHaveInit(boolean z) {
        this.haveInit = z;
    }

    public final void setCollectFrameRange(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "<set-?>");
        this.collectFrameRange = intRange;
    }

    public final void setUnCollectFrameRange(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "<set-?>");
        this.unCollectFrameRange = intRange;
    }

    @Override // X.InterfaceC1340780ksz
    public void setToCollect(boolean z) {
        Boolean bool = this.isCollect;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        this.isCollect = bool2;
        getRunOnUI().invoke(new ALambdaS140S0110000_28(this, z, 6));
    }

    @Override // X.InterfaceC1340780ksz
    public void setToUnCollect(boolean z) {
        Boolean bool = this.isCollect;
        Boolean bool2 = Boolean.FALSE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        this.isCollect = bool2;
        getRunOnUI().invoke(new ALambdaS140S0110000_28(this, z, 7));
    }

    public void setAnimationConfig(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        if (isSyncLottieComponent()) {
            LottieComposition value = LottieCompositionFactory.fromAssetSync(lottieAnimationView.getContext(), this.lottieJsonName).getValue();
            if (value == null) {
                return;
            }
            lottieAnimationView.setComposition(value);
            return;
        }
        lottieAnimationView.setAnimation(this.lottieJsonName);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLottieCollectView(String assetDir, String lottieJsonName, IntRange collectFrameRange, IntRange unCollectFrameRange, Function1<? super Function0<Unit>, Unit> runOnUI, Function1<? super Function0<Unit>, Unit> function1) {
        super(function1, runOnUI);
        Intrinsics.checkNotNullParameter(assetDir, "assetDir");
        Intrinsics.checkNotNullParameter(lottieJsonName, "lottieJsonName");
        Intrinsics.checkNotNullParameter(collectFrameRange, "collectFrameRange");
        Intrinsics.checkNotNullParameter(unCollectFrameRange, "unCollectFrameRange");
        Intrinsics.checkNotNullParameter(runOnUI, "runOnUI");
        this.assetDir = assetDir;
        this.lottieJsonName = lottieJsonName;
        this.collectFrameRange = collectFrameRange;
        this.unCollectFrameRange = unCollectFrameRange;
    }
}
