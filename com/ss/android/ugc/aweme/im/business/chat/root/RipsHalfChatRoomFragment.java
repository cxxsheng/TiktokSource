package com.ss.android.ugc.aweme.im.business.chat.root;

import X.C08ES;
import X.C0XKR;
import X.C1229620hzh;
import X.C1723450uqC;
import X.C1728200uxr;
import X.C1740710vI2;
import X.C1749930vWu;
import X.C1752640vbH;
import X.C1752650vbI;
import X.C1752670vbK;
import X.C1754270vdu;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C558860LpB;
import X.C559630LqQ;
import X.InterfaceC1738540vEX;
import X.InterfaceC1752660vbJ;
import X.InterfaceC1752770vbU;
import X.InterfaceC1752780vbV;
import X.InterfaceC2348481Gpf;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.abtest.ABHalfChatAniOptExperiment;
import com.ss.android.ugc.aweme.im.abtest.ABHalfChatOptExperiment;
import com.ss.android.ugc.aweme.im.abtest.HalfChatScaleFeedSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsHalfChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.consult.event.IMConsultHalfChatCloseEvent;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushInLiveExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleExpendChatApi;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImNetSceneTagUtil;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class RipsHalfChatRoomFragment extends RipsChatRoomFragment implements InterfaceC1738540vEX, HalfChatRoomApi {
    public InterfaceC1752770vbU r;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1752660vbJ f10513t;
    public FrameLayout u;
    public float v;
    public Window w;
    public C1752670vbK x;
    public C1752650vbI y;
    public int s = 18;
    public boolean z = true;

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8
    public final String CV() {
        return "chat_room_half";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment
    public final boolean IV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/chat/root/RipsHalfChatRoomFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RipsHalfChatRoomFragment";
    }

    @Override // X.InterfaceC1738540vEX
    public final boolean ef() {
        return this.z;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment
    public final Window getWindow() {
        return this.w;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
    }

    @Override // X.InterfaceC1738540vEX
    public final boolean Y7() {
        return isVisible();
    }

    @Override // X.InterfaceC1738540vEX
    public final SessionInfo u8() {
        return getSessionInfo();
    }

    static {
        BtmSDK.INSTANCE.registerPageClass(RipsHalfChatRoomFragment.class, "a1128.b17614", true);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        NotificationManager.LIZ().LJJIZ(1, getActivity());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment
    public final void ripsSetup() {
        super.ripsSetup();
        RipsDslKt.scopedData(this, null, AFLambdaS392S0000000_34.get$arr$(194));
    }

    @Override // X.InterfaceC1738540vEX
    public final boolean onBackPressed() {
        PanelApi panelApi;
        Context context = getContext();
        if (context == null || (panelApi = (PanelApi) RipsDslKt.getRipsService(context, PanelApi.class, RipsScene.ChatRoom)) == null || !panelApi.onBackPressed()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        IMLog.i("onDestroyView");
        C1752650vbI c1752650vbI = this.y;
        if (c1752650vbI != null) {
            c1752650vbI.LIZ(this);
        }
        NotificationManager.LIZ().LJJJJLI();
    }

    public final void PV() {
        long jLongValue;
        Long lValueOf;
        if (((Number) ABHalfChatAniOptExperiment.LIZ.getValue()).intValue() >= 0 && (lValueOf = Long.valueOf(((Number) r1.getValue()).intValue())) != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 200;
        }
        InterfaceC1752660vbJ interfaceC1752660vbJ = this.f10513t;
        if (interfaceC1752660vbJ != null) {
            interfaceC1752660vbJ.LIZLLL(jLongValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment
    public final void bindRipsUI() {
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsHalfChatRoomFragment bindRipsUI injectSettings, sessionInfo: ");
        sb.append(getSessionInfo());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1728200uxr.LIZ(getContext(), getSessionInfo(), true, this, getRipsContext());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        NotificationManager.LIZ().LJJIZ(2, getActivity());
        FrameLayout frameLayout = this.u;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatRootView");
            frameLayout = null;
        }
        TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0vbN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C08ES c08es = new C08ES();
                RipsHalfChatRoomFragment ripsHalfChatRoomFragment = this.a;
                boolean z = false;
                c08es.LIZ = 0;
                if (ripsHalfChatRoomFragment.getSessionInfo().getScene() != 2) {
                    z = true;
                }
                c08es.LIZIZ = z;
                EventBusWrapper.post(c08es);
            }
        });
        ImNetSceneTagUtil.LIZJ(2, true);
        ImPerfMonitor.LJIJI(System.currentTimeMillis(), getSessionInfo().getConversationId());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Window window;
        super.onDestroy();
        IMLog.i("onDestroy");
        C1752650vbI c1752650vbI = this.y;
        if (c1752650vbI != null) {
            c1752650vbI.LIZ(this);
        }
        C1752670vbK c1752670vbK = this.x;
        if (c1752670vbK != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1752670vbK.a);
            sb.append(" ImShootActivityResultExp onDestroy");
            IMLog.i(StringBuilderCache.release(sb));
            c1752670vbK.b = null;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(this.s);
        }
        if (!getMForbidDoubleChatRoom()) {
            NotificationManager.LIZ().LJJIZ(0, getActivity());
        }
        C1754270vdu.LJI().LJJIIZ();
        ImNetSceneTagUtil.LIZJ(2, false);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            IMInternalProxy.get().getContactSelectPanelService().ensureRelationSelectionActClose(activity2);
        }
    }

    public final float MV() {
        int measuredHeight;
        final float fLIZIZ;
        if (ABHalfChatOptExperiment.LIZ()) {
            measuredHeight = UIUtils.getScreenHeight(getActivity());
        } else {
            FrameLayout frameLayout = this.u;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatRootView");
                frameLayout = null;
            }
            measuredHeight = frameLayout.getMeasuredHeight();
        }
        float f = measuredHeight;
        if (getSessionInfo().getFloatPageHeightPx() > 0 && getSessionInfo().getFloatPageHeightPx() < f) {
            fLIZIZ = getSessionInfo().getFloatPageHeightPx();
        } else if (getSessionInfo().getFloatPageHeightBias() > 0.0f && getSessionInfo().getFloatPageHeightBias() < 1.0f) {
            fLIZIZ = f * getSessionInfo().getFloatPageHeightBias();
        } else {
            Context activity = getActivity();
            if (activity == null) {
                activity = C1740710vI2.LIZJ();
            }
            fLIZIZ = f - C1749930vWu.LIZIZ(activity, 70.0f);
        }
        boolean awemeIsPhoto = getSessionInfo().getAwemeIsPhoto();
        if (C1752640vbH.LIZ()) {
            if (awemeIsPhoto) {
                ThreadUtils.LIZJ(1000L, new Runnable() { // from class: X.0vbQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1752780vbV interfaceC1752780vbV = C1752640vbH.LIZIZ;
                        if (interfaceC1752780vbV != null) {
                            interfaceC1752780vbV.LIZ(fLIZIZ, 0.0f);
                        }
                    }
                });
            } else {
                InterfaceC1752780vbV interfaceC1752780vbV = C1752640vbH.LIZIZ;
                if (interfaceC1752780vbV != null) {
                    interfaceC1752780vbV.LIZ(fLIZIZ, 0.0f);
                    return fLIZIZ;
                }
            }
        }
        return fLIZIZ;
    }

    public final void NV() {
        PanelApi panelApi;
        InterfaceC1752660vbJ interfaceC1752660vbJ;
        Context context = getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (context != null) {
            panelApi = (PanelApi) RipsDslKt.getRipsService(context, PanelApi.class, RipsScene.ChatRoom);
        } else {
            panelApi = null;
        }
        this.v = MV();
        FrameLayout frameLayout = this.u;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatRootView");
            frameLayout = null;
        }
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.dgh);
        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof InterfaceC1752660vbJ) {
            interfaceC1752660vbJ = (InterfaceC1752660vbJ) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            interfaceC1752660vbJ = null;
        }
        this.f10513t = interfaceC1752660vbJ;
        if (interfaceC1752660vbJ != null) {
            interfaceC1752660vbJ.LJFF(this.v, panelApi);
            interfaceC1752660vbJ.setOnBottomSheetStateListener(new InterfaceC2348481Gpf() { // from class: X.0vbG
                @Override // X.InterfaceC2348481Gpf
                public final void LJFF() {
                }

                @Override // X.InterfaceC2348481Gpf
                public final int LIZJ() {
                    FragmentActivity activity = this.LIZ.getActivity();
                    if (activity == null) {
                        FrameLayout frameLayout2 = this.LIZ.u;
                        if (frameLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("chatRootView");
                            frameLayout2 = null;
                        }
                        return frameLayout2.getMeasuredHeight();
                    }
                    return (int) this.LIZ.KV(1.0f, activity);
                }

                @Override // X.InterfaceC2348481Gpf
                public final void LIZLLL(boolean z) {
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("halfchat onExpandAnimStart, isExpand=");
                    sb.append(z);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }

                @Override // X.InterfaceC2348481Gpf
                public final void LIZIZ(boolean z) {
                    if (z) {
                        this.LIZ.OV("long_press_slide_up");
                        FrameLayout frameLayout2 = this.LIZ.u;
                        if (frameLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("chatRootView");
                            frameLayout2 = null;
                        }
                        C1752640vbH.LIZJ(0.0f, frameLayout2.getMeasuredHeight());
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("halfchat onExpandAnimEnd, isExpand=");
                    sb.append(z);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }

                @Override // X.InterfaceC2348481Gpf
                public final void LJ(String clickType, boolean z) {
                    View view;
                    Intrinsics.checkNotNullParameter(clickType, "clickType");
                    if (!z) {
                        EventBusWrapper.post(new IMConsultHalfChatCloseEvent());
                        FragmentActivity activity = this.LIZ.getActivity();
                        Object obj = this.LIZ.f10513t;
                        if (obj instanceof View) {
                            view = (View) obj;
                        } else {
                            view = null;
                        }
                        C1749930vWu.LIZJ(activity, view);
                    }
                    boolean z2 = true;
                    int i = 0;
                    if (ABHalfChatOptExperiment.LIZ()) {
                        if (!z) {
                            C08ES c08es = new C08ES();
                            if (this.LIZ.getSessionInfo().getScene() == 2) {
                                z2 = false;
                            }
                            c08es.LIZIZ = z2;
                            c08es.LIZ = 2;
                            EventBusWrapper.post(c08es);
                            return;
                        }
                        return;
                    }
                    C08ES c08es2 = new C08ES();
                    if (this.LIZ.getSessionInfo().getScene() == 2) {
                        z2 = false;
                    }
                    c08es2.LIZIZ = z2;
                    if (!z) {
                        i = 2;
                    }
                    c08es2.LIZ = i;
                    EventBusWrapper.post(c08es2);
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x0087  */
                @Override // X.InterfaceC2348481Gpf
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(java.lang.String r13, boolean r14) {
                    /*
                        Method dump skipped, instructions count: 425
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1752630vbG.LIZ(java.lang.String, boolean):void");
                }
            });
            interfaceC1752660vbJ.setNotifyScrollCloseStartListener(new ALambdaS865S0100000_34(panelApi, 602));
            interfaceC1752660vbJ.setOnAnimatorUpdateListener(new ALambdaS971S0100000_34(this, 36));
            interfaceC1752660vbJ.setOnBackPressedListener(new ALambdaS865S0100000_34(this, 603));
        }
        View view = getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jdc);
        }
        InterfaceC1752660vbJ interfaceC1752660vbJ2 = this.f10513t;
        if (interfaceC1752660vbJ2 != null) {
            interfaceC1752660vbJ2.setInTargetAreaFunc(new ALambdaS507S0200000_34(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 84));
        }
        if (ABHalfChatOptExperiment.LIZ()) {
            PV();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "RipsHalfChatRoomFragment_show");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0vbS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.PV();
            }
        }, 0L);
    }

    @Override // X.InterfaceC1738540vEX
    public final void Vx() {
        String str;
        ChatRoomEnterType chatRoomEnterType;
        String str2;
        if (isViewValid()) {
            w(this.z);
            ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
            chatRoomEvent.LIZ = "event_closed";
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("refer", "back");
            if (this.z) {
                str = "half";
            } else {
                str = "full";
            }
            pairArr[1] = TuplesKt.to("mode", str);
            if (getSessionInfo().isGroupChat()) {
                chatRoomEnterType = ChatRoomEnterType.TypeGroup;
            } else {
                chatRoomEnterType = ChatRoomEnterType.TypeFriend;
            }
            pairArr[2] = TuplesKt.to("type", chatRoomEnterType.getValue());
            HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            if (Intrinsics.areEqual(getSessionInfo().getEnterFromForMob(), "dy_open_client") || Intrinsics.areEqual(getSessionInfo().getEnterFromForMob(), "dy_open")) {
                Map<String, String> logExtras = getSessionInfo().getLogExtras();
                if (logExtras == null || (str2 = logExtras.get("client_key")) == null) {
                    str2 = "";
                }
                mapHashMapOf.put("client_key", str2);
            }
            chatRoomEvent.LIZIZ = mapHashMapOf;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(chatRoomEvent.getEvent());
            IMLog.LIZIZ("ChatRoomEvent", StringBuilderCache.release(sb));
            EventBusWrapper.post(chatRoomEvent);
        }
    }

    @Override // X.InterfaceC1738540vEX
    public final void CL(InterfaceC1752770vbU interfaceC1752770vbU) {
        this.r = interfaceC1752770vbU;
    }

    @Override // X.InterfaceC1738540vEX
    public final void LLI(Window window) {
        this.w = window;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        PlatformAbility.LIZIZ.getPad().executeOperationInPadMode(new ALambdaS865S0100000_34(this, 604));
    }

    @Override // X.AbstractC1866010yY8, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHiddenChanged hidden = ");
        sb.append(z);
        IMLog.i("HalfChatRoomFragment", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Long targetMsgId;
        Conversation conversationLJII;
        Message lastMessage;
        super.onCreate(bundle);
        String conversationId = getSessionInfo().getConversationId();
        if (conversationId != null) {
            ImPerfMonitor.LJIJ(conversationId).LIZIZ.LJIIL = true;
        }
        setRetainInstance(true);
        if (getSessionInfo().getEnterFrom() == 30 && (targetMsgId = getSessionInfo().getTargetMsgId()) != null) {
            long jLongValue = targetMsgId.longValue();
            if (jLongValue != 0 && (conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId())) != null && (lastMessage = conversationLJII.getLastMessage()) != null && jLongValue == lastMessage.getMsgId()) {
                PlatformAbility.LIZIZ.getCamera().LJFF(lastMessage, getContext(), getSessionInfo(), "doing_what_push_reply");
            }
        }
        C1754270vdu.LJI().LJII();
        C1752640vbH c1752640vbH = C1752640vbH.LIZ;
        FragmentActivity activity = getActivity();
        Window window = this.w;
        SessionInfo sessionInfo = getSessionInfo();
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        C1752640vbH.LJ = sessionInfo;
        if (activity != null && C1752640vbH.LIZ()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            C1229620hzh c1229620hzhLJIJJ = platformAbility.getCommonFeed().LJIJJ(activity);
            C1752640vbH.LIZIZ = c1229620hzhLJIJJ;
            if (c1229620hzhLJIJJ != null) {
                platformAbility.getBusinessCommon().LJ(c1752640vbH.hashCode(), true);
                platformAbility.getBusinessCommon().LIZIZ(true);
                C1752640vbH.LIZJ = platformAbility.getPlayer().isPlaying();
                C1752640vbH.LIZLLL = true;
                C1752640vbH.LJFF = false;
                if (window != null) {
                    window.setDimAmount(0.0f);
                    window.setBackgroundDrawable(new ColorDrawable(0));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, X.InterfaceC1738450vEO
    public final void w(boolean z) {
        float fFloatValue;
        boolean z2;
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Float bottomSheetViewHeight;
        IMLog.i("finish");
        InterfaceC1752770vbU interfaceC1752770vbU = this.r;
        if (interfaceC1752770vbU != null) {
            interfaceC1752770vbU.onHalfChatRoomCloseStart();
        }
        if (z) {
            InterfaceC1752660vbJ interfaceC1752660vbJ = this.f10513t;
            if (interfaceC1752660vbJ != null) {
                interfaceC1752660vbJ.hide("other_type");
                return;
            }
            return;
        }
        C1752640vbH c1752640vbH = C1752640vbH.LIZ;
        InterfaceC1752660vbJ interfaceC1752660vbJ2 = this.f10513t;
        if (interfaceC1752660vbJ2 != null && (bottomSheetViewHeight = interfaceC1752660vbJ2.getBottomSheetViewHeight()) != null) {
            fFloatValue = bottomSheetViewHeight.floatValue();
        } else {
            fFloatValue = this.v;
        }
        if (C1752640vbH.LIZ()) {
            InterfaceC1752780vbV interfaceC1752780vbV = C1752640vbH.LIZIZ;
            if (interfaceC1752780vbV != null) {
                interfaceC1752780vbV.LIZ(0.0f, fFloatValue);
            }
            InterfaceC1752780vbV interfaceC1752780vbV2 = C1752640vbH.LIZIZ;
            if (interfaceC1752780vbV2 != null) {
                interfaceC1752780vbV2.onShowHeightChange(0.0f, fFloatValue);
            }
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getBusinessCommon().LJ(c1752640vbH.hashCode(), false);
            platformAbility.getBusinessCommon().LIZIZ(false);
            if (HalfChatScaleFeedSetting.LIZ() && C1752640vbH.LIZ() && !C1752640vbH.LIZJ) {
                platformAbility.getPlayer().tryResumePlay();
                C1752640vbH.LIZJ = true;
            }
        }
        C1752640vbH.LIZLLL = false;
        InterfaceC1752770vbU interfaceC1752770vbU2 = this.r;
        if (interfaceC1752770vbU2 != null) {
            if (!interfaceC1752770vbU2.onHalfChatRoomCloseEnd()) {
                try {
                    if (getParentFragment() instanceof HalfChatDialogFragment) {
                        Fragment parentFragment = getParentFragment();
                        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.root.HalfChatDialogFragment");
                        ((HalfChatDialogFragment) parentFragment).finish();
                    } else {
                        Fragment parentFragment2 = getParentFragment();
                        if (((parentFragment2 != null && (supportFragmentManager = parentFragment2.getChildFragmentManager()) != null) || ((activity = getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null)) && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                            fragmentTransactionBeginTransaction.remove(this);
                            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.rip3", "fin1", "java/lang/Throwable", ProfileManager.VERSION);
                    C559630LqQ.LJI(th, false, false, 14);
                }
            }
        } else {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
        C08ES c08es = new C08ES();
        if (getSessionInfo().getScene() != 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        c08es.LIZJ = z2;
        c08es.LIZ = 3;
        EventBusWrapper.post(c08es);
        C1752640vbH.LIZIZ = null;
        C1752640vbH.LIZJ = true;
        C1752640vbH.LJ = null;
        C1752640vbH.LJFF = true;
        C1752640vbH.LIZLLL = false;
    }

    public final void OV(String enterMethod) {
        String str;
        ChatRoomEnterType chatRoomEnterType;
        String str2;
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        TitleExpendChatApi titleExpendChatApi;
        TitleApi titleApi;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNestedLayoutExpandEnd,enterMethod=");
        sb.append(enterMethod);
        String uid = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        FrameLayout frameLayout = this.u;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatRootView");
            frameLayout = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new View.OnTouchListener() { // from class: X.0vbW
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        getSessionInfo().setLoadingByHalfScreen(false);
        Context context = getContext();
        if (context != null && (titleApi = (TitleApi) RipsDslKt.getRipsService(context, TitleApi.class, RipsScene.ChatRoom)) != null) {
            titleApi.onHalfChatExpandFinish();
        }
        Context context2 = getContext();
        if (context2 != null && (titleExpendChatApi = (TitleExpendChatApi) RipsDslKt.getRipsService(context2, TitleExpendChatApi.class, RipsScene.ChatRoom)) != null) {
            titleExpendChatApi.onHalfChatExpandFinish();
        }
        InterfaceC1752660vbJ interfaceC1752660vbJ = this.f10513t;
        if (interfaceC1752660vbJ != null) {
            interfaceC1752660vbJ.LIZ();
        }
        InterfaceC1752770vbU interfaceC1752770vbU = this.r;
        if (interfaceC1752770vbU != null) {
            interfaceC1752770vbU.onHalfChatExpandFinish();
        }
        this.z = false;
        if (C1752640vbH.LIZ() && C1752640vbH.LIZJ) {
            PlatformAbility.LIZIZ.getPlayer().LJIIIZ();
            C1752640vbH.LIZJ = false;
            C1752640vbH.LIZLLL = false;
        }
        Context activity = getActivity();
        if (activity == null) {
            activity = C1740710vI2.LIZJ();
        }
        C1752640vbH.LIZIZ(activity, true);
        String enterFromForMob = getSessionInfo().getEnterFromForMob();
        String conversationId = getSessionInfo().getConversationId();
        SessionInfo sessionInfo = getSessionInfo();
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            uid = fromUser.getUid();
        }
        if (uid == null) {
            uid = "";
        }
        if (getSessionInfo().isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", enterFromForMob);
        c1849320y7D.LJJIFFI("enter_method", enterMethod);
        c1849320y7D.LJJIFFI("chat_type", str);
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("to_user_id", uid);
        C1866710yZG.LJFF("im_quickchat_expand", c1849320y7D.builder());
        getSessionInfo().setEnterFrom(17);
        if (getSessionInfo().getScene() == 2) {
            boolean awemeIsSingleLayout = getSessionInfo().getAwemeIsSingleLayout();
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            HashMap map = new HashMap();
            map.put("enter_method", enterMethod);
            if (awemeIsSingleLayout) {
                str2 = "search_result_ad";
            } else {
                str2 = "search_result_double_column_ad";
            }
            map.put("ad_type", str2);
            C1866710yZG.LJFF("full_screen", map);
        }
        ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
        chatRoomEvent.LIZ = "event_expand";
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("refer", "button");
        pairArr[1] = TuplesKt.to("mode", "half");
        if (getSessionInfo().isGroupChat()) {
            chatRoomEnterType = ChatRoomEnterType.TypeGroup;
        } else {
            chatRoomEnterType = ChatRoomEnterType.TypeFriend;
        }
        pairArr[2] = TuplesKt.to("type", chatRoomEnterType.getValue());
        chatRoomEvent.LIZIZ = MapsKt__MapsKt.hashMapOf(pairArr);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(chatRoomEvent.getEvent());
        IMLog.LIZIZ("ChatRoomEvent", StringBuilderCache.release(sb2));
        EventBusWrapper.post(chatRoomEvent);
    }

    public final float KV(float f, FragmentActivity fragmentActivity) {
        int screenHeight = ScreenUtils.getScreenHeight(fragmentActivity);
        FrameLayout frameLayout = this.u;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatRootView");
            frameLayout = null;
        }
        float measuredHeight = frameLayout.getMeasuredHeight() * f;
        int iLIZJ = C0XKR.LIZJ(fragmentActivity) - C0XKR.LIZIZ(fragmentActivity);
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(fragmentActivity);
        if (ContextExtKt.LIZ(fragmentActivity) instanceof HalfChatRoomActivity) {
            measuredHeight -= statusBarHeight;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getExpandMaxHeight decorViewHeight:");
        sb.append(measuredHeight);
        sb.append("  screenHeight ");
        sb.append(screenHeight);
        sb.append("  virtualBarHeight ");
        sb.append(iLIZJ);
        sb.append("  statusBarHeight");
        sb.append(statusBarHeight);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return measuredHeight;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        AmeActivity ameActivity;
        int i;
        FragmentActivity activity;
        Window window;
        Window window2;
        Window window3;
        WindowManager.LayoutParams attributes;
        AmeSSActivity ameSSActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IMLog.i("onViewCreated");
        FrameLayout frameLayout = null;
        if (getActivity() instanceof AmeSSActivity) {
            FragmentActivity activity2 = getActivity();
            if (activity2 instanceof AmeSSActivity) {
                ameSSActivity = (AmeSSActivity) activity2;
            } else {
                ameSSActivity = null;
            }
            IMLog.i("ImShootActivityResultExp fix init");
            C1752670vbK c1752670vbK = new C1752670vbK(this, "AmeSSActivity");
            this.x = c1752670vbK;
            if (ameSSActivity != null) {
                ameSSActivity.setOnActivityResultListener(c1752670vbK);
            }
        } else if (ImPushInLiveExperiment.LIZ() && (getActivity() instanceof AmeActivity) && !(getActivity() instanceof HalfChatRoomActivity)) {
            C1752650vbI c1752650vbI = new C1752650vbI();
            this.y = c1752650vbI;
            if (getActivity() instanceof AmeActivity) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1752650vbI.hashCode());
                sb.append(" init");
                IMLog.i(StringBuilderCache.release(sb));
                c1752650vbI.LIZ = new C1752670vbK(this, "AmeActivity");
                FragmentActivity activity3 = getActivity();
                if ((activity3 instanceof AmeActivity) && (ameActivity = (AmeActivity) activity3) != null) {
                    ameActivity.putAmeActivityResultListener("halfChatRoom_ameOnActivityResult", c1752650vbI.LIZ);
                }
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kg5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.u = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FragmentActivity activity4 = getActivity();
        if (activity4 != null && (window3 = activity4.getWindow()) != null && (attributes = window3.getAttributes()) != null) {
            i = attributes.softInputMode;
        } else {
            i = 18;
        }
        this.s = i;
        FragmentActivity activity5 = getActivity();
        if (activity5 != null && (window2 = activity5.getWindow()) != null) {
            window2.setSoftInputMode(48);
        }
        if (ABHalfChatOptExperiment.LIZ()) {
            NV();
        } else {
            FrameLayout frameLayout2 = this.u;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chatRootView");
            } else {
                frameLayout = frameLayout2;
            }
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0vbR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.NV();
                }
            });
        }
        if (getSessionInfo().getClearOtherChatMode() == 1 && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(Color.argb(128, 0, 0, 0)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ImPerfMonitor.LIZLLL(System.currentTimeMillis(), getSessionInfo().getConversationId());
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d18c6, viewGroup, false);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.HalfChatRoomApi
    public final void expandNestedLayout(final String clickType, boolean z, final float f) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        FrameLayout frameLayout = this.u;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatRootView");
            frameLayout = null;
        }
        final ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.df5);
        final ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = KV(f, activity);
        final int i = layoutParams.height;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(100L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0vbL
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                ViewGroup.LayoutParams layoutParams2 = layoutParams;
                int i2 = i;
                layoutParams2.height = i2 + ((int) ((floatRef.element - i2) * fFloatValue));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
                RipsHalfChatRoomFragment ripsHalfChatRoomFragment = this;
                float f2 = layoutParams.height;
                float f3 = (int) floatRef.element;
                ripsHalfChatRoomFragment.getClass();
                C1752640vbH.LIZJ(f2, f3);
            }
        });
        Intrinsics.checkNotNull(duration);
        TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0vbM
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                InterfaceC1752770vbU interfaceC1752770vbU = this.r;
                if (interfaceC1752770vbU != null) {
                    interfaceC1752770vbU.onHalfChatExpandStart();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (f == 1.0f) {
                    this.OV(clickType);
                    return;
                }
                RipsHalfChatRoomFragment ripsHalfChatRoomFragment = this;
                InterfaceC1752660vbJ interfaceC1752660vbJ = ripsHalfChatRoomFragment.f10513t;
                if (interfaceC1752660vbJ == null) {
                    return;
                }
                FrameLayout frameLayout2 = ripsHalfChatRoomFragment.u;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chatRootView");
                    frameLayout2 = null;
                }
                interfaceC1752660vbJ.LIZIZ((int) (frameLayout2.getMeasuredHeight() * f));
            }
        });
        duration.start();
        if (f == 1.0f) {
            C1752640vbH.LIZJ(0.0f, floatRef.element);
        }
    }
}
