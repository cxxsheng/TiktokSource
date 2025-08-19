package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component;

import X.AnonymousClass0144;
import X.C039G;
import X.C047S;
import X.C0O4K;
import X.C592960N7j;
import X.C618600O7z;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MCTFStatusViewComponent extends MallBaseViewComponent<C592960N7j, MCTFMiddleware> {
    public static final /* synthetic */ Collection f;
    public DmtStatusView d;
    public LottieAnimationView e;

    static {
        ArrayList arrayList = new ArrayList(3);
        f = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_MALL_SHOW_LOADING, false, "onMallShowLoading"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_MALL_SHOW_NORMAL, false, "onMallShowNormal"));
        arrayList.add(new C0O4K(203, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return parent;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MCTFStatusViewComponent";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        LottieAnimationView lottieAnimationView;
        Context contextLIZJ;
        Resources resources;
        Integer numValueOf;
        DmtStatusView dmtStatusView;
        if (i == 201) {
            View view = this.c;
            if (view != null && this.d == null) {
                DmtStatusView dmtStatusView2 = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jom);
                this.d = dmtStatusView2;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.setBackgroundColor(-1);
                }
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(view.getContext());
                builder.LIZLLL(R.drawable.__res_0x7f0840bf);
                builder.title(R.string.__res_0x7f11b48d);
                builder.desc(R.string.__res_0x7f11b489);
                builder.needLimitedRefreshWhenFestival();
                builder.button(ButtonStyle.SOLID, R.string.__res_0x7f11b495, new View.OnClickListener() { // from class: X.04g7
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ViewOnClickListenerC1200804g7.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1200804g7 viewOnClickListenerC1200804g7, View view2) {
                        String simpleName;
                        viewOnClickListenerC1200804g7.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1200804g7.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.com3.MCTFStatusViewComponent$initStatusView$errorStatus$1", "com_ss_android_ugc_aweme_commerce_sdk_mall_categotytab_component_MCTFStatusViewComponent$initStatusView$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.joc);
                if (lottieAnimationView2 != null) {
                    this.e = lottieAnimationView2;
                } else {
                    lottieAnimationView2 = null;
                }
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(view.getContext());
                builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
                builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
                builderCreateDefaultBuilder.LJIIIZ(lottieAnimationView2);
                builderCreateDefaultBuilder.LJIIJ(new FrameLayout.LayoutParams(C047S.LIZ(164), C047S.LIZ(80), 17));
                DmtStatusView dmtStatusView3 = this.d;
                if (dmtStatusView3 != null) {
                    dmtStatusView3.setBuilder(builderCreateDefaultBuilder);
                }
                Context context = view.getContext();
                if (context != null && (contextLIZJ = C618600O7z.LIZJ(context)) != null && (resources = contextLIZJ.getResources()) != null && (numValueOf = Integer.valueOf(resources.getDimensionPixelSize(R.dimen.__res_0x7f07070c))) != null && (dmtStatusView = this.d) != null) {
                    dmtStatusView.setUseScreenHeight(numValueOf.intValue());
                }
            }
            DmtStatusView dmtStatusView4 = this.d;
            if (dmtStatusView4 != null) {
                dmtStatusView4.showLoading();
                return;
            }
            return;
        }
        if (i == 202) {
            DmtStatusView dmtStatusView5 = this.d;
            if (dmtStatusView5 != null) {
                dmtStatusView5.reset(true);
                return;
            }
            return;
        }
        if (i == 203 && AnonymousClass0144.LIZ() && (lottieAnimationView = this.e) != null) {
            lottieAnimationView.cancelAnimation();
        }
    }
}
