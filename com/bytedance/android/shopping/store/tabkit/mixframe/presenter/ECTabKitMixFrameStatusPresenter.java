package com.bytedance.android.shopping.store.tabkit.mixframe.presenter;

import X.C0XNL;
import Y.AObjectS71S0200000_14;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.StatusView;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.mixframe.MixFrameViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ECTabKitMixFrameStatusPresenter extends QFragmentPresenter {
    public final Lazy a;
    public StatusView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECTabKitMixFrameStatusPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS529S0200000_4(this, fragment, 9));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        StatusView statusView = (StatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g_e_res_0x7f0a32b3);
        this.b = statusView;
        if (statusView != null) {
            View viewInflate = PluginResourcesKt.inflate(getQContext().context(), R.layout.__res_0x7f0d34ca, statusView, false);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.y8u);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.bytedance.android.shopping.store.tabkit.mixframe.presenter.ECTabKitMixFrameStatusPresenter$initStatusView$1$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ECTabKitMixFrameStatusPresenter$initStatusView$1$2.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ECTabKitMixFrameStatusPresenter$initStatusView$1$2 eCTabKitMixFrameStatusPresenter$initStatusView$1$2, View view) {
                        String simpleName;
                        ((MixFrameViewModel) eCTabKitMixFrameStatusPresenter$initStatusView$1$2.a.a.getValue()).al1(AFLambdaS356S0000000_4.get$arr$(122), false);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(eCTabKitMixFrameStatusPresenter$initStatusView$1$2.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.mix8.pre.ECTabKitMixFrameStatusPresenter$initStatusView$1$2", "com_bytedance_android_shopping_store_tabkit_mixframe_presenter_ECTabKitMixFrameStatusPresenter$initStatusView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            statusView.setViews(null, null, viewInflate, true);
        }
        ((MixFrameViewModel) this.a.getValue()).j.observe(getQContext().lifecycleOwner(), new AObjectS71S0200000_14(this, (ECHybridListContainer) getQuery().find(R.id.g_f_res_0x7f0a32b4).view(), 17));
    }
}
