package com.ss.android.ugc.aweme.im.business.chat.root;

import X.AbstractC1866010yY8;
import X.C1702320uI7;
import X.C1705250uMq;
import X.C1705260uMr;
import X.C1710760uVj;
import X.C1710880uVv;
import X.C1712500uYX;
import X.C1719980ukb;
import X.C1722950upO;
import X.C1723450uqC;
import X.C1727070uw2;
import X.C1727210uwG;
import X.C1728020uxZ;
import X.C1728030uxa;
import X.C1728060uxd;
import X.C1728080uxf;
import X.C1728090uxg;
import X.C1728100uxh;
import X.C1728200uxr;
import X.C1728470uyI;
import X.C1728490uyK;
import X.C1729010uzA;
import X.C1731680v3T;
import X.C1732430v4g;
import X.C1732450v4i;
import X.C1737730vDE;
import X.C1737750vDG;
import X.C1737790vDK;
import X.C1740710vI2;
import X.C1749930vWu;
import X.C1838840xqJ;
import X.C1846950y3O;
import X.C1849320y7D;
import X.C1865790yXm;
import X.C1866040yYB;
import X.C1866710yZG;
import X.C1E64;
import X.C20553215Nv;
import X.C391090FEy;
import X.C531960Kmt;
import X.C558030Lnq;
import X.C574470MYg;
import X.C960160az5;
import X.C970170bFE;
import X.InterfaceC1721500un3;
import X.InterfaceC1727880uxL;
import X.InterfaceC1728050uxc;
import X.InterfaceC1728110uxi;
import X.InterfaceC1728480uyJ;
import X.InterfaceC1738450vEO;
import X.RunnableC1728040uxb;
import Y.ACallableS421S0100000_34;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.ChatFragmentCreateLogSetting;
import com.ss.android.ugc.aweme.im.abtest.ImAddCardShowAndClickMobSettings;
import com.ss.android.ugc.aweme.im.abtest.ImBigFontModeLockAndMemOpt;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionbarMobHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.FeaturePanelDataManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.MsgResolveOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMEnterChatRecordThreadPoolSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImChatRoomMultiInstanceSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatThreadPriorityOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.ImRipsInflaterProvider2;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.RipsLoggerImpl;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImNetSceneTagUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeOpt;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class RipsChatRoomFragment extends AbstractC1866010yY8 implements InterfaceC1738450vEO, InterfaceC1727880uxL, C1E64, InterfaceC1721500un3, ChatRoomApi {
    public static final Map<String, WeakReference<RipsChatRoomFragment>> q = new LinkedHashMap();
    public SessionInfo e;
    public boolean g;
    public boolean h;
    public boolean j;

    /* renamed from: m, reason: collision with root package name */
    public int f10511m;
    public boolean o;
    public final C1722950upO f = new Object() { // from class: X.0upO
        {
            new LinkedHashSet();
        }
    };
    public final CoroutineScope k = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    public final MsgResolveOpt l = new MsgResolveOpt();
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(400));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 600));

    @Override // X.AbstractC1866010yY8
    public String CV() {
        return "chat_room";
    }

    public void JV(boolean z) {
    }

    public boolean N4() {
        return false;
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/chat/root/RipsChatRoomFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "RipsChatRoomFragment";
    }

    @Override // X.InterfaceC1738450vEO
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomApi
    public final boolean getMForbidDoubleChatRoom() {
        return this.h;
    }

    @Override // X.InterfaceC1721500un3
    public final RipsScene getScene() {
        return RipsScene.ChatRoom;
    }

    public boolean IV() {
        return C1865790yXm.LJI();
    }

    @Override // X.C1E64
    public final Context provideApplicationContext() {
        return C1740710vI2.LIZJ();
    }

    @Override // X.AbstractC1866010yY8
    public final String EV() {
        return getSessionInfo().getSessionPageId();
    }

    @Override // X.AbstractC1866010yY8
    public final String FV() {
        return getSessionInfo().getShareId();
    }

    @Override // X.InterfaceC1738450vEO
    public final void ZM() {
        C1749930vWu.LIZJ(getActivity(), getView());
    }

    @Override // X.InterfaceC1721500un3
    public final InterfaceC1728110uxi getRipsContext() {
        return (InterfaceC1728110uxi) this.n.getValue();
    }

    public final SessionInfo getSessionInfo() {
        SessionInfo sessionInfo = this.e;
        if (sessionInfo != null) {
            return sessionInfo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionInfo");
        return null;
    }

    public Window getWindow() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity.getWindow();
        }
        return null;
    }

    @Override // X.C1E64
    public final FragmentActivity provideActivity() {
        return (FragmentActivity) this.p.getValue();
    }

    @Override // X.C1E64
    public final Application provideApplication() {
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return application;
    }

    @Override // X.C1E64
    public final Context provideContext() {
        return (Context) this.p.getValue();
    }

    @Override // X.AbstractC1866010yY8
    public final String vV() {
        return getSessionInfo().getConversationId();
    }

    @Override // X.C1E64
    public final boolean enableContextProvider() {
        if (IMLargeFontModeOpt.LIZ()) {
            if (ImBigFontModeLockAndMemOpt.LIZ() || IMViewZoomHelper.LIZJ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    static {
        C1737790vDK.LIZ.LIZ();
        if (ImEnterChatThreadPriorityOptExp.getIS_OPEN()) {
            C1728490uyK c1728490uyK = InterfaceC1728480uyJ.LIZ;
            C1728030uxa pools = new InterfaceC1728480uyJ() { // from class: X.0uxa
                @Override // X.InterfaceC1728480uyJ
                public final ExecutorService LIZ() {
                    ImThreadManager imThreadManager = ImThreadManager.LIZ;
                    return ImThreadManager.LIZJ();
                }
            };
            c1728490uyK.getClass();
            Intrinsics.checkNotNullParameter(pools, "pools");
            C1728490uyK.LIZIZ = pools;
        }
    }

    @Override // X.AbstractC1866010yY8
    public final String AV() {
        Conversation conversationLJII;
        if (getSessionInfo().isGroupChat() && (conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId())) != null) {
            return ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
        }
        return null;
    }

    public void bindRipsUI() {
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsChatRoomFragment bindRipsUI, sessionInfo: ");
        sb.append(getSessionInfo());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1728200uxr.LIZ(getContext(), getSessionInfo(), false, this, getRipsContext());
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.o = false;
        C1866040yYB.LIZIZ(CV());
        Integer petWidgetType = getSessionInfo().getPetWidgetType();
        if (petWidgetType != null && petWidgetType.intValue() == 2) {
            C20553215Nv.LIZIZ.LJJIII().LJ(getSessionInfo().getConversationId());
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public void onStart() {
        String conversationId = getSessionInfo().getConversationId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (conversationId != null) {
            ImPerfMonitor.ImPerfData imPerfDataLJIJ = ImPerfMonitor.LJIJ(conversationId);
            C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
            if (c1737730vDE.LIZJ > 0) {
                C1728100uxh c1728100uxh = c1737730vDE.LJIIZILJ;
                if (c1728100uxh.LJI == 0) {
                    c1728100uxh.LJI = jCurrentTimeMillis;
                    long j = c1728100uxh.LJFF;
                    if (jCurrentTimeMillis >= j) {
                        imPerfDataLJIJ.LIZ.put("fragment_on_view_created_2_on_start_duration", String.valueOf(jCurrentTimeMillis - j));
                    }
                }
            }
        }
        super.onStart();
    }

    @Override // X.AbstractC1866010yY8
    public final String uV() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII != null && ConversationExtKt.LLJJIJIL(conversationLJII)) {
            return "ai_role";
        }
        if (getSessionInfo().isGroupChat()) {
            return "group";
        }
        return "private";
    }

    @Override // X.AbstractC1866010yY8
    public final String wV() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII != null) {
            return Long.valueOf(conversationLJII.getConversationShortId()).toString();
        }
        return null;
    }

    @Override // X.AbstractC1866010yY8
    public final String xV() {
        Conversation conversationLJII;
        if (getSessionInfo().isGroupChat() && (conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId())) != null) {
            return ConversationExtKt.LJJJI(conversationLJII);
        }
        return null;
    }

    @Override // X.AbstractC1866010yY8
    public final String zV() {
        Conversation conversationLJII;
        if (getSessionInfo().isGroupChat() && (conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId())) != null) {
            return ConversationExtKt.LJJJJI(conversationLJII);
        }
        return null;
    }

    public void ripsSetup() {
        Context contextLJIILJJIL;
        getRipsContext().clean();
        if (ImBigFontModeLockAndMemOpt.LIZ() && enableContextProvider()) {
            contextLJIILJJIL = (Context) this.p.getValue();
        } else {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            contextLJIILJJIL = ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, C1846950y3O.LIZ);
        }
        getRipsContext().LIZJ(new ImRipsInflaterProvider2(contextLJIILJJIL, getRipsContext()));
        InterfaceC1728110uxi ripsContext = getRipsContext();
        Method method = PanelApi.class.getMethod("getPanelType", new Class[0]);
        Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
        ripsContext.LIZIZ(method, AFLambdaS353S0000000_1.get$arr$(309));
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        String conversationId = getSessionInfo().getConversationId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (conversationId != null) {
            ImPerfMonitor.ImPerfData imPerfDataLJIJ = ImPerfMonitor.LJIJ(conversationId);
            C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
            if (c1737730vDE.LIZJ > 0) {
                C1728100uxh c1728100uxh = c1737730vDE.LJIIZILJ;
                if (c1728100uxh.LJII == 0) {
                    c1728100uxh.LJII = jCurrentTimeMillis;
                    long j = c1728100uxh.LJI;
                    if (jCurrentTimeMillis >= j) {
                        imPerfDataLJIJ.LIZ.put("fragment_on_start_2_on_resume_duration", String.valueOf(jCurrentTimeMillis - j));
                    }
                }
            }
            if (((Boolean) IMEnterChatRecordThreadPoolSetting.LIZIZ.getValue()).booleanValue()) {
                ImPerfMonitor.LJIL(imPerfDataLJIJ.LIZIZ, 2);
            }
        }
        C1866040yYB.LIZ(CV());
        super.onResume();
        RipsLoggerImpl.LJI = RipsLoggerImpl.Scene.ChatRoom;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.o = true;
        ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis2, "RipsChatRoomFragment_onResume", getSessionInfo().getConversationId());
        if (this.j) {
            this.j = false;
            w(true);
        }
        EventBusWrapper.register(this);
        ImNetSceneTagUtil.LIZJ(1, true);
        ImPerfMonitor.LJIJI(System.currentTimeMillis(), getSessionInfo().getConversationId());
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Window window;
        super.onDestroy();
        RipsLoggerImpl.LJI = null;
        Map<String, C1705260uMr> map = C1705250uMq.LIZ;
        String conversationId = getSessionInfo().getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1705260uMr c1705260uMrLIZ = C1705250uMq.LIZIZ;
        if (c1705260uMrLIZ == null) {
            c1705260uMrLIZ = C1705250uMq.LIZ(conversationId);
        }
        if (C1705250uMq.LIZIZ == null) {
            C1705250uMq.LIZ.remove(conversationId);
        }
        C1705250uMq.LIZIZ = null;
        c1705260uMrLIZ.LIZ.clear();
        c1705260uMrLIZ.LIZIZ.clear();
        String conversationId2 = getSessionInfo().getConversationId();
        Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
        LinkedHashSet<String> linkedHashSet = C391090FEy.LIZ.get(conversationId2);
        if (linkedHashSet != null) {
            linkedHashSet.clear();
        }
        if (ImAddCardShowAndClickMobSettings.LIZ()) {
            C1710760uVj.LIZ(getContext()).LIZJ(getSessionInfo().getConversationId());
        }
        if (((C960160az5) ChatFragmentCreateLogSetting.LIZIZ.getValue()).LIZIZ()) {
            C1728020uxZ.LIZ--;
        }
        ((LinkedHashMap) C1702320uI7.LIZ).clear();
        EventBusWrapper.unregister(this);
        ImNetSceneTagUtil.LIZJ(1, false);
        SessionInfo sessionInfo = getSessionInfo();
        Runtime runtime = Runtime.getRuntime();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(Boolean.valueOf(ImChatRoomMultiInstanceSetting.LIZ()), "is_in_multi_exp");
        Map<String, WeakReference<RipsChatRoomFragment>> map2 = q;
        c1849320y7D.LJIL(map2.size(), "chat_room_count");
        c1849320y7D.LJIJJLI(runtime.totalMemory() - runtime.freeMemory(), "used_memory_size");
        C1866710yZG.LJFF("chat_room_multi_instance", c1849320y7D.builder());
        String conversationId3 = sessionInfo.getConversationId();
        Reference reference = (Reference) ((LinkedHashMap) map2).get(conversationId3);
        if (reference != null && reference.get() == this) {
            map2.remove(conversationId3);
        }
        CoroutineScopeKt.cancel$default(this.k, null, 1, null);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getArchitecture().LIZJ();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setStatusBarColor(this.f10511m);
        }
        EventCenter.enqueueEvent(new Event("notification", System.currentTimeMillis(), new DefaultXReadableMapImpl(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("eventName", "leadsReserveFormPopupCancel"))))));
        platformAbility.getPerfOpt().LJJIJIIJI().LJJIJIIJI();
        C1729010uzA.LJFF();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Context context;
        ChatScreenSizeLogic chatScreenSizeLogic;
        int iLJIILLIIL;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (ABIMExperienceOptPart1.LJIILJJIL() && (context = getContext()) != null && (chatScreenSizeLogic = (ChatScreenSizeLogic) RipsDslKt.getRipsService(context, ChatScreenSizeLogic.class, RipsScene.ChatRoom)) != null && chatScreenSizeLogic.h != (iLJIILLIIL = chatScreenSizeLogic.LJIILLIIL())) {
            chatScreenSizeLogic.h = iLJIILLIIL;
            EventBusWrapper.post(new C574470MYg(iLJIILLIIL));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C970170bFE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, getSessionInfo().getConversationId())) {
            if (this.o) {
                w(true);
            } else {
                this.j = true;
            }
        }
    }

    @Override // X.InterfaceC1738450vEO
    public void w(boolean z) {
        EventBusWrapper.post(new C558030Lnq(getSessionInfo().getConversationId()));
        if (getSessionInfo().getLoadingByFragmentInFullScreen()) {
            jO(z, false);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [X.0uxb, java.lang.Runnable] */
    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int statusBarColor;
        SessionInfo sessionInfo;
        RipsChatRoomFragment ripsChatRoomFragment;
        Window window;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            statusBarColor = window.getStatusBarColor();
        } else {
            statusBarColor = 0;
        }
        this.f10511m = statusBarColor;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsChatRoomFragment onCreate, useCellMode = ");
        sb.append(true);
        IMLog.i("RipsChatRoomFragment", StringBuilderCache.release(sb));
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("key_session_info");
            if ((serializable instanceof SessionInfo) && (sessionInfo = (SessionInfo) serializable) != null) {
                this.e = sessionInfo;
                if (getSessionInfo().getSessionPageId() == null) {
                    getSessionInfo().setSessionPageId(UUID.randomUUID().toString());
                }
                String conversationId = getSessionInfo().getConversationId();
                if (conversationId != null) {
                    ImPerfMonitor.ImPerfData imPerfDataLJIJ = ImPerfMonitor.LJIJ(conversationId);
                    C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
                    if (c1737730vDE.LIZJ > 0) {
                        C1728100uxh c1728100uxh = c1737730vDE.LJIIZILJ;
                        if (c1728100uxh.LIZLLL == 0) {
                            c1728100uxh.LIZLLL = System.currentTimeMillis();
                            C1728100uxh c1728100uxh2 = imPerfDataLJIJ.LIZIZ.LJIIZILJ;
                            long j = c1728100uxh2.LIZLLL;
                            long j2 = c1728100uxh2.LIZJ;
                            if (j >= j2) {
                                imPerfDataLJIJ.LIZ.put("fragment_commit_2_on_create_duration", String.valueOf(j - j2));
                            }
                        }
                    }
                    if (((Boolean) IMEnterChatRecordThreadPoolSetting.LIZIZ.getValue()).booleanValue()) {
                        ImPerfMonitor.LJIL(imPerfDataLJIJ.LIZIZ, 1);
                    }
                }
                SessionInfo.Companion.getClass();
                SessionInfo.enterChatCount++;
                String conversationId2 = getSessionInfo().getConversationId();
                Map<String, WeakReference<RipsChatRoomFragment>> map = q;
                Reference reference = (Reference) ((LinkedHashMap) map).get(conversationId2);
                if (reference != null && (ripsChatRoomFragment = (RipsChatRoomFragment) reference.get()) != null) {
                    ripsChatRoomFragment.w(false);
                    Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                    ActionbarMobHelper.LIZIZ = ActionbarMobHelper.LIZ.remove(conversationId2);
                    C1731680v3T.LIZJ = C1731680v3T.LIZIZ.remove(conversationId2);
                    C1719980ukb.LIZJ = C1719980ukb.LIZIZ.remove(conversationId2);
                    FeaturePanelDataManager featurePanelDataManager = FeaturePanelDataManager.LIZ;
                    FeaturePanelDataManager.LIZJ = FeaturePanelDataManager.LIZIZ.remove(conversationId2);
                    PlatformAbility.LIZIZ.getBullet().LIZJ(conversationId2);
                    map.remove(conversationId2);
                    C1866710yZG.LJFF("chat_room_multi_instance", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("exist_same_chat_room", "true")));
                }
                map.put(getSessionInfo().getConversationId(), new WeakReference<>(this));
                C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
                C531960Kmt.LIZ.LIZLLL(getSessionInfo().getConversationId());
                ImTask.callInBackground("RipsChatRoomFragment_onCreate", new ACallableS421S0100000_34(this, 32));
                C1728090uxg.LJIIIIZZ = System.currentTimeMillis();
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getCamera().LJIIJ();
                platformAbility.getAwemeMain().U0();
                C1737750vDG.LJI = true;
                String conversationId3 = getSessionInfo().getConversationId();
                Intrinsics.checkNotNullParameter(conversationId3, "conversationId");
                ImPerfMonitor.LJIJ(conversationId3);
                ImPerfMonitor.LJIJ(conversationId3).LIZIZ.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(hashCode());
                sb2.append("");
                ImPerfMonitor.LJIIJ(StringBuilderCache.release(sb2), getSessionInfo().getConversationId());
                ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis, "RipsChatRoomFragment_onCreate", getSessionInfo().getConversationId());
                Lazy lazy = ChatFragmentCreateLogSetting.LIZIZ;
                if (((C960160az5) lazy.getValue()).LIZIZ()) {
                    final SessionInfo sessionInfo2 = getSessionInfo();
                    C1728020uxZ.LIZ++;
                    if (((C960160az5) lazy.getValue()).LIZJ()) {
                        C1728020uxZ.LIZ(true, sessionInfo2);
                    }
                    RunnableC1728040uxb runnableC1728040uxb = C1728020uxZ.LIZIZ;
                    if (runnableC1728040uxb != null) {
                        ThreadUtils.LIZ(runnableC1728040uxb);
                    }
                    ?? r2 = new Runnable() { // from class: X.0uxb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1728020uxZ.LIZ(false, sessionInfo2);
                        }
                    };
                    C1728020uxZ.LIZIZ = r2;
                    ThreadUtils.LIZJ(((C960160az5) lazy.getValue()).LIZ(), r2);
                }
                EventBusWrapper.post(new C1728060uxd(getSessionInfo().getConversationId()));
                if (platformAbility.getBizSessionLegou().LJIILL()) {
                    BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b17614", sessionInfo.getBtmSourceToken());
                } else {
                    BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b17614", (String) null);
                }
                InterfaceC1728050uxc architecture = platformAbility.getArchitecture();
                String simpleName = getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                architecture.LIZ(simpleName);
                getSessionInfo().getMessageRelatedRecorder().onEnter(getSessionInfo().getConversationId());
                return;
            }
        }
        this.g = true;
        UIUtils.displayToast(getContext(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113ebf));
        requireActivity().finish();
    }

    @Override // X.InterfaceC1727880uxL
    public final void jO(boolean z, boolean z2) {
        this.h = z2;
        if (getSessionInfo().getLoadingByFragmentInFullScreen()) {
            JV(z);
        } else {
            w(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Long targetMsgId;
        Conversation conversationLJII;
        Message lastMessage;
        String uid;
        ImThreadPoolExecutor imThreadPoolExecutorLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String conversationId = getSessionInfo().getConversationId();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (conversationId != null) {
            ImPerfMonitor.ImPerfData imPerfDataLJIJ = ImPerfMonitor.LJIJ(conversationId);
            C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
            if (c1737730vDE.LIZJ > 0) {
                C1728100uxh c1728100uxh = c1737730vDE.LJIIZILJ;
                if (c1728100uxh.LJFF == 0) {
                    c1728100uxh.LJFF = jCurrentTimeMillis2;
                    long j = c1728100uxh.LJ;
                    if (jCurrentTimeMillis2 >= j) {
                        imPerfDataLJIJ.LIZ.put("fragment_on_create_view_2_on_view_created_duration", String.valueOf(jCurrentTimeMillis2 - j));
                    }
                }
            }
        }
        super.onViewCreated(view, bundle);
        IMLog.i("RipsChatRoomFragment", "RipsChatRoomFragment onViewCreated");
        C1727210uwG.LIZJ(getContext(), getWindow());
        if (!this.g) {
            ripsSetup();
            RipsDslKt.scopedData(this, null, new ALambdaS918S0100000_34(this, 653));
            RipsDslKt.scopedData(this, null, new ALambdaS918S0100000_34(this, 654));
            RipsDslKt.scopedData(this, null, new ALambdaS918S0100000_34(this, 655));
            RipsDslKt.scopedData(this, null, new ALambdaS918S0100000_34(this, 656));
            RipsDslKt.scopedData(this, null, new ALambdaS918S0100000_34(this, 657));
            C1727070uw2.LIZ(this, "message_resolve", this.l);
            RipsDslKt.scopedData(this, null, new ALambdaS918S0100000_34(view, 658));
            RipsDslKt.attach(this, null, new ALambdaS865S0100000_34(this, 601));
            if (!C1710880uVv.LIZIZ()) {
                C1712500uYX c1712500uYX = C1712500uYX.LIZIZ;
                String cid = getSessionInfo().getConversationId();
                c1712500uYX.getClass();
                Intrinsics.checkNotNullParameter(cid, "cid");
                List<Message> list = (List) ((LinkedHashMap) C1712500uYX.LIZJ).get(cid);
                if (list != null) {
                    for (final Message message : list) {
                        if (ImEnterChatThreadPriorityOptExp.getIS_OPEN()) {
                            ImThreadManager imThreadManager = ImThreadManager.LIZ;
                            imThreadPoolExecutorLIZ = ImThreadManager.LIZJ();
                        } else {
                            imThreadPoolExecutorLIZ = ImThreadManager.LIZ();
                        }
                        imThreadPoolExecutorLIZ.submit(new Runnable() { // from class: X.0ua7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                CellInteract cellInteract;
                                boolean z;
                                C577040MdP c577040MdP;
                                try {
                                    SplitDataEx<?> splitDataExLIZLLL = C1715240ucx.LIZ.LIZLLL(message);
                                    if ((splitDataExLIZLLL instanceof C577040MdP) && (c577040MdP = (C577040MdP) splitDataExLIZLLL) != null) {
                                        cellInteract = c577040MdP.LJFF;
                                    } else {
                                        cellInteract = null;
                                    }
                                    IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("cacheInteract stage2 -> ");
                                    if (cellInteract == null) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    sb.append(z);
                                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                                    if (C1710800uVn.LIZ()) {
                                        if (cellInteract != null) {
                                            cellInteract.LJIL();
                                        }
                                    } else if (cellInteract != null) {
                                        cellInteract.LJIJJLI();
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.pre1.loa.CellInteractPreloader$onViewCreated$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    StackTraceElement[] stackTrace = e.getStackTrace();
                                    Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                                    for (StackTraceElement stackTraceElement : stackTrace) {
                                        IMModuleTag iMModuleTag2 = ImPreloadHelper.LIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("cacheInteract error -> ");
                                        sb2.append(stackTraceElement);
                                        IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                                    }
                                }
                                C1728090uxg.LIZLLL = System.currentTimeMillis();
                            }
                        });
                    }
                }
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_j_res_0x7f0a920d);
            textView.setVisibility(8);
            StringBuilder sb = new StringBuilder("rips3.0-cell");
            if (getSessionInfo().isEnteredFromEnterChatParamsRefactor()) {
                sb.append("-enterChatV2");
            }
            textView.setText(sb.toString());
            EventBusWrapper.post(new C1728080uxf(getSessionInfo().getConversationId()));
        }
        if (getSessionInfo() instanceof SingleSessionInfo) {
            SessionInfo sessionInfo = getSessionInfo();
            Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
            IMUser fromUser = ((SingleSessionInfo) sessionInfo).getFromUser();
            if (fromUser != null && (uid = fromUser.getUid()) != null) {
                PageFinder pageFinderVia = PageFinder.via((Fragment) this);
                BcmParams bcmParams = new BcmParams();
                bcmParams.put("to_user_id", uid);
                BcmSDK.setPageParams(pageFinderVia, "page_show", bcmParams);
            }
        }
        if (getSessionInfo() != null && getSessionInfo().getEnterFrom() == 34 && bundle == null && (targetMsgId = getSessionInfo().getTargetMsgId()) != null && targetMsgId.longValue() != 0 && (conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId())) != null && (lastMessage = conversationLJII.getLastMessage()) != null && targetMsgId.longValue() == lastMessage.getMsgId()) {
            IMLog.LIZIZ("StoryChangeEnterAction", "hit the condition ");
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(lastMessage);
            Bundle bundle2 = new Bundle();
            bundle2.putString("enter_method", "chat_cell_show");
            bundle2.putString("enter_from", "chat_cell_show");
            C1732450v4i c1732450v4i = new C1732450v4i();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(lastMessage.getIndex());
            C1732430v4g.LJFF(view, lastMessage, StringBuilderCache.release(sb2), true, null, getSessionInfo(), arrayListArrayListOf, bundle2, true, false, c1732450v4i);
        }
        final String afterActionSchema = getSessionInfo().getAfterActionSchema();
        if (afterActionSchema != null && afterActionSchema.length() != 0) {
            getSessionInfo().setAfterActionSchema(null);
            View view2 = getView();
            if (view2 != null) {
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0csF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1726060uuP.LIZJ(afterActionSchema, null, "smart_router");
                    }
                });
            }
        }
        ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis, "RipsChatRoomFragment_onViewCreated", getSessionInfo().getConversationId());
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ImPerfMonitor.LIZLLL(jCurrentTimeMillis, getSessionInfo().getConversationId());
        IMLog.i("RipsChatRoomFragment", "RipsChatRoomFragment onCreateView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1711, viewGroup, false);
        ImPerfMonitor.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis, "RipsChatRoomFragment_onCreateView", getSessionInfo().getConversationId());
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ed  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r23, int r24, android.content.Intent r25) {
        /*
            Method dump skipped, instructions count: 1036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // X.InterfaceC1721500un3
    public final <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindInternal(T t2, int i, Class<T> cls, Class<L> cls2, Class<S> cls3) {
        C1728470uyI.LIZ(this, t2, i, cls, cls2, cls3);
    }
}
