package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment;

import X.AbstractC1035410cwS;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.CommentFeedBottomPinchBackUIModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedBottomPinchBackUIModule extends QUIModule {
    public final CommentFeedFragment a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentFeedBottomPinchBackUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final CommentFeedFragment commentFeedFragment = this.a;
        return new AbstractC1035410cwS(commentFeedFragment) { // from class: X.0cwN
            public View f;

            @Override // X.AbstractC1035870cxC
            public final boolean Y() {
                return false;
            }

            @Override // X.AbstractC1035870cxC
            public final Class<? extends QUIModule> U() {
                return CommentFeedBottomPinchBackUIModule.class;
            }

            @Override // X.AbstractC1035870cxC
            public final void a0() {
                View view = this.f;
                if (view != null) {
                    view.setVisibility(8);
                }
            }

            @Override // X.AbstractC1035870cxC
            public final void b0() {
                View view = this.f;
                if (view != null) {
                    view.setVisibility(0);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(commentFeedFragment);
                Intrinsics.checkNotNullParameter(commentFeedFragment, "fragment");
            }

            @Override // X.AbstractC1035410cwS, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                super.onBind(qModel);
                View viewFindViewByIdFromParent = getQuery().findViewByIdFromParent(R.id.dw8);
                this.f = viewFindViewByIdFromParent;
                if (viewFindViewByIdFromParent != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewByIdFromParent, new ACListenerS43S0100000_6(this, 423));
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedBottomPinchBackUIModule(CommentFeedFragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d042e, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
