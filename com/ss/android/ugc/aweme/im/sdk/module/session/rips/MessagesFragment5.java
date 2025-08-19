package com.ss.android.ugc.aweme.im.sdk.module.session.rips;

import X.AbstractC1864240yVH;
import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C1149740fur;
import X.C1149760fut;
import X.C1714680uc3;
import X.C1720520ulT;
import X.C1728470uyI;
import X.C1737790vDK;
import X.C1738320vEB;
import X.C1754270vdu;
import X.C1844970y0C;
import X.C1847050y3Y;
import X.C1854520yFb;
import X.C1863310yTm;
import X.C1864250yVI;
import X.C1865870yXu;
import X.C1865900yXx;
import X.C1865930yY0;
import X.C1865950yY2;
import X.C1865970yY4;
import X.C1866000yY7;
import X.C1866270yYY;
import X.C1866680yZD;
import X.C1E64;
import X.InterfaceC1721500un3;
import X.InterfaceC1728110uxi;
import X.InterfaceC1866060yYD;
import X.InterfaceC1866130yYK;
import X.InterfaceC1866310yYc;
import X.RunnableC1864260yVJ;
import X.RunnableC788370UpU;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.viewpager.IBtmFragment;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.ImRipsInflaterProvider2;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.RipsLoggerImpl;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.ExpireDIPreloadRepository;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.popview.MessagePopViewTrigger;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.APDouyinTarget;
import com.ss.aweme.paas.IAwemePaasTarget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class MessagesFragment5 extends C1865950yY2 implements InterfaceC1866060yYD, C1E64, FragmentCompactApi, IBtmFragment, InterfaceC1721500un3 {
    public static final /* synthetic */ int s = 0;
    public View e;
    public EnterMessageListActivityParams k;
    public String l;
    public boolean n;
    public final List<InterfaceC1866130yYK> o;
    public int p;
    public final MutableLiveData<C1866270yYY> q;
    public final Lazy r;
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 559));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(134));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10750m = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 573));

    @Override // X.C1865950yY2, X.AbstractC1866010yY8
    public final String CV() {
        return "secondary_message_list";
    }

    @Override // X.InterfaceC1866060yYD
    public final void Ow() {
    }

    @Override // X.InterfaceC1866060yYD
    public final void WC(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final String getRealTag() {
        return "message_fragment5_real";
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/module/session/rips/MessagesFragment5";
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MessagesFragment5";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final boolean isInPadMode() {
        return false;
    }

    @Override // X.InterfaceC1866060yYD
    public final void lI() {
    }

    @Override // X.InterfaceC1866060yYD
    public final void lg(String messageTabName) {
        Intrinsics.checkNotNullParameter(messageTabName, "messageTabName");
    }

    @Override // X.InterfaceC1866060yYD
    public final void pn() {
    }

    @Override // X.InterfaceC1866060yYD
    public final void rP() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final void registerPadOrientationChange(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final void unregisterPadOrientationChange(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.android.btm.api.viewpager.IBtmFragment
    public final Boolean disableUserVisibleHint() {
        return Boolean.TRUE;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final LiveData getActivityResultEvent() {
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final LiveData getHiddenChangedLiveData() {
        return this.f;
    }

    @Override // X.InterfaceC1721500un3
    public final RipsScene getScene() {
        return RipsScene.SessionList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final LiveData getVisibleChangedLiveData() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final boolean hiddenByChatRoomFragment() {
        return this.n;
    }

    public static final class PreloadHandler extends AbstractC1864240yVH {
        public static final PreloadHandler LJ = new PreloadHandler();

        public PreloadHandler() {
            super("MessagesFragment5");
        }

        @Override // X.AbstractC1864240yVH
        public final void LIZLLL(Context activity) {
            C1865870yXu preloader = C1865870yXu.LIZ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(preloader, "preloader");
            PlatformAbility.LIZIZ.getPerfOpt().LJJIFFI();
            int i = MessagesFragment5.s;
            C1865870yXu.LIZIZ(R.layout.__res_0x7f0d1bfd, activity, 1, "secondary_notice_page");
        }

        @Override // X.AbstractC1864240yVH
        public final void LIZJ(Context activity, RunnableC788370UpU taskCollector) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(taskCollector, "taskCollector");
            taskCollector.LIZ(new ALambdaS867S0100000_36(activity, 555));
        }

        @Override // X.AbstractC1864240yVH
        public final void LJ(Context activity, RunnableC1864260yVJ diCollector) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(diCollector, "diCollector");
            AFLambdaS334S0000000_36 aFLambdaS334S0000000_36 = AFLambdaS334S0000000_36.get$arr$(571);
            ((ArrayList) diCollector.b).add(new C1865900yXx(String.class, "familiar_config_content", aFLambdaS334S0000000_36));
            AFLambdaS334S0000000_36 aFLambdaS334S0000000_362 = AFLambdaS334S0000000_36.get$arr$(572);
            ((ArrayList) diCollector.b).add(new C1865900yXx(Boolean.class, "is_im_reduction", aFLambdaS334S0000000_362));
            AFLambdaS334S0000000_36 aFLambdaS334S0000000_363 = AFLambdaS334S0000000_36.get$arr$(573);
            ((ArrayList) diCollector.b).add(new C1865900yXx(Boolean.class, "can_show_old_push_guide", aFLambdaS334S0000000_363));
            AFLambdaS334S0000000_36 aFLambdaS334S0000000_364 = AFLambdaS334S0000000_36.get$arr$(574);
            ((ArrayList) diCollector.b).add(new ExpireDIPreloadRepository(InterfaceC1866310yYc.class, aFLambdaS334S0000000_364));
        }
    }

    @Override // X.AbstractC1866010yY8
    public final boolean BV() {
        return IMModifyConLifeExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final View getRootView() {
        return requireView();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi
    public final boolean getUserVisibleHintCompat() {
        return super.getUserVisibleHintCompat();
    }

    static {
        BtmSDK.INSTANCE.registerPageClass(MessagesFragment5.class, "a1128.b4809", true, true);
        C1737790vDK.LIZ.LIZ();
    }

    @Override // X.InterfaceC1721500un3
    public final InterfaceC1728110uxi getRipsContext() {
        return (InterfaceC1728110uxi) this.j.getValue();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 561), false);
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 564), false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 568), false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 569), false);
    }

    @Override // X.C1E64
    public final FragmentActivity provideActivity() {
        return (FragmentActivity) this.r.getValue();
    }

    @Override // X.C1E64
    public final Application provideApplication() {
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return application;
    }

    @Override // X.C1E64
    public final Context provideApplicationContext() {
        Context applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    @Override // X.C1E64
    public final Context provideContext() {
        return (Context) this.r.getValue();
    }

    @Override // X.C1E64
    public final boolean enableContextProvider() {
        boolean zLIZ = C1847050y3Y.LIZ();
        if (!zLIZ) {
            List<Integer> list = ZoomUtils.LIZ;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ZoomUtils.LJIIL(fragmentActivityRequireActivity);
        }
        return zLIZ;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Iterator it = ((ArrayList) this.o).iterator();
        while (it.hasNext()) {
            ((InterfaceC1866130yYK) it.next()).unbind();
        }
        C1149760fut.LIZ = false;
    }

    public final void IV() {
        Iterator it = ((ArrayList) this.o).iterator();
        while (it.hasNext()) {
            InterfaceC1866130yYK interfaceC1866130yYK = (InterfaceC1866130yYK) it.next();
            View viewRequireView = requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
            if (!interfaceC1866130yYK.LIZJ(viewRequireView, this)) {
                int i = this.p + 1;
                this.p = i;
                if (i < 2) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "MessagesFragment5_bindPullDownController");
                    transmitHandler.post(new Runnable() { // from class: X.0yYF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.IV();
                        }
                    });
                } else if (i == 3) {
                    C1149740fur.LIZ(1, "handle_pull_down_view", new ALambdaS867S0100000_36(this, 557));
                }
            }
        }
    }

    public final void JV() {
        Context contextRequireContext;
        IMLog.i("MessagesFragment5 onResume start");
        RipsLoggerImpl.LJI = RipsLoggerImpl.Scene.SessionList;
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        if (enableContextProvider()) {
            contextRequireContext = (Context) this.r.getValue();
        } else {
            contextRequireContext = requireContext();
            Intrinsics.checkNotNull(contextRequireContext);
        }
        iChatRoomServiceLIZIZ.LJJIIJZLJL(contextRequireContext);
        C1854520yFb.LIZ(new ALambdaS867S0100000_36(this, 565), true);
        C1854520yFb.LIZ(new ALambdaS867S0100000_36(this, 566), false);
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 567), false);
        IMLog.i("MessagesFragment5 onResume end");
    }

    public MessagesFragment5() {
        IAwemePaasTarget iAwemePaasTargetLIZIZ;
        ArrayList arrayList = new ArrayList();
        if (!ABImGlobalPlaneExp.LIZ()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAwemePaasTarget.class, false);
            if (serviceFromMap != null) {
                iAwemePaasTargetLIZIZ = (IAwemePaasTarget) serviceFromMap;
            } else {
                iAwemePaasTargetLIZIZ = APDouyinTarget.LIZIZ();
            }
            iAwemePaasTargetLIZIZ.LIZ();
            C1866680yZD c1866680yZDLIZ = PlatformAbility.LIZIZ.getPullExtend().LIZ();
            if (c1866680yZDLIZ != null) {
                Intrinsics.checkNotNull(c1866680yZDLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.module.session.rips.specact.IPullExtendController");
                arrayList.add(c1866680yZDLIZ);
            }
        }
        this.o = arrayList;
        this.q = new MutableLiveData<>();
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 556));
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        EventBusWrapper.unregister(this);
        MessageListPerfMonitor.LJIILL(this, false);
        List<AbstractC1864240yVH> list = C1864250yVI.LIZ;
        IMLog.i("reset");
        for (AbstractC1864240yVH abstractC1864240yVH : C1864250yVI.LIZ) {
            abstractC1864240yVH.LIZLLL = false;
            ((ArrayList) abstractC1864240yVH.LIZ.b).clear();
            ((ArrayList) abstractC1864240yVH.LIZIZ.b).clear();
        }
        ((LinkedHashMap) C1865870yXu.LIZIZ).clear();
        C1865870yXu.LIZJ = false;
        RipsLoggerImpl.LJI = null;
        getViewModelStore().clear();
        BaseSessionListLogic.Companion.getClass();
        SessionListUserActiveViewModel sessionListUserActiveViewModel = BaseSessionListLogic.userActiveVM;
        if (sessionListUserActiveViewModel != null) {
            sessionListUserActiveViewModel.Yk1();
        }
        BaseSessionListLogic.userActiveVM = null;
        View view = this.e;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ((ArrayList) this.o).clear();
        C1754270vdu.LIZIZ().LLILZIL();
        this.p = 0;
        SessionPageEventUtils.LIZ.clear();
        C1844970y0C.n.clear();
    }

    @Override // X.InterfaceC1866060yYD
    public final void HA(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Subscribe
    public final void onEvent(C1738320vEB fullChatRoomEvent) {
        Intrinsics.checkNotNullParameter(fullChatRoomEvent, "fullChatRoomEvent");
        C1854520yFb.LIZIZ(new ALambdaS561S0200000_36(fullChatRoomEvent, this, 106), false);
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!this.n) {
            this.f.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        IMLog.i("MessagesFragment5 onCreate start");
        MessageListPerfMonitor.LJIILL(this, true);
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        IMLog.i("MessagesFragment5 onCreate end");
        EnterMessageListActivityParams enterMessageListActivityParamsLIZJ = PlatformAbility.LIZIZ.getGlobalPlane().LIZJ(getActivity());
        if ((enterMessageListActivityParamsLIZJ instanceof EnterMessageListActivityParams) && enterMessageListActivityParamsLIZJ != null) {
            this.k = enterMessageListActivityParamsLIZJ;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1714680uc3 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, "event_send_success")) {
            this.l = event.LIZIZ;
            C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 560), true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final LayoutInflater onGetLayoutInflater(Bundle bundle) {
        Context context = getContext();
        if (context != null && DefaultFlavorService.LIZIZ().LJJJJI(context) && C1754270vdu.LIZ().getProxy().getMainTheme() > 0) {
            IMLog.i("MessagesFragment2 protectSessionInflate");
            context.setTheme(C1754270vdu.LIZ().getProxy().getMainTheme());
            LayoutInflater layoutInflaterCloneInContext = super.onGetLayoutInflater(bundle).cloneInContext(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
            return layoutInflaterCloneInContext;
        }
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterOnGetLayoutInflater, "onGetLayoutInflater(...)");
        return layoutInflaterOnGetLayoutInflater;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1865970yY4 c1865970yY4;
        C1865970yY4 c1865970yY42;
        C1865970yY4 c1865970yY43;
        String enterFrom;
        C1865970yY4 c1865970yY44;
        LifecycleRegistry lifecycleRegistry;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageFragment5.onViewCreated");
        sb.append(hashCode());
        NoticeSessionUtilsKt.LJI(StringBuilderCache.release(sb));
        getRipsContext().clean();
        InterfaceC1728110uxi ripsContext = getRipsContext();
        InterfaceC1728110uxi ripsContext2 = getRipsContext();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ripsContext.LIZJ(new ImRipsInflaterProvider2(contextRequireContext, ripsContext2));
        List<AbstractC1864240yVH> list = C1864250yVI.LIZ;
        C1865930yY0 c1865930yY0 = (C1865930yY0) this.h.getValue();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (c1865930yY0 != null) {
            c1865970yY4 = c1865930yY0.LIZJ;
        } else {
            c1865970yY4 = null;
        }
        C1864250yVI.LIZ(this, c1865970yY4);
        C1865930yY0 c1865930yY02 = (C1865930yY0) this.h.getValue();
        if (c1865930yY02 != null) {
            c1865970yY42 = c1865930yY02.LIZJ;
        } else {
            c1865970yY42 = null;
        }
        RipsDslKt.scopedData(this, c1865970yY42, new ALambdaS920S0100000_36(this, 282));
        C1865930yY0 c1865930yY03 = (C1865930yY0) this.h.getValue();
        if (c1865930yY03 != null) {
            c1865970yY43 = c1865930yY03.LIZJ;
        } else {
            c1865970yY43 = null;
        }
        RipsDslKt.attach(this, c1865970yY43, new ALambdaS867S0100000_36(this, 572));
        if (ABImGlobalPlaneExp.LIZ()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MessagesFragment5_onViewCreated");
            transmitHandler.post(new Runnable() { // from class: X.0yYG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.IV();
                }
            });
        } else {
            C1149740fur.LIZ(1, "handle_pull_down_view", new ALambdaS867S0100000_36(this, 570));
        }
        EnterMessageListActivityParams enterMessageListActivityParams = this.k;
        if (enterMessageListActivityParams != null) {
            enterFrom = enterMessageListActivityParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (C1863310yTm.LJFF(enterFrom)) {
            View view2 = this.e;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ouk)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff161616"));
            }
        } else {
            String str = C1720520ulT.LIZ;
            View view3 = this.e;
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ouk);
            }
            C1720520ulT.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        if (this.e != null) {
            Bundle bundle2 = new Bundle();
            PlatformAbility.LIZIZ.getRelation().LJJLI();
            bundle2.putBoolean("isColdBoot", false);
            MessagePopViewTrigger messagePopViewTrigger = MessagePopViewTrigger.LIZ;
            messagePopViewTrigger.getClass();
            PopViewManager.LJIIIIZZ(this, new String[]{C0LNW.LIZ(messagePopViewTrigger)}, new ALambdaS867S0100000_36(bundle2, 571));
            C112K c112k = C112J.LIZJ;
            View view4 = this.e;
            Intrinsics.checkNotNull(view4);
            Context context = view4.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            PopViewManager.LJIIJJI(C112K.LIZ(c112k, context, this), messagePopViewTrigger);
        }
        C1865930yY0 c1865930yY04 = (C1865930yY0) this.h.getValue();
        if (c1865930yY04 != null && (c1865970yY44 = c1865930yY04.LIZJ) != null && (lifecycleRegistry = c1865970yY44.a) != null) {
            lifecycleRegistry.addObserver(new C1866000yY7(this));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        this.q.setValue(new C1866270yYY(i, i2, intent));
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        IMLog.i("ImLog_Perf", "MessagesFragment5 onCreateView start");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return null;
        }
        PlatformAbility.LIZIZ.getPerfOpt().LJJIFFI();
        View viewLIZ = C1865870yXu.LIZ(activity, R.layout.__res_0x7f0d1bfd, "secondary_notice_page");
        this.e = viewLIZ;
        if (viewLIZ == null) {
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1bfd, viewGroup, false);
        }
        IMLog.i("ImLog_Perf", "MessagesFragment5 onCreateView end");
        return this.e;
    }

    @Override // X.InterfaceC1721500un3
    public final <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindInternal(T t2, int i, Class<T> cls, Class<L> cls2, Class<S> cls3) {
        C1728470uyI.LIZ(this, t2, i, cls, cls2, cls3);
    }
}
