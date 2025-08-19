package com.ss.android.ugc.aweme.openplatform.auth;

import X.C1558620qYL;
import X.C535900KtF;
import X.InterfaceC2334751GKo;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.auth.LynxAuthFragment;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.auth.LynxAuthFragment$initView$1", f = "LynxAuthFragment.kt", i = {0}, l = {150}, m = "invokeSuspend", n = {"statusView"}, s = {"L$0"})
/* loaded from: classes47.dex */
public final class LynxAuthFragment$initView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ View $view;
    public Object L$0;
    public int label;
    public final /* synthetic */ LynxAuthFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxAuthFragment$initView$1(View view, LynxAuthFragment lynxAuthFragment, Continuation<? super LynxAuthFragment$initView$1> continuation) {
        super(2, continuation);
        this.$view = view;
        this.this$0 = lynxAuthFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LynxAuthFragment$initView$1(this.$view, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1GKl] */
    /* JADX WARN: Type inference failed for: r1v17, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.1GKo] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DmtStatusView dmtStatusView;
        MetricManager metricManagerDl1;
        AuthJsbType authJsbType;
        int iIntValue;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ?? r1 = (View) this.L$0;
                ResultKt.throwOnFailure(obj);
                dmtStatusView = r1;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            DmtStatusView dmtStatusView2 = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.$view, R.id.uje);
            if (dmtStatusView2 != null) {
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this.$view.getContext());
                builderCreateDefaultBuilder.useDefaultLoadingView();
                dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
            }
            if (dmtStatusView2 != null) {
                dmtStatusView2.setVisibility(0);
            }
            if (dmtStatusView2 != null) {
                dmtStatusView2.showLoading();
            }
            InterfaceC2334751GKo interfaceC2334751GKoVV = this.this$0.vV();
            this.L$0 = dmtStatusView2;
            this.label = 1;
            dmtStatusView = dmtStatusView2;
            if (interfaceC2334751GKoVV.LIZIZ(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        final LynxAuthFragment lynxAuthFragment = this.this$0;
        View view = this.$view;
        final View viewLIZ = lynxAuthFragment.vV().LIZ();
        lynxAuthFragment.vV().updateGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("open_platform_auth_open_lynx", ProfileManager.VERSION)));
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view)).addView(viewLIZ, new ViewGroup.LayoutParams(-1, -1));
        if (lynxAuthFragment.d) {
            AuthLevelViewModel authLevelViewModel = lynxAuthFragment.g;
            if (authLevelViewModel != null) {
                authJsbType = authLevelViewModel.b;
            } else {
                authJsbType = null;
            }
            if (authJsbType == AuthJsbType.AUTH_NORMAL) {
                iIntValue = ((Number) lynxAuthFragment.f.getValue()).intValue();
            } else {
                iIntValue = ((Number) lynxAuthFragment.e.getValue()).intValue();
            }
            int screenWidth = UIUtils.getScreenWidth(lynxAuthFragment.getContext());
            try {
                lynxAuthFragment.vV().updateScreenMetrics(iIntValue, screenWidth);
                C535900KtF.LJ("BulletAuthLynxCard", "横屏更新lynx宽高 updateLayout: width = " + iIntValue + ", height = " + screenWidth);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.aut.lyn123", "tryUpdateLynxViewScreenMetrics", "java/lang/Throwable", ProfileManager.VERSION);
                C535900KtF.LIZJ("BulletAuthLynxCard", "updateScreenMetrics fail", th);
            }
        } else {
            C535900KtF.LJ("BulletAuthLynxCard", "竖屏不需要更新宽高");
        }
        AuthLevelViewModel authLevelViewModel2 = lynxAuthFragment.g;
        if (authLevelViewModel2 != null && (metricManagerDl1 = authLevelViewModel2.dl1()) != null) {
            MetricManager.LJIIJJI(metricManagerDl1, "lynx_container_load_start", null, 6);
        }
        lynxAuthFragment.vV().LIZJ(new C1558620qYL() { // from class: X.1GKl
            @Override // X.InterfaceC1558600qYJ
            public final void LIZIZ() {
                MetricManager metricManagerDl12;
                C535900KtF.LJ("LynxAuthFragment", "onLoadUriSuccess");
                AuthLevelViewModel authLevelViewModel3 = lynxAuthFragment.g;
                if (authLevelViewModel3 != null && (metricManagerDl12 = authLevelViewModel3.dl1()) != null) {
                    MetricManager.LJIIJJI(metricManagerDl12, "lynx_container_load_success", null, 6);
                }
                lynxAuthFragment.mobEvent("aweme_auth_lynx_load_success", null);
                LynxAuthFragment lynxAuthFragment2 = lynxAuthFragment;
                AuthLevelViewModel authLevelViewModel4 = lynxAuthFragment2.g;
                if (authLevelViewModel4 != null && authLevelViewModel4.c == 0) {
                    viewLIZ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(lynxAuthFragment2.getResources(), R.color.BGPrimary));
                }
            }

            @Override // X.InterfaceC1558600qYJ
            public final void LIZ(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                C535900KtF.LJ("LynxAuthFragment", "load lynx Uri start");
            }

            @Override // X.InterfaceC1558600qYJ
            public final void onLoadFail(Uri uri, Throwable e) {
                MetricManager metricManagerDl12;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                C535900KtF.LIZJ("LynxAuthFragment", "load lynx Uri fail", e);
                AuthLevelViewModel authLevelViewModel3 = lynxAuthFragment.g;
                if (authLevelViewModel3 != null && (metricManagerDl12 = authLevelViewModel3.dl1()) != null) {
                    MetricManager.LJIIJJI(metricManagerDl12, "lynx_container_load_fail", null, 6);
                }
                LynxAuthFragment lynxAuthFragment2 = lynxAuthFragment;
                String message = e.getMessage();
                AuthLevelViewModel authLevelViewModel4 = lynxAuthFragment2.g;
                if (authLevelViewModel4 != null && authLevelViewModel4.gl1()) {
                    lynxAuthFragment2.mobEvent("aweme_auth_lynx_load_error", new ALambdaS144S1100000_19((Integer) (-3), message, 24));
                    AuthLevelViewModel authLevelViewModel5 = lynxAuthFragment2.g;
                    if (authLevelViewModel5 != null && authLevelViewModel5.gl1()) {
                        C535900KtF.LJ("LynxAuthFragment", "降级走端授权");
                        authLevelViewModel5.f11478J = true;
                        authLevelViewModel5.Gl1(false);
                    }
                }
            }
        });
        EventCenter.registerJsEventSubscriber("openplatform_auth_lynx_event", (AuthLynxJsEventSubscriber) lynxAuthFragment.k.getValue());
        return Unit.INSTANCE;
    }
}
