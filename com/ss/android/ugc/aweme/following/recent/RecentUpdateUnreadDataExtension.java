package com.ss.android.ugc.aweme.following.recent;

import X.AnonymousClass0212;
import X.C08CP;
import X.C0G0B;
import X.C1050920dLT;
import X.C1301990jsQ;
import X.C140Q;
import X.C19343010fB;
import X.C19468310zO;
import X.C19470710zm;
import X.C19470910zo;
import X.C376170EiC;
import X.C376180EiD;
import X.C556160Lkp;
import X.InterfaceC2264641Ddj;
import Y.AConsumerS125S0100000_38;
import Y.AObjectS175S0100000_38;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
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
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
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

/* loaded from: classes33.dex */
public class RecentUpdateUnreadDataExtension extends DetailFeedDataExtension<RecentUpdateFeedParam, C19468310zO> implements CoroutineScope {
    public static final C19470710zm Companion = new Object() { // from class: X.10zm
    };
    public Disposable disposable;
    public int lastAidCursor;
    public int lastUserIndex;
    public int latestAidCursor;
    public int refreshAidListSize;
    public int refreshTimes;
    public int latestUserIndex = -1;
    public List<String> latestUserUnreadAids = CollectionsKt__CollectionsKt.emptyList();
    public List<String> lastUserUnreadAids = CollectionsKt__CollectionsKt.emptyList();
    public boolean allowRecordRefreshAidListSize = true;
    public String initUid = "";
    public final CoroutineContext coroutineContext = Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    public final C376180EiD state = new C376180EiD();

    @DebugMetadata(c = "com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension", f = "RecentUpdateUnreadDataExtension.kt", i = {0}, l = {107}, m = "doLoadLatest", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$doLoadLatest$1, reason: invalid class name */
    /* loaded from: classes54.dex */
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
            return RecentUpdateUnreadDataExtension.this.doLoadLatest(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension", f = "RecentUpdateUnreadDataExtension.kt", i = {0, 1}, l = {120, 135}, m = "doLoadMore", n = {"this", "this"}, s = {"L$0", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$doLoadMore$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2431111 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2431111(Continuation<? super C2431111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecentUpdateUnreadDataExtension.this.doLoadMore(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension", f = "RecentUpdateUnreadDataExtension.kt", i = {0}, l = {113}, m = "doRefresh$suspendImpl", n = {"$this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$doRefresh$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2431121 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2431121(Continuation<? super C2431121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecentUpdateUnreadDataExtension.doRefresh$suspendImpl(RecentUpdateUnreadDataExtension.this, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension", f = "RecentUpdateUnreadDataExtension.kt", i = {0, 0, 0, 0}, l = {169}, m = "getAweme", n = {"this", "aids", "user", "shouldShowEmpty"}, s = {"L$0", "L$1", "L$2", "I$0"})
    /* renamed from: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$getAweme$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2431131 extends ContinuationImpl {
        public int I$0;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public C2431131(Continuation<? super C2431131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecentUpdateUnreadDataExtension.this.getAweme(this);
        }
    }

    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return doRefresh$suspendImpl(this, continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean supportMultiRequest() {
        return true;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final Disposable getDisposable() {
        return this.disposable;
    }

    public final String getInitUid() {
        return this.initUid;
    }

    public final int getLastUserIndex() {
        return this.lastUserIndex;
    }

    public final List<String> getLastUserUnreadAids() {
        return this.lastUserUnreadAids;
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
        C19468310zO injectData = getInjectData();
        if (injectData == null || !injectData.LIZIZ) {
            int i = this.lastUserIndex;
            C19468310zO injectData2 = getInjectData();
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
        BuildersKt__Builders_commonKt.launch$default(this, new C376170EiC(this, false, false, true, 11), null, new C2431141(null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        if (isLoadingMore()) {
            return;
        }
        this.state.LIZIZ = true;
        BuildersKt__Builders_commonKt.launch$default(this, new C376170EiC(this, false, true, false, 13), null, new C2431151(null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
        if (isRefreshing()) {
            return;
        }
        this.state.LIZ = true;
        BuildersKt__Builders_commonKt.launch$default(this, new C376170EiC(this, true, false, false, 14), null, new C2431161(null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean init() {
        C19468310zO injectData;
        String uid;
        List<? extends User> list;
        User user;
        List<? extends User> list2;
        List<? extends User> list3;
        int size = 0;
        if (getInjectData() == null || (((injectData = getInjectData()) != null && (list3 = injectData.LIZJ) != null && list3.isEmpty()) || ((RecentUpdateFeedParam) getFeedParam()).getInitialIndex() == -1)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error: init with empty user list or index == ");
            sb.append(((RecentUpdateFeedParam) getFeedParam()).getInitialIndex());
            CrashlyticsWrapper.log("RecentUpdateUnreadDE", StringBuilderCache.release(sb));
            return false;
        }
        String str = "";
        if (((RecentUpdateFeedParam) getFeedParam()).getInitialIndex() >= 0) {
            int initialIndex = ((RecentUpdateFeedParam) getFeedParam()).getInitialIndex();
            C19468310zO injectData2 = getInjectData();
            if (injectData2 != null && (list2 = injectData2.LIZJ) != null) {
                size = list2.size();
            }
            if (initialIndex < size) {
                C19468310zO injectData3 = getInjectData();
                if (injectData3 == null || (list = injectData3.LIZJ) == null || (user = list.get(((RecentUpdateFeedParam) getFeedParam()).getInitialIndex())) == null || (uid = user.getUid()) == null) {
                    uid = "";
                }
                this.initUid = uid;
            }
        }
        this.latestUserIndex = decLatestUserIndex(((RecentUpdateFeedParam) getFeedParam()).getInitialIndex());
        this.lastUserIndex = ((RecentUpdateFeedParam) getFeedParam()).getInitialIndex();
        if (this.latestUserIndex >= 0) {
            RecentUpdateFeedParam recentUpdateFeedParam = (RecentUpdateFeedParam) getFeedParam();
            C19468310zO injectData4 = getInjectData();
            Intrinsics.checkNotNull(injectData4);
            String uid2 = injectData4.LIZJ.get(this.latestUserIndex).getUid();
            if (uid2 == null) {
                uid2 = "";
            }
            recentUpdateFeedParam.setLatestUid(uid2);
            C19468310zO injectData5 = getInjectData();
            Intrinsics.checkNotNull(injectData5);
            String uid3 = injectData5.LIZJ.get(this.latestUserIndex).getUid();
            if (uid3 == null) {
                uid3 = "";
            }
            List<String> userUnreadAids = getUserUnreadAids(uid3);
            this.latestUserUnreadAids = userUnreadAids;
            this.latestAidCursor = userUnreadAids.size();
            ((RecentUpdateFeedParam) getFeedParam()).getInitialUnreadCount().put(((RecentUpdateFeedParam) getFeedParam()).getLatestUid(), Integer.valueOf(this.latestUserUnreadAids.size()));
        }
        C19468310zO injectData6 = getInjectData();
        Intrinsics.checkNotNull(injectData6);
        String uid4 = injectData6.LIZJ.get(this.lastUserIndex).getUid();
        if (uid4 == null) {
            uid4 = "";
        }
        this.lastUserUnreadAids = getUserUnreadAids(uid4);
        ConcurrentHashMap<String, Integer> initialUnreadCount = ((RecentUpdateFeedParam) getFeedParam()).getInitialUnreadCount();
        C19468310zO injectData7 = getInjectData();
        Intrinsics.checkNotNull(injectData7);
        String uid5 = injectData7.LIZJ.get(this.lastUserIndex).getUid();
        if (uid5 != null) {
            str = uid5;
        }
        initialUnreadCount.put(str, Integer.valueOf(this.lastUserUnreadAids.size()));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJIJI(C08CP.LIZ(new ALambdaS892S0100000_8(this, 149)), new AObjectS175S0100000_38(this, 35));
        iUserService.LJJJ(C08CP.LIZ(new ALambdaS892S0100000_8(this, 150)), new AObjectS175S0100000_38(this, 36));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void handleLastRelatedIndex() {
        int size;
        C19468310zO injectData = getInjectData();
        Intrinsics.checkNotNull(injectData);
        String str = "";
        if (injectData.LIZJ.get(this.lastUserIndex).getFollowStatus() == 0) {
            ConcurrentHashMap<String, Integer> initialUnreadCount = ((RecentUpdateFeedParam) getFeedParam()).getInitialUnreadCount();
            C19468310zO injectData2 = getInjectData();
            Intrinsics.checkNotNull(injectData2);
            String uid = injectData2.LIZJ.get(this.lastUserIndex).getUid();
            if (uid == null) {
                uid = "";
            }
            C140Q c140q = C140Q.b;
            C19468310zO injectData3 = getInjectData();
            Intrinsics.checkNotNull(injectData3);
            String uid2 = injectData3.LIZJ.get(this.lastUserIndex).getUid();
            if (uid2 == null) {
                uid2 = "";
            }
            List<String> listLIZLLL = c140q.LIZLLL(uid2);
            if (listLIZLLL != null) {
                size = listLIZLLL.size();
            } else {
                size = 0;
            }
            initialUnreadCount.put(uid, Integer.valueOf(size));
            this.lastAidCursor = 0;
            int iIncLastUserIndex = incLastUserIndex(this.lastUserIndex);
            this.lastUserIndex = iIncLastUserIndex;
            C19468310zO injectData4 = getInjectData();
            Intrinsics.checkNotNull(injectData4);
            if (iIncLastUserIndex < injectData4.LIZJ.size()) {
                C19468310zO injectData5 = getInjectData();
                Intrinsics.checkNotNull(injectData5);
                String uid3 = injectData5.LIZJ.get(this.lastUserIndex).getUid();
                if (uid3 == null) {
                    uid3 = "";
                }
                this.lastUserUnreadAids = getUserUnreadAids(uid3);
                ConcurrentHashMap<String, Integer> initialUnreadCount2 = ((RecentUpdateFeedParam) getFeedParam()).getInitialUnreadCount();
                C19468310zO injectData6 = getInjectData();
                Intrinsics.checkNotNull(injectData6);
                String uid4 = injectData6.LIZJ.get(this.lastUserIndex).getUid();
                if (uid4 != null) {
                    str = uid4;
                }
                initialUnreadCount2.put(str, Integer.valueOf(this.lastUserUnreadAids.size()));
                return;
            }
            return;
        }
        if (this.lastAidCursor + 12 >= this.lastUserUnreadAids.size()) {
            this.lastAidCursor = 0;
            int iIncLastUserIndex2 = incLastUserIndex(this.lastUserIndex);
            this.lastUserIndex = iIncLastUserIndex2;
            C19468310zO injectData7 = getInjectData();
            Intrinsics.checkNotNull(injectData7);
            if (iIncLastUserIndex2 < injectData7.LIZJ.size()) {
                C19468310zO injectData8 = getInjectData();
                Intrinsics.checkNotNull(injectData8);
                String uid5 = injectData8.LIZJ.get(this.lastUserIndex).getUid();
                if (uid5 == null) {
                    uid5 = "";
                }
                this.lastUserUnreadAids = getUserUnreadAids(uid5);
                ConcurrentHashMap<String, Integer> initialUnreadCount3 = ((RecentUpdateFeedParam) getFeedParam()).getInitialUnreadCount();
                C19468310zO injectData9 = getInjectData();
                Intrinsics.checkNotNull(injectData9);
                String uid6 = injectData9.LIZJ.get(this.lastUserIndex).getUid();
                if (uid6 != null) {
                    str = uid6;
                }
                initialUnreadCount3.put(str, Integer.valueOf(this.lastUserUnreadAids.size()));
                return;
            }
            return;
        }
        this.lastAidCursor += 12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void handleLatestRelatedIndex() {
        int size;
        C19468310zO injectData = getInjectData();
        Intrinsics.checkNotNull(injectData);
        String str = "";
        if (injectData.LIZJ.get(this.latestUserIndex).getFollowStatus() == 0) {
            ConcurrentHashMap<String, Integer> initialUnreadCount = ((RecentUpdateFeedParam) getFeedParam()).getInitialUnreadCount();
            C19468310zO injectData2 = getInjectData();
            Intrinsics.checkNotNull(injectData2);
            String uid = injectData2.LIZJ.get(this.latestUserIndex).getUid();
            if (uid == null) {
                uid = "";
            }
            C140Q c140q = C140Q.b;
            C19468310zO injectData3 = getInjectData();
            Intrinsics.checkNotNull(injectData3);
            String uid2 = injectData3.LIZJ.get(this.latestUserIndex).getUid();
            if (uid2 == null) {
                uid2 = "";
            }
            List<String> listLIZLLL = c140q.LIZLLL(uid2);
            if (listLIZLLL != null) {
                size = listLIZLLL.size();
            } else {
                size = 0;
            }
            initialUnreadCount.put(uid, Integer.valueOf(size));
            this.latestUserIndex = decLatestUserIndex(this.latestUserIndex);
            ((RecentUpdateFeedParam) getFeedParam()).setLatestUid("");
            if (this.latestUserIndex >= 0) {
                C19468310zO injectData4 = getInjectData();
                Intrinsics.checkNotNull(injectData4);
                String uid3 = injectData4.LIZJ.get(this.latestUserIndex).getUid();
                if (uid3 == null) {
                    uid3 = "";
                }
                List<String> userUnreadAids = getUserUnreadAids(uid3);
                this.latestUserUnreadAids = userUnreadAids;
                this.latestAidCursor = userUnreadAids.size();
                RecentUpdateFeedParam recentUpdateFeedParam = (RecentUpdateFeedParam) getFeedParam();
                C19468310zO injectData5 = getInjectData();
                Intrinsics.checkNotNull(injectData5);
                String uid4 = injectData5.LIZJ.get(this.latestUserIndex).getUid();
                if (uid4 != null) {
                    str = uid4;
                }
                recentUpdateFeedParam.setLatestUid(str);
                ((RecentUpdateFeedParam) getFeedParam()).getInitialUnreadCount().put(((RecentUpdateFeedParam) getFeedParam()).getLatestUid(), Integer.valueOf(this.latestUserUnreadAids.size()));
                return;
            }
            return;
        }
        int i = this.latestAidCursor;
        if (i - 12 <= 0) {
            this.latestUserIndex = decLatestUserIndex(this.latestUserIndex);
            ((RecentUpdateFeedParam) getFeedParam()).setLatestUid("");
            if (this.latestUserIndex >= 0) {
                C19468310zO injectData6 = getInjectData();
                Intrinsics.checkNotNull(injectData6);
                String uid5 = injectData6.LIZJ.get(this.latestUserIndex).getUid();
                if (uid5 == null) {
                    uid5 = "";
                }
                List<String> userUnreadAids2 = getUserUnreadAids(uid5);
                this.latestUserUnreadAids = userUnreadAids2;
                this.latestAidCursor = userUnreadAids2.size();
                RecentUpdateFeedParam recentUpdateFeedParam2 = (RecentUpdateFeedParam) getFeedParam();
                C19468310zO injectData7 = getInjectData();
                Intrinsics.checkNotNull(injectData7);
                String uid6 = injectData7.LIZJ.get(this.latestUserIndex).getUid();
                if (uid6 != null) {
                    str = uid6;
                }
                recentUpdateFeedParam2.setLatestUid(str);
                ((RecentUpdateFeedParam) getFeedParam()).getInitialUnreadCount().put(((RecentUpdateFeedParam) getFeedParam()).getLatestUid(), Integer.valueOf(this.latestUserUnreadAids.size()));
                return;
            }
            return;
        }
        this.latestAidCursor = i - 12;
    }

    public final void setDisposable(Disposable disposable) {
        this.disposable = disposable;
    }

    public final void setInitUid(String str) {
        this.initUid = str;
    }

    public final void setLastUserIndex(int i) {
        this.lastUserIndex = i;
    }

    public final void setLastUserUnreadAids(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.lastUserUnreadAids = list;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        return init();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$refresh$1", f = "RecentUpdateUnreadDataExtension.kt", i = {}, l = {359}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2431161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2431161(Continuation<? super C2431161> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecentUpdateUnreadDataExtension.this.new C2431161(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$refresh$1$1", f = "RecentUpdateUnreadDataExtension.kt", i = {}, l = {360}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$refresh$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes54.dex */
        public static final class C02551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Aweme>>, Object> {
            public int label;
            public final /* synthetic */ RecentUpdateUnreadDataExtension this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02551(RecentUpdateUnreadDataExtension recentUpdateUnreadDataExtension, Continuation<? super C02551> continuation) {
                super(2, continuation);
                this.this$0 = recentUpdateUnreadDataExtension;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02551(this.this$0, continuation);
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
                    RecentUpdateUnreadDataExtension recentUpdateUnreadDataExtension = this.this$0;
                    this.label = 1;
                    obj = recentUpdateUnreadDataExtension.doRefresh(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return obj;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x01ae  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x01de  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0019 A[ADDED_TO_REGION] */
        /* JADX WARN: Type inference failed for: r0v16, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
        /* JADX WARN: Type inference failed for: r0v27, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003a -> B:6:0x000e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instructions count: 539
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension.C2431161.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void handleBlockUser(C1050920dLT model) {
        List<? extends User> list;
        Object next;
        Intrinsics.checkNotNullParameter(model, "model");
        C19468310zO injectData = getInjectData();
        if (injectData != null && (list = injectData.LIZJ) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (TextUtils.equals(model.LIZ, ((User) next).getUid())) {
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
                if (model.LIZJ != 1) {
                    z = false;
                }
                user.setBlock(z);
            }
        }
    }

    public final void syncUserToUserService(List<? extends User> list) {
        if (list != null && !list.isEmpty()) {
            C556160Lkp.LIZ.LJJJJJ();
            BasicUserService basicUserService = BasicUserService.LIZ;
            C19343010fB c19343010fB = SyncConfig.Companion;
            AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(193);
            c19343010fB.getClass();
            basicUserService.LJ(C19343010fB.LIZ(aFLambdaS396S0000000_38), list);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$loadLatest$1", f = "RecentUpdateUnreadDataExtension.kt", i = {}, l = {451}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$loadLatest$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2431141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2431141(Continuation<? super C2431141> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecentUpdateUnreadDataExtension.this.new C2431141(continuation);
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
                RecentUpdateUnreadDataExtension.this.getDetailPageView().showLoadLatestLoading();
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                RecentUpdateUnreadDataExtension$loadLatest$1$result$1 recentUpdateUnreadDataExtension$loadLatest$1$result$1 = new RecentUpdateUnreadDataExtension$loadLatest$1$result$1(RecentUpdateUnreadDataExtension.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, recentUpdateUnreadDataExtension$loadLatest$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            RecentUpdateUnreadDataExtension recentUpdateUnreadDataExtension = RecentUpdateUnreadDataExtension.this;
            recentUpdateUnreadDataExtension.state.LIZJ = false;
            recentUpdateUnreadDataExtension.getDetailPageView().onLoadLatestResult((List) obj, RecentUpdateUnreadDataExtension.this.hasLatest());
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$loadMore$1", f = "RecentUpdateUnreadDataExtension.kt", i = {}, l = {436}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$loadMore$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2431151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2431151(Continuation<? super C2431151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecentUpdateUnreadDataExtension.this.new C2431151(continuation);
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
                RecentUpdateUnreadDataExtension.this.getDetailPageView().showLoadMoreLoading();
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                RecentUpdateUnreadDataExtension$loadMore$1$result$1 recentUpdateUnreadDataExtension$loadMore$1$result$1 = new RecentUpdateUnreadDataExtension$loadMore$1$result$1(RecentUpdateUnreadDataExtension.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, recentUpdateUnreadDataExtension$loadMore$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            RecentUpdateUnreadDataExtension recentUpdateUnreadDataExtension = RecentUpdateUnreadDataExtension.this;
            recentUpdateUnreadDataExtension.state.LIZIZ = false;
            recentUpdateUnreadDataExtension.getDetailPageView().onLoadMoreResult((List) obj, RecentUpdateUnreadDataExtension.this.hasMore());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int decLatestUserIndex(int i) {
        String uid;
        List<? extends User> list;
        User user;
        if (((RecentUpdateFeedParam) getFeedParam()).getSkipAllUpdateWatchedAuthor()) {
            for (int i2 = i - 1; i2 >= 0; i2--) {
                C19468310zO injectData = getInjectData();
                if (injectData == null || (list = injectData.LIZJ) == null || (user = list.get(i2)) == null || (uid = user.getUid()) == null) {
                    uid = "";
                }
                if (!getUserUnreadAids(uid).isEmpty()) {
                    return i2;
                }
            }
            return -1;
        }
        return i - 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
    
        r7.add(r5, r4);
        r5 = r5 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> buildFullLoadLatestData(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r9) {
        /*
            r8 = this;
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List r0 = r8.currentFeedData()
            r7.addAll(r0)
            java.util.Iterator r6 = r9.iterator()
            r5 = 0
        L11:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r4 = r6.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            java.util.Iterator r3 = r7.iterator()
        L21:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            java.lang.String r0 = r1.getAid()
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = r1.getAid()
            java.lang.String r0 = r4.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L21
            if (r2 != 0) goto L11
        L48:
            int r0 = r5 + 1
            r7.add(r5, r4)
            r5 = r0
            goto L11
        L4f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension.buildFullLoadLatestData(java.util.List):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        r6.add(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> buildFullLoadMoreData(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r8) {
        /*
            r7 = this;
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.List r0 = r7.currentFeedData()
            r6.addAll(r0)
            java.util.Iterator r5 = r8.iterator()
        L10:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r4 = r5.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            java.util.Iterator r3 = r6.iterator()
        L20:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            java.lang.String r0 = r1.getAid()
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L20
            java.lang.String r1 = r1.getAid()
            java.lang.String r0 = r4.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L20
            if (r2 != 0) goto L10
        L47:
            r6.add(r4)
            goto L10
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension.buildFullLoadMoreData(java.util.List):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doLoadLatest(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension.AnonymousClass1
            if (r0 == 0) goto L3a
            r4 = r6
            com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$doLoadLatest$1 r4 = (com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension.AnonymousClass1) r4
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
            com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension r0 = (com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension) r0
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
            com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$doLoadLatest$1 r4 = new com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$doLoadLatest$1
            r4.<init>(r6)
            goto L12
        L40:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension.doLoadLatest(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<String> getUserUnreadAids(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Set<C19470910zo<String>> setQuery = C140Q.b.query(uid);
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

    public final void handleFollowStatusChanged(FollowStatus status) {
        List<? extends User> list;
        Object next;
        Intrinsics.checkNotNullParameter(status, "status");
        C19468310zO injectData = getInjectData();
        if (injectData != null && (list = injectData.LIZJ) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (TextUtils.equals(status.getUserId(), ((User) next).getUid())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            User user = (User) next;
            if (user != null && user.getFollowStatus() != status.getFollowStatus()) {
                user.setFollowStatus(status.getFollowStatus());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int incLastUserIndex(int i) {
        int size;
        List<? extends User> list;
        String uid;
        List<? extends User> list2;
        User user;
        List<? extends User> list3;
        if (!((RecentUpdateFeedParam) getFeedParam()).getSkipAllUpdateWatchedAuthor()) {
            return i + 1;
        }
        do {
            i++;
            C19468310zO injectData = getInjectData();
            if (injectData != null && (list3 = injectData.LIZJ) != null) {
                size = list3.size();
            } else {
                size = 0;
            }
            if (i < size) {
                C19468310zO injectData2 = getInjectData();
                if (injectData2 == null || (list2 = injectData2.LIZJ) == null || (user = list2.get(i)) == null || (uid = user.getUid()) == null) {
                    uid = "";
                }
            } else {
                C19468310zO injectData3 = getInjectData();
                if (injectData3 == null || (list = injectData3.LIZJ) == null) {
                    return 0;
                }
                return list.size();
            }
        } while (!(!getUserUnreadAids(uid).isEmpty()));
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    public final Object loadMoreRecentUpdateUser(Continuation<? super AnonymousClass0212> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        boolean zAreEqual = Intrinsics.areEqual(getFeedParam().extra.get("is_special_follow"), ProfileManager.VERSION);
        RecentUpdateApi.LIZ.getClass();
        RecentUpdateApi recentUpdateApiLIZ = C1301990jsQ.LIZ();
        String uid = getFeedParam().getUid();
        String secUid = getFeedParam().getSecUid();
        C19468310zO injectData = getInjectData();
        Intrinsics.checkNotNull(injectData);
        long j = injectData.LIZ;
        int fromScene = ((RecentUpdateFeedParam) getFeedParam()).getFromScene();
        C19468310zO injectData2 = getInjectData();
        Intrinsics.checkNotNull(injectData2);
        this.disposable = C0G0B.LIZ(recentUpdateApiLIZ.fetch(uid, secUid, j, 20, fromScene, 1, false, injectData2.LIZLLL, null, zAreEqual)).subscribe(new AConsumerS125S0100000_38((Function1) new Function1<AnonymousClass0212, Unit>() { // from class: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$loadMoreRecentUpdateUser$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AnonymousClass0212 anonymousClass0212) {
                Integer numValueOf;
                AnonymousClass0212 anonymousClass02122 = anonymousClass0212;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load user success: size ");
                List<User> listLJFF = anonymousClass02122.LJFF();
                if (listLJFF != null) {
                    numValueOf = Integer.valueOf(listLJFF.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                CrashlyticsWrapper.log("RecentUpdateUnreadDE", StringBuilderCache.release(sb));
                Continuation<AnonymousClass0212> continuation2 = safeContinuation;
                Result.m1866constructorimpl(anonymousClass02122);
                continuation2.resumeWith(anonymousClass02122);
                return Unit.INSTANCE;
            }
        }, 70), new AConsumerS125S0100000_38((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$loadMoreRecentUpdateUser$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                CrashlyticsWrapper.log("RecentUpdateUnreadDE", String.valueOf(th2.getCause()));
                Continuation<AnonymousClass0212> continuation2 = safeContinuation;
                Intrinsics.checkNotNull(th2);
                Object objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
                return Unit.INSTANCE;
            }
        }, 70), new Action() { // from class: X.10zn
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(192), 70));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0121 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doLoadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r9) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension.doLoadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c3  */
    /* JADX WARN: Type inference failed for: r0v60, types: [X.140V] */
    /* JADX WARN: Type inference failed for: r0v80, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0M3l] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getAweme(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r21) {
        /*
            Method dump skipped, instructions count: 795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension.getAweme(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object doRefresh$suspendImpl(com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension r5, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension.C2431121
            if (r0 == 0) goto L38
            r4 = r6
            com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$doRefresh$1 r4 = (com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension.C2431121) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L38
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2a
            if (r1 != r0) goto L3e
            java.lang.Object r5 = r4.L$0
            com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension r5 = (com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension) r5
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            r5.handleLastRelatedIndex()
            return r3
        L2a:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.label = r0
            java.lang.Object r3 = r5.getAweme(r4)
            if (r3 != r2) goto L26
            return r2
        L38:
            com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$doRefresh$1 r4 = new com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension$doRefresh$1
            r4.<init>(r6)
            goto L12
        L3e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension.doRefresh$suspendImpl(com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public List<User> buildList(List<? extends User> curList, List<? extends User> list) {
        Intrinsics.checkNotNullParameter(curList, "curList");
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator<T> it = curList.iterator();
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
        if (list != null) {
            for (User user2 : list) {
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
}
