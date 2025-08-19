package com.ss.android.ugc.aweme.longervideo.landscape.split.presenter;

import X.C2298608sn;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SplitFollowPresenter extends QPresenter {
    public LandscapeFeedItem a;
    public C2298608sn b;
    public final Lazy c;
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C2298608sn c2298608sn = this.b;
        if (c2298608sn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followHelper");
            c2298608sn = null;
        }
        c2298608sn.getClass();
        EventBusWrapper.unregister(c2298608sn);
    }

    public SplitFollowPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 441));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 442));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011c  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r18) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitFollowPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
