package com.ss.android.ugc.aweme.im.sdk.module.session.rips;

import X.AbstractC1864240yVH;
import X.C0FF8;
import X.C0FQE;
import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C1181104cw;
import X.C1501300p3t;
import X.C1708080uRP;
import X.C1709920uUN;
import X.C1730050v0q;
import X.C1750490vXo;
import X.C1754050vdY;
import X.C1754210vdo;
import X.C1754270vdu;
import X.C1754610veS;
import X.C1831510xeU;
import X.C1833720xi3;
import X.C1847850y4q;
import X.C1849560y7b;
import X.C1855070yGU;
import X.C1856120yIB;
import X.C1856220yIL;
import X.C1859830yOA;
import X.C1860190yOk;
import X.C20437714rM;
import X.C20437814rN;
import X.C23641098a;
import X.C482901nc;
import X.C504980JkT;
import X.C504990JkU;
import X.C928630aAE;
import X.HandlerC1757670vjO;
import X.InterfaceC1856230yIM;
import X.RunnableC788370UpU;
import Y.ACallableS392S0100000_4;
import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMRecommendGroupConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.recommend.NormalGroupRecommendManager;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.live.IMSongGroupLiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListLiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMemoryMonitor;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.service.contact.IMUserWriteParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.popview.MessagePopViewTrigger;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message.widget.popview.control.NoticeFoldFrequencyControl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class SessionRootLogic extends NestedRipsLogic<C1708080uRP> implements PopupWindowCoordinator {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final Context context;
    public final FragmentActivity fragmentActivity;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public boolean mFirstEnter;
    public final Handler mHandler;
    public InterfaceC1856230yIM popupWindow;
    public final Function0<Unit> queryTopKFriendRunnable;

    public final boolean getMFirstEnter() {
        return this.mFirstEnter;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.PopupWindowCoordinator
    public InterfaceC1856230yIM getPopupWindow() {
        return this.popupWindow;
    }

    public static final class SessionRootLogicPreloader extends AbstractC1864240yVH {
        public static final SessionRootLogicPreloader LJ = new SessionRootLogicPreloader();

        public SessionRootLogicPreloader() {
            super("session_root_logic");
        }

        @Override // X.AbstractC1864240yVH
        public final void LIZJ(Context activity, RunnableC788370UpU taskCollector) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(taskCollector, "taskCollector");
            taskCollector.LIZ(AFLambdaS334S0000000_36.get$arr$(575));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onStop() {
        super.onStop();
        C1860190yOk.LIZ();
    }

    private final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SessionRootLogic.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void fetchConfigs() {
        final boolean z = this.mFirstEnter;
        Task.callInBackground(new ACallableS392S0100000_4(new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.SessionRootLogic$fetchConfigs$asyncTask$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                IMLog.i("ImLog_Perf", "SessionListFragment onResume async start");
                if (z) {
                    C1859830yOA.LJIIIIZZ().LJIIIZ();
                } else {
                    C482901nc.LIZIZ(AFLambdaS334S0000000_36.get$arr$(576));
                }
                C1730050v0q.LIZ().getClass();
                SDKManager sDKManager = SDKManager.a;
                String strLIZLLL = C20437814rN.LIZ().LIZLLL();
                long uid = SDKManager.o.getUid();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkSdkUidWithCurrentUid current is ");
                sb.append(strLIZLLL);
                sb.append(" uid in sdk is ");
                sb.append(uid);
                C1754610veS.LIZIZ("SDKManager", StringBuilderCache.release(sb));
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZLLL);
                if (longOrNull == null || uid != longOrNull.longValue()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sdk_uid", uid);
                    jSONObject.put("current_uid", strLIZLLL);
                    C20437714rM.LIZ.LJ("im_sdk_uid_not_match", jSONObject);
                }
                IMResourceManager iMResourceManager = IMResourceManager.LIZ;
                final boolean z2 = z;
                BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.SessionRootLogic$fetchConfigs$asyncTask$1.2
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return z2 ? 1 : 0;
                    }
                };
                iMResourceManager.getClass();
                IMResourceManager.LIZ(bDNetworkTagContextProviderAdapter, false, null, true);
                C1754270vdu.LIZIZ().LLIIJI();
                MessageConfManager.LJIIIZ(false, "SessionListFragment", null, null);
                MessageConfManager.LJIIIIZZ("SessionListFragment", false);
                C1833720xi3.LJIIIZ(false, "sessionList", null, null);
                IMLog.i("ImLog_Perf", "SessionListFragment onResume async end");
            }
        }, 32));
    }

    private final void queryTopKFriendData() {
        Handler handler = this.mHandler;
        final Function0<Unit> function0 = this.queryTopKFriendRunnable;
        QmiHandler.removeCallbacks2(handler, new Runnable(function0) { // from class: X.04cx
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(function0, "function");
                this.a = function0;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
        Handler handler2 = this.mHandler;
        final Function0<Unit> function02 = this.queryTopKFriendRunnable;
        handler2.postDelayed(new Runnable(function02) { // from class: X.04cx
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(function02, "function");
                this.a = function02;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        }, 5000L);
    }

    public final void tryRegisterIMJsRuntime() {
        if (!C1859830yOA.LJIIIIZZ().b) {
            return;
        }
        PlatformAbility.LIZIZ.getHunter().LJIIIIZZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.PopupWindowCoordinator
    public void close() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close window: ");
        sb.append(getPopupWindow());
        IMLog.i(StringBuilderCache.release(sb));
        InterfaceC1856230yIM popupWindow = getPopupWindow();
        if (popupWindow != null) {
            popupWindow.close();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        HandlerC1757670vjO handlerC1757670vjO = C1856220yIL.LIZ;
        if (handlerC1757670vjO != null) {
            Intrinsics.checkNotNull(handlerC1757670vjO);
            QmiHandler.removeMessages2(handlerC1757670vjO, 220);
            C1856220yIL.LIZ = null;
        }
        if (C1856220yIL.LIZIZ != null) {
            C1856220yIL.LIZIZ = null;
        }
        if (C1501300p3t.LIZIZ != null) {
            C1501300p3t.LIZIZ = null;
        }
        if (C1501300p3t.LIZ != null) {
            C1501300p3t.LIZ = null;
        }
        ((LinkedHashMap) C1709920uUN.LIZ).clear();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        super.onPause();
        MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
        String tag = getFragmentCompactApi().getRealTag();
        Intrinsics.checkNotNullParameter(tag, "tag");
        C1754210vdo c1754210vdo = MessageListPerfMonitor.LIZIZ.get(MessageListPerfMonitor.LJIILIIL(tag));
        if (c1754210vdo != null) {
            c1754210vdo.LIZ();
        }
        ImMemoryMonitor.LIZJ = -1L;
        int i = IMSongGroupLiveViewModel.d;
        C504980JkT.LIZ(this.fragmentActivity).Yk1(false, false);
        PlatformAbility.LIZIZ.getPerfOpt().LIZLLL();
    }

    public final void triggerPopView() {
        LifecycleOwner owner = getOwner();
        MessagePopViewTrigger messagePopViewTrigger = MessagePopViewTrigger.LIZ;
        messagePopViewTrigger.getClass();
        PopViewManager.LJIIIIZZ(owner, new String[]{C0LNW.LIZ(messagePopViewTrigger)}, AFLambdaS334S0000000_36.get$arr$(578));
        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, this.context, getOwner()), messagePopViewTrigger);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        IMLog.i("ImLog_Perf", "SessionListFragment onCreate start");
        C1754270vdu.LIZ().LIZJ();
        SessionListUserActiveViewModel sessionListUserActiveViewModelLIZ = C504990JkU.LIZ(this.fragmentActivity);
        LifecycleOwner lifecycleOwner = getOwner();
        sessionListUserActiveViewModelLIZ.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        sessionListUserActiveViewModelLIZ.i = true;
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        UserActiveStatusManager.LJJIIJ(UserActiveFetchScene.SESSION_HEARTBEAT.getValue(), sessionListUserActiveViewModelLIZ);
        lifecycleOwner.getLifecycle().addObserver(sessionListUserActiveViewModelLIZ);
        sessionListUserActiveViewModelLIZ.f = true;
        sessionListUserActiveViewModelLIZ.c = false;
        FragmentActivity fragmentActivity = this.fragmentActivity;
        Intrinsics.checkNotNull(fragmentActivity);
        RipsSessionListLiveViewModel ripsSessionListLiveViewModel = (RipsSessionListLiveViewModel) ViewModelProviders.of(fragmentActivity).get(RipsSessionListLiveViewModel.class);
        LifecycleOwner lifecycleOwner2 = getOwner();
        ripsSessionListLiveViewModel.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner2, "lifecycleOwner");
        lifecycleOwner2.getLifecycle().addObserver(ripsSessionListLiveViewModel);
        ripsSessionListLiveViewModel.onSessionListFragmentCreate();
        LiveData<Boolean> hiddenChangedLiveData = getFragmentCompactApi().getHiddenChangedLiveData();
        if (hiddenChangedLiveData != null) {
            hiddenChangedLiveData.observe(getOwner(), new C1181104cw(new ALambdaS509S0200000_36(sessionListUserActiveViewModelLIZ, this, 45)));
        }
        AFLambdaS332S0000000_34 task = AFLambdaS332S0000000_34.get$arr$(664);
        Intrinsics.checkNotNullParameter(task, "task");
        Task.callInBackground(new ACallableS392S0100000_4(task, 33));
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModelYk1 = RipsSessionListMsgReadStateViewModel.Yk1(this.fragmentActivity);
        LifecycleOwner owner = getOwner();
        ripsSessionListMsgReadStateViewModelYk1.getClass();
        owner.getLifecycle().addObserver(ripsSessionListMsgReadStateViewModelYk1);
        EventBusWrapper.register(this);
        IMLog.i("ImLog_Perf", "SessionListFragment onCreate end");
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        Boolean value;
        super.onResume();
        fetchConfigs();
        if (this.mFirstEnter) {
            NoticeFoldFrequencyControl noticeFoldFrequencyControl = NoticeFoldFrequencyControl.LIZIZ;
            NoticeFoldFrequencyControl.Companion.LIZ(this.context);
            if (EnterpriseModeManager.LIZLLL() && (value = EnterpriseModeManager.LIZ.getValue()) != null) {
                EnterpriseModeManager.LJIIIIZZ(value.booleanValue());
            }
            NormalGroupRecommendManager normalGroupRecommendManager = NormalGroupRecommendManager.LIZ;
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            normalGroupRecommendManager.getClass();
            if (NormalGroupRecommendManager.LJI() && IMRecommendGroupConfigSetting.LIZ()) {
                NormalGroupRecommendManager.LIZJ();
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ, "get(...)");
                c1754050vdYLJ.LIZ.storeLong("IM_RECOMMEND_GROUP_API_LAST_FETCH_TIME", System.currentTimeMillis());
                String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.group.recommend.NormalGroupRecommendManager$fetchRecommendsReal$requestTag$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                }).second;
                IMLog2.LJIIJ(IMModuleTag.RECOMMEND_GROUP_CELL, "call fetchRecommendsReal", null);
                C1831510xeU.LIZJ(C1750490vXo.LIZ.getGroupNormalRecommend(str), new ApiObserver<GetGroupNormalRecommendResponse>(lifecycleOwner) { // from class: X.0y1G
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final void LIZJ(GetGroupNormalRecommendResponse getGroupNormalRecommendResponse) {
                        ?? remoteIds;
                        List<GetGroupNormalRecommendResponse.RecommendNormalGroupStruct> listLJJLIIIJLJLI;
                        GetGroupNormalRecommendResponse getGroupNormalRecommendResponse2 = getGroupNormalRecommendResponse;
                        if (getGroupNormalRecommendResponse2 != null && getGroupNormalRecommendResponse2.status_code == 0) {
                            IMLog2.LIZJ(IMModuleTag.RECOMMEND_GROUP_CELL, "call fetchRecommendsReal success");
                            NormalGroupRecommendManager normalGroupRecommendManager2 = NormalGroupRecommendManager.LIZ;
                            List<GetGroupNormalRecommendResponse.RecommendNormalGroupStruct> listLJJLIIIJLJLI2 = getGroupNormalRecommendResponse2.LJJLIIIJLJLI();
                            if (listLJJLIIIJLJLI2 != null) {
                                remoteIds = new ArrayList();
                                Iterator it = listLJJLIIIJLJLI2.iterator();
                                while (it.hasNext()) {
                                    String uniqueIdentifier = ((GetGroupNormalRecommendResponse.RecommendNormalGroupStruct) it.next()).getUniqueIdentifier();
                                    if (uniqueIdentifier != null) {
                                        remoteIds.add(uniqueIdentifier);
                                    }
                                }
                            } else {
                                remoteIds = CollectionsKt__CollectionsKt.emptyList();
                            }
                            normalGroupRecommendManager2.getClass();
                            Intrinsics.checkNotNullParameter(remoteIds, "remoteIds");
                            GetGroupNormalRecommendResponse getGroupNormalRecommendResponse3 = (GetGroupNormalRecommendResponse) NormalGroupRecommendManager.LIZIZ().getValue();
                            if (getGroupNormalRecommendResponse3 != null && (listLJJLIIIJLJLI = getGroupNormalRecommendResponse3.LJJLIIIJLJLI()) != null) {
                                ArrayList arrayList = new ArrayList();
                                Iterator it2 = listLJJLIIIJLJLI.iterator();
                                while (it2.hasNext()) {
                                    String uniqueIdentifier2 = ((GetGroupNormalRecommendResponse.RecommendNormalGroupStruct) it2.next()).getUniqueIdentifier();
                                    if (!CollectionsKt___CollectionsKt.contains(remoteIds, uniqueIdentifier2) && uniqueIdentifier2 != null) {
                                        arrayList.add(uniqueIdentifier2);
                                    }
                                }
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    String str2 = (String) it3.next();
                                    NormalGroupRecommendManager.LIZ.getClass();
                                    NormalGroupRecommendManager.LIZ(str2);
                                }
                            }
                            getGroupNormalRecommendResponse2.b = false;
                            NormalGroupRecommendManager.LIZ.getClass();
                            NormalGroupRecommendManager.LIZIZ().setValue(getGroupNormalRecommendResponse2);
                        }
                    }
                }, null);
            }
            if (IncentiveChatEntranceSetting.LIZJ()) {
                C1855070yGU.LIZIZ.LJIIIIZZ().LJIJJ("SessionRootLogic-onResume", false, null);
            }
        }
        int i = IMSongGroupLiveViewModel.d;
        C504980JkT.LIZ(this.fragmentActivity).Yk1(true, this.mFirstEnter);
        queryTopKFriendData();
        IMLog.i("ImLog_Perf", "SessionListFragment onResume end");
        PlatformAbility.LIZIZ.getPerfOpt().LIZJ();
        this.mFirstEnter = false;
    }

    public final void setMFirstEnter(boolean z) {
        this.mFirstEnter = z;
    }

    public void setPopupWindow(InterfaceC1856230yIM interfaceC1856230yIM) {
        this.popupWindow = interfaceC1856230yIM;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.PopupWindowCoordinator
    public void onShow(InterfaceC1856230yIM popupWindow) {
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show window: ");
        sb.append(popupWindow);
        sb.append(", close: ");
        sb.append(getPopupWindow());
        IMLog.i(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(getPopupWindow(), popupWindow)) {
            return;
        }
        InterfaceC1856230yIM popupWindow2 = getPopupWindow();
        if (popupWindow2 != null) {
            popupWindow2.close();
        }
        setPopupWindow(popupWindow);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionRootLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SessionRootLogic_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.queryTopKFriendRunnable = AFLambdaS334S0000000_36.get$arr$(577);
        this.mFirstEnter = true;
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.fragmentActivity = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
        this.context = (Context) getInjectionAware().get(Context.class, null);
    }

    @Deprecated(message = "请勿新增发送ProfileFollowEvent", replaceWith = @ReplaceWith(expression = "IMUserRepository.updateUCIMUser", imports = {}))
    @Subscribe(priority = 1, threadMode = ThreadMode.MAIN)
    public void onUserFollowEvent(C928630aAE c928630aAE) {
        if (c928630aAE != null) {
            Object obj = c928630aAE.LIZIZ;
            if (obj instanceof User) {
                int i = c928630aAE.LIZ;
                IMUser iMUserFromUser = IMUser.Companion.fromUser((User) obj);
                iMUserFromUser.setFollowStatus(i);
                IMUser.Companion.LIZ(iMUserFromUser);
                IMContactAdaptDataLayer.LIZ.getClass();
                if (!IMContactAdaptDataLayer.LJIIJ()) {
                    List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(iMUserFromUser);
                    String strLIZ = C0FQE.LIZ();
                    strLIZ.toString();
                    IMUserRepository.LJJJJIZL("ProfileFollowEvent", strLIZ, null, null, listMutableListOf);
                    return;
                }
                IMUserRepository iMUserRepository = IMUserRepository.LIZ;
                C23641098a c23641098a = new C23641098a(CollectionsKt__CollectionsKt.mutableListOf(iMUserFromUser));
                IMUserWriteParam param = C1847850y4q.LIZ();
                Intrinsics.checkNotNullParameter(param, "param");
                c23641098a.LIZIZ = param;
                c23641098a.LIZJ = "ProfileFollowEvent";
                String strLIZ2 = C0FQE.LIZ();
                strLIZ2.toString();
                c23641098a.LIZLLL = strLIZ2;
                C1849560y7b c1849560y7bLIZ = c23641098a.LIZ();
                iMUserRepository.getClass();
                IMUserRepository.LJJJJI(c1849560y7bLIZ);
                if (!IMContactAdaptDataLayer.LJIIIIZZ()) {
                    return;
                }
                List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(iMUserFromUser);
                String strLIZ3 = C0FQE.LIZ();
                strLIZ3.toString();
                IMUserRepository.LJJJJIZL("ProfileFollowEvent", strLIZ3, null, null, listMutableListOf2);
            }
        }
    }

    @Deprecated(message = "请勿新增发送IMUser.UpdateIMUserInfoEvent", replaceWith = @ReplaceWith(expression = "IMUserRepository.updateUCIMUser", imports = {}))
    @Subscribe(priority = 1, threadMode = ThreadMode.MAIN)
    public void onUserFollowEvent(C1856120yIB c1856120yIB) {
        if (c1856120yIB != null && c1856120yIB.LIZ != null && !c1856120yIB.LIZIZ) {
            IMContactAdaptDataLayer.LIZ.getClass();
            if (!IMContactAdaptDataLayer.LJIIJ()) {
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1856120yIB.LIZ);
                String strLIZ = C0FQE.LIZ();
                strLIZ.toString();
                IMUserRepository.LJJJJIZL("IMUser.UpdateIMUserInfoEvent", strLIZ, null, null, listMutableListOf);
                return;
            }
            IMUserRepository iMUserRepository = IMUserRepository.LIZ;
            C23641098a c23641098a = new C23641098a(CollectionsKt__CollectionsKt.mutableListOf(c1856120yIB.LIZ));
            IMUserWriteParam param = C1847850y4q.LIZ();
            Intrinsics.checkNotNullParameter(param, "param");
            c23641098a.LIZIZ = param;
            c23641098a.LIZJ = "IMUser.UpdateIMUserInfoEvent";
            String strLIZ2 = C0FQE.LIZ();
            strLIZ2.toString();
            c23641098a.LIZLLL = strLIZ2;
            C1849560y7b c1849560y7bLIZ = c23641098a.LIZ();
            iMUserRepository.getClass();
            IMUserRepository.LJJJJI(c1849560y7bLIZ);
            if (!IMContactAdaptDataLayer.LJIIIIZZ()) {
                return;
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = c1856120yIB.LIZ.getUid();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "IMUser-UpdateIMUserInfoEvent";
            userRequestParam.LJFF = true;
            IMUserRepository.LJIILJJIL(userRequestParam, AFLambdaS394S0000000_36.get$arr$(98));
        }
    }
}
