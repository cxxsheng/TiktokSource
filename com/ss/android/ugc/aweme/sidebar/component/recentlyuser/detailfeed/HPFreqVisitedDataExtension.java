package com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed;

import X.C08CP;
import X.C0G0B;
import X.C1050920dLT;
import X.C140R;
import X.C19470910zo;
import X.C376190EiE;
import X.C376200EiF;
import X.C376210EiG;
import X.C378370Elk;
import X.C438201gP;
import X.C556160Lkp;
import X.InterfaceC2264641Ddj;
import Y.AConsumerS96S0100000_8;
import Y.AObjectS148S0100000_8;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes54.dex */
public final class HPFreqVisitedDataExtension extends DetailFeedDataExtension<HPFreqVisitedFeedParam, C376210EiG> implements CoroutineScope {
    public static final C378370Elk Companion = new Object() { // from class: X.0Elk
    };
    public Disposable disposable;
    public int lastAidCursor;
    public int lastUserIndex;
    public int latestAidCursor;
    public int refreshTimes;
    public int latestUserIndex = -1;
    public List<String> latestUserUnreadAids = CollectionsKt__CollectionsKt.emptyList();
    public List<String> lastUserUnreadAids = CollectionsKt__CollectionsKt.emptyList();
    public String initUid = "";
    public ConcurrentHashMap<String, Boolean> hasReqUserRecentVideo = new ConcurrentHashMap<>();
    public final CoroutineContext coroutineContext = Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    public final C376200EiF state = new C376200EiF();

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension", f = "HPFreqVisitedUnreadDataExtension.kt", i = {0}, l = {BalanceExecutionNormalHighType0.ID}, m = "doLoadLatest", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$doLoadLatest$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HPFreqVisitedDataExtension.this.doLoadLatest(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension", f = "HPFreqVisitedUnreadDataExtension.kt", i = {0, 1}, l = {110, 131}, m = "doLoadMore", n = {"this", "this"}, s = {"L$0", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$doLoadMore$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433831 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2433831(Continuation<? super C2433831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HPFreqVisitedDataExtension.this.doLoadMore(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension", f = "HPFreqVisitedUnreadDataExtension.kt", i = {0}, l = {102}, m = "doRefresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$doRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433841 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2433841(Continuation<? super C2433841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HPFreqVisitedDataExtension.this.doRefresh(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension", f = "HPFreqVisitedUnreadDataExtension.kt", i = {0, 0, 0}, l = {192}, m = "doRequestAweme", n = {"this", "aids", "targetUid"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$doRequestAweme$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433851 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public C2433851(Continuation<? super C2433851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HPFreqVisitedDataExtension.this.doRequestAweme(null, null, false, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension", f = "HPFreqVisitedUnreadDataExtension.kt", i = {0, 0, 1, 1}, l = {159, 167}, m = "getAweme", n = {"this", "user", "user", "isLoadedUserAllUnreadItems"}, s = {"L$0", "L$1", "L$0", "I$0"})
    /* renamed from: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$getAweme$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433861 extends ContinuationImpl {
        public int I$0;
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C2433861(Continuation<? super C2433861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HPFreqVisitedDataExtension.this.getAweme(this);
        }
    }

    private final int decLatestUserIndex(int i) {
        return i - 1;
    }

    public final int incLastUserIndex(int i) {
        return i + 1;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean supportMultiRequest() {
        return true;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        if (this.latestUserIndex >= 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        return this.state.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        return this.state.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        return this.state.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    private final List<Aweme> currentFeedData() {
        return getFeedContext().feedDataContext().v3();
    }

    private final boolean isInitialUnreadAidsListEmpty() {
        if (isLoadingLatest()) {
            return this.latestUserUnreadAids.isEmpty();
        }
        return this.lastUserUnreadAids.isEmpty();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        int size;
        List<? extends User> list;
        C376210EiG injectData = getInjectData();
        if (injectData == null || !injectData.LIZIZ) {
            int i = this.lastUserIndex;
            C376210EiG injectData2 = getInjectData();
            if (injectData2 != null && (list = injectData2.LIZJ) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            if (i >= size) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
        if (isLoadingLatest()) {
            return;
        }
        this.state.LIZJ = true;
        BuildersKt__Builders_commonKt.launch$default(this, new C376190EiE(this, false, false, true, 11), null, new C2433871(null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        if (isLoadingMore()) {
            return;
        }
        this.state.LIZIZ = true;
        BuildersKt__Builders_commonKt.launch$default(this, new C376190EiE(this, false, true, false, 13), null, new C2433881(null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
        if (isRefreshing()) {
            return;
        }
        this.state.LIZ = true;
        BuildersKt__Builders_commonKt.launch$default(this, new C376190EiE(this, true, false, false, 14), null, new C2433891(null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleLastRelatedIndex() {
        if (this.lastAidCursor + 12 >= this.lastUserUnreadAids.size()) {
            this.lastAidCursor = 0;
            int iIncLastUserIndex = incLastUserIndex(this.lastUserIndex);
            this.lastUserIndex = iIncLastUserIndex;
            C376210EiG injectData = getInjectData();
            Intrinsics.checkNotNull(injectData);
            if (iIncLastUserIndex < injectData.LIZJ.size()) {
                C376210EiG injectData2 = getInjectData();
                Intrinsics.checkNotNull(injectData2);
                String uid = injectData2.LIZJ.get(this.lastUserIndex).getUid();
                String str = "";
                if (uid == null) {
                    uid = "";
                }
                this.lastUserUnreadAids = getUserUnreadAids(uid);
                ConcurrentHashMap<String, Integer> initialUnreadCount = ((HPFreqVisitedFeedParam) getFeedParam()).getInitialUnreadCount();
                C376210EiG injectData3 = getInjectData();
                Intrinsics.checkNotNull(injectData3);
                String uid2 = injectData3.LIZJ.get(this.lastUserIndex).getUid();
                if (uid2 != null) {
                    str = uid2;
                }
                initialUnreadCount.put(str, Integer.valueOf(this.lastUserUnreadAids.size()));
                return;
            }
            return;
        }
        this.lastAidCursor += 12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleLatestRelatedIndex() {
        int i = this.latestAidCursor;
        if (i - 12 <= 0) {
            this.latestUserIndex = decLatestUserIndex(this.latestUserIndex);
            String str = "";
            ((HPFreqVisitedFeedParam) getFeedParam()).setLatestUid("");
            if (this.latestUserIndex >= 0) {
                C376210EiG injectData = getInjectData();
                Intrinsics.checkNotNull(injectData);
                String uid = injectData.LIZJ.get(this.latestUserIndex).getUid();
                if (uid == null) {
                    uid = "";
                }
                List<String> userUnreadAids = getUserUnreadAids(uid);
                this.latestUserUnreadAids = userUnreadAids;
                this.latestAidCursor = userUnreadAids.size();
                HPFreqVisitedFeedParam hPFreqVisitedFeedParam = (HPFreqVisitedFeedParam) getFeedParam();
                C376210EiG injectData2 = getInjectData();
                Intrinsics.checkNotNull(injectData2);
                String uid2 = injectData2.LIZJ.get(this.latestUserIndex).getUid();
                if (uid2 != null) {
                    str = uid2;
                }
                hPFreqVisitedFeedParam.setLatestUid(str);
                ((HPFreqVisitedFeedParam) getFeedParam()).getInitialUnreadCount().put(((HPFreqVisitedFeedParam) getFeedParam()).getLatestUid(), Integer.valueOf(this.latestUserUnreadAids.size()));
                return;
            }
            return;
        }
        this.latestAidCursor = i - 12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean init() {
        Boolean boolValueOf;
        List<? extends User> list;
        C376210EiG injectData;
        String uid;
        List<? extends User> list2;
        User user;
        String uid2;
        List<? extends User> list3;
        User user2;
        List<? extends User> list4;
        List<? extends User> list5;
        int size = 0;
        if (getInjectData() == null || (((injectData = getInjectData()) != null && (list5 = injectData.LIZJ) != null && list5.isEmpty()) || ((HPFreqVisitedFeedParam) getFeedParam()).getInitialIndex() == -1)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error: init with empty user list:");
            C376210EiG injectData2 = getInjectData();
            if (injectData2 != null && (list = injectData2.LIZJ) != null) {
                boolValueOf = Boolean.valueOf(list.isEmpty());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(", or index == ");
            sb.append(((HPFreqVisitedFeedParam) getFeedParam()).getInitialIndex());
            ALog.e("HPFreqVisitedDataExtension", StringBuilderCache.release(sb));
            return false;
        }
        String str = "";
        if (((HPFreqVisitedFeedParam) getFeedParam()).getInitialIndex() >= 0) {
            int initialIndex = ((HPFreqVisitedFeedParam) getFeedParam()).getInitialIndex();
            C376210EiG injectData3 = getInjectData();
            if (injectData3 != null && (list4 = injectData3.LIZJ) != null) {
                size = list4.size();
            }
            if (initialIndex < size) {
                C376210EiG injectData4 = getInjectData();
                if (injectData4 == null || (list3 = injectData4.LIZJ) == null || (user2 = list3.get(((HPFreqVisitedFeedParam) getFeedParam()).getInitialIndex())) == null || (uid2 = user2.getUid()) == null) {
                    uid2 = "";
                }
                this.initUid = uid2;
            }
        }
        this.latestUserIndex = decLatestUserIndex(((HPFreqVisitedFeedParam) getFeedParam()).getInitialIndex());
        this.lastUserIndex = ((HPFreqVisitedFeedParam) getFeedParam()).getInitialIndex();
        if (this.latestUserIndex >= 0) {
            HPFreqVisitedFeedParam hPFreqVisitedFeedParam = (HPFreqVisitedFeedParam) getFeedParam();
            C376210EiG injectData5 = getInjectData();
            Intrinsics.checkNotNull(injectData5);
            String uid3 = injectData5.LIZJ.get(this.latestUserIndex).getUid();
            if (uid3 == null) {
                uid3 = "";
            }
            hPFreqVisitedFeedParam.setLatestUid(uid3);
            C376210EiG injectData6 = getInjectData();
            Intrinsics.checkNotNull(injectData6);
            String uid4 = injectData6.LIZJ.get(this.latestUserIndex).getUid();
            if (uid4 == null) {
                uid4 = "";
            }
            List<String> userUnreadAids = getUserUnreadAids(uid4);
            this.latestUserUnreadAids = userUnreadAids;
            this.latestAidCursor = userUnreadAids.size();
            ((HPFreqVisitedFeedParam) getFeedParam()).getInitialUnreadCount().put(((HPFreqVisitedFeedParam) getFeedParam()).getLatestUid(), Integer.valueOf(this.latestUserUnreadAids.size()));
        }
        HPFreqVisitedFeedParam hPFreqVisitedFeedParam2 = (HPFreqVisitedFeedParam) getFeedParam();
        C376210EiG injectData7 = getInjectData();
        if (injectData7 == null || (list2 = injectData7.LIZJ) == null || (user = (User) CollectionsKt___CollectionsKt.last((List) list2)) == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        hPFreqVisitedFeedParam2.setLastUnreadUserId(uid);
        C376210EiG injectData8 = getInjectData();
        Intrinsics.checkNotNull(injectData8);
        String uid5 = injectData8.LIZJ.get(this.lastUserIndex).getUid();
        if (uid5 == null) {
            uid5 = "";
        }
        this.lastUserUnreadAids = getUserUnreadAids(uid5);
        ConcurrentHashMap<String, Integer> initialUnreadCount = ((HPFreqVisitedFeedParam) getFeedParam()).getInitialUnreadCount();
        C376210EiG injectData9 = getInjectData();
        Intrinsics.checkNotNull(injectData9);
        String uid6 = injectData9.LIZJ.get(this.lastUserIndex).getUid();
        if (uid6 != null) {
            str = uid6;
        }
        initialUnreadCount.put(str, Integer.valueOf(this.lastUserUnreadAids.size()));
        C556160Lkp.LIZ.LJIJI(C08CP.LIZ(new ALambdaS892S0100000_8(this, 358)), new AObjectS148S0100000_8(this, 27));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init \tinitUid:");
        sb2.append(this.initUid);
        sb2.append(" initIndex:");
        sb2.append(this.lastUserIndex);
        sb2.append(" latestIndex:");
        sb2.append(this.latestUserIndex);
        ALog.i("HPFreqVisitedDataExtension", StringBuilderCache.release(sb2));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        return init();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$refresh$1", f = "HPFreqVisitedUnreadDataExtension.kt", i = {}, l = {307}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2433891(Continuation<? super C2433891> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HPFreqVisitedDataExtension.this.new C2433891(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$refresh$1$1", f = "HPFreqVisitedUnreadDataExtension.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$refresh$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Aweme>>, Object> {
            public int label;
            public final /* synthetic */ HPFreqVisitedDataExtension this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03761(HPFreqVisitedDataExtension hPFreqVisitedDataExtension, Continuation<? super C03761> continuation) {
                super(2, continuation);
                this.this$0 = hPFreqVisitedDataExtension;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03761(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Aweme>> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    HPFreqVisitedDataExtension hPFreqVisitedDataExtension = this.this$0;
                    this.label = 1;
                    obj = hPFreqVisitedDataExtension.doRefresh(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return obj;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0018 A[ADDED_TO_REGION] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003a -> B:6:0x000e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instructions count: 408
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension.C2433891.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void handleBlockUser(C1050920dLT c1050920dLT) {
        List<? extends User> list;
        Object next;
        C376210EiG injectData = getInjectData();
        if (injectData != null && (list = injectData.LIZJ) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (TextUtils.equals(c1050920dLT.LIZ, ((User) next).getUid())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            User user = (User) next;
            if (user != null) {
                boolean z = true;
                if (c1050920dLT.LIZJ != 1) {
                    z = false;
                }
                user.setBlock(z);
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$loadLatest$1", f = "HPFreqVisitedUnreadDataExtension.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$loadLatest$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2433871(Continuation<? super C2433871> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HPFreqVisitedDataExtension.this.new C2433871(continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                HPFreqVisitedDataExtension.this.getDetailPageView().showLoadLatestLoading();
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                HPFreqVisitedDataExtension$loadLatest$1$result$1 hPFreqVisitedDataExtension$loadLatest$1$result$1 = new HPFreqVisitedDataExtension$loadLatest$1$result$1(HPFreqVisitedDataExtension.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, hPFreqVisitedDataExtension$loadLatest$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            HPFreqVisitedDataExtension hPFreqVisitedDataExtension = HPFreqVisitedDataExtension.this;
            hPFreqVisitedDataExtension.state.LIZJ = false;
            hPFreqVisitedDataExtension.getDetailPageView().onLoadLatestResult((List) obj, HPFreqVisitedDataExtension.this.hasLatest());
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$loadMore$1", f = "HPFreqVisitedUnreadDataExtension.kt", i = {}, l = {355}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$loadMore$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2433881(Continuation<? super C2433881> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HPFreqVisitedDataExtension.this.new C2433881(continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                HPFreqVisitedDataExtension.this.getDetailPageView().showLoadMoreLoading();
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                HPFreqVisitedDataExtension$loadMore$1$result$1 hPFreqVisitedDataExtension$loadMore$1$result$1 = new HPFreqVisitedDataExtension$loadMore$1$result$1(HPFreqVisitedDataExtension.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, hPFreqVisitedDataExtension$loadMore$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            HPFreqVisitedDataExtension hPFreqVisitedDataExtension = HPFreqVisitedDataExtension.this;
            hPFreqVisitedDataExtension.state.LIZIZ = false;
            hPFreqVisitedDataExtension.getDetailPageView().onLoadMoreResult((List) obj, HPFreqVisitedDataExtension.this.hasMore());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
    
        r8.add(r6, r5);
        r6 = r6 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> buildFullLoadLatestData(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r10) {
        /*
            r9 = this;
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.List r0 = r9.currentFeedData()
            r8.addAll(r0)
            java.util.Iterator r7 = r10.iterator()
            r6 = 0
        L11:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r5 = r7.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = (com.ss.android.ugc.aweme.feed.model.Aweme) r5
            java.util.Iterator r4 = r8.iterator()
        L21:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4a
            java.lang.Object r3 = r4.next()
            r2 = r3
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil r1 = com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil.INSTANCE
            java.lang.String r0 = r2.getAid()
            boolean r0 = r1.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = r2.getAid()
            java.lang.String r0 = r5.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L21
            if (r3 != 0) goto L11
        L4a:
            int r0 = r6 + 1
            r8.add(r6, r5)
            r6 = r0
            goto L11
        L51:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension.buildFullLoadLatestData(java.util.List):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        r7.add(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> buildFullLoadMoreData(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r9) {
        /*
            r8 = this;
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List r0 = r8.currentFeedData()
            r7.addAll(r0)
            java.util.Iterator r6 = r9.iterator()
        L10:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L4d
            java.lang.Object r5 = r6.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = (com.ss.android.ugc.aweme.feed.model.Aweme) r5
            java.util.Iterator r4 = r7.iterator()
        L20:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L49
            java.lang.Object r3 = r4.next()
            r2 = r3
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil r1 = com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil.INSTANCE
            java.lang.String r0 = r2.getAid()
            boolean r0 = r1.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L20
            java.lang.String r1 = r2.getAid()
            java.lang.String r0 = r5.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L20
            if (r3 != 0) goto L10
        L49:
            r7.add(r5)
            goto L10
        L4d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension.buildFullLoadMoreData(java.util.List):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doLoadLatest(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension.AnonymousClass1
            if (r0 == 0) goto L3a
            r4 = r6
            com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$doLoadLatest$1 r4 = (com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3a
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2a
            if (r1 != r0) goto L40
            java.lang.Object r0 = r4.L$0
            com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension r0 = (com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension) r0
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            r0.handleLatestRelatedIndex()
            return r3
        L2a:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.label = r0
            java.lang.Object r3 = r5.getAweme(r4)
            if (r3 != r2) goto L38
            return r2
        L38:
            r0 = r5
            goto L26
        L3a:
            com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$doLoadLatest$1 r4 = new com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$doLoadLatest$1
            r4.<init>(r6)
            goto L12
        L40:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension.doLoadLatest(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension.C2433841
            if (r0 == 0) goto L3a
            r4 = r6
            com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$doRefresh$1 r4 = (com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension.C2433841) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3a
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2a
            if (r1 != r0) goto L40
            java.lang.Object r0 = r4.L$0
            com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension r0 = (com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension) r0
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            r0.handleLastRelatedIndex()
            return r3
        L2a:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.label = r0
            java.lang.Object r3 = r5.getAweme(r4)
            if (r3 != r2) goto L38
            return r2
        L38:
            r0 = r5
            goto L26
        L3a:
            com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$doRefresh$1 r4 = new com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$doRefresh$1
            r4.<init>(r6)
            goto L12
        L40:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<String> getUserUnreadAids(String str) {
        Set<C19470910zo<String>> setQuery = C140R.b.query(str);
        if (setQuery != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setQuery) {
                if (((C19470910zo) obj).LIZJ) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C19470910zo) it.next()).LIZ);
            }
            return arrayList2;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final Object loadMoreUser(Continuation<? super C438201gP> continuation) {
        ArrayList arrayList;
        String str;
        List<? extends User> list;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C376210EiG injectData = getInjectData();
        String str2 = "";
        if (injectData != null && (list = injectData.LIZJ) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String uid = ((User) it.next()).getUid();
                if (uid == null) {
                    uid = "";
                }
                arrayList.add(uid);
            }
        } else {
            arrayList = null;
        }
        FrequentlyVisitedUserListApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FrequentlyVisitedUserListApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        FrequentlyVisitedUserListApi frequentlyVisitedUserListApi = (FrequentlyVisitedUserListApi) objCreate;
        C376210EiG injectData2 = getInjectData();
        if (injectData2 != null && (str = injectData2.LIZ) != null) {
            str2 = str;
        }
        this.disposable = C0G0B.LIZ(frequentlyVisitedUserListApi.fetch(str2, 20, arrayList)).subscribe(new AConsumerS96S0100000_8(new Function1<C438201gP, Unit>() { // from class: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$loadMoreUser$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C438201gP c438201gP) {
                Integer numValueOf;
                C438201gP c438201gP2 = c438201gP;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load user success, ferq size ");
                List<User> listLIZIZ = c438201gP2.LIZIZ();
                Integer numValueOf2 = null;
                if (listLIZIZ != null) {
                    numValueOf = Integer.valueOf(listLIZIZ.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" \tvisited size:");
                List<User> listLIZLLL = c438201gP2.LIZLLL();
                if (listLIZLLL != null) {
                    numValueOf2 = Integer.valueOf(listLIZLLL.size());
                }
                sb.append(numValueOf2);
                CrashlyticsWrapper.log("HPFreqVisitedDataExtension", StringBuilderCache.release(sb));
                Continuation<C438201gP> continuation2 = safeContinuation;
                Result.m1866constructorimpl(c438201gP2);
                continuation2.resumeWith(c438201gP2);
                return Unit.INSTANCE;
            }
        }, 28), new AConsumerS96S0100000_8(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$loadMoreUser$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                CrashlyticsWrapper.log("HPFreqVisitedDataExtension", String.valueOf(th2.getCause()));
                Continuation<C438201gP> continuation2 = safeContinuation;
                Intrinsics.checkNotNull(th2);
                Object objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
                return Unit.INSTANCE;
            }
        }, 28), new Action() { // from class: X.0Eln
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(290), 28));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doLoadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r11) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension.doLoadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getAweme(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r15) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension.getAweme(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final List<IdListReqParams> buildAidListReqParam(List<String> list, List<String> list2) {
        if (list == null && list2 == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new IdListReqParams(0, (String) it.next()));
            }
        }
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                if (StringUtilsKt.isNonNullOrEmpty((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList.add(new IdListReqParams(1, (String) it2.next()));
            }
        }
        return arrayList;
    }

    private final List<User> buildList(List<? extends User> list, List<? extends User> list2) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator<T> it = list.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            User user = (User) it.next();
            String uid = user.getUid();
            if (uid != null) {
                str = uid;
            }
            if (hashSet.add(str)) {
                arrayList.add(user);
            }
        }
        if (list2 != null) {
            for (User user2 : list2) {
                String uid2 = user2.getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                if (hashSet.add(uid2)) {
                    arrayList.add(user2);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0131  */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.0M3k] */
    /* JADX WARN: Type inference failed for: r0v36, types: [X.140V] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doRequestAweme(com.ss.android.ugc.aweme.profile.model.User r12, java.util.List<java.lang.String> r13, boolean r14, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r15) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension.doRequestAweme(com.ss.android.ugc.aweme.profile.model.User, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
