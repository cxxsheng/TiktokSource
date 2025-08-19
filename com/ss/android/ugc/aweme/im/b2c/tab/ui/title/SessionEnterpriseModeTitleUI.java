package com.ss.android.ugc.aweme.im.b2c.tab.ui.title;

import X.C05IP;
import X.C1450005fD;
import X.C1740710vI2;
import X.C1849320y7D;
import X.C1865360yX5;
import X.C1866710yZG;
import X.InterfaceC1728110uxi;
import X.InterfaceC559030LpS;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.b2c.api.ConsultingModeGuideConfig;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.b2c.tab.ui.title.SessionEnterpriseModeTitleUI;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMessageTabShowLoadingExp;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class SessionEnterpriseModeTitleUI extends RipsUI<SessionEnterpriseModeLogic, C1865360yX5> {
    public DuxButton loadingView;
    public TextView titleView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1855;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.b2c.tab.ui.title.SessionEnterpriseModeTitleUI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1865360yX5) obj).a;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1450005fD(new ALambdaS920S0100000_36(this, 100)));
    }

    private final void observerLoadingStateIf() {
        if (ImMessageTabShowLoadingExp.LIZ()) {
            this.loadingView = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.cka);
            RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.b2c.tab.ui.title.SessionEnterpriseModeTitleUI.observerLoadingStateIf.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C1865360yX5) obj).b);
                }
            }).observe(getLifecycleOwner(), new C1450005fD(new ALambdaS920S0100000_36(this, 101)));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    @Deprecated(message = "rips3可以不用覆写这个函数，只要相应的State有默认参数即可", replaceWith = @ReplaceWith(expression = "provideInitialState", imports = {}))
    public C1865360yX5 initialState() {
        String string;
        if (EnterpriseModeManager.LIZJ()) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113edb);
        } else {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1163f7);
        }
        Intrinsics.checkNotNull(string);
        return new C1865360yX5(string, false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        String str;
        String str2;
        super.onResume();
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C1865360yX5 value = getUiState().getValue();
        if (value != null) {
            str = value.a;
        } else {
            str = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("button_name", str);
        if (EnterpriseModeManager.LIZJ()) {
            str2 = "企业版";
        } else {
            str2 = "个人版";
        }
        c1849320y7D.LJJIFFI("status_version", str2);
        C1866710yZG.LJFF("im_list_evChangeBtn_mv", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1865360yX5 provideInitialState() {
        String string;
        if (EnterpriseModeManager.LIZJ()) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113edb);
        } else {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1163f7);
        }
        Intrinsics.checkNotNull(string);
        return new C1865360yX5(string, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionEnterpriseModeTitleUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C05IP event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TextView textView = this.titleView;
        if (textView != null) {
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0yVr
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r2v0, types: [T, X.0yVW, com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow] */
                @Override // java.lang.Runnable
                public final void run() {
                    SessionEnterpriseModeTitleUI sessionEnterpriseModeTitleUI;
                    TextView textView2;
                    TextView textView3 = this.a.titleView;
                    if (textView3 != null && textView3.getVisibility() == 0 && (textView2 = (sessionEnterpriseModeTitleUI = this.a).titleView) != null) {
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        Context context = sessionEnterpriseModeTitleUI.getMyView().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        ?? c1864390yVW = new C1864390yVW(1, context);
                        objectRef.element = c1864390yVW;
                        c1864390yVW.LJII(textView2);
                        TimonTransmit.android_view_View_postDelayed(textView2, new Runnable() { // from class: X.086f
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1864390yVW c1864390yVW2 = objectRef.element;
                                if (c1864390yVW2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1864390yVW2);
                                }
                            }
                        }, PageSessionHandleDelay.DEFAULT);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(final View myView) {
        Integer style;
        TextView textView;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.titleView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.tv_title);
        if (IMMessageTabBigFontOpt.LIZ()) {
            TextView textView2 = this.titleView;
            if (textView2 != null) {
                List<Integer> list = ZoomUtils.LIZ;
                ZoomUtils.LIZJ(textView2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.cka);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                List<Integer> list2 = ZoomUtils.LIZ;
                ZoomUtils.LIZ(16.0f, 16.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.mzw);
            if (imageView != null) {
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                List<Integer> list3 = ZoomUtils.LIZ;
                ZoomUtils.LIZ(14.0f, 14.0f, imageView);
            }
        }
        ViewExtensionKt.LIZJ(myView, new ALambdaS886S0100000_2(this, 227));
        observeUIState();
        EventBusWrapper.register(this);
        final ConsultingModeGuideConfig consultingModeGuideConfigLIZ = EnterpriseModeManager.LIZ();
        if (!EnterpriseModeManager.LIZJ() && consultingModeGuideConfigLIZ != null && (style = consultingModeGuideConfigLIZ.getStyle()) != null && style.intValue() == 3 && consultingModeGuideConfigLIZ.canShowGuide() && (textView = this.titleView) != null) {
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0yVs
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r2v0, types: [T, X.0yVW, com.ss.android.ugc.aweme.message.widget.popview.view.BasePopWindow] */
                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView3;
                    TextView textView4 = this.a.titleView;
                    if (textView4 != null && textView4.getVisibility() == 0 && (textView3 = this.a.titleView) != null) {
                        View view = myView;
                        ConsultingModeGuideConfig consultingModeGuideConfig = consultingModeGuideConfigLIZ;
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        ?? c1864390yVW = new C1864390yVW(3, context);
                        objectRef.element = c1864390yVW;
                        c1864390yVW.LJII(textView3);
                        consultingModeGuideConfig.showGuide();
                        TimonTransmit.android_view_View_postDelayed(textView3, new Runnable() { // from class: X.086g
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1864390yVW c1864390yVW2 = objectRef.element;
                                if (c1864390yVW2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1864390yVW2);
                                }
                            }
                        }, PageSessionHandleDelay.DEFAULT);
                    }
                }
            });
        }
        observerLoadingStateIf();
    }
}
