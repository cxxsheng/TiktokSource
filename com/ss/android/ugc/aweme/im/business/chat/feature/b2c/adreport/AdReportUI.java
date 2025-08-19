package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.adreport;

import X.AbstractC1721230umc;
import X.C514390Jze;
import X.C970080bF5;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public final class AdReportUI extends RipsUI<AdReportLogic, C970080bF5> {
    public final C970080bF5 initState;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d2cdd;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C970080bF5 initialState() {
        return this.initState;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C970080bF5 provideInitialState() {
        return this.initState;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.adreport.AdReportUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C970080bF5) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514390Jze(new ALambdaS918S0100000_34(this, 120)));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = (Context) getInjectionAware().LIZ(Context.class, "title_zoom_context");
        if (context != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), layoutResource(), parent, false)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return super.onCreateView(parent);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514390Jze(new ALambdaS507S0200000_34(myView, this, 20)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new View.OnClickListener() { // from class: X.08Mx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC2148008Mx.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC2148008Mx viewOnClickListenerC2148008Mx, View view) {
                String simpleName;
                viewOnClickListenerC2148008Mx.getClass();
                ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
                chatRoomEvent.LIZ = "event_click_report";
                EventBusWrapper.post(chatRoomEvent);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2148008Mx.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.b2.adreport.AdReportUI$onViewCreated$2", "com_ss_android_ugc_aweme_im_business_chat_feature_b2c_adreport_AdReportUI$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdReportUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        Object titleScene = getInjectionAware().get(AbstractC1721230umc.class, "title_init_scene");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(titleScene, "titleScene");
        boolean needShowAdReportBtn = sessionInfo.getNeedShowAdReportBtn();
        titleScene.getClass();
        this.initState = new C970080bF5(needShowAdReportBtn);
    }
}
