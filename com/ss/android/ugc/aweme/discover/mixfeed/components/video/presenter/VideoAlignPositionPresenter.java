package com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter;

import X.AbstractC870630Xys;
import X.C866660XsT;
import X.InterfaceC864550Xp4;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoAlignPositionPresenter<S> extends AbstractC870630Xys<S, C866660XsT> {
    public final Lazy d;
    public final Lazy e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoAlignPositionPresenter(InterfaceC864550Xp4<S, C866660XsT> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 346));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 347));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    @Override // X.AbstractC870630Xys
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(X.C866660XsT r7) {
        /*
            r6 = this;
            X.0XsT r7 = (X.C866660XsT) r7
            java.lang.String r0 = "moduleModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r7.a
            com.ss.android.ugc.aweme.discover.mixfeed.components.video.model.MediaAlignPosition r4 = r7.g
            r2 = 0
            if (r5 == 0) goto L2c
            if (r4 == 0) goto L2c
            kotlin.Lazy r0 = r6.d
            java.lang.Object r0 = r0.getValue()
            X.0XsV r0 = (X.C866680XsV) r0
            if (r0 == 0) goto L2c
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<X.0Xsb> r3 = r0.n
            if (r3 == 0) goto L2c
            X.0Xsb r1 = new X.0Xsb
            X.0Xsa r0 = r7.h
            android.util.Size r0 = r0.LIZIZ(r5, r2)
            r1.<init>(r4, r0)
            r3.postValue(r1)
        L2c:
            kotlin.Lazy r0 = r6.e
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L3a
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
        L3a:
            boolean r0 = r2 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L59
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            if (r2 == 0) goto L59
            com.ss.android.ugc.aweme.discover.mixfeed.components.video.model.MediaAlignPosition r0 = r7.g
            if (r0 == 0) goto L5e
            int[] r1 = X.C0ULA.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L5a
            r0 = 2
            if (r1 != r0) goto L5e
            r0 = 8388613(0x800005, float:1.175495E-38)
        L57:
            r2.gravity = r0
        L59:
            return
        L5a:
            r0 = 8388611(0x800003, float:1.1754948E-38)
            goto L57
        L5e:
            r0 = 17
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter.VideoAlignPositionPresenter.T(java.lang.Object):void");
    }
}
