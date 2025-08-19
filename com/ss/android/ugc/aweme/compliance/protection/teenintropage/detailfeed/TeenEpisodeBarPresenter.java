package com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed;

import X.C1320990kN4;
import Y.ACListenerS16S0200000_2;
import Y.AObjectS151S0100000_13;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TeenEpisodeBarPresenter extends DetailFeedQPresenter<TeenAlbumDetailFeedParam> {
    public final Lazy a;
    public final AObjectS151S0100000_13 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenEpisodeBarPresenter(IDetailFeedContext<TeenAlbumDetailFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(detailFeedContext, 154));
        this.b = new AObjectS151S0100000_13(this, 15);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        if (!(qModel instanceof DetailAwemeQModel)) {
            return;
        }
        View view = getQuery().view();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 408));
        ((C1320990kN4) ViewModelProviders.of(getDetailFeedContext().getActivity()).get(C1320990kN4.class)).d.observe(getQContext().lifecycleOwner(), this.b);
    }
}
