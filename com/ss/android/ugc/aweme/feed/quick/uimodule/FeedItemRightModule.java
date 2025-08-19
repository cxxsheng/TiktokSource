package com.ss.android.ugc.aweme.feed.quick.uimodule;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedItemRightModule extends FeedBasicModeModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedItemRightModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.0Vre
            public boolean a;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                if (FeedLargeScreenAdaption.LIZJ() && (qModel instanceof VideoItemParams) && !this.a) {
                    if (isViewInitialized()) {
                        ViewGroup viewGroupLIZ = C2146908Mm.LIZ(getView());
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.id__res_0x7f0a3a35);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.be8);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
                        if (viewGroupLIZ != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id._3z0_res_0x7f0ac275);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                        T(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        T(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.jcq), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.jbj), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.jbw));
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.v2h);
                        T(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.v2f), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.f6p);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.f6q);
                        if (viewGroupLIZ != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.f64);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                        }
                        T(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.comment_layout);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.eac);
                        if (viewGroupLIZ != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.eez);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                        }
                        T(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d6d);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d6e);
                        if (viewGroupLIZ != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.d68);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                        }
                        T(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w6m);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x39);
                        if (viewGroupLIZ != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.x62);
                        }
                        T(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rj3);
                        T(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rj4), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17);
                    }
                    this.a = true;
                }
            }

            public static void T(final View view, View view2, View view3) {
                if (view != null && view2 != null) {
                    view2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Qez
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            view.setVisibility(view4.getVisibility());
                            if (view.getHeight() != view4.getHeight()) {
                                C1044620dBJ.LJJJLL(view, view4.getHeight());
                            }
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(view3, 2115));
                }
            }
        };
    }

    public FeedItemRightModule(View feedItemRightView) {
        Intrinsics.checkNotNullParameter(feedItemRightView, "feedItemRightView");
        this.a = feedItemRightView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
