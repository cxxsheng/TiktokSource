package com.ss.android.ugc.aweme.live.cache;

import X.C1EWD;
import X.InterfaceC787010UnI;
import X.InterfaceC938730aQW;
import Y.AConsumerS106S0100000_19;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveStatusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveCachePoolOpt;
import com.ss.android.ugc.aweme.experiment.LiveUnreadGenTImeOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.base.ICheckLiveStateService;
import com.ss.android.ugc.aweme.live.cache.LiveCacheManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.internal.functions.Functions;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS195S1100000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes16.dex */
public final class LiveCacheManager {
    public static InterfaceC938730aQW callback;
    public static Disposable expiredCheckDisposable;
    public static Function2<? super List<? extends Aweme>, ? super Integer, Unit> lastAllResultCallback;
    public static String lastExempt;
    public static List<String> lastExemptList;
    public static Function2<? super Aweme, ? super Integer, Unit> lastOneResultCallback;
    public static long lastRequestTs;
    public static final LiveCacheManager INSTANCE = new LiveCacheManager();
    public static final ConcurrentHashMap<String, Aweme> pool = new ConcurrentHashMap<>();
    public static final Set<String> exemptGIDList = new LinkedHashSet();
    public static final Lazy checkLiveStateService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(904));
    public static final Lazy enablePersonalRecommend$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(905));

    private final void refreshPool() {
        toggleHotUpdateDataList("request_type_reload");
    }

    public final void toggleHotUpdateRequestForDebug() {
        toggleHotUpdateDataList("client_cache_pool");
    }

    private final ICheckLiveStateService getCheckLiveStateService() {
        return (ICheckLiveStateService) checkLiveStateService$delegate.getValue();
    }

    private final boolean getEnablePersonalRecommend() {
        return ((Boolean) enablePersonalRecommend$delegate.getValue()).booleanValue();
    }

    public final void refreshForDebug() {
        C1EWD.LIZJ(4, "LiveCacheManager", "refreshForDebug()");
        toggleHotUpdateRequestForDebug();
    }

    private final void clearExemptGIDList() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear exemptGIDList, before the list = ");
        Set<String> set = exemptGIDList;
        sb.append(set);
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
        set.clear();
    }

    public final String getCurrentRoomIdsForDebug() {
        Set<String> setKeySet = pool.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        return CollectionsKt___CollectionsKt.joinToString$default(setKeySet, "\n", null, null, 0, null, null, 62, null);
    }

    public final void peekCurrentPool() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("peekCurrentPool=");
        sb.append(poolContentString());
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
    }

    static {
        C1EWD.LIZJ(4, "LiveCacheManager", "init()");
    }

    private final void clearPool() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearPool(), before clear, pool size = ");
        ConcurrentHashMap<String, Aweme> concurrentHashMap = pool;
        sb.append(concurrentHashMap.size());
        sb.append(", poolDetail = ");
        sb.append(concurrentHashMap);
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
        concurrentHashMap.clear();
    }

    private final void registerHotUpdateResponseCallback() {
        if (callback == null) {
            InterfaceC938730aQW interfaceC938730aQW = new InterfaceC938730aQW() { // from class: X.0aQH
                @Override // X.InterfaceC938730aQW
                public final void LIZ(String triggerReason, int i, String awemeId, FeedItemList feedItemList) {
                    List<Aweme> items;
                    List<Aweme> items2;
                    Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
                    Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onResponse(reason = ");
                    sb.append(triggerReason);
                    sb.append(", replaceType=");
                    sb.append(i);
                    sb.append(", awemeId=");
                    sb.append(awemeId);
                    sb.append(", feedItemList=");
                    sb.append(feedItemList);
                    C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onResponse: response = ");
                    if (feedItemList != null) {
                        items = feedItemList.getItems();
                    } else {
                        items = null;
                    }
                    sb2.append(FormatExtensionKtKt.toJSONString(items));
                    C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb2));
                    if (feedItemList != null && (items2 = feedItemList.getItems()) != null) {
                        LiveCacheManager.INSTANCE.put(items2, "data_come_from_server");
                    }
                    LiveCacheManager liveCacheManager = LiveCacheManager.INSTANCE;
                    liveCacheManager.peekCurrentPool();
                    liveCacheManager.pendingAsyncObtaining();
                }
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerHotUpdateResponseCallback(), new callback added ");
            sb.append(callback);
            C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
            INSTANCE.getCheckLiveStateService().LLIIIJ("homepage_hot_cache", interfaceC938730aQW);
            callback = interfaceC938730aQW;
        }
    }

    private final String buildRequestRoomIds() {
        ArrayList arrayList = new ArrayList(exemptGIDList);
        Set<String> setKeySet = pool.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toHashSet(arrayList), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildRequestRoomIds, res = ");
        sb.append(strJoinToString$default);
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
        return strJoinToString$default;
    }

    private final void collectUnreadLive() {
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collectUnreadLive(), pool keys = ");
        ConcurrentHashMap<String, Aweme> concurrentHashMap = pool;
        sb.append(concurrentHashMap.keySet());
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
        if (concurrentHashMap.size() > 0) {
            Set<String> setKeySet = concurrentHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (LiveUnreadGenTImeOpt.LIZ()) {
                Map.Entry entryLIZJ = IMExtKt.LIZJ(concurrentHashMap);
                if (entryLIZJ != null && (aweme = (Aweme) entryLIZJ.getValue()) != null) {
                    jCurrentTimeMillis = aweme.getCreateTime();
                } else {
                    jCurrentTimeMillis = 0;
                }
            }
            Lazy lazy = LiveCachePoolHelper.LIZ;
            LiveCachePoolHelper.LIZ(jCurrentTimeMillis / 1000, CollectionsKt___CollectionsKt.toList(setKeySet));
        }
    }

    private final void expiredCheck() {
        C1EWD.LIZJ(4, "LiveCacheManager", "expiredCheck()");
        Disposable disposable = expiredCheckDisposable;
        if (disposable != null) {
            disposable.dispose();
            expiredCheckDisposable = null;
            C1EWD.LIZJ(4, "LiveCacheManager", "remove last disposable");
        }
        long jLJFF = LiveCachePoolOpt.LIZIZ().LJFF() * 1000 * 60;
        C1EWD.LIZJ(4, "LiveCacheManager", "new disposable");
        expiredCheckDisposable = Observable.interval(jLJFF, jLJFF, TimeUnit.MILLISECONDS, Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS380S0000000_22.get$arr$(213), 168), Functions.LIZLLL, new Action() { // from class: X.0UdZ
            @Override // io.reactivex.functions.Action
            public final void run() {
                C1EWD.LIZJ(4, "LiveCacheManager", "disposable interval onSubscribe");
            }
        });
    }

    public final String poolContentString() {
        String strRelease = "LiveCachePool: \n";
        int i = 0;
        for (Map.Entry<String, Aweme> entry : pool.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(i);
            sb.append(": aid=");
            sb.append(entry.getKey());
            sb.append(", authorID=");
            sb.append(entry.getValue().authorUserId);
            sb.append(", ");
            sb.append(entry.getValue());
            sb.append(" \n");
            strRelease = StringBuilderCache.release(sb);
            i++;
        }
        return strRelease;
    }

    public final void pendingAsyncObtaining() {
        StringBuilder sb = new StringBuilder("0");
        if (lastOneResultCallback != null) {
            sb.append(ProfileManager.VERSION);
            Aweme awemeObtainOneWithSync = obtainOneWithSync(null);
            if (awemeObtainOneWithSync != null) {
                sb.append("2");
                recordExemptID(lastExempt);
                Function2<? super Aweme, ? super Integer, Unit> function2 = lastOneResultCallback;
                if (function2 != null) {
                    function2.invoke(awemeObtainOneWithSync, 0);
                }
            } else {
                sb.append("3");
                Function2<? super Aweme, ? super Integer, Unit> function22 = lastOneResultCallback;
                if (function22 != null) {
                    function22.invoke(null, 1009);
                }
            }
            lastOneResultCallback = null;
            lastExempt = null;
            Function2<? super List<? extends Aweme>, ? super Integer, Unit> function23 = lastAllResultCallback;
            if (function23 != null) {
                function23.invoke(null, 1001);
            }
            lastAllResultCallback = null;
            lastExemptList = null;
        }
        if (lastAllResultCallback != null) {
            sb.append("4");
            List<Aweme> listObtainAllWithSync = obtainAllWithSync(null);
            if (listObtainAllWithSync != null && (!listObtainAllWithSync.isEmpty())) {
                sb.append("5");
                recordExemptID(lastExemptList);
                Function2<? super List<? extends Aweme>, ? super Integer, Unit> function24 = lastAllResultCallback;
                if (function24 != null) {
                    function24.invoke(listObtainAllWithSync, 0);
                }
            } else {
                sb.append("6");
                Function2<? super List<? extends Aweme>, ? super Integer, Unit> function25 = lastAllResultCallback;
                if (function25 != null) {
                    function25.invoke(null, 1009);
                }
            }
            lastExemptList = null;
            lastAllResultCallback = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pendingAsyncObtaining(), processMarks=");
        sb2.append((Object) sb);
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb2));
    }

    private final void recordExemptID(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordExemptID(exemptID: ");
        sb.append(str);
        sb.append(')');
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
        if (str != null) {
            exemptGIDList.add(str);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.live.cache.LiveCacheManager$sendObtainEventLog$1", f = "LiveCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.live.cache.LiveCacheManager$sendObtainEventLog$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $callback;
        public final /* synthetic */ int $errCode;
        public final /* synthetic */ String $method;
        public final /* synthetic */ int $requestCount;
        public final /* synthetic */ int $responseCount;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, int i2, int i3, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestCount = i;
            this.$responseCount = i2;
            this.$errCode = i3;
            this.$method = str;
            this.$callback = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$requestCount, this.$responseCount, this.$errCode, this.$method, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("exempt_impression_count", this.$requestCount);
                eventMapBuilderNewBuilder.appendParam("return_count", this.$responseCount);
                eventMapBuilderNewBuilder.appendParam("error_code", this.$errCode);
                eventMapBuilderNewBuilder.appendParam("method", this.$method);
                eventMapBuilderNewBuilder.appendParam("callback", this.$callback);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_cache_pool_obtain_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.cache.LiveCacheManager", "com.ss.android.ugc.aweme.live.cache.LiveCacheManager$sendObtainEventLog$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void recordExemptID(List<String> list) {
        String strJoinToString$default;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordExemptID(exemptID: ");
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        sb.append(')');
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                INSTANCE.recordExemptID((String) it.next());
            }
        }
    }

    public final List<Aweme> obtainAllWithSync(List<String> list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("obtainAllWithSync(exemptIDs: ");
        sb.append(list);
        sb.append(')');
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
        if (!getEnablePersonalRecommend()) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("obtainAllWithSync(), before obtain, pool size = ");
        ConcurrentHashMap<String, Aweme> concurrentHashMap = pool;
        sb2.append(concurrentHashMap.size());
        sb2.append(", pool detail = ");
        sb2.append(concurrentHashMap);
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb2));
        Collection<Aweme> collectionValues = concurrentHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List<Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues);
        recordExemptID(list);
        clearPool();
        return mutableList;
    }

    public final Aweme obtainOneWithSync(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("obtainOneWithSync(exemptID: ");
        sb.append(str);
        sb.append(')');
        C1EWD.LIZJ(6, "LiveCacheManager", StringBuilderCache.release(sb));
        if (!getEnablePersonalRecommend()) {
            return null;
        }
        ConcurrentHashMap<String, Aweme> concurrentHashMap = pool;
        Map.Entry entryLIZJ = IMExtKt.LIZJ(concurrentHashMap);
        if (!concurrentHashMap.isEmpty() && entryLIZJ != null) {
            concurrentHashMap.remove(entryLIZJ.getKey());
            recordExemptID(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("obtainOneWithSync(exemptID: ");
            sb2.append(str);
            sb2.append("), return: ");
            sb2.append(entryLIZJ.getValue());
            C1EWD.LIZJ(6, "LiveCacheManager", StringBuilderCache.release(sb2));
            return (Aweme) entryLIZJ.getValue();
        }
        C1EWD.LIZJ(6, "LiveCacheManager", "getWithSync() call when pool is empty");
        return null;
    }

    public final void toggleHotUpdateDataList(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toggleHotUpdateDataList(triggerReason: ");
        sb.append(str);
        sb.append(')');
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
        registerHotUpdateResponseCallback();
        boolean zRequest = request(str);
        if (zRequest) {
            collectUnreadLive();
            clearPool();
            clearExemptGIDList();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("toggleHotUpdateDataList(triggerReason: ");
        sb2.append(str);
        sb2.append("), result = ");
        sb2.append(zRequest);
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb2));
    }

    private final boolean request(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toggleHotUpdateDataList(requestType: ");
        sb.append(str);
        sb.append(')');
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis() - lastRequestTs;
        long jLJ = LiveCachePoolOpt.LIZIZ().LJ() * 60000;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cur = ");
        sb2.append(jCurrentTimeMillis);
        sb2.append(", min=");
        sb2.append(jLJ);
        sb2.append(", ");
        StringBuilderCache.release(sb2);
        if (Intrinsics.areEqual(str, "request_type_reload")) {
            if (LiveCachePoolOpt.LIZIZ().LJIIJ() && jCurrentTimeMillis < jLJ) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("too frequent request, minInterval = ");
                sb3.append(jLJ);
                sb3.append(", but now is ");
                sb3.append(jCurrentTimeMillis);
                C1EWD.LIZJ(6, "LiveCacheManager", StringBuilderCache.release(sb3));
                return false;
            }
        } else {
            Intrinsics.areEqual(str, "request_type_interval");
        }
        getCheckLiveStateService().LJJJJZ(2, "client_cache_pool", buildRequestRoomIds(), "homepage_hot_cache");
        lastRequestTs = System.currentTimeMillis();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("send request, ts = ");
        sb4.append(lastRequestTs);
        StringBuilderCache.release(sb4);
        expiredCheck();
        return true;
    }

    private final void checkStatusAndRemove(Function0<Unit> function0) {
        String idString;
        Room room;
        LiveStatusInfo liveStatusInfo;
        User owner;
        LiveStatusInfo liveStatusInfo2;
        User liveUser;
        Collection<Aweme> collectionValues = pool.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Lazy lazy = LiveCachePoolHelper.LIZ;
        List<Aweme> list = CollectionsKt___CollectionsKt.toList(collectionValues);
        ALambdaS492S0200000_19 aLambdaS492S0200000_19 = new ALambdaS492S0200000_19((Collection) collectionValues, (Collection<Aweme>) function0, (Function0<Unit>) 90);
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            C1EWD.LIZJ(4, "LiveCachePoolHelper", "checkAlive_error intercepted by empty checking list");
            aLambdaS492S0200000_19.invoke(CollectionsKt__CollectionsKt.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (Aweme aweme : list) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            try {
                IRoom liveRoom = aweme.getLiveRoom();
                Intrinsics.checkNotNull(liveRoom, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
                room = (Room) liveRoom;
                liveStatusInfo = room.liveStatusInfo;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ca.LiveCachePoolHelper", "getUID", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (liveStatusInfo == null || liveStatusInfo.getLiveStatus() != 2 ? (owner = room.getOwner()) == null || (idString = owner.getIdString()) == null : (liveStatusInfo2 = room.liveStatusInfo) == null || (liveUser = liveStatusInfo2.getLiveUser()) == null || (idString = liveUser.getIdStr()) == null) {
                idString = "";
            }
            arrayList.add(idString);
            Lazy lazy2 = LiveCachePoolHelper.LIZ;
            arrayList2.add(String.valueOf(((IAdSupportService) lazy2.getValue()).LJIIIIZZ(aweme)));
            arrayList3.add(String.valueOf(((IAdSupportService) lazy2.getValue()).LJIIL(aweme)));
            arrayList4.add(String.valueOf(((InterfaceC787010UnI) LiveCachePoolHelper.LIZIZ.getValue()).LJ(aweme, "homepage_hot")));
            String requestId = aweme.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            arrayList5.add(requestId);
        }
        ((InterfaceC787010UnI) LiveCachePoolHelper.LIZIZ.getValue()).LJFF(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), CollectionsKt___CollectionsKt.joinToString$default(arrayList4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), CollectionsKt___CollectionsKt.joinToString$default(arrayList5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), ProfileManager.VERSION, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.live.cache.LiveCachePoolHelper$checkAlive$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second, new ALambdaS903S0100000_19(aLambdaS492S0200000_19, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 507), AFLambdaS377S0000000_19.get$arr$(391), "preview");
    }

    public final void put(List<? extends Aweme> list, String comeFrom) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(comeFrom, "comeFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("put(list=");
        sb.append(list);
        sb.append("), comeFrom=");
        sb.append(comeFrom);
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
        for (Aweme aweme : list) {
            pool.put(String.valueOf(aweme.getAid()), aweme);
        }
    }

    public final void obtainAllWithAsync(List<String> list, Function2<? super List<? extends Aweme>, ? super Integer, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("obtainAllWithASync(exemptList: ");
        sb.append(list);
        sb.append(", resultCallback: ");
        sb.append(resultCallback);
        sb.append(')');
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
        if (!getEnablePersonalRecommend()) {
            sendObtainEventLog(0, 0, "all_async", "all_async", 1008);
            resultCallback.invoke(null, 1008);
        }
        if (lastOneResultCallback != null) {
            sendObtainEventLog(0, 0, "all_async", "one_async", 1001);
            resultCallback.invoke(null, 1001);
            return;
        }
        if (lastAllResultCallback != null) {
            sendObtainEventLog(0, 0, "all_async", "all_async", 1004);
            Function2<? super List<? extends Aweme>, ? super Integer, Unit> function2 = lastAllResultCallback;
            if (function2 != null) {
                function2.invoke(null, 1004);
            }
            lastAllResultCallback = null;
            lastExemptList = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("obtainAllWithASync(), before obtain, pool size = ");
        ConcurrentHashMap<String, Aweme> concurrentHashMap = pool;
        sb2.append(concurrentHashMap.size());
        sb2.append(", pool detail = ");
        sb2.append(concurrentHashMap);
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb2));
        if (concurrentHashMap.isEmpty()) {
            C1EWD.LIZJ(4, "LiveCacheManager", "obtainAllWithASync(), refreshPool");
            refreshPool();
            lastAllResultCallback = resultCallback;
            lastExemptList = list;
            return;
        }
        checkStatusAndRemove(new ALambdaS547S0200000_22((List) list, (List<String>) resultCallback, (Function2<? super List<? extends Aweme>, ? super Integer, Unit>) 183));
    }

    public final void obtainOneWithAsync(String str, Function2<? super Aweme, ? super Integer, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("obtainOneWithAsync(exemptID: ");
        sb.append(str);
        sb.append(", resultCallback: ");
        sb.append(callback);
        sb.append(')');
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
        if (!getEnablePersonalRecommend()) {
            sendObtainEventLog(0, 0, "one_async", "one_async", 1008);
            resultCallback.invoke(null, 1008);
        }
        if (lastAllResultCallback != null) {
            sendObtainEventLog(0, 0, "one_async", "all_async", 1002);
            resultCallback.invoke(null, 1002);
            return;
        }
        if (lastOneResultCallback != null) {
            sendObtainEventLog(0, 0, "one_async", "one_async", 1003);
            Function2<? super Aweme, ? super Integer, Unit> function2 = lastOneResultCallback;
            if (function2 != null) {
                function2.invoke(null, 1003);
            }
            lastOneResultCallback = null;
            lastExempt = null;
        }
        ConcurrentHashMap<String, Aweme> concurrentHashMap = pool;
        if (!concurrentHashMap.isEmpty() && IMExtKt.LIZJ(concurrentHashMap) != null) {
            checkStatusAndRemove(new ALambdaS195S1100000_19(str, (String) resultCallback, (Function2<? super Aweme, ? super Integer, Unit>) 13));
            return;
        }
        C1EWD.LIZJ(4, "LiveCacheManager", "obtainOneWithAsync(), refreshPool");
        refreshPool();
        lastOneResultCallback = resultCallback;
        lastExempt = str;
    }

    public final void sendObtainEventLog(int i, int i2, String str, String str2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendObtainEventLog(requestCount: ");
        sb.append(i);
        sb.append(", responseCount: ");
        sb.append(i2);
        sb.append(", method: ");
        sb.append(str);
        sb.append(", callback: ");
        sb.append(str2);
        sb.append(", errCode: ");
        sb.append(i3);
        sb.append(')');
        C1EWD.LIZJ(4, "LiveCacheManager", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(i, i2, i3, str, str2, null), 3, null);
    }
}
