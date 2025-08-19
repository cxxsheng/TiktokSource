package com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.redirecttraffic;

import X.C1179904ck;
import X.C1726830uve;
import X.C1726860uvh;
import X.C1754050vdY;
import X.InterfaceC1726880uvj;
import X.InterfaceC1728110uxi;
import X.ViewOnClickListenerC1726870uvi;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class RedirectTrafficTipsUI extends RipsUI<RedirectTrafficTipsLogic, C1726830uve> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatScreenSizeLogic$delegate;
    public C1726860uvh redirectTrafficExtView;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ad5;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1726830uve initialState() {
        return new C1726830uve(false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        observeInstall();
    }

    private final ChatScreenSizeLogic getChatScreenSizeLogic() {
        return (ChatScreenSizeLogic) this.chatScreenSizeLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RedirectTrafficTipsUI.class, "chatScreenSizeLogic", "getChatScreenSizeLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatScreenSizeLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void observeInstall() {
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.redirecttraffic.RedirectTrafficTipsUI.observeInstall.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1726830uve) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(338)).observe(getLifecycleOwner(), new C1179904ck(new ALambdaS918S0100000_34(this, 423)));
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.redirecttraffic.RedirectTrafficTipsUI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1726830uve) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1179904ck(new ALambdaS918S0100000_34(this, 424)));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0uvh] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0uvg] */
    private final void initView() {
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        String conversationId = this.sessionInfo.getConversationId();
        Keva keva = c1754050vdYLJ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_redirect_traffic_");
        sb.append(conversationId);
        final String string = keva.getString(StringBuilderCache.release(sb), null);
        final ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.vtr);
        final int iLJIJI = getChatScreenSizeLogic().LJIJI();
        Intrinsics.checkNotNull(viewStub);
        final SessionInfo sessionInfo = this.sessionInfo;
        final ?? r5 = new InterfaceC1726880uvj() { // from class: X.0uvg
            @Override // X.InterfaceC1726880uvj
            public final void LIZ() {
                this.LIZ.getLogic().cleanTips();
                this.LIZ.getLogic().requestCheckPriority();
            }
        };
        this.redirectTrafficExtView = new ViewOnClickListenerC1726870uvi(viewStub, sessionInfo, string, iLJIJI, r5) { // from class: X.0uvh
            public final InterfaceC1726880uvj l;

            @Override // X.ViewOnClickListenerC1726870uvi, android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LJII(this, view);
                } else {
                    OperateMonitor.onClick(view, C1726860uvh.class.getName());
                    LJII(this, view);
                }
            }

            public static void LJII(C1726860uvh c1726860uvh, View view) {
                String simpleName;
                c1726860uvh.getClass();
                if (view != null) {
                    int id = view.getId();
                    if (id == R.id._259_res_0x7f0abd1e) {
                        c1726860uvh.LJFF();
                        View parentView = c1726860uvh.getParentView();
                        if (parentView != null) {
                            parentView.setVisibility(8);
                        }
                        InterfaceC1726880uvj interfaceC1726880uvj = c1726860uvh.l;
                        SessionInfo sessionInfo2 = c1726860uvh.a;
                        if (sessionInfo2 != null) {
                            sessionInfo2.getConversationId();
                        }
                        interfaceC1726880uvj.LIZ();
                        c1726860uvh.LJ("complain");
                    } else if (id == R.id._2jf_res_0x7f0ab987) {
                        c1726860uvh.LIZLLL();
                        InterfaceC1726880uvj interfaceC1726880uvj2 = c1726860uvh.l;
                        SessionInfo sessionInfo3 = c1726860uvh.a;
                        if (sessionInfo3 != null) {
                            sessionInfo3.getConversationId();
                        }
                        interfaceC1726880uvj2.LIZ();
                        c1726860uvh.LJ("ok");
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(c1726860uvh.toString());
                        sb2.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.safetywarning.redirecttraffic.RedirectTrafficExtViewRips", "com_ss_android_ugc_aweme_im_business_chat_feature_safetywarning_redirecttraffic_RedirectTrafficExtViewRips_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewStub, sessionInfo, string, iLJIJI);
                Intrinsics.checkNotNullParameter(viewStub, "viewStub");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                Intrinsics.checkNotNullParameter(r5, "clickListener");
                this.l = r5;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView();
        observeUIState();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedirectTrafficTipsUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatScreenSizeLogic$delegate = getInjectionAware().LJIIIZ(this, ChatScreenSizeLogic.class, null);
    }
}
