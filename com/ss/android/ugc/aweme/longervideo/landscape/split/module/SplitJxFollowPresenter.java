package com.ss.android.ugc.aweme.longervideo.landscape.split.module;

import X.C2298308sk;
import android.animation.AnimatorSet;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SplitJxFollowPresenter extends QPresenter {
    public LandscapeFeedItem a;
    public C2298308sk b;
    public final Lazy c;
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C2298308sk c2298308sk = this.b;
        if (c2298308sk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followHelper");
            c2298308sk = null;
        }
        c2298308sk.getClass();
        EventBusWrapper.unregister(c2298308sk);
        AnimatorSet animatorSet = c2298308sk.s;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public SplitJxFollowPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 437));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 439));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0107  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r16) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.split.module.SplitJxFollowPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
