package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.AbstractC1859050yMu;
import X.C013Y;
import X.C01F0;
import X.C01G4;
import X.C0BM3;
import X.C0FTY;
import X.C0ISB;
import X.C1408230mdm;
import X.C1717280ugF;
import X.C1728760uyl;
import X.C1728810uyq;
import X.C1728870uyw;
import X.C1731460v37;
import X.C1737940vDZ;
import X.C1738670vEk;
import X.C1753790vd8;
import X.C1849320y7D;
import X.C1857080yJj;
import X.C1857630yKc;
import X.C1857660yKf;
import X.C1857940yL7;
import X.C1857970yLA;
import X.C1858870yMc;
import X.C1858880yMd;
import X.C1859830yOA;
import X.C1862340ySD;
import X.C1862350ySE;
import X.C1864190yVC;
import X.C1864650yVw;
import X.C1866710yZG;
import X.C20224513y4;
import X.C2248191CsI;
import X.C2248201CsJ;
import X.C2288808rD;
import X.C959050axI;
import X.InterfaceC1512505pI;
import X.InterfaceC1721500un3;
import X.InterfaceC1728110uxi;
import X.InterfaceC1728800uyp;
import X.InterfaceC1843410xxg;
import X.InterfaceC1857730yKm;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS123S0100000_36;
import Y.AContinuationS681S0100000_36;
import Y.AObserverS266S0100000_36;
import Y.ASListenerS23S0100000_34;
import Y.ASListenerS4S0101000_36;
import android.content.Context;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.concatadapter.ConcatAdapter;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMProtectSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.MsgTabShowSampleSetting;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessageTabEventObservableApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.recuser.RecUserManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.AppBarLayoutApi;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.im.fps.ImChatFpsReportUseNewExperiment;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.AFLambdaS491S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public class SessionListUI extends RipsUI<BaseSessionListLogic, SessionListState> implements LayoutManagerApi, SessionListUIApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1862350ySE Companion;
    public final ReadOnlyProperty appBarLayoutApi$delegate;
    public final Context context;
    public final List<RecyclerView.OnScrollListener> externalScrollListeners;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public boolean hasStopMonitor;
    public boolean isFirstInMsgTab;
    public RipsSessionListAdapter mAdapter;
    public LinearLayoutManager mLayoutManager;
    public RecyclerView mRecyclerView;
    public DmtStatusView mStatusView;
    public final ReadOnlyProperty messageTabClickObservableApi$delegate;
    public final ReadOnlyProperty multiTabPagerApi$delegate;
    public C1728810uyq preBindWrapper;
    public final Lazy recUserManager$delegate;
    public final RecyclerView.OnScrollListener scrollListener;
    public final Lazy sessionListFpsHelper$delegate;
    public final C959050axI uiConfig;

    public void injectAfterSessionItems(List<? extends InterfaceC1857730yKm> items) {
        Intrinsics.checkNotNullParameter(items, "items");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public String scopeName() {
        return null;
    }

    public final Context getContext() {
        return this.context;
    }

    public final RipsSessionListAdapter getMAdapter() {
        return this.mAdapter;
    }

    public final RecyclerView getMRecyclerView() {
        return this.mRecyclerView;
    }

    public final DmtStatusView getMStatusView() {
        return this.mStatusView;
    }

    public final C959050axI getUiConfig() {
        return this.uiConfig;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LayoutManagerApi, X.C15HW
    public int findFirstCompletelyVisibleItemPosition() {
        return this.mLayoutManager.findFirstCompletelyVisibleItemPosition();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LayoutManagerApi
    public int findLastCompletelyVisibleItemPosition() {
        return this.mLayoutManager.findLastCompletelyVisibleItemPosition();
    }

    private final AppBarLayoutApi getAppBarLayoutApi() {
        return (AppBarLayoutApi) this.appBarLayoutApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final MessageTabEventObservableApi getMessageTabClickObservableApi() {
        return (MessageTabEventObservableApi) this.messageTabClickObservableApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final C1737940vDZ getSessionListFpsHelper() {
        return (C1737940vDZ) this.sessionListFpsHelper$delegate.getValue();
    }

    public final MultiTabPagerApi getMultiTabPagerApi() {
        return (MultiTabPagerApi) this.multiTabPagerApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final RecUserManager getRecUserManager() {
        return (RecUserManager) this.recUserManager$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public SessionListState initialState() {
        return new SessionListState(CollectionsKt__CollectionsKt.emptyList(), 254);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        Companion.getClass();
        return R.layout.__res_0x7f0d1bf8;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onPause() {
        super.onPause();
        C1753790vd8.LJ(this.mRecyclerView, "session_list");
        RedPointReporter.a.getClass();
        if (Intrinsics.areEqual(C1864190yVC.LIZ, C1864650yVw.LIZ)) {
            RedPointReporter.h.set(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        if (this.isFirstInMsgTab) {
            logSessionData();
        }
        RedPointReporter.a.getClass();
        if (Intrinsics.areEqual(C1864190yVC.LIZ, C1864650yVw.LIZ)) {
            RedPointReporter.h.set(true);
        }
    }

    private final void delayCheckIsSdkDataError() {
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 595);
        if (!C1862340ySD.LIZ.getAndSet(true)) {
            Task.delay(15000L).continueWith(new AContinuationS681S0100000_36(aLambdaS867S0100000_36, 29));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUIApi
    public List<String> getSessionIdList() {
        if (Intrinsics.areEqual(C1864190yVC.LIZ, C1864650yVw.LIZ)) {
            List<InterfaceC1857730yKm> list = this.mAdapter.f10752O;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                String id = ((InterfaceC1857730yKm) it.next()).getId();
                if (id != null) {
                    arrayList.add(id);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void logChatCellScroll() {
        LinearLayoutManager linearLayoutManager = this.mLayoutManager;
        if (linearLayoutManager != null && this.mAdapter != null) {
            Intrinsics.checkNotNull(linearLayoutManager);
            int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            RipsSessionListAdapter ripsSessionListAdapter = this.mAdapter;
            Intrinsics.checkNotNull(ripsSessionListAdapter);
            SessionPageEventUtils.LIZLLL(Math.min(iFindLastCompletelyVisibleItemPosition, ((ArrayList) ripsSessionListAdapter.f10752O).size()) + 1);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        C2248191CsI c2248191CsILJJII;
        super.onCreate();
        if (!this.hasStopMonitor && (c2248191CsILJJII = PlatformAbility.LIZIZ.getPerfOpt().LJJII("open_conversation_list")) != null) {
            c2248191CsILJJII.start();
        }
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0yLB
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                final List<InterfaceC1857730yKm> list;
                SessionListState value = this.LIZ.getUiState().getValue();
                if (value != null && (list = value.a) != null) {
                    SessionListUI sessionListUI = this.LIZ;
                    C1857940yL7 c1857940yL7 = C1857940yL7.LJ;
                    final FragmentActivity activity = (FragmentActivity) sessionListUI.getInjectionAware().get(FragmentActivity.class, null);
                    sessionListUI.getMAdapter();
                    c1857940yL7.getClass();
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C503630JiI.LIZIZ("preloadViewInIdle", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapterPreloader$preloadViewInIdle$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            int iLIZJ;
                            int iLIZ;
                            int i;
                            int i2;
                            C1857660yKf c1857660yKf;
                            FastMediaState fastMediaStateLJII;
                            int i3;
                            AppImageUri.Type typeLIZIZ;
                            AppImageUri avatar;
                            String strLIZJ;
                            C1857940yL7 c1857940yL72 = C1857940yL7.LJ;
                            List<InterfaceC1857730yKm> list2 = list;
                            c1857940yL72.getClass();
                            if (C1857940yL7.LJFF == 0) {
                                C01F0 c01f0 = C013Y.LIZIZ;
                                iLIZJ = c01f0.LIZJ();
                                iLIZ = c01f0.LIZ();
                            } else {
                                iLIZJ = C013Y.LIZIZ.LIZJ();
                                iLIZ = C1857940yL7.LJFF;
                            }
                            List listLIZLLL = C20224513y4.LIZLLL(C1857940yL7.LJFF, iLIZJ - iLIZ, list2);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Object obj : listLIZLLL) {
                                Integer numValueOf = Integer.valueOf(C1857970yLA.LIZIZ(C1857970yLA.LIZ(obj)));
                                Object arrayList = linkedHashMap.get(numValueOf);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(numValueOf, arrayList);
                                }
                                ((List) arrayList).add(obj);
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                linkedHashMap2.put(entry.getKey(), Integer.valueOf(((Collection) entry.getValue()).size()));
                            }
                            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(linkedHashMap2.entrySet());
                            if (C0ISB.LIZIZ.LIZ()) {
                                List<InterfaceC1857730yKm> list3 = list;
                                if ((list3 instanceof Collection) && list3.isEmpty()) {
                                    i = 0;
                                } else {
                                    Iterator<T> it = list3.iterator();
                                    i = 0;
                                    while (it.hasNext()) {
                                        UnreadState unreadStateLIZIZ = ((InterfaceC1857730yKm) it.next()).LIZIZ();
                                        if (unreadStateLIZIZ != null && unreadStateLIZIZ.LIZLLL() > 0 && (i = i + 1) < 0) {
                                            CollectionsKt__CollectionsKt.throwCountOverflow();
                                        }
                                    }
                                }
                                List<InterfaceC1857730yKm> list4 = list;
                                if ((list4 instanceof Collection) && list4.isEmpty()) {
                                    i2 = 0;
                                } else {
                                    i2 = 0;
                                    for (InterfaceC1857730yKm interfaceC1857730yKm : list4) {
                                        if ((interfaceC1857730yKm instanceof C1857660yKf) && (c1857660yKf = (C1857660yKf) interfaceC1857730yKm) != null && (fastMediaStateLJII = c1857660yKf.LJII()) != null && fastMediaStateLJII.LJ && (i2 = i2 + 1) < 0) {
                                            CollectionsKt__CollectionsKt.throwCountOverflow();
                                        }
                                    }
                                }
                                List<InterfaceC1857730yKm> list5 = list;
                                if ((list5 instanceof Collection) && list5.isEmpty()) {
                                    i3 = 0;
                                } else {
                                    i3 = 0;
                                    for (InterfaceC1857730yKm interfaceC1857730yKm2 : list5) {
                                        if (interfaceC1857730yKm2 instanceof C1857630yKc) {
                                            C1857660yKf c1857660yKf2 = (C1857660yKf) interfaceC1857730yKm2;
                                            Intrinsics.checkNotNullParameter(c1857660yKf2, "<this>");
                                            AppImageUri avatar2 = c1857660yKf2.getAvatar();
                                            if (avatar2 != null) {
                                                typeLIZIZ = avatar2.LIZIZ();
                                            } else {
                                                typeLIZIZ = null;
                                            }
                                            if (typeLIZIZ != AppImageUri.Type.URL || (avatar = c1857660yKf2.getAvatar()) == null || (strLIZJ = avatar.LIZJ()) == null || strLIZJ.length() == 0) {
                                                i3++;
                                                if (i3 < 0) {
                                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                                }
                                            }
                                        }
                                    }
                                }
                                mutableSet.addAll(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d192b), Integer.valueOf(i)), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d1c14), Integer.valueOf(i2)), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d1a0d), Integer.valueOf(i3))).entrySet());
                            }
                            C1857940yL7 c1857940yL73 = C1857940yL7.LJ;
                            FragmentActivity fragmentActivity = activity;
                            c1857940yL73.getClass();
                            C1857940yL7.LJI(fragmentActivity, "idle", mutableSet);
                            return Unit.INSTANCE;
                        }
                    });
                    return false;
                }
                return false;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public BaseSessionListLogic provideLogic() {
        boolean z;
        SessionListLogic sessionListLogic;
        Object objLIZLLL = PlatformAbility.LIZIZ.getBizSessionLegou().LIZLLL(getInjectionAware());
        if ((objLIZLLL instanceof SessionListLogic) && (sessionListLogic = (SessionListLogic) objLIZLLL) != null) {
            sessionListLogic.setRecUserManager(sessionListLogic.getRecUserManager());
            return sessionListLogic;
        }
        SessionListLogic sessionListLogic2 = new SessionListLogic(getInjectionAware());
        sessionListLogic2.setRecUserManager(getRecUserManager());
        C959050axI c959050axI = this.uiConfig;
        if (c959050axI != null) {
            z = c959050axI.LIZ;
        } else {
            z = false;
        }
        sessionListLogic2.setActiveStatusAccurateReport(z);
        return sessionListLogic2;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0ySE] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SessionListUI.class, "messageTabClickObservableApi", "getMessageTabClickObservableApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/MessageTabEventObservableApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SessionListUI.class, "multiTabPagerApi", "getMultiTabPagerApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessioncontent/pager/MultiTabPagerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SessionListUI.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SessionListUI.class, "appBarLayoutApi", "getAppBarLayoutApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessionheader/AppBarLayoutApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        Companion = new Object() { // from class: X.0ySE
        };
    }

    public void initStatusView() {
        this.mStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.uje);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder((Context) getInjectionAware().get(Context.class, null));
        injectEmptyViewParams(builder);
        DmtDefaultView dmtDefaultView = new DmtDefaultView((Context) getInjectionAware().get(Context.class, null), null);
        dmtDefaultView.setStatus(builder.build());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtDefaultView, new ACListenerS42S0100000_4(this, 365));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder((Context) getInjectionAware().get(Context.class, null));
        builderCreateDefaultBuilder.setEmptyView(dmtDefaultView);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtStatusView dmtStatusView = this.mStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
        if (ImChatFpsReportUseNewExperiment.LIZ()) {
            getSessionListFpsHelper().LJ.LJIILL();
        }
        RedPointReporter.a.getClass();
        if (Intrinsics.areEqual(C1864190yVC.LIZ, C1864650yVw.LIZ)) {
            RedPointReporter.h.set(false);
        }
        if (C01G4.LIZ(15)) {
            RecUserManagerPreloader.LJ.getClass();
            Disposable disposable = RecUserManagerPreloader.LJIIIIZZ;
            if (disposable != null) {
                disposable.dispose();
            }
            RecUserManagerPreloader.LJFF = null;
            Observable.just("RecUserManagerPreloader onDestory").subscribeOn((Scheduler) RecUserManagerPreloader.LJII.getValue()).subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS394S0000000_36.get$arr$(106), 50));
        }
    }

    private final void logSessionData() {
        Integer numValueOf;
        RecyclerView.Adapter adapter;
        if (new SecureRandom().nextFloat() < ((Number) MsgTabShowSampleSetting.LIZ.getValue()).doubleValue()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            long jLIZIZ = platformAbility.getBootLog().LIZIZ();
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJI(Boolean.valueOf(this.isFirstInMsgTab), "is_first");
            RecyclerView recyclerView = this.mRecyclerView;
            Integer numValueOf2 = null;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                numValueOf = Integer.valueOf(adapter.getItemCount());
            } else {
                numValueOf = null;
            }
            c1849320y7D.LJI(numValueOf, "itemCount");
            c1849320y7D.LJIL(platformAbility.getAwemeNotice().LJJII("SessionListUI#logSessionData"), "count");
            c1849320y7D.LJIJJLI(System.currentTimeMillis() - jLIZIZ, "cold_time");
            RecUserManager recUserManager = getRecUserManager();
            boolean z = true;
            if (recUserManager != null && (!SettingsManager.getInstance().getBooleanValue("fix_fold_chat_list_not_show_empty", true) || recUserManager.LJFF != null)) {
                z = ((C1857080yJj) recUserManager.LJIIIIZZ.getValue()).LJFF;
            }
            c1849320y7D.LJI(Boolean.valueOf(z), "isRecLoader");
            c1849320y7D.LJIJJLI(C1859830yOA.LJIIIIZZ().l, "cursor");
            c1849320y7D.LJI(Boolean.valueOf(C1859830yOA.LJIIIIZZ().d), "hasSDKData");
            c1849320y7D.LJI(Boolean.valueOf(C1859830yOA.LJIIIIZZ().e), "hasSdkDataInMap");
            Map<String, AbstractC1859050yMu> map = C1859830yOA.LJIIIIZZ().f;
            if (map != null) {
                numValueOf2 = Integer.valueOf(((ConcurrentHashMap) map).size());
            }
            c1849320y7D.LJI(numValueOf2, "sessionMapSize");
            C1866710yZG.LJFF("session_list_data", c1849320y7D.builder());
        }
    }

    public final void setMRecyclerView(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
    }

    public final void setMStatusView(DmtStatusView dmtStatusView) {
        this.mStatusView = dmtStatusView;
    }

    private final void setupRecyclerViewAnimator(RecyclerView recyclerView) {
        recyclerView.setItemAnimator(null);
    }

    public final void setMAdapter(RipsSessionListAdapter ripsSessionListAdapter) {
        Intrinsics.checkNotNullParameter(ripsSessionListAdapter, "<set-?>");
        this.mAdapter = ripsSessionListAdapter;
    }

    public void injectEmptyViewParams(DmtDefaultStatus.Builder emptyBuilder) {
        Intrinsics.checkNotNullParameter(emptyBuilder, "emptyBuilder");
        DefaultFlavorService.LIZIZ().LJJIJIL(emptyBuilder);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUIApi
    public void removeScrollListener(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.externalScrollListeners.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUIApi
    public void addOnScrollListener(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.externalScrollListeners.contains(listener)) {
            this.externalScrollListeners.add(listener);
        }
    }

    public void dispatchScrollStateChangeToDomino(int i) {
        C1728760uyl c1728760uyl = C1728760uyl.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    c1728760uyl.LIZJ();
                    return;
                }
                return;
            }
            c1728760uyl.LIZ();
            return;
        }
        c1728760uyl.LIZIZ();
    }

    private final void initView(View view) {
        String enterFrom;
        RecyclerView.Adapter fallback;
        EnterMessageListActivityParams enterMessageListActivityParams = (EnterMessageListActivityParams) getRipsContext().LJI().LIZ(EnterMessageListActivityParams.class, "key_enter_param");
        if (enterMessageListActivityParams != null) {
            enterFrom = enterMessageListActivityParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xvq);
        this.mRecyclerView = recyclerView;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new C0BM3(0, (int) UIUtils.dip2Px(recyclerView.getContext(), 16.0f)));
            recyclerView.setLayoutManager(this.mLayoutManager);
            RipsSessionListAdapter ripsSessionListAdapter = this.mAdapter;
            LifecycleOwner owner = getLifecycleOwner();
            BaseSessionListLogic logic = getLogic();
            String strScopeName = scopeName();
            ripsSessionListAdapter.getClass();
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(logic, "logic");
            ripsSessionListAdapter.C = owner;
            ripsSessionListAdapter.D = logic;
            ripsSessionListAdapter.E = recyclerView;
            ripsSessionListAdapter.F = strScopeName;
            ripsSessionListAdapter.G = enterFrom;
            this.mAdapter.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(recyclerView.getContext(), R.color.__res_0x7f060198);
            this.mAdapter.LLLLLJIL(R.string.__res_0x7f1143f6);
            this.mAdapter.LLLLLLLLLL();
            this.mAdapter.o = new InterfaceC1512505pI() { // from class: X.0ySA
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    this.a.getMAdapter().showLoadMoreLoading();
                    this.a.getLogic().loadMore("setLoadMoreListener");
                }
            };
            new C1408230mdm();
            recyclerView.addOnScrollListener(this.scrollListener);
            RecUserManager recUserManager = getRecUserManager();
            if (recUserManager != null) {
                fallback = this.mAdapter;
                Intrinsics.checkNotNullParameter(fallback, "fallback");
                ConcatAdapter concatAdapterAdapter = ((InterfaceC1843410xxg) recUserManager.LJIIIZ.getValue()).adapter();
                if (concatAdapterAdapter != null) {
                    fallback = concatAdapterAdapter;
                }
            } else {
                fallback = this.mAdapter;
            }
            recyclerView.setAdapter(fallback);
            setupRecyclerViewAnimator(recyclerView);
            C1731460v37 c1731460v37 = new C1731460v37("conversation_list", recyclerView, null);
            c1731460v37.LIZLLL = String.valueOf(getLogic().getTag());
            c1731460v37.LJ = C1717280ugF.LIZ();
            if (((Boolean) ABIMProtectSetting.LIZ.getValue()).booleanValue()) {
                recyclerView.setRecycledViewPool(new C1728870uyw());
                recyclerView.getRecycledViewPool().setMaxRecycledViews(2, 10);
            }
            InterfaceC1728800uyp interfaceC1728800uypLIZIZ = c1731460v37.LIZIZ();
            if (interfaceC1728800uypLIZIZ != null) {
                ((C2248201CsJ) interfaceC1728800uypLIZIZ).LIZ(AFLambdaS332S0000000_34.get$arr$(665));
            }
            if (ImChatFpsReportUseNewExperiment.LIZ()) {
                C1737940vDZ sessionListFpsHelper = getSessionListFpsHelper();
                sessionListFpsHelper.getClass();
                sessionListFpsHelper.LIZLLL(recyclerView);
                recyclerView.addOnScrollListener(new ASListenerS23S0100000_34(sessionListFpsHelper, 16));
            }
        }
        initStatusView();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        LiveData<Object> onMessageTabClick;
        LiveData<Object> onMessageTabDoubleClick;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView(myView);
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        IMLog2.LJIIJ(iMModuleTag, "SessionListUI_onViewCreated begin", MapsKt__MapsKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode())), TuplesKt.to("logic.hashCode", Integer.toHexString(getLogic().hashCode())), TuplesKt.to("uiState.hashCode", Integer.toHexString(getUiState().hashCode())), TuplesKt.to("ClassName", getClass().getSimpleName())));
        getUiState().observe(getLifecycleOwner(), new C2288808rD(new ALambdaS920S0100000_36(this, 292)));
        RipsLiveDataDslKt.LIZLLL(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI.onViewCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((SessionListState) obj).a;
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((SessionListState) obj).d);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((SessionListState) obj).e;
            }
        }, AFLambdaS491S0000000_36.get$arr$(1)).observe(getLifecycleOwner(), new C2288808rD(new ALambdaS920S0100000_36(this, 294)));
        MessageTabEventObservableApi messageTabClickObservableApi = getMessageTabClickObservableApi();
        if (messageTabClickObservableApi != null && (onMessageTabDoubleClick = messageTabClickObservableApi.getOnMessageTabDoubleClick()) != null) {
            onMessageTabDoubleClick.observeForever(new AObserverS266S0100000_36(this, 6));
        }
        MessageTabEventObservableApi messageTabClickObservableApi2 = getMessageTabClickObservableApi();
        if (messageTabClickObservableApi2 != null && (onMessageTabClick = messageTabClickObservableApi2.getOnMessageTabClick()) != null) {
            onMessageTabClick.observeForever(new AObserverS266S0100000_36(this, 7));
        }
        MultiTabPagerApi multiTabPagerApi = getMultiTabPagerApi();
        if (multiTabPagerApi != null) {
            multiTabPagerApi.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0ySB
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageSelected(int i) {
                    RipsUI<?, ?> currentUI;
                    SessionListUI sessionListUI = this.a;
                    MultiTabPagerApi multiTabPagerApi2 = sessionListUI.getMultiTabPagerApi();
                    if (multiTabPagerApi2 != null) {
                        currentUI = multiTabPagerApi2.getCurrentUI();
                    } else {
                        currentUI = null;
                    }
                    sessionListUI.logPageShow(Intrinsics.areEqual(currentUI, this.a), "isPageSelected");
                }
            });
        }
        LiveData<Boolean> hiddenChangedLiveData = getFragmentCompactApi().getHiddenChangedLiveData();
        if (hiddenChangedLiveData != null) {
            hiddenChangedLiveData.observe(getLifecycleOwner(), new C2288808rD(new ALambdaS920S0100000_36(this, 291)));
        }
        C1738670vEk c1738670vEk = C1738670vEk.a;
        C1738670vEk.LIZIZ();
        IMLog2.LJIIJ(iMModuleTag, "SessionListUI_onViewCreated end", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x015b, code lost:
    
        r11 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0288 A[PHI: r3
      0x0288: PHI (r3v4 boolean) = (r3v3 boolean), (r3v7 boolean), (r3v7 boolean) binds: [B:111:0x0284, B:99:0x0207, B:101:0x020d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void jumpUnreadSession(boolean r17) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI.jumpUnreadSession(boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUIApi
    public void showRemoveTips(int i, C0FTY data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void logPageShow(boolean z, String str) {
        if (z) {
            LinearLayoutManager linearLayoutManager = this.mLayoutManager;
            int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            int iMin = Math.min(iFindFirstCompletelyVisibleItemPosition, iFindLastCompletelyVisibleItemPosition);
            int iMax = Math.max(iFindFirstCompletelyVisibleItemPosition, iFindLastCompletelyVisibleItemPosition);
            if (iMin <= iMax) {
                while (true) {
                    BaseSessionListLogic logic = getLogic();
                    C1858870yMc c1858870yMc = new C1858870yMc();
                    c1858870yMc.LIZ.LIZ = str;
                    LifecycleOwner lifecycleOwner = getLifecycleOwner();
                    C1858880yMd c1858880yMd = c1858870yMc.LIZ;
                    c1858880yMd.LIZIZ = lifecycleOwner;
                    logic.onSessionShowMob(iMin, c1858880yMd);
                    if (iMin == iMax) {
                        break;
                    } else {
                        iMin++;
                    }
                }
            }
            logSessionData();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionListUI(InterfaceC1728110uxi ripsContext, C959050axI c959050axI) {
        InterfaceC1721500un3 interfaceC1721500un3;
        RipsScene scene;
        super(ripsContext, true, false, TaskPriority.High, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.uiConfig = c959050axI;
        final Context context = (Context) getInjectionAware().get(Context.class, null);
        this.context = context;
        this.mLayoutManager = new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI$mLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                super.onLayoutCompleted(state);
                if (!this.a.hasStopMonitor && !state.isPreLayout() && state.getItemCount() > 0) {
                    this.a.hasStopMonitor = true;
                    C2248191CsI c2248191CsILJJII = PlatformAbility.LIZIZ.getPerfOpt().LJJII("open_conversation_list");
                    if (c2248191CsILJJII != null) {
                        c2248191CsILJJII.LJIILLIIL();
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager, com.alibaba.android.vlayout.LayoutManagerHelper
            public final void measureChildWithMargins(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                super.measureChildWithMargins(child, i, i2);
            }
        };
        String str = (String) getInjectionAware().LIZ(String.class, "relationUniqueKey");
        str = str == null ? "" : str;
        Object obj = getInjectionAware().get(Fragment.class, null);
        this.mAdapter = new RipsSessionListAdapter(context, str, (!(obj instanceof InterfaceC1721500un3) || (interfaceC1721500un3 = (InterfaceC1721500un3) obj) == null || (scene = interfaceC1721500un3.getScene()) == null) ? RipsScene.SessionList : scene, ripsContext.LJ());
        this.messageTabClickObservableApi$delegate = getInjectionAware().LJI(this, MessageTabEventObservableApi.class, null);
        this.multiTabPagerApi$delegate = getInjectionAware().LJI(this, MultiTabPagerApi.class, null);
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.externalScrollListeners = new ArrayList();
        this.appBarLayoutApi$delegate = getInjectionAware().LJI(this, AppBarLayoutApi.class, null);
        this.isFirstInMsgTab = true;
        this.sessionListFpsHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(666));
        this.scrollListener = new ASListenerS4S0101000_36(this, 0);
        this.recUserManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 598));
    }

    public void setEmptyViewStatus(String from, TraceLog traceLog) {
        int itemCount;
        boolean z;
        boolean z2;
        Long lValueOf;
        String string;
        RecyclerView.Adapter adapter;
        RecyclerView.Adapter adapter2;
        Intrinsics.checkNotNullParameter(from, "from");
        C1859830yOA.LJIIIIZZ();
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null && (adapter2 = recyclerView.getAdapter()) != null) {
            itemCount = adapter2.getItemCount();
        } else {
            itemCount = 0;
        }
        RecUserManager recUserManager = getRecUserManager();
        if (recUserManager == null || (SettingsManager.getInstance().getBooleanValue("fix_fold_chat_list_not_show_empty", true) && recUserManager.LJFF == null)) {
            z = true;
        } else {
            z = ((C1857080yJj) recUserManager.LJIIIIZZ.getValue()).LJFF;
        }
        if (itemCount <= 0 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[6];
        Integer numValueOf = null;
        if (traceLog != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        pairArr[1] = TuplesKt.to("from", from);
        pairArr[2] = TuplesKt.to("totalCount", Integer.valueOf(itemCount));
        pairArr[3] = TuplesKt.to("isRecUserLoaded", Boolean.valueOf(z));
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null && (adapter = recyclerView2.getAdapter()) != null) {
            string = adapter.toString();
        } else {
            string = null;
        }
        pairArr[4] = TuplesKt.to("adapter", string);
        pairArr[5] = TuplesKt.to("showEmpty", Boolean.valueOf(z2));
        IMLog2.LJIIJ(iMModuleTag, "SessionListUI_setEmptyViewStatus try", MapsKt__MapsKt.mapOf(pairArr));
        if (z2) {
            DmtStatusView dmtStatusView = this.mStatusView;
            if (dmtStatusView != null) {
                dmtStatusView.showEmpty();
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("from", from);
            c1849320y7D.LJI(Boolean.valueOf(this.isFirstInMsgTab), "is_first");
            c1849320y7D.LJIJJLI(C1859830yOA.LJIIIIZZ().l, "cursor");
            c1849320y7D.LJI(Boolean.valueOf(C1859830yOA.LJIIIIZZ().d), "hasSDKData");
            c1849320y7D.LJI(Boolean.valueOf(C1859830yOA.LJIIIIZZ().e), "hasSdkDataInMap");
            Map<String, AbstractC1859050yMu> map = C1859830yOA.LJIIIIZZ().f;
            if (map != null) {
                numValueOf = Integer.valueOf(((ConcurrentHashMap) map).size());
            }
            c1849320y7D.LJI(numValueOf, "sessionMapSize");
            c1849320y7D.LJIJJLI(System.currentTimeMillis() - PlatformAbility.LIZIZ.getBootLog().LIZIZ(), "cold_boot_duration");
            C1866710yZG.LJFF("session_list_empty", c1849320y7D.builder());
            delayCheckIsSdkDataError();
            return;
        }
        DmtStatusView dmtStatusView2 = this.mStatusView;
        if (dmtStatusView2 == null) {
            return;
        }
        dmtStatusView2.setVisibility(8);
    }

    public static /* synthetic */ void setEmptyViewStatus$default(SessionListUI sessionListUI, String str, TraceLog traceLog, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                traceLog = null;
            }
            sessionListUI.setEmptyViewStatus(str, traceLog);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setEmptyViewStatus");
    }
}
