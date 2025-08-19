package com.ss.android.ugc.aweme.ml.video.channel.card.playable.control;

import X.C03FB;
import X.C1686390tsQ;
import android.view.View;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayableCardSmallWindowPendantPresenter extends MLVideoChannelBaseQPresenter {
    public final View h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void W(MLChannelPlayableCardModel params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.a.isCopyRightLongVideo()) {
            getView().setVisibility(8);
        } else {
            getView().setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void X(MLChannelPlayableCardModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        View view = (View) this.l.getValue();
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayableCardSmallWindowPendantPresenter(View itemView) {
        super(null);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = itemView;
        this.i = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 619));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 618));
        this.k = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 621));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 620));
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void V(MLChannelPlayableCardModel params) {
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        Intrinsics.checkNotNullParameter(params, "params");
        C1686390tsQ c1686390tsQ = (C1686390tsQ) this.j.getValue();
        if (c1686390tsQ != null && (qArchLiveData2 = c1686390tsQ.c) != null) {
            qArchLiveData2.observe(getQContext().lifecycleOwner(), new C03FB(AFLambdaS391S0000000_33.get$arr$(189)));
        }
        C1686390tsQ c1686390tsQ2 = (C1686390tsQ) this.j.getValue();
        if (c1686390tsQ2 != null && (qArchLiveData = c1686390tsQ2.k) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), new C03FB(new ALambdaS885S0100000_1(this, 226)));
        }
    }
}
