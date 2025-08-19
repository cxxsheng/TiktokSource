package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.AbstractC1860600yPP;
import X.AbstractC1861480yQp;
import X.C013Y;
import X.C01G2;
import X.C0LKR;
import X.C1149740fur;
import X.C1402470mUU;
import X.C1721360ump;
import X.C1723450uqC;
import X.C1728080uxf;
import X.C1730060v0r;
import X.C1736950vBy;
import X.C1738320vEB;
import X.C1754030vdW;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754280vdv;
import X.C1754290vdw;
import X.C1754620veT;
import X.C1849320y7D;
import X.C1851020y9x;
import X.C1851260yAL;
import X.C1851590yAs;
import X.C1852610yCW;
import X.C1853250yDY;
import X.C1853280yDb;
import X.C1854520yFb;
import X.C1855070yGU;
import X.C1857620yKb;
import X.C1857650yKe;
import X.C1857660yKf;
import X.C1857670yKg;
import X.C1857940yL7;
import X.C1857970yLA;
import X.C1858880yMd;
import X.C1859550yNi;
import X.C1859830yOA;
import X.C1859870yOE;
import X.C1860220yOn;
import X.C1860750yPe;
import X.C1860970yQ0;
import X.C1861460yQn;
import X.C1861660yR7;
import X.C1861700yRB;
import X.C1862130yRs;
import X.C1862150yRu;
import X.C1863320yTn;
import X.C1864190yVC;
import X.C1864650yVw;
import X.C1866710yZG;
import X.C20433614qh;
import X.C20553215Nv;
import X.C503770JiW;
import X.C504910JkM;
import X.C505040JkZ;
import X.C505410JlA;
import X.C568800MCl;
import X.C579310Mh4;
import X.C8160030p;
import X.C898303Wg;
import X.InterfaceC1847830y4o;
import X.InterfaceC1853090yDI;
import X.InterfaceC1857730yKm;
import X.InterfaceC1860950yPy;
import X.InterfaceC1861790yRK;
import X.InterfaceC1861800yRL;
import X.InterfaceC1861840yRP;
import X.InterfaceC2334901GLd;
import X.InterfaceC503730JiS;
import X.InterfaceC504900JkL;
import android.app.Activity;
import android.content.Context;
import android.util.LruCache;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.AsyncRangeInfo;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.ABRecHelloNumStableShow;
import com.ss.android.ugc.aweme.im.abtest.GroupRecHelloNumLimit;
import com.ss.android.ugc.aweme.im.abtest.IMActiveStatusAccurateSetting;
import com.ss.android.ugc.aweme.im.abtest.IMTabPercentTailOptExp;
import com.ss.android.ugc.aweme.im.abtest.SingleRecHelloNumLimit;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputMobMonitor;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.ecom.ui.list.EcomSessionListLogic;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.scheduler.fluency.FluencyTaskType;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolExperimentV1;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABDelayOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABDelayTimeExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDeleteSessionSyncSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMRemoveSnapshotSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestSessionFoldExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMInitSessionLoadMore;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMInitSessionLoadMoreClickLoad;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMInitSessionLoadMoreInitLoad;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImChatColorRingBlueSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.SessionCacheExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.preload.sessionlist.SessionListOptimizeHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.FoldManager;
import com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager;
import com.ss.android.ugc.aweme.im.sdk.hello.RecResponseData;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SingleSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SnapshotInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.recuser.RecUserManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveStatusAccurateHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.utils.EnableIMLiveShowLogRefactor;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ForceDoFrameMessage;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS101S1300000_36;
import kotlin.jvm.internal.ALambdaS132S0400000_12;
import kotlin.jvm.internal.ALambdaS163S1200000_36;
import kotlin.jvm.internal.ALambdaS180S0101000_36;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS62S0500000_36;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS8S0600000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public class SessionListLogic extends BaseSessionListLogic implements InterfaceC503730JiS {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public Job activeStatusAccurateJob;
    public final Lazy converters$delegate;
    public final Map<String, SessionInteract> deletedData;
    public boolean destroy;
    public boolean enableLoadMore;
    public final EnterMessageListActivityParams enterParams;
    public boolean firstDeleteSnapshot;
    public boolean firstFrameFinished;
    public boolean firstResume;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public boolean hasLoadOver;
    public final InterfaceC1861800yRL interactContext;
    public boolean isActiveStatusAccurateReport;
    public boolean isRetryingLoadMore;
    public final ReadOnlyProperty layoutManagerApi$delegate;
    public final C1860970yQ0 logHelper;
    public final long mUid;
    public int maxPosForEnv;
    public final C1860220yOn mobContext;
    public boolean needDelSnapInteract;
    public volatile boolean needSnapShot;
    public final Lazy notSeeHimListener$delegate;
    public final ConcurrentHashMap<String, SessionInteract> noticeInteracts;
    public final Lazy onChangeListener$delegate;
    public final Map<String, SessionInteract> readOnlySessionInteractMap;
    public final List<SessionInteract> readOnlySortedSessionList;
    public final List<Object> readVisibleCellList;
    public final C505040JkZ recHelloFilter;
    public RecUserManager recUserManager;
    public final InterfaceC1861840yRP refreshRequester;
    public final Lazy refreshTaskGroup$delegate;
    public final ConcurrentHashMap<String, SessionInteract> sessionInteracts;
    public List<SnapshotInteract> snapShotItems;
    public boolean stopped;
    public final TraceLog traceLogForInit;
    public final Map<String, Boolean> visitMap;

    public int getTag() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void refreshData() {
    }

    public final void trySetEnableUpdateFoldBoundary() {
    }

    public final InterfaceC1861800yRL getInteractContext() {
        return this.interactContext;
    }

    public final ConcurrentHashMap<String, SessionInteract> getNoticeInteracts() {
        return this.noticeInteracts;
    }

    public final Map<String, SessionInteract> getReadOnlySessionInteractMap() {
        return this.readOnlySessionInteractMap;
    }

    public final List<SessionInteract> getReadOnlySortedSessionList() {
        return this.readOnlySortedSessionList;
    }

    public final RecUserManager getRecUserManager() {
        return this.recUserManager;
    }

    public final InterfaceC1861840yRP getRefreshRequester() {
        return this.refreshRequester;
    }

    public final ConcurrentHashMap<String, SessionInteract> getSessionInteracts() {
        return this.sessionInteracts;
    }

    public final TraceLog getTraceLogForInit() {
        return this.traceLogForInit;
    }

    public final boolean isActiveStatusAccurateReport() {
        return this.isActiveStatusAccurateReport;
    }

    private final List<InterfaceC1861790yRK> getConverters() {
        return (List) this.converters$delegate.getValue();
    }

    private final LayoutManagerApi getLayoutManagerApi() {
        return (LayoutManagerApi) this.layoutManagerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final Observer<User> getNotSeeHimListener() {
        return (Observer) this.notSeeHimListener$delegate.getValue();
    }

    private final InterfaceC1853090yDI getOnChangeListener() {
        return (InterfaceC1853090yDI) this.onChangeListener$delegate.getValue();
    }

    private final boolean isClickLoad() {
        Lazy lazy = IMInitSessionLoadMoreClickLoad.LIZ;
        if (IMInitSessionLoadMoreClickLoad.LIZIZ && this.isRetryingLoadMore) {
            return true;
        }
        return false;
    }

    public final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public int getListSize() {
        return this.noticeInteracts.size() + this.sessionInteracts.size();
    }

    public final InterfaceC504900JkL getRefreshTaskGroup() {
        return (InterfaceC504900JkL) this.refreshTaskGroup$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public void resetInitLoadStatus() {
        this.isRetryingLoadMore = true;
        setState(new ALambdaS896S0100000_12(this, 448));
    }

    private final boolean initLoad() {
        Lazy lazy = IMInitSessionLoadMoreInitLoad.LIZ;
        if (IMInitSessionLoadMoreInitLoad.LIZIZ && C1859830yOA.LJIIIIZZ().a == 0 && !this.isRetryingLoadMore) {
            return true;
        }
        return false;
    }

    private final boolean isC() {
        if (IMInitSessionLoadMore.LIZIZ && Intrinsics.areEqual(C1864190yVC.LIZ, C1864650yVw.LIZ)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public void expandAllInteract() {
        Lazy lazy = AbTestSessionFoldExp.LIZ;
        if (AbTestSessionFoldExp.LIZIZ && C1859830yOA.LJIIIIZZ().h.LJ) {
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS867S0100000_36(this, 584));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void onFirstFrameComplete() {
        this.firstFrameFinished = true;
        C1855070yGU.LIZIZ.LJII().LIZJ(false);
        if (AbIMPreloadWithRedDot.LIZ()) {
            C898303Wg c898303Wg = C1861460yQn.LIZ;
            C1861460yQn.LIZ(this.sessionInteracts);
        }
        startActiveStatusAccurateJob("onFirstFrameComplete");
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onStop() {
        super.onStop();
        C1854520yFb.LIZ(new ALambdaS867S0100000_36(this, 592), true);
        this.stopped = true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SessionListLogic.class, "layoutManagerApi", "getLayoutManagerApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/LayoutManagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SessionListLogic.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final SessionListState.LoadMoreStatus getIMLoadMoreStatus() {
        DefaultFlavorService.LIZIZ().isImReduction();
        if (C1859830yOA.LJIIIIZZ().k) {
            return SessionListState.LoadMoreStatus.Loading;
        }
        if (isC() && (initLoad() || isClickLoad())) {
            return SessionListState.LoadMoreStatus.NOSDKDATA_LOADING;
        }
        if (isC() && C1859830yOA.LJIIIIZZ().a == 1) {
            return SessionListState.LoadMoreStatus.EmptyError;
        }
        return SessionListState.LoadMoreStatus.Empty;
    }

    public void handleNoticeListUpdate() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getAwemeNotice().LJIJI() || IMInternalProxy.get().getB2CService().LIZIZ()) {
            platformAbility.getAwemeNotice().LJFF();
            IMLog.i("session list fetch multi");
        }
    }

    public final void logLiveShow() {
        if (EnableIMLiveShowLogRefactor.LIZ()) {
            int i = 0;
            for (Object obj : this.readOnlySortedSessionList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                SessionInteract sessionInteract = (SessionInteract) obj;
                if (sessionInteract instanceof IMSessionInteract) {
                    SessionPageEventUtils.LJI((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), (IMSessionInteract) sessionInteract);
                }
                i = i2;
            }
        }
    }

    public void observeViewModel() {
        getRefreshTaskGroup().onCreate();
        LiveData<Boolean> hiddenChangedLiveData = getFragmentCompactApi().getHiddenChangedLiveData();
        if (hiddenChangedLiveData != null) {
            hiddenChangedLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C505410JlA(new ALambdaS920S0100000_36(this, 287)));
        }
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 587), true);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 590), true);
        C1854520yFb.LIZ(new ALambdaS867S0100000_36(this, 591), true);
        this.stopped = false;
        getRefreshTaskGroup().onResume();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        this.destroy = true;
        EventBusWrapper.unregister(this);
        SessionListLogicPreloader.LJ.getClass();
        C1852610yCW<List<C1857650yKe>> c1852610yCW = SessionListLogicPreloader.LJFF;
        c1852610yCW.LIZIZ = null;
        c1852610yCW.LIZJ = false;
        BaseSessionListLogic.Companion.LJIIJJI(this);
        getRefreshTaskGroup().onDestroy();
        InterfaceC1853090yDI onChangeListener = getOnChangeListener();
        if (onChangeListener != null) {
            PlatformAbility.LIZIZ.getMoment().LJJJLL(onChangeListener);
        }
        Observer<User> notSeeHimListener = getNotSeeHimListener();
        if (notSeeHimListener != null) {
            PlatformAbility.LIZIZ.getAwemeUser().LIZ(notSeeHimListener);
        }
        if (C01G2.LIZ(2)) {
            SessionListOptimizeHelper.LIZLLL = false;
            SessionListOptimizeHelper.LIZ = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void buildSnapInteracts() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicPreloader r4 = com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicPreloader.LJ
            r4.getClass()
            com.ss.android.ugc.aweme.im.service.experiment.ColdLaunchOptForDuoShanConfig r0 = com.ss.android.ugc.aweme.im.service.experiment.ABColdLaunchOptForDuoShanExp.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "snapshot cache="
            r1.append(r0)
            X.0yCW<java.util.List<X.0yKe>> r2 = com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicPreloader.LJFF
            boolean r0 = r2.LIZJ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "t"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r3 = 1
            r4.LJFF(r3)
            r0 = 2
            boolean r0 = X.C01G2.LIZ(r0)
            if (r0 == 0) goto Lb2
            r2.LIZ()
            T r0 = r2.LIZIZ
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L3a
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L38:
            if (r0 == 0) goto Lbe
        L3a:
            java.util.Iterator r6 = r0.iterator()
        L3e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lbe
            java.lang.Object r4 = r6.next()
            X.0yKe r4 = (X.C1857650yKe) r4
            com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SnapshotInteract r2 = new com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SnapshotInteract
            X.0yKm r5 = r4.LIZLLL
            long r0 = r4.LIZJ
            r2.<init>(r5, r0)
            X.0yKm r1 = r2.h
            boolean r0 = r1 instanceof X.C1857630yKc
            if (r0 == 0) goto L87
            X.0yKc r1 = (X.C1857630yKc) r1
            com.ss.android.ugc.aweme.im.service.rips.RecommendCellInfo r0 = r1.LJIILIIL()
            if (r0 == 0) goto L87
            java.lang.Integer r0 = r0.getRecommendType()
            if (r0 == 0) goto L87
            int r0 = r0.intValue()
            if (r0 <= 0) goto L87
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0xp5 r0 = r0.getSecurityCompliance()
            boolean r0 = r0.isPersonalRecommendOn()
            if (r0 == 0) goto L3e
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMRecommendCellSupportSnapshotSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r3) goto L3e
        L87:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.157D r1 = r0.getSocialNotice()
            java.lang.String r0 = r4.LIZ
            boolean r0 = r1.LJIIL(r0)
            if (r0 == 0) goto L3e
            java.util.List<com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SnapshotInteract> r0 = r7.snapShotItems
            r0.add(r2)
            int r1 = r2.b
            if (r1 == 0) goto Laa
            r0 = 20
            if (r1 == r0) goto Laa
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ss.android.ugc.aweme.im.service.rips.SessionInteract> r1 = r7.noticeInteracts
            java.lang.String r0 = r2.a
            r1.put(r0, r2)
            goto L3e
        Laa:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ss.android.ugc.aweme.im.service.rips.SessionInteract> r1 = r7.sessionInteracts
            java.lang.String r0 = r2.a
            r1.put(r0, r2)
            goto L3e
        Lb2:
            r2.LIZ()
            T r0 = r2.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = (java.util.List) r0
            goto L38
        Lbe:
            boolean r0 = r7.needSnapShot
            if (r0 != 0) goto Lc7
            java.lang.String r0 = "buildSnapInteracts"
            r7.clearSnapshot(r0)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic.buildSnapInteracts():void");
    }

    private final void deleteSnapshotIfExist() {
        Lazy lazy = ABIMRemoveSnapshotSettings.LIZ;
        if (!((Boolean) ABIMRemoveSnapshotSettings.LIZ.getValue()).booleanValue()) {
            return;
        }
        if (this.firstDeleteSnapshot) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : MapsKt__MapsKt.plus(this.sessionInteracts, this.noticeInteracts).entrySet()) {
                if (entry.getValue() instanceof SnapshotInteract) {
                    arrayList.add(entry.getKey());
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                SessionInteract sessionInteractRemove = this.sessionInteracts.remove(next);
                if (sessionInteractRemove != null && !(sessionInteractRemove instanceof SnapshotInteract)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("im snapshot remove error, interact is ");
                    sb.append(sessionInteractRemove);
                    sb.append(", id is ");
                    sb.append(sessionInteractRemove.a);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
                SessionInteract sessionInteractRemove2 = this.noticeInteracts.remove(next);
                if (sessionInteractRemove2 != null && !(sessionInteractRemove2 instanceof SnapshotInteract)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("im snapshot remove error2, interact is ");
                    sb2.append(sessionInteractRemove2);
                    sb2.append(", id is ");
                    sb2.append(sessionInteractRemove2.a);
                    throw new RuntimeException(StringBuilderCache.release(sb2));
                }
            }
        }
        this.firstDeleteSnapshot = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void doOnInit() {
        /*
            r10 = this;
            r4 = 1
            r10.needSnapShot = r4
            com.bytedance.im.core.model.metrics.TraceLog r5 = r10.traceLogForInit
            java.lang.String r1 = "SessionListLogic_doOnInit"
            r5.LIZIZ(r1, r4)
            r0 = 585(0x249, float:8.2E-43)
            kotlin.jvm.internal.AFLambdaS334S0000000_36 r0 = kotlin.jvm.internal.AFLambdaS334S0000000_36.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS334S0000000_36 r0 = (kotlin.jvm.internal.AFLambdaS334S0000000_36) r0
            com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt.LIZJ(r1, r0, r4)
            long r8 = java.lang.System.currentTimeMillis()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.IMTabPercentTailOptExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0yKg r0 = (X.C1857670yKg) r0
            boolean r0 = r0.LIZJ()
            r7 = 0
            if (r0 == 0) goto Lfb
            com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicPreloader r0 = com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicPreloader.LJ
            r0.getClass()
            java.util.concurrent.atomic.AtomicInteger r0 = com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicPreloader.LJIIIIZZ
            int r1 = r0.get()
            int r0 = com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicPreloader.LJII
            if (r1 != r0) goto Lfb
            r1 = 1
        L38:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.SessionCacheExperiment.LIZ()
            java.lang.String r6 = "opID"
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic$Companion r0 = com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic.Companion
            r0.getClass()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0yPP> r0 = com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic.parsedSessionMapGlobal
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L4f
            if (r1 == 0) goto L7d
        L4f:
            com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor r0 = com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor.LIZ
            long r1 = java.lang.System.currentTimeMillis()
            java.util.Map<java.lang.String, X.0vdo> r3 = com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor.LIZIZ
            java.lang.String r0 = com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor.LJIILJJIL(r0)
            java.lang.Object r0 = r3.get(r0)
            X.0vdo r0 = (X.C1754210vdo) r0
            if (r0 == 0) goto L65
            r0.LJIILIIL = r1
        L65:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SESSION_LIST
            long r0 = r5.LIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r6, r0)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            java.lang.String r0 = "SessionListLogic_doOnInit begin load snapshot"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r1)
            r10.buildSnapInteracts()
        L7d:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SESSION_LIST
            r0 = 3
            kotlin.Pair[] r3 = new kotlin.Pair[r0]
            long r0 = r5.LIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r6, r0)
            r3[r7] = r0
            java.util.List<com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SnapshotInteract> r0 = r10.snapShotItems
            int r0 = r0.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "snapShotItemsSize"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r3[r4] = r0
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r8
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "cost"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r3[r0] = r1
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r3)
            java.lang.String r0 = "SessionListLogic_doOnInit after load snapshot"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r1)
            com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor r0 = com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor.LIZ
            long r2 = java.lang.System.currentTimeMillis()
            java.util.Map<java.lang.String, X.0vdo> r1 = com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor.LIZIZ
            java.lang.String r0 = com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor.LJIILJJIL(r0)
            java.lang.Object r0 = r1.get(r0)
            X.0vdo r0 = (X.C1754210vdo) r0
            if (r0 == 0) goto Ld1
            r0.LJIILJJIL = r2
        Ld1:
            java.util.List<com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SnapshotInteract> r0 = r10.snapShotItems
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ldf
            r10.buildFullInteracts(r5)
            com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor.LIZIZ()
        Ldf:
            com.im.platform.PlatformAbility r1 = com.im.platform.PlatformAbility.LIZIZ
            X.0vaq r0 = r1.getFlowBiz()
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto Lfa
            X.1F6I r0 = r1.getBizSession()
            java.lang.Class r1 = r0.LIZJ()
            if (r1 == 0) goto Lfa
            com.ss.android.ugc.aweme.im.sdk.providedservices.BusinessSessionProxyManager r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.BusinessSessionProxyManager.INSTANCE
            r0.load(r4, r1)
        Lfa:
            return
        Lfb:
            r1 = 0
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic.doOnInit():void");
    }

    public List<SessionInteract> assembleListData() {
        FastMediaState.Type typeLIZ;
        ArrayList arrayList = new ArrayList();
        DefaultFlavorService.LIZIZ().isImReduction();
        Collection<SessionInteract> collectionValues = this.noticeInteracts.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<SessionInteract> collectionLIZJ = C1859550yNi.LIZJ(collectionValues);
        DefaultFlavorService.LIZIZ().isImReduction();
        Collection<SessionInteract> collectionValues2 = this.sessionInteracts.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        Collection<SessionInteract> collectionLIZJ2 = C1859550yNi.LIZJ(collectionValues2);
        arrayList.addAll(CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.plus((Collection) collectionLIZJ2, (Iterable) collectionLIZJ), C1861660yR7.a));
        C505040JkZ c505040JkZ = this.recHelloFilter;
        c505040JkZ.getClass();
        if (((Boolean) ABRecHelloNumStableShow.LIZ.getValue()).booleanValue()) {
            Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(c505040JkZ.LIZIZ);
            Set<String> mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(c505040JkZ.LIZJ);
            RecResponseData.LIZJ.LIZ("getRecConversationList", false);
            List<String> listEmptyList = RecResponseData.LIZIZ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!Intrinsics.areEqual(c505040JkZ.LIZ, listEmptyList)) {
                mutableSet.clear();
                mutableSet2.clear();
                c505040JkZ.LIZ = listEmptyList;
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (String str : listEmptyList) {
                if (C1754620veT.LJ(str) != -1) {
                    arrayList2.add(str);
                } else {
                    arrayList3.add(str);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof IMSessionInteract) {
                    arrayList4.add(next);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                FastMediaState fastMediaStateLJI = ((IMSessionInteract) next2).LJIJJ().LJI();
                if (fastMediaStateLJI != null) {
                    typeLIZ = fastMediaStateLJI.LIZ();
                } else {
                    typeLIZ = null;
                }
                if (typeLIZ == FastMediaState.Type.SCENE_SAY_HELLO_INTERACTION) {
                    arrayList5.add(next2);
                }
            }
            C505040JkZ.LIZ(arrayList5, arrayList2, mutableSet, RangesKt___RangesKt.coerceAtMost(arrayList2.size(), ((Number) SingleRecHelloNumLimit.LIZ.getValue()).intValue()));
            C505040JkZ.LIZ(arrayList5, arrayList3, mutableSet2, RangesKt___RangesKt.coerceAtMost(arrayList3.size(), ((Number) GroupRecHelloNumLimit.LIZ.getValue()).intValue()));
            c505040JkZ.LIZIZ = mutableSet;
            c505040JkZ.LIZJ = mutableSet2;
        }
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "SessionListLogic_assembleListData", MapsKt__MapsKt.mapOf(TuplesKt.to("noticeInteracts.size", String.valueOf(this.noticeInteracts.size())), TuplesKt.to("noticeInteracts.size filter", String.valueOf(collectionLIZJ.size())), TuplesKt.to("sessionInteracts.size", String.valueOf(this.sessionInteracts.size())), TuplesKt.to("sessionInteracts.size filter", String.valueOf(collectionLIZJ2.size())), TuplesKt.to("resultList.size", String.valueOf(arrayList.size())), TuplesKt.to("cursor", String.valueOf(C1859830yOA.LJIIIIZZ().l)), TuplesKt.to("hasMore", String.valueOf(C1859830yOA.LJIIIIZZ().k))));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        BaseSessionListLogic.Companion.LJIIL(this);
        TraceLog traceLog = this.traceLogForInit;
        traceLog.LIZIZ("SessionListLogic_onCreate", true);
        RipsSessionListAdapter.R = true;
        if (!this.snapShotItems.isEmpty()) {
            MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
            MessageListPerfMonitor.LJIIZILJ(Integer.valueOf(getTag()));
            MessageListPerfMonitor.LIZJ(Integer.valueOf(getTag()));
            MessageListPerfMonitor.LIZLLL(Integer.valueOf(getTag()), true);
            IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "SessionListLogic_onCreate refresh use snapshot", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("snapShotItemsSize", Integer.valueOf(this.snapShotItems.size())), TuplesKt.to("tag", Integer.valueOf(getTag())), TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
            if (getTag() != 12) {
                refreshSnapshot(traceLog);
            }
            NoticeSessionUtilsKt.LIZJ("SessionListLogic_onCreate", new ALambdaS537S0200000_12(this, traceLog, 44), true);
        } else {
            MessageListPerfMonitor messageListPerfMonitor2 = MessageListPerfMonitor.LIZ;
            MessageListPerfMonitor.LIZLLL(Integer.valueOf(getTag()), false);
            List<SessionInteract> listAssembleListData = assembleListData();
            if (!listAssembleListData.isEmpty()) {
                MessageListPerfMonitor.LJIIZILJ(Integer.valueOf(getTag()));
            }
            IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "SessionListLogic_onCreate refresh without snapshot", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("interactsSize", Integer.valueOf(listAssembleListData.size())), TuplesKt.to("hashCode", Integer.toHexString(hashCode()))));
            messageListPerfMonitor2.LJIIJJI("onCreate");
            if (IMTabPercentTailOptExp.LIZ()) {
                ForceDoFrameMessage.LIZ();
            }
            onRefreshUI$default(this, listAssembleListData, null, false, false, getIMLoadMoreStatus(), traceLog, null, 78, null);
        }
        EventBusWrapper.register(this);
        InterfaceC1853090yDI onChangeListener = getOnChangeListener();
        if (onChangeListener != null) {
            PlatformAbility.LIZIZ.getMoment().LJJJI(onChangeListener);
        }
        Observer<User> notSeeHimListener = getNotSeeHimListener();
        if (notSeeHimListener != null) {
            PlatformAbility.LIZIZ.getAwemeUser().LJIIJJI((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), notSeeHimListener);
        }
        observeViewModel();
        clearSnapshot("onCreate");
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        LinkedHashMap linkedHashMap;
        List<InterfaceC1857730yKm> list;
        List listTake;
        super.onPause();
        getRefreshTaskGroup().onPause();
        if (SessionCacheExperiment.LIZ() && this.mUid == C568800MCl.LIZLLL()) {
            SessionCacheManager sessionCacheManager = SessionCacheManager.LIZ;
            List<SessionInteract> list2 = this.readOnlySortedSessionList;
            sessionCacheManager.getClass();
            SessionCacheManager.LIZ(list2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("yyyyyyyyyyyyy_  bind count = ");
            C1857940yL7.LJ.getClass();
            sb.append(C1857940yL7.LJFF);
            IMLog.LIZ(StringBuilderCache.release(sb));
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.getClass();
            try {
                c1754050vdYLJ.LIZ.erase("snap_interact_meta");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "clearSnapInteractMeta", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e("clearSnapInteractMeta error:", e);
            }
            C1857940yL7.LJ.getClass();
            int i = C1857940yL7.LJFF;
            if (i == -1) {
                i = 10;
            }
            SessionListState state = getState();
            if (state != null && (list = state.a) != null && (listTake = CollectionsKt___CollectionsKt.take(list, i)) != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Object obj : listTake) {
                    Integer numValueOf = Integer.valueOf(C1857970yLA.LIZ(obj));
                    Object arrayList = linkedHashMap2.get(numValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap2.put(numValueOf, arrayList);
                    }
                    ((List) arrayList).add(obj);
                }
                linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap2.size()));
                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                    linkedHashMap.put(entry.getKey(), Integer.valueOf(((Collection) entry.getValue()).size()));
                }
            } else {
                linkedHashMap = null;
            }
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            c1754050vdYLJ2.getClass();
            try {
                c1754050vdYLJ2.LIZ.storeString("snap_interact_meta", GsonUtil.LJIIJJI(linkedHashMap));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.ims", "setSnapInteractMeta", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e("setSnapInteractMeta error:", e2);
            }
        }
        BaseSessionListLogic.Companion.getClass();
        if (!BaseSessionListLogic.hasReportConversationList) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).size(), "size");
            C1866710yZG.LJFF("conversation_list_size", c1849320y7D.builder());
            BaseSessionListLogic.hasReportConversationList = true;
        }
    }

    public final void setActiveStatusAccurateReport(boolean z) {
        this.isActiveStatusAccurateReport = z;
    }

    @Subscribe
    public final void onBlockUserBaseEvent(C1862150yRu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        refreshColorRing$default(this, false, 1, null);
    }

    @Subscribe
    public final void onBlockUserEvent(C1851260yAL event) {
        Intrinsics.checkNotNullParameter(event, "event");
        refreshColorRing$default(this, false, 1, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendsChangeEvent(C1402470mUU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        refreshColorRing$default(this, false, 1, null);
    }

    @Subscribe
    public final void onFollowStatusEvent(FollowStatus event) {
        Intrinsics.checkNotNullParameter(event, "event");
        refreshColorRing$default(this, false, 1, null);
    }

    @Subscribe
    public final void onIgnoreCloseFriendEvent(C8160030p event) {
        Intrinsics.checkNotNullParameter(event, "event");
        refreshColorRing$default(this, false, 1, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNoticeCountClearEvent(C1862130yRs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog.i("session list receive clear=1 event");
        handleNoticeListUpdate();
    }

    @Subscribe
    public final void onSessionListLiveStateChange(C504910JkM event) {
        Intrinsics.checkNotNullParameter(event, "event");
        logLiveShow();
    }

    public final void setRecUserManager(RecUserManager recUserManager) {
        if (recUserManager != null) {
            recUserManager.LIZLLL = new ALambdaS867S0100000_36(this, 593);
        } else {
            recUserManager = null;
        }
        this.recUserManager = recUserManager;
    }

    public boolean acceptThisCellModel(BaseCellModel cellModel) {
        Intrinsics.checkNotNullParameter(cellModel, "cellModel");
        Integer cardType = cellModel.getCardType();
        if (cardType != null && cardType.intValue() == 20001) {
            return true;
        }
        return false;
    }

    public final boolean isPageReallyVisible(boolean z) {
        if (!z) {
            return false;
        }
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Activity activity = (Activity) getInjectionAware().get(Activity.class, null);
        c1736950vByLIZJ.getClass();
        if (C1736950vBy.LJI(activity, false, false)) {
            return false;
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public long loadMore(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (C1859830yOA.f3836t) {
            return 0L;
        }
        return requestLoadMore(from);
    }

    @Subscribe
    public final void onAudioHintMsgEvent(C503770JiW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        NoticeSessionUtilsKt.LIZJ("SessionListLogic_onAudioHintMsgEvent", new ALambdaS537S0200000_12(this, event, 43), true);
    }

    @Subscribe
    public final void onFireSwitchUpdate(C1730060v0r event) {
        Intrinsics.checkNotNullParameter(event, "event");
        NoticeSessionUtilsKt.LIZJ("SessionListLogic_onFireSwitchUpdate", new ALambdaS843S0100000_12(this, 162), true);
    }

    @Subscribe
    public final void onHideGreeting(C1728080uxf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BaseSessionListLogic.Companion.getClass();
        C1754030vdW c1754030vdW = BaseSessionListLogic.greetingManager;
        String cid = event.LIZ;
        c1754030vdW.getClass();
        Intrinsics.checkNotNullParameter(cid, "cid");
    }

    private final void clearSnapshot(String str) {
        if (C01G2.LIZ(2)) {
            this.snapShotItems.clear();
            SessionListLogicPreloader.LJ.getClass();
            C1852610yCW<List<C1857650yKe>> c1852610yCW = SessionListLogicPreloader.LJFF;
            c1852610yCW.LIZIZ = null;
            c1852610yCW.LIZJ = false;
            this.needSnapShot = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearSnapshot from ");
            sb.append(str);
            IMLog.i(StringBuilderCache.release(sb));
        }
    }

    private final void refreshSnapshot(TraceLog traceLog) {
        List<SessionInteract> listInterceptSessionInteract = interceptSessionInteract(this.snapShotItems, traceLog);
        MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
        MessageListPerfMonitor.LIZIZ();
        messageListPerfMonitor.LJIIJJI("onCreate");
        if (IMTabPercentTailOptExp.LIZ()) {
            ForceDoFrameMessage.LIZ();
        }
        if (IMInitSessionLoadMore.LIZIZ) {
            setState(new ALambdaS485S0200000_12((List) listInterceptSessionInteract, (List<? extends SessionInteract>) traceLog, (TraceLog) 135));
        } else {
            setState(new ALambdaS485S0200000_12((List) listInterceptSessionInteract, (List<? extends SessionInteract>) traceLog, (TraceLog) 136));
        }
    }

    public boolean acceptThisExternalInteract(AbstractC1861480yQp external) {
        Intrinsics.checkNotNullParameter(external, "external");
        if (!PlatformAbility.LIZIZ.getAwemeNotice().LJJIIJ()) {
            return true;
        }
        EcomSessionListLogic.Companion.getClass();
        if (!EcomSessionListLogic.whiteListNoticeId.contains(external.a)) {
            return true;
        }
        return false;
    }

    public final List<SessionInteract> buildReadOnlyItems(List<? extends SessionInteract> inList) {
        Intrinsics.checkNotNullParameter(inList, "inList");
        this.readOnlySortedSessionList.clear();
        this.readOnlySortedSessionList.addAll(inList);
        this.readOnlySessionInteractMap.clear();
        for (SessionInteract sessionInteract : inList) {
            this.readOnlySessionInteractMap.put(sessionInteract.a, sessionInteract);
        }
        return this.readOnlySortedSessionList;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendsActionEvent(C1851020y9x event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!C1721360ump.LIZ()) {
            return;
        }
        int i = event.LIZ;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getFriends().LJJI();
        if (i != 1) {
            int i2 = event.LIZ;
            platformAbility.getFriends().LJIILLIIL();
            if (i2 != 0) {
                return;
            }
        }
        refreshColorRing$default(this, false, 1, null);
    }

    @Subscribe
    public final void onUserUpdate(C1853250yDY event) {
        String nickName;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get event => ");
        sb.append(event.LIZ);
        sb.append(' ');
        IMUser iMUser = event.LIZJ;
        if (iMUser != null) {
            nickName = iMUser.getNickName();
        } else {
            nickName = null;
        }
        sb.append(nickName);
        NoticeSessionUtilsKt.LIZLLL("ripsSession/onUserUpdate", StringBuilderCache.release(sb));
        NoticeSessionUtilsKt.LIZJ("SessionListLogic_onUserUpdate", new ALambdaS561S0200000_36(this, event, 115), true);
    }

    public final void stopActiveStatusAccurateJob(String str) {
        if (!this.isActiveStatusAccurateReport) {
            return;
        }
        Job job = this.activeStatusAccurateJob;
        if (job != null) {
            JobKt__JobKt.cancel$default(job, str, null, 2, null);
        }
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sessionList stopActiveStatusAccurateJob,reason=");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public final void updateBusinessData(List<BaseCellModel> list) {
        BaseSessionListLogic.Companion.getClass();
        Collection<BaseCellModel> collectionValues = BaseSessionListLogic.businessSessionMapGlobal.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        C1861700yRB.LIZ(CollectionsKt___CollectionsKt.toList(collectionValues), new ALambdaS920S0100000_36(this, 289), new ALambdaS973S0100000_36(this, 26), new ALambdaS896S0100000_12(this, 449), this);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic$startActiveStatusAccurateJob$1", f = "SessionListLogic.kt", i = {}, l = {1796, 1805}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic$startActiveStatusAccurateJob$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionListLogic.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Lazy lazy = ActiveStatusAccurateHelper.LIZ;
                long jLIZIZ = ((C1853280yDb) IMActiveStatusAccurateSetting.LIZIZ.getValue()).LIZIZ();
                this.label = 1;
                if (DelayKt.delay(jLIZIZ, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Flow flow = FlowKt.flow(new SessionListLogic$startActiveStatusAccurateJob$1$heartbeatFlow$1(null));
            final SessionListLogic sessionListLogic = SessionListLogic.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.091L
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    int iIntValue = ((Number) obj2).intValue();
                    if (ActiveStatusAccurateHelper.LIZLLL("session_list")) {
                        sessionListLogic.reportUserActiveStatusAccurate(iIntValue);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 2;
            if (flow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    private final long requestLoadMore(String str) {
        if (isC() && C1859830yOA.LJIIIIZZ().a == 0) {
            IMLog.i("SessionListLogic", "no is init start not loadMore");
            return 0L;
        }
        if (!this.enableLoadMore) {
            return 0L;
        }
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionListLogic_requestLoadMore from=");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI(ProfileManager.VERSION);
        AsyncRangeInfo asyncRangeInfo = new AsyncRangeInfo();
        asyncRangeInfo.LIZ = -1;
        asyncRangeInfo.LIZIZ = C1859830yOA.LJIIIIZZ().l;
        C1859830yOA.LJIIIIZZ().getClass();
        Lazy lazy = SessionCacheExperiment.LIZ;
        asyncRangeInfo.LIZLLL = 50;
        C1723450uqC.LIZ().getClass();
        C20433614qh.LJ().C2(asyncRangeInfo);
        C1866710yZG.onEventV3("load_more_chat_list");
        this.enableLoadMore = false;
        return asyncRangeInfo.LJ.LIZ;
    }

    public void autoLoadMore(int i) {
        Integer numValueOf;
        List list;
        List<InterfaceC1857730yKm> list2;
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rossl.size=");
        sb.append(this.readOnlySortedSessionList.size());
        sb.append(" p=");
        sb.append(i);
        sb.append(" ui item size = ");
        SessionListState state = getState();
        if (state != null && (list2 = state.a) != null) {
            numValueOf = Integer.valueOf(list2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        SessionListState state2 = getState();
        if (state2 == null || (list = state2.a) == null) {
            list = this.readOnlySortedSessionList;
        }
        int size = list.size() - i;
        if (!C1859830yOA.f3836t && size < C013Y.LIZIZ.LIZIZ()) {
            requestLoadMore("autoLoadMore");
        }
    }

    @Subscribe
    public final void onFullChatEvent(C1738320vEB fullChatRoomEvent) {
        Object obj;
        String str;
        Object obj2;
        Intrinsics.checkNotNullParameter(fullChatRoomEvent, "fullChatRoomEvent");
        if (Intrinsics.areEqual(fullChatRoomEvent.LIZ, "event_closed")) {
            C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 589), false);
            Map<String, Object> map = fullChatRoomEvent.LIZIZ;
            Long l = null;
            if (map != null) {
                obj = map.get("from_single_conversation_id");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Map<String, Object> map2 = fullChatRoomEvent.LIZIZ;
            if (map2 != null) {
                obj2 = map2.get("stay_chat_room_time");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof Long) {
                l = (Long) obj2;
            }
            if (str != null && str.length() != 0 && l != null) {
                C20553215Nv.LIZIZ.LJJIII().LJIILL(l.longValue(), str);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void openConversation(String cid) {
        ChatRoomEnterType chatRoomEnterType;
        String strValueOf;
        Intrinsics.checkNotNullParameter(cid, "cid");
        SessionInteract sessionInteract = this.sessionInteracts.get(cid);
        if (sessionInteract == null) {
            return;
        }
        if (sessionInteract.b == 0) {
            chatRoomEnterType = ChatRoomEnterType.TypeFriend;
        } else {
            chatRoomEnterType = ChatRoomEnterType.TypeGroup;
        }
        long jLJ = C1754620veT.LJ(cid);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (getTag() == 12) {
            linkedHashMap.put("from_homepage_familiar", ProfileManager.VERSION);
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context context = (Context) getInjectionAware().get(Context.class, null);
        C0LKR c0lkr = new C0LKR(chatRoomEnterType.getIntValue());
        if (jLJ == -1) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(jLJ);
        }
        c0lkr.LIZIZ = strValueOf;
        c0lkr.LIZLLL = cid;
        c0lkr.LIZIZ(linkedHashMap);
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
    }

    public final void refreshLightCell(List<? extends SessionInteract> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof SingleSessionInteract) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = ((SessionInteract) next).a;
            if (str == null) {
                int i = C1754280vdv.LIZ;
            } else {
                C1754290vdw c1754290vdw = (C1754290vdw) ((ConcurrentHashMap) C1754280vdv.LIZJ).get(str);
                if (c1754290vdw != null && c1754290vdw.LIZIZ) {
                    arrayList2.add(next);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lightInteraction start refresh request with ");
        sb.append(arrayList2.size());
        sb.append(" items");
        NoticeSessionUtilsKt.LIZLLL("ripsSession/batchRefresh", StringBuilderCache.release(sb));
        batchRefresh(arrayList2, "lightInteraction");
    }

    public final void startActiveStatusAccurateJob(String str) {
        if (!this.isActiveStatusAccurateReport) {
            return;
        }
        Job job = this.activeStatusAccurateJob;
        if (job != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop old, start new, source=");
            sb.append(str);
            JobKt__JobKt.cancel$default(job, StringBuilderCache.release(sb), null, 2, null);
        }
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sessionList startActiveStatusAccurateJob,source=");
        sb2.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        this.activeStatusAccurateJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null)), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.needSnapShot = true;
        this.enableLoadMore = true;
        this.logHelper = new C1860970yQ0();
        this.converters$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS561S0200000_36(injectionAware, this, 112));
        this.sessionInteracts = new ConcurrentHashMap<>();
        this.noticeInteracts = new ConcurrentHashMap<>();
        this.refreshTaskGroup$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 594));
        this.deletedData = new LinkedHashMap();
        this.readOnlySortedSessionList = new ArrayList();
        this.readOnlySessionInteractMap = new LinkedHashMap();
        this.visitMap = new LinkedHashMap();
        this.readVisibleCellList = new ArrayList();
        this.layoutManagerApi$delegate = getInjectionAware().LJI(this, LayoutManagerApi.class, null);
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.onChangeListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 588));
        this.notSeeHimListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 585));
        this.refreshRequester = new InterfaceC1861840yRP() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic$refreshRequester$1
            @Override // X.InterfaceC1861840yRP
            public final void LIZ(SessionInteract target) {
                Intrinsics.checkNotNullParameter(target, "target");
                NoticeSessionUtilsKt.LIZJ("SessionListLogic_refresh", new ALambdaS310S0300000_36(target, this, this.LIZ, 30), true);
            }

            @Override // X.InterfaceC1861840yRP
            public final void LIZIZ(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                NoticeSessionUtilsKt.LIZJ("SessionListLogic_refresh_byInteractId", new ALambdaS163S1200000_36(this.LIZ, id, this, 12), true);
            }
        };
        this.interactContext = new InterfaceC1861800yRL() { // from class: X.0yR9
            @Override // X.InterfaceC1861800yRL
            public final InterfaceC1861840yRP LIZ() {
                return this.LIZ.getRefreshRequester();
            }

            @Override // X.InterfaceC1861800yRL
            public final Integer getTabName() {
                return Integer.valueOf(this.LIZ.getTag());
            }
        };
        this.snapShotItems = new ArrayList();
        EnterMessageListActivityParams enterMessageListActivityParams = (EnterMessageListActivityParams) getInjectionAware().LIZ(EnterMessageListActivityParams.class, "key_enter_param");
        this.enterParams = enterMessageListActivityParams;
        this.mobContext = new C1860220yOn("attachView", (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), getTag(), C1863320yTn.LIZJ(enterMessageListActivityParams != null ? enterMessageListActivityParams.getEnterFrom() : null));
        this.traceLogForInit = new TraceLog(System.currentTimeMillis());
        doOnInit();
        this.mUid = C568800MCl.LIZLLL();
        this.firstResume = true;
        this.needDelSnapInteract = true;
        this.recHelloFilter = new C505040JkZ();
        this.firstDeleteSnapshot = true;
    }

    private final void refreshColorRing(boolean z) {
        SingleSessionInteract singleSessionInteract;
        C1857620yKb c1857620yKb;
        String uid;
        Integer numLJJJJIZL;
        C1857620yKb c1857620yKb2;
        C1857620yKb c1857620yKb3;
        if (!C1721360ump.LIZ()) {
            return;
        }
        List<SessionInteract> listAssembleListData = assembleListData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listAssembleListData) {
            SessionInteract sessionInteract = (SessionInteract) obj;
            Integer numLJIILIIL = null;
            if ((sessionInteract instanceof SingleSessionInteract) && (singleSessionInteract = (SingleSessionInteract) sessionInteract) != null) {
                if (((Boolean) ImChatColorRingBlueSetting.LIZ.getValue()).booleanValue()) {
                    C1857660yKf c1857660yKfLJJIFFI = singleSessionInteract.LJIIJ();
                    if ((c1857660yKfLJJIFFI instanceof C1857620yKb) && (c1857620yKb = (C1857620yKb) c1857660yKfLJJIFFI) != null && C1851590yAs.LIZ(singleSessionInteract.LJIJJ().LJJIFFI) == c1857620yKb.LJIILJJIL()) {
                        IMUser iMUser = singleSessionInteract.LJIJJ().LJJIFFI;
                        if (iMUser != null) {
                            uid = iMUser.getUid();
                        } else {
                            uid = null;
                        }
                        LruCache<String, String> lruCache = C1851590yAs.LIZ;
                        if (uid == null) {
                            numLJJJJIZL = null;
                        } else {
                            numLJJJJIZL = PlatformAbility.LIZIZ.getMoment().LJJJJIZL(uid);
                        }
                        C1857660yKf c1857660yKfLJJIFFI2 = singleSessionInteract.LJIIJ();
                        if ((c1857660yKfLJJIFFI2 instanceof C1857620yKb) && (c1857620yKb2 = (C1857620yKb) c1857660yKfLJJIFFI2) != null) {
                            numLJIILIIL = c1857620yKb2.LJIILIIL();
                        }
                        if (!Intrinsics.areEqual(numLJJJJIZL, numLJIILIIL)) {
                        }
                    }
                    arrayList.add(obj);
                } else {
                    C1857660yKf c1857660yKfLJJIFFI3 = singleSessionInteract.LJIIJ();
                    if (!(c1857660yKfLJJIFFI3 instanceof C1857620yKb) || (c1857620yKb3 = (C1857620yKb) c1857660yKfLJJIFFI3) == null || C1851590yAs.LIZ(singleSessionInteract.LJIJJ().LJJIFFI) != c1857620yKb3.LJIILJJIL()) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        batchRefresh(arrayList, "refreshColorRing");
    }

    public final void reportUserActiveStatusAccurate(int i) {
        LayoutManagerApi layoutManagerApi = getLayoutManagerApi();
        if (layoutManagerApi != null) {
            int iFindFirstCompletelyVisibleItemPosition = layoutManagerApi.findFirstCompletelyVisibleItemPosition();
            int iFindLastCompletelyVisibleItemPosition = layoutManagerApi.findLastCompletelyVisibleItemPosition();
            IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sessionList-reportUserActiveStatusAccurate,reportIndex=");
            sb.append(i);
            sb.append(",first=");
            sb.append(iFindFirstCompletelyVisibleItemPosition);
            sb.append(",end=");
            sb.append(iFindLastCompletelyVisibleItemPosition);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iFindFirstCompletelyVisibleItemPosition, iFindLastCompletelyVisibleItemPosition);
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iFindFirstCompletelyVisibleItemPosition, iFindLastCompletelyVisibleItemPosition);
            if (iCoerceAtMost > iCoerceAtLeast) {
                return;
            }
            while (true) {
                if (iCoerceAtMost >= 0 && iCoerceAtMost < this.readOnlySortedSessionList.size()) {
                    SessionInteract sessionInteract = this.readOnlySortedSessionList.get(iCoerceAtMost);
                    if (sessionInteract instanceof SingleSessionInteract) {
                        SingleSessionInteract singleSessionInteract = (SingleSessionInteract) sessionInteract;
                        IMUser iMUser = singleSessionInteract.LJIJJ().LJJIFFI;
                        if (iMUser != null && ActiveStatusAccurateHelper.LIZ(iMUser)) {
                            boolean zLJIIJJI = singleSessionInteract.LJIIJ().LJIIJJI();
                            SessionListUserActiveViewModel sessionListUserActiveViewModel = singleSessionInteract.n;
                            String conversationId = singleSessionInteract.LJIJI().getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            Long lCl1 = sessionListUserActiveViewModel.cl1(singleSessionInteract.LJIJJ().LJIJJ, conversationId);
                            if (lCl1 != null) {
                                long jLongValue = lCl1.longValue();
                                if (jLongValue > 0) {
                                    ActiveStatusAccurateHelper.LIZJ(i, Long.valueOf(jLongValue), "session_list", iMUser.getUid(), zLJIIJJI);
                                }
                            }
                        }
                    }
                }
                if (iCoerceAtMost != iCoerceAtLeast) {
                    iCoerceAtMost++;
                } else {
                    return;
                }
            }
        } else {
            IMLog2.LIZJ(IMModuleTag.ACTIVE_STATUS, "sessionList-reportUserActiveStatusAccurate but layoutManagerApi is null");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void buildFullInteracts(com.bytedance.im.core.model.metrics.TraceLog r15) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic.buildFullInteracts(com.bytedance.im.core.model.metrics.TraceLog):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onDeleteSessionData(AbstractC1860600yPP data, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        deleteIMSession(data, traceLog);
    }

    private final void deleteIMSession(AbstractC1860600yPP abstractC1860600yPP, TraceLog traceLog) {
        SessionInteract sessionInteractRemove = this.sessionInteracts.remove(abstractC1860600yPP.LIZ.getConversationId());
        if (sessionInteractRemove != null) {
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS132S0400000_12(sessionInteractRemove, this, traceLog, abstractC1860600yPP, 8));
        }
    }

    private final void recordSaveDraftBegin(UpdateConversationInfo updateConversationInfo, String str) {
        String str2;
        String str3 = null;
        if (updateConversationInfo != null) {
            str2 = updateConversationInfo.LIZ;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str2, "saveDraftOpt")) {
            if (updateConversationInfo != null) {
                str3 = updateConversationInfo.LIZ;
            }
            if (!Intrinsics.areEqual(str3, "saveDraft")) {
                return;
            }
        }
        InputMobMonitor.LIZJ(str);
    }

    private final void recordSaveDraftEnd(UpdateConversationInfo updateConversationInfo, String str) {
        String str2;
        String str3 = null;
        if (updateConversationInfo != null) {
            str2 = updateConversationInfo.LIZ;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str2, "saveDraftOpt")) {
            if (updateConversationInfo != null) {
                str3 = updateConversationInfo.LIZ;
            }
            if (!Intrinsics.areEqual(str3, "saveDraft")) {
                return;
            }
        }
        InputMobMonitor.LIZLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onQuerySessionData(Map<String, AbstractC1860600yPP> dataList, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        TraceLog.Companion companion = TraceLog.LJI;
        traceLog.LIZIZ("oqsd1", false);
        this.isRetryingLoadMore = false;
        onQueryData(dataList, traceLog);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onUpdateBusinessData(List<BaseCellModel> list, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        NoticeSessionUtilsKt.LIZJ("SessionListLogic_onUpdateBusinessData", new ALambdaS310S0300000_36(this, (SessionListLogic) list, (List<BaseCellModel>) traceLog, (TraceLog) 27), true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onUpdateExternalInteract(AbstractC1861480yQp external, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(external, "external");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        if (!acceptThisExternalInteract(external)) {
            return;
        }
        NoticeSessionUtilsKt.LIZJ("SessionListLogic_onUpdateExternalInteract", new ALambdaS310S0300000_36(external, this, traceLog, 29), true);
    }

    public final void deleteExternalInteract(String str, final TraceLog traceLog) {
        this.noticeInteracts.remove(str);
        final List<SessionInteract> listAssembleListData = assembleListData();
        if (IMFluencyTaskPoolExperimentV1.LIZ()) {
            IMFluencyTaskPoolMgr.LIZLLL("session_list").LIZJ(new InterfaceC2334901GLd() { // from class: X.0Jhq
                @Override // X.InterfaceC2334901GLd
                public final boolean LIZ() {
                    return false;
                }

                @Override // X.InterfaceC2334901GLd
                public final void doPause() {
                }

                @Override // X.InterfaceC2334901GLd
                public final String getKey() {
                    return "SessionListLogic_onDeleteExternalInteract";
                }

                @Override // X.InterfaceC2334901GLd
                public final void doResume() {
                    LIZIZ();
                }

                @Override // X.InterfaceC2334901GLd
                public final FluencyTaskType getScheduleType() {
                    return FluencyTaskType.DEFAULT;
                }

                @Override // X.InterfaceC2334901GLd
                public final void LIZIZ() {
                    SessionListLogic.onRefreshUI$default(this.LIZ, listAssembleListData, null, false, false, null, traceLog, "del", 22, null);
                }
            });
        } else {
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS286S0300000_12(this, (SessionListLogic) listAssembleListData, (List<? extends SessionInteract>) traceLog, (TraceLog) 16));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void onDeleteExternalInteract(String id, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        if (((Boolean) ABIMDeleteSessionSyncSetting.LIZ.getValue()).booleanValue()) {
            NoticeSessionUtilsKt.LIZJ("SessionListLogic_onDeleteExternalInteract", new ALambdaS163S1200000_36(this, id, traceLog, 11), true);
        } else {
            deleteExternalInteract(id, traceLog);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic
    public void onSessionShowMob(int i, C1858880yMd c1858880yMd) {
        String str;
        if (i >= 0 && i < this.readOnlySortedSessionList.size()) {
            SessionInteract sessionInteract = this.readOnlySortedSessionList.get(i);
            LifecycleOwner lifecycleOwner = null;
            if (c1858880yMd != null) {
                str = c1858880yMd.LIZ;
                lifecycleOwner = c1858880yMd.LIZIZ;
            } else {
                str = null;
            }
            sessionInteract.LJIILLIIL(new C1860220yOn(str, lifecycleOwner, getTag(), this.mobContext.LJ));
        }
    }

    @Override // X.InterfaceC503730JiS
    public void batchRefresh(List<? extends SessionInteract> items, String from) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(from, "from");
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionListLogic_batchRefresh#");
        sb.append(from);
        traceLog.LIZIZ(StringBuilderCache.release(sb), true);
        if (this.destroy || items.isEmpty()) {
            return;
        }
        NoticeSessionUtilsKt.LIZJ("SessionListLogic_batchRefresh", new ALambdaS101S1300000_36((List) items, (List<? extends SessionInteract>) this, (SessionListLogic) traceLog, (TraceLog) from, (String) 3), true);
    }

    private final void onQueryData(final Map<String, AbstractC1860600yPP> map, final TraceLog traceLog) {
        Object next;
        IMSessionInteract iMSessionInteractLIZ;
        traceLog.LIZIZ("SessionListLogic_onQueryData", true);
        deleteSnapshotIfExist();
        for (AbstractC1860600yPP abstractC1860600yPP : map.values()) {
            Iterator<T> it = getConverters().iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            } while (!((InterfaceC1861790yRK) next).LIZIZ(abstractC1860600yPP.LIZ));
            InterfaceC1861790yRK interfaceC1861790yRK = (InterfaceC1861790yRK) next;
            if (interfaceC1861790yRK != null && (iMSessionInteractLIZ = interfaceC1861790yRK.LIZ(abstractC1860600yPP)) != null) {
                iMSessionInteractLIZ.LJIIJJI(this.interactContext);
                SessionInteract sessionInteract = this.sessionInteracts.get(iMSessionInteractLIZ.a);
                if (sessionInteract != null) {
                    iMSessionInteractLIZ.LJIIIIZZ(sessionInteract);
                }
                this.sessionInteracts.put(iMSessionInteractLIZ.a, iMSessionInteractLIZ);
            } else if (abstractC1860600yPP.LIZ.getLastMessage() == null && !ConversationExtKt.LIZIZ(abstractC1860600yPP.LIZ)) {
                this.sessionInteracts.remove(abstractC1860600yPP.LIZ.getConversationId());
            }
        }
        MessageListPerfMonitor.LIZIZ();
        final List<SessionInteract> listAssembleListData = assembleListData();
        if (IMFluencyTaskPoolExperimentV1.LIZ()) {
            IMFluencyTaskPoolMgr.LIZLLL("session_list").LIZJ(new InterfaceC2334901GLd() { // from class: X.0Jho
                @Override // X.InterfaceC2334901GLd
                public final boolean LIZ() {
                    return false;
                }

                @Override // X.InterfaceC2334901GLd
                public final void doPause() {
                }

                @Override // X.InterfaceC2334901GLd
                public final String getKey() {
                    return "SessionListLogic_onQueryData";
                }

                @Override // X.InterfaceC2334901GLd
                public final void doResume() {
                    LIZIZ();
                }

                @Override // X.InterfaceC2334901GLd
                public final FluencyTaskType getScheduleType() {
                    return FluencyTaskType.DEFAULT;
                }

                @Override // X.InterfaceC2334901GLd
                public final void LIZIZ() {
                    IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "SessionListLogic_onQueryData beforeRefresh", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("updateSize", Integer.valueOf(map.size())), TuplesKt.to("allSize", Integer.valueOf(this.getSessionInteracts().size())), TuplesKt.to("refreshSize", Integer.valueOf(listAssembleListData.size()))));
                    this.hasLoadOver = C1859830yOA.f3836t;
                    MessageListPerfMonitor.LIZ.LJIIJJI("ripsSessionQuery");
                    SessionListLogic sessionListLogic = this;
                    SessionListLogic.onRefreshUI$default(sessionListLogic, listAssembleListData, null, false, false, sessionListLogic.getIMLoadMoreStatus(), traceLog, "query", 14, null);
                }
            });
        } else {
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS132S0400000_12(traceLog, (TraceLog) map, (Map<String, AbstractC1860600yPP>) this, (SessionListLogic) listAssembleListData, (List<? extends SessionInteract>) 9));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void onBind(String id, int i) {
        UnreadState.UnreadStyle unreadStyleLIZJ;
        int iLIZLLL;
        UnreadState unreadStateLIZIZ;
        UnreadState unreadStateLIZIZ2;
        Intrinsics.checkNotNullParameter(id, "id");
        SessionInteract sessionInteract = this.readOnlySessionInteractMap.get(id);
        if (sessionInteract != null) {
            sessionInteract.LJIILJJIL(i, this.mobContext);
            UnreadState unreadStateLIZIZ3 = sessionInteract.LJIIJ().LIZIZ();
            Integer numValueOf = null;
            if (unreadStateLIZIZ3 != null) {
                unreadStyleLIZJ = unreadStateLIZIZ3.LIZJ();
            } else {
                unreadStyleLIZJ = null;
            }
            if (unreadStyleLIZJ == UnreadState.UnreadStyle.Number && (unreadStateLIZIZ2 = sessionInteract.LJIIJ().LIZIZ()) != null) {
                iLIZLLL = unreadStateLIZIZ2.LIZLLL();
            } else {
                iLIZLLL = 0;
            }
            RedPointReporter redPointReporter = RedPointReporter.a;
            String str = sessionInteract.a;
            int i2 = sessionInteract.b;
            InterfaceC1857730yKm interfaceC1857730yKmLJIIJ = sessionInteract.LJIIJ();
            if (interfaceC1857730yKmLJIIJ != null && (unreadStateLIZIZ = interfaceC1857730yKmLJIIJ.LIZIZ()) != null) {
                numValueOf = Integer.valueOf(unreadStateLIZIZ.LIZIZ());
            }
            redPointReporter.LJIIIZ(str, iLIZLLL, true, i2, numValueOf);
        }
        int iMax = Math.max(this.maxPosForEnv, i);
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJIIIIZZ("scroll_max_pos", String.valueOf(iMax));
        this.maxPosForEnv = iMax;
        if (((C1857670yKg) IMTabPercentTailOptExp.LIZIZ.getValue()).LIZLLL()) {
            C1149740fur.LIZ(0, "handle_auto_load", new ALambdaS180S0101000_36(this, i, 11));
        } else {
            autoLoadMore(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<SessionInteract> interceptSessionInteract(List<? extends SessionInteract> totalInteract, TraceLog traceLog) {
        boolean z;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        int i;
        InterfaceC1860950yPy interfaceC1860950yPy;
        C1860750yPe c1860750yPeLJ;
        Boolean boolValueOf;
        int iNextIndex;
        UnreadState.UnreadStyle unreadStyleLIZJ;
        List list;
        C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
        boolean z2 = this.hasLoadOver;
        FoldManager foldManager = c1859830yOALJIIIIZZ.h;
        foldManager.getClass();
        Intrinsics.checkNotNullParameter(totalInteract, "totalInteract");
        foldManager.LJ = false;
        if (!z2 && totalInteract.size() >= AbTestSessionFoldExp.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[5];
        if (traceLog != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        pairArr[1] = TuplesKt.to("hasLoadOver", Boolean.valueOf(z2));
        pairArr[2] = TuplesKt.to("interactSize", Integer.valueOf(totalInteract.size()));
        int i2 = AbTestSessionFoldExp.LIZJ;
        pairArr[3] = TuplesKt.to("maxFoldNumber", Integer.valueOf(i2));
        pairArr[4] = TuplesKt.to("unFlod", Boolean.valueOf(z));
        IMLog2.LJIIJ(iMModuleTag, "FoldManager_interceptSessionList begin", MapsKt__MapsKt.mapOf(pairArr));
        if (z) {
            foldManager.LJ = false;
            foldManager.LIZJ = true;
            list = totalInteract;
        } else if (AbTestSessionFoldExp.LIZIZ && IMInternalProxy.get().getRecommendFriendService().LIZ() && !foldManager.LIZJ) {
            if (!totalInteract.isEmpty() && foldManager.LIZIZ) {
                foldManager.LIZIZ = !z2;
                if (totalInteract.size() >= i2) {
                    foldManager.LIZ = 0L;
                    foldManager.LIZIZ = false;
                } else {
                    if ((totalInteract instanceof Collection) && totalInteract.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator it = totalInteract.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            InterfaceC1857730yKm interfaceC1857730yKmLJIIJ = ((SessionInteract) it.next()).LJIIJ();
                            if ((interfaceC1857730yKmLJIIJ instanceof InterfaceC1860950yPy) && (interfaceC1860950yPy = (InterfaceC1860950yPy) interfaceC1857730yKmLJIIJ) != null && (c1860750yPeLJ = interfaceC1860950yPy.LJ()) != null && (boolValueOf = Boolean.valueOf(c1860750yPeLJ.LIZLLL())) != null && boolValueOf.booleanValue() && (i = i + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    ListIterator<? extends SessionInteract> listIterator = totalInteract.listIterator(totalInteract.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            UnreadState unreadStateLIZIZ = listIterator.previous().LJIIJ().LIZIZ();
                            if (unreadStateLIZIZ != null) {
                                unreadStyleLIZJ = unreadStateLIZIZ.LIZJ();
                            } else {
                                unreadStyleLIZJ = null;
                            }
                            if (unreadStyleLIZJ == UnreadState.UnreadStyle.Number && unreadStateLIZIZ.LIZLLL() > 0) {
                                iNextIndex = listIterator.nextIndex();
                                break;
                            }
                        } else {
                            iNextIndex = -1;
                            break;
                        }
                    }
                    int iMax = Math.max(iNextIndex, (AbTestSessionFoldExp.LIZ() + i) - 1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("index = ");
                    sb.append(iMax);
                    sb.append("，unReadLastSessionPos = ");
                    sb.append(iNextIndex);
                    sb.append(", x = ");
                    sb.append(AbTestSessionFoldExp.LIZ());
                    sb.append(", stickTopCount = ");
                    sb.append(i);
                    IMLog.i("FoldManager", StringBuilderCache.release(sb));
                    if (iMax >= 0 && iMax < totalInteract.size() - 1) {
                        Long lValueOf4 = Long.valueOf(totalInteract.get(iMax).c);
                        if (lValueOf4.longValue() != 0) {
                            foldManager.LIZ = lValueOf4.longValue();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("updateTimeStamp top=");
                            sb2.append(i);
                            sb2.append(", x=");
                            sb2.append(AbTestSessionFoldExp.LIZ());
                            sb2.append(", index=");
                            sb2.append(iMax);
                            sb2.append(", boundary=");
                            sb2.append(foldManager.LIZ);
                            IMLog.i("FoldManager", StringBuilderCache.release(sb2));
                        }
                    } else {
                        foldManager.LIZ = 0L;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("updateTimeStamp return with index = ");
                        sb3.append(iMax);
                        IMLog.i("FoldManager", StringBuilderCache.release(sb3));
                    }
                }
            }
            Iterator<? extends SessionInteract> it2 = totalInteract.iterator();
            int i3 = 0;
            while (true) {
                if (it2.hasNext()) {
                    SessionInteract next = it2.next();
                    if (next.c < foldManager.LIZ && next.b != 27) {
                        break;
                    }
                    i3++;
                } else {
                    i3 = -1;
                    break;
                }
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.SESSION_LIST;
            Pair[] pairArr2 = new Pair[3];
            if (traceLog != null) {
                lValueOf3 = Long.valueOf(traceLog.LIZ);
            } else {
                lValueOf3 = null;
            }
            pairArr2[0] = TuplesKt.to("opID", lValueOf3);
            pairArr2[1] = TuplesKt.to("index", Integer.valueOf(i3));
            pairArr2[2] = TuplesKt.to("interactSize", Integer.valueOf(totalInteract.size()));
            IMLog2.LJIIJ(iMModuleTag2, "FoldManager_interceptSessionList try fold", MapsKt__MapsKt.mapOf(pairArr2));
            list = totalInteract;
            if (i3 > 0) {
                int size = totalInteract.size();
                list = totalInteract;
                if (i3 < size) {
                    List listSubList = totalInteract.subList(0, i3);
                    foldManager.LJ = true;
                    list = listSubList;
                }
            }
        } else {
            if (traceLog != null) {
                lValueOf2 = Long.valueOf(traceLog.LIZ);
            } else {
                lValueOf2 = null;
            }
            IMLog2.LJIIJ(iMModuleTag, "FoldManager_interceptSessionList already unfold", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", lValueOf2)));
            list = totalInteract;
        }
        this.readVisibleCellList.clear();
        List list2 = this.readVisibleCellList;
        Intrinsics.checkNotNull(list);
        list2.addAll(list);
        C1859870yOE c1859870yOELJI = C1859830yOA.LJIIIIZZ().LJI();
        if (c1859870yOELJI != null) {
            this.readVisibleCellList.add(c1859870yOELJI);
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic, X.InterfaceC515840K4t
    public void insertOrUpdateSessionData(AbstractC1860600yPP data, UpdateConversationInfo updateConversationInfo, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        insertOrUpdate(data, updateConversationInfo, traceLog);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void onAttachToWindow(RecyclerView.ViewHolder vh, int i, String id) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(id, "id");
        SessionInteract sessionInteract = this.readOnlySessionInteractMap.get(id);
        if (sessionInteract != null) {
            sessionInteract.LJIILIIL(vh, i, this.mobContext);
        }
        this.visitMap.put(id, Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi
    public void onDetachToWindow(RecyclerView.ViewHolder vh, int i, String id) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(id, "id");
        SessionInteract sessionInteract = this.readOnlySessionInteractMap.get(id);
        if (sessionInteract != null || (sessionInteract = this.deletedData.get(id)) != null) {
            sessionInteract.LJIILL(vh, i, this.mobContext);
        }
        this.visitMap.put(id, Boolean.FALSE);
    }

    private final void insertOrUpdate(AbstractC1860600yPP abstractC1860600yPP, UpdateConversationInfo updateConversationInfo, TraceLog traceLog) {
        Object next;
        IMSessionInteract iMSessionInteractLIZ;
        Iterator<T> it = getConverters().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!((InterfaceC1861790yRK) next).LIZIZ(abstractC1860600yPP.LIZ));
        InterfaceC1861790yRK interfaceC1861790yRK = (InterfaceC1861790yRK) next;
        if (interfaceC1861790yRK != null && (iMSessionInteractLIZ = interfaceC1861790yRK.LIZ(abstractC1860600yPP)) != null) {
            iMSessionInteractLIZ.LJIIJJI(this.interactContext);
            SessionInteract sessionInteract = this.sessionInteracts.get(iMSessionInteractLIZ.a);
            if (sessionInteract != null) {
                iMSessionInteractLIZ.LJIIIIZZ(sessionInteract);
            }
            this.sessionInteracts.put(iMSessionInteractLIZ.a, iMSessionInteractLIZ);
            ALambdaS62S0500000_36 aLambdaS62S0500000_36 = new ALambdaS62S0500000_36(this, updateConversationInfo, traceLog, iMSessionInteractLIZ, abstractC1860600yPP, 4);
            long jLIZ = ABDelayTimeExperiment.LIZ();
            if (ABDelayOptExperiment.LIZ()) {
                NoticeSessionUtilsKt.LIZ(this, "SessionListLogic_insertOrUpdate_debounceTime", jLIZ, aLambdaS62S0500000_36);
            } else {
                NoticeSessionUtilsKt.LIZIZ(this, "SessionListLogic_insertOrUpdate_delay", jLIZ, aLambdaS62S0500000_36);
            }
        }
    }

    public static /* synthetic */ void refreshColorRing$default(SessionListLogic sessionListLogic, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            sessionListLogic.refreshColorRing(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshColorRing");
    }

    private final void updateRedPointReporter(SessionInteract sessionInteract, boolean z, String str, TraceLog traceLog) {
        Long lValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[3];
        Integer numValueOf = null;
        if (traceLog != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        int iLIZLLL = 0;
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        pairArr[1] = TuplesKt.to("from", str);
        pairArr[2] = TuplesKt.to("id", sessionInteract.LJIIJ().getId());
        IMLog2.LJIIJ(iMModuleTag, "SessionListLogic_updateRedPointReporter", MapsKt__MapsKt.mapOf(pairArr));
        String id = sessionInteract.LJIIJ().getId();
        if (id != null) {
            RedPointReporter redPointReporter = RedPointReporter.a;
            UnreadState unreadStateLIZIZ = sessionInteract.LJIIJ().LIZIZ();
            if (unreadStateLIZIZ != null) {
                iLIZLLL = unreadStateLIZIZ.LIZLLL();
            }
            int type = sessionInteract.LJIIJ().getType();
            UnreadState unreadStateLIZIZ2 = sessionInteract.LJIIJ().LIZIZ();
            if (unreadStateLIZIZ2 != null) {
                numValueOf = Integer.valueOf(unreadStateLIZIZ2.LIZIZ());
            }
            redPointReporter.LJIIIZ(id, iLIZLLL, z, type, numValueOf);
        }
    }

    public static /* synthetic */ void recordSaveDraftBegin$default(SessionListLogic sessionListLogic, UpdateConversationInfo updateConversationInfo, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str = "refresh";
            }
            sessionListLogic.recordSaveDraftBegin(updateConversationInfo, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordSaveDraftBegin");
    }

    public static /* synthetic */ void recordSaveDraftEnd$default(SessionListLogic sessionListLogic, UpdateConversationInfo updateConversationInfo, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str = "refresh";
            }
            sessionListLogic.recordSaveDraftEnd(updateConversationInfo, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordSaveDraftEnd");
    }

    public void onRefreshUI(List<? extends SessionInteract> list, List<? extends SessionInteract> list2, boolean z, boolean z2, SessionListState.LoadMoreStatus loadMoreStatus, TraceLog traceLog, String from) {
        Long lValueOf;
        boolean z3;
        Function0 function0;
        RecUserManager recUserManager;
        boolean zBooleanValue;
        Long lValueOf2;
        Intrinsics.checkNotNullParameter(from, "from");
        if (traceLog != null) {
            traceLog.LIZIZ("SessionListLogic_onRefreshUI", true);
        }
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[6];
        if (traceLog != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        pairArr[1] = TuplesKt.to("hasSdkDataInMap", Boolean.valueOf(C1859830yOA.LJIIIIZZ().e));
        C1859830yOA.LJIIIIZZ().getClass();
        pairArr[2] = TuplesKt.to("canPageConversation", Boolean.valueOf(C1859830yOA.LJ()));
        pairArr[3] = TuplesKt.to("cursor", Long.valueOf(C1859830yOA.LJIIIIZZ().l));
        if (list == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        pairArr[4] = TuplesKt.to("interactesIsNull", String.valueOf(z3));
        pairArr[5] = TuplesKt.to("loadMoreStatus", String.valueOf(loadMoreStatus));
        IMLog2.LJIIJ(iMModuleTag, "SessionListLogic_onRefreshUI begin", MapsKt__MapsKt.mapOf(pairArr));
        if (list != null) {
            if (!C1859830yOA.LJIIIIZZ().e) {
                C1859830yOA.LJIIIIZZ().getClass();
                if (C1859830yOA.LJ()) {
                    Pair[] pairArr2 = new Pair[4];
                    if (traceLog != null) {
                        lValueOf2 = Long.valueOf(traceLog.LIZ);
                    } else {
                        lValueOf2 = null;
                    }
                    pairArr2[0] = TuplesKt.to("opID", lValueOf2);
                    pairArr2[1] = TuplesKt.to("hasSdkDataInMap", Boolean.valueOf(C1859830yOA.LJIIIIZZ().e));
                    C1859830yOA.LJIIIIZZ().getClass();
                    pairArr2[2] = TuplesKt.to("canPageConversation", Boolean.valueOf(C1859830yOA.LJ()));
                    pairArr2[3] = TuplesKt.to("size", Integer.valueOf(list.size()));
                    IMLog2.LJIIJ(iMModuleTag, "SessionListLogic_onRefreshUI ignore refresh", MapsKt__MapsKt.mapOf(pairArr2));
                    if (loadMoreStatus == SessionListState.LoadMoreStatus.NOSDKDATA_LOADING) {
                        setState(new ALambdaS896S0100000_12(loadMoreStatus, 447));
                        return;
                    }
                    return;
                }
            }
            List<Long> list3 = ImDropMonitor.LIZ;
            function0 = null;
            ImDropMonitor.LJFF(ActionType.TAB_BUILD_INTERACT, new ALambdaS561S0200000_36(this, (SessionListLogic) list, (List<? extends SessionInteract>) 113), null);
        } else {
            function0 = null;
        }
        if (z2) {
            List<Long> list4 = ImDropMonitor.LIZ;
            ImDropMonitor.LJFF(ActionType.TAB_UPDATE_REFRESH_TASK, new ALambdaS537S0200000_12(this, (SessionListLogic) list2, (List<? extends SessionInteract>) 45), function0);
        }
        for (SessionInteract sessionInteract : this.readOnlySortedSessionList) {
            Boolean bool = this.visitMap.get(sessionInteract.a);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            sessionInteract.f = zBooleanValue;
        }
        this.enableLoadMore = C1859830yOA.LJIIIIZZ().k;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = z;
        List<SessionInteract> listInterceptSessionInteract = interceptSessionInteract(this.readOnlySortedSessionList, traceLog);
        if (z2 && this.hasLoadOver && (recUserManager = this.recUserManager) != null) {
            List<SessionInteract> sessionList = this.readOnlySortedSessionList;
            int size = listInterceptSessionInteract.size();
            Intrinsics.checkNotNullParameter(sessionList, "sessionList");
            if (recUserManager.LJFF == null) {
                recUserManager.LJI = true;
                recUserManager.LJ = CollectionsKt___CollectionsKt.toMutableList((Collection) sessionList);
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                recUserManager.LJFF = platformAbility.getRelation().LJJIZ(size, true, false);
                InterfaceC1847830y4o relation = platformAbility.getRelation();
                platformAbility.getRelation().LJJJLZIJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("markBizLoadOver: ");
                sb.append(recUserManager.LJFF);
                relation.LJJJJL(10, StringBuilderCache.release(sb));
                C1866710yZG.LJFF("rec_user_im_refactor_biz_load_over", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("biz_count", String.valueOf(size))));
            }
        }
        if (from.length() > 0) {
            List<Long> list5 = ImDropMonitor.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("20_");
            sb2.append(from);
            ImDropMonitor.LJI(StringBuilderCache.release(sb2));
        }
        List<Long> list6 = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.TAB_UPDATE_SET_STATE, new ALambdaS8S0600000_12(this, (SessionListLogic) traceLog, (TraceLog) list, (List<? extends SessionInteract>) listInterceptSessionInteract, (List<? extends SessionInteract>) loadMoreStatus, (SessionListState.LoadMoreStatus) booleanRef, (Ref.BooleanRef) 0), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onRefreshUI$default(SessionListLogic sessionListLogic, List list, List list2, boolean z, boolean z2, SessionListState.LoadMoreStatus loadMoreStatus, TraceLog traceLog, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                list = null;
            }
            if ((i & 2) != 0) {
                list2 = null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                z2 = true;
            }
            if ((i & 16) != 0) {
                loadMoreStatus = null;
            }
            if ((i & 32) != 0) {
                traceLog = null;
            }
            if ((i & 64) != 0) {
                str = "";
            }
            sessionListLogic.onRefreshUI(list, list2, z, z2, loadMoreStatus, traceLog, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRefreshUI");
    }
}
