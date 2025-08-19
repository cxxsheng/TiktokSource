package com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension;

import X.C0M0H;
import X.C0M38;
import X.C1023180ccj;
import X.C1023190cck;
import X.C1024790cfK;
import X.C1232420i4D;
import X.C1748690vUu;
import X.C1853500yDx;
import X.C2319041FjH;
import X.C500980Je1;
import X.InterfaceC2264641Ddj;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.model.StoryFeedDetailPageParam;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.model.StoryFeedResponse;
import com.ss.android.ugc.aweme.aggregation.story.experiment.StoryDetailFeedInsertIdValidCheck;
import com.ss.android.ugc.aweme.aggregation.story.experiment.StoryDetailFeedInsertIdValidText;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes17.dex */
public final class StoryFeedDataExtension extends CommonDataExtension<StoryFeedDetailPageParam, Object> {
    public static final C1024790cfK Companion = new Object() { // from class: X.0cfK
    };
    public boolean hasMore;
    public int level;
    public long minTimestamp;
    public InterfaceC2264641Ddj view;
    public final Lazy insertIds$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 173));
    public final Lazy source$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 174));
    public final Lazy toUid$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 175));
    public final ConcurrentHashSet<String> filterUidSet = new ConcurrentHashSet<>();
    public List<Aweme> list = new ArrayList();
    public Set<String> aidSet = new LinkedHashSet();

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension", f = "StoryFeedDataExtension.kt", i = {0}, l = {BuildConfig.VERSION_CODE}, m = "buildFullLoadLatestData", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension$buildFullLoadLatestData$1, reason: invalid class name */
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
            return StoryFeedDataExtension.this.buildFullLoadLatestData(null, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension", f = "StoryFeedDataExtension.kt", i = {0}, l = {182}, m = "buildFullLoadMoreData", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension$buildFullLoadMoreData$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430191 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2430191(Continuation<? super C2430191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StoryFeedDataExtension.this.buildFullLoadMoreData(null, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean enableWhenNoNet() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public boolean showLoadingWhenRefresh() {
        return false;
    }

    public final ConcurrentHashSet<String> getFilterUidSet() {
        return this.filterUidSet;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMore;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M38 dataOperationInterceptor() {
        return new C0M38() { // from class: X.0LeN
            @Override // X.C0M38
            public final boolean LIZIZ(C0LO6 param, String sourceKey) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                boolean zE71 = this.LIZ.getDetailPageView().E71(param);
                if (this.LIZ.getFeedContext().feedDataContext().getItemCount() == 0) {
                    if (this.LIZ.getSource() != 3) {
                        this.LIZ.refresh();
                    } else {
                        this.LIZ.getFeedContext().feedDataContext().LJIILL("none", C2319041FjH.LIZIZ.LJIIJJI(), 0);
                        return zE71;
                    }
                }
                return zE71;
            }

            @Override // X.C0M38
            public final boolean LIZ(int i, String sourceKey, List awemeList) {
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                return this.LIZ.getDetailPageView().hP(i, awemeList);
            }

            @Override // X.C0M38
            public final boolean LIZJ(int i, String sourceKey, List awemeList) {
                Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                return this.LIZ.getDetailPageView().gA(i, awemeList);
            }
        };
    }

    private final String getToUid() {
        return (String) this.toUid$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        c0m0h.LIZLLL = true;
        c0m0h.LIZJ = true;
        c0m0h.LJFF = true;
        return c0m0h;
    }

    public final String getInsertIds() {
        return (String) this.insertIds$delegate.getValue();
    }

    public final int getSource() {
        return ((Number) this.source$delegate.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        super.onDestroy();
        this.filterUidSet.clear();
        EventBusWrapper.unregister(this);
    }

    @Subscribe
    public final void onBlockUserBaseEvent(C1232420i4D event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ != 2) {
            return;
        }
        if (1 == event.LIZJ) {
            this.filterUidSet.add(event.LIZ);
        } else {
            this.filterUidSet.remove(event.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2430201(view, null), 2, null);
        EventBusWrapper.register(this);
        return super.onInit(view);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension$onInit$1", f = "StoryFeedDataExtension.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension$onInit$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    public static final class C2430201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC2264641Ddj $view;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430201(InterfaceC2264641Ddj interfaceC2264641Ddj, Continuation<? super C2430201> continuation) {
            super(2, continuation);
            this.$view = interfaceC2264641Ddj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StoryFeedDataExtension.this.new C2430201(this.$view, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension$onInit$1$1", f = "StoryFeedDataExtension.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension$onInit$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ List<Aweme> $resultList;
            public final /* synthetic */ InterfaceC2264641Ddj $view;
            public int label;
            public final /* synthetic */ StoryFeedDataExtension this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C02151(StoryFeedDataExtension storyFeedDataExtension, InterfaceC2264641Ddj interfaceC2264641Ddj, List<? extends Aweme> list, Continuation<? super C02151> continuation) {
                super(2, continuation);
                this.this$0 = storyFeedDataExtension;
                this.$view = interfaceC2264641Ddj;
                this.$resultList = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02151(this.this$0, this.$view, this.$resultList, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ((StoryFeedDetailPageParam) this.this$0.getFeedParam()).setInterceptPull2Leave(true);
                    this.$view.onRefreshResult(this.$resultList, true);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ?? EmptyList;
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
                List<Aweme> listLJIJI = MomentService.INSTANCE.LJIJI(new C500980Je1(StoryFeedDataExtension.this.getInsertIds(), 2));
                if (listLJIJI != null) {
                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJI, 10));
                    for (Aweme aweme : listLJIJI) {
                        Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                        if (awemeLLIIIZ != null) {
                            aweme = awemeLLIIIZ;
                        }
                        EmptyList.add(aweme);
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (C1748690vUu.LIZIZ(EmptyList)) {
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C02151 c02151 = new C02151(StoryFeedDataExtension.this, this.$view, EmptyList, null);
                    this.label = 1;
                    if (BuildersKt.withContext(main, c02151, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final List<Aweme> filterSameItem(List<? extends Aweme> list) {
        ArrayList arrayList = new ArrayList();
        for (Aweme aweme : list) {
            if (!TextUtils.isEmpty(aweme.getAid()) && !CollectionsKt___CollectionsKt.contains(this.aidSet, aweme.getAid())) {
                Set<String> set = this.aidSet;
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                set.add(aid);
                arrayList.add(aweme);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) throws ExecutionException, InterruptedException {
        int iIntValue;
        boolean zBooleanValue;
        long jLongValue;
        int source;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.aidSet);
        linkedHashSet.addAll(FamiliarTabService.INSTANCE.repetitionService().LJIILL(true, false));
        String toUid = getToUid();
        int source2 = getSource();
        StoryFeedResponse storyFeedResponseLIZ = C1023180ccj.LIZ(new C1023190cck(toUid, Boxing.boxLong(this.minTimestamp), Boxing.boxInt(20), Boxing.boxInt(source2), null, CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), Boxing.boxInt(2), this.level, 1572));
        List<Aweme> data = storyFeedResponseLIZ.getData();
        if (data == null) {
            data = CollectionsKt__CollectionsKt.emptyList();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) filterSameItem(data));
        Integer numLJJLIIIJLJLI = storyFeedResponseLIZ.LJJLIIIJLJLI();
        if (numLJJLIIIJLJLI != null) {
            iIntValue = numLJJLIIIJLJLI.intValue();
        } else {
            iIntValue = 1;
        }
        this.level = iIntValue;
        Boolean hasMore = storyFeedResponseLIZ.getHasMore();
        if (hasMore != null) {
            zBooleanValue = hasMore.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.hasMore = zBooleanValue;
        Long lLJJLIIIJLLLLLLLZ = storyFeedResponseLIZ.LJJLIIIJLLLLLLLZ();
        if (lLJJLIIIJLLLLLLLZ != null) {
            jLongValue = lLJJLIIIJLLLLLLLZ.longValue();
        } else {
            jLongValue = 0;
        }
        this.minTimestamp = jLongValue;
        if (this.hasMore || ((source = getSource()) != 1 && source != 2)) {
            if (mutableList != null) {
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        mutableList.add(C2319041FjH.LIZIZ.LJIIJJI());
        if (!mutableList.isEmpty()) {
            return mutableList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ce  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r13) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            r12 = this;
            java.util.Set<java.lang.String> r0 = r12.aidSet
            r0.clear()
            java.lang.String r3 = r12.getToUid()
            int r1 = r12.getSource()
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r0 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService r0 = r0.repetitionService()
            java.lang.String r8 = r0.LJIIL()
            java.lang.String r7 = r12.getInsertIds()
            X.0cck r2 = new X.0cck
            r4 = 0
            r0 = 20
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            r10 = 1
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r10)
            r11 = 1542(0x606, float:2.161E-42)
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            com.ss.android.ugc.aweme.aggregation.story.detailfeed.model.StoryFeedResponse r4 = X.C1023180ccj.LIZ(r2)
            java.lang.String r1 = r12.getInsertIds()
            java.lang.String r0 = r12.getToUid()
            r12.checkFirstInsertIdValid(r4, r1, r0)
            java.util.List r0 = r4.getData()
            if (r0 != 0) goto L4b
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L4b:
            java.util.List r0 = r12.filterSameItem(r0)
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L62:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LLIIIZ(r1)
            if (r0 == 0) goto L79
            r1 = r0
        L79:
            r3.add(r1)
            goto L62
        L7d:
            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r3)
            java.lang.Integer r0 = r4.LJJLIIIJLJLI()
            if (r0 == 0) goto Lf0
            int r0 = r0.intValue()
        L8b:
            r12.level = r0
            java.lang.Boolean r0 = r4.getHasMore()
            r3 = 0
            if (r0 == 0) goto Lee
            boolean r0 = r0.booleanValue()
        L98:
            r12.hasMore = r0
            java.lang.Long r0 = r4.LJJLIIIJLLLLLLLZ()
            if (r0 == 0) goto Leb
            long r0 = r0.longValue()
        La4:
            r12.minTimestamp = r0
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r12.getFeedParam()
            com.ss.android.ugc.aweme.aggregation.story.detailfeed.model.StoryFeedDetailPageParam r0 = (com.ss.android.ugc.aweme.aggregation.story.detailfeed.model.StoryFeedDetailPageParam) r0
            r0.setInterceptPull2Leave(r3)
            if (r2 == 0) goto Lb7
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Lc8
        Lb7:
            boolean r0 = r12.hasMore
            if (r0 != 0) goto Lc6
            X.1FjH r0 = X.C2319041FjH.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIIJJI()
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r0)
        Lc5:
            return r2
        Lc6:
            if (r2 == 0) goto Lce
        Lc8:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Ldd
        Lce:
            boolean r0 = r12.hasMore
            if (r0 == 0) goto Ldd
            X.1FjH r0 = X.C2319041FjH.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIIIZ()
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r0)
            return r2
        Ldd:
            boolean r0 = r12.hasMore
            if (r0 != 0) goto Lc5
            int r1 = r12.getSource()
            if (r1 == r10) goto Lf2
            r0 = 2
            if (r1 == r0) goto Lf2
            return r2
        Leb:
            r0 = 0
            goto La4
        Lee:
            r0 = 0
            goto L98
        Lf0:
            r0 = 1
            goto L8b
        Lf2:
            X.1FjH r0 = X.C2319041FjH.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIIJJI()
            r2.add(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object buildFullLoadLatestData(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r7, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension.AnonymousClass1
            if (r0 == 0) goto L66
            r4 = r8
            com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension$buildFullLoadLatestData$1 r4 = (com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L66
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L56
            if (r1 != r0) goto L6d
            java.lang.Object r5 = r4.L$0
            com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension r5 = (com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension) r5
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            java.util.List r3 = (java.util.List) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L31:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            if (r0 == 0) goto L52
            java.lang.String r1 = r0.getUid()
            if (r1 == 0) goto L52
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet<java.lang.String> r0 = r5.filterUidSet
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L31
        L52:
            r4.add(r2)
            goto L31
        L56:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r6
            r4.label = r0
            java.lang.Object r3 = super.buildFullLoadLatestData(r7, r4)
            if (r3 != r2) goto L64
            return r2
        L64:
            r5 = r6
            goto L26
        L66:
            com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension$buildFullLoadLatestData$1 r4 = new com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension$buildFullLoadLatestData$1
            r4.<init>(r8)
            goto L12
        L6c:
            return r4
        L6d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension.buildFullLoadLatestData(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object buildFullLoadMoreData(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r7, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension.C2430191
            if (r0 == 0) goto L6f
            r4 = r8
            com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension$buildFullLoadMoreData$1 r4 = (com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension.C2430191) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L5f
            if (r1 != r0) goto L76
            java.lang.Object r5 = r4.L$0
            com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension r5 = (com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension) r5
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            java.util.List r3 = (java.util.List) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L31:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            X.1FjH r0 = X.C2319041FjH.LIZIZ
            boolean r0 = r0.LJII(r1)
            if (r0 != 0) goto L31
            com.ss.android.ugc.aweme.profile.model.User r0 = r1.getAuthor()
            if (r0 == 0) goto L5b
            java.lang.String r1 = r0.getUid()
            if (r1 == 0) goto L5b
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet<java.lang.String> r0 = r5.filterUidSet
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L5b
            goto L31
        L5b:
            r4.add(r2)
            goto L31
        L5f:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r6
            r4.label = r0
            java.lang.Object r3 = super.buildFullLoadMoreData(r7, r4)
            if (r3 != r2) goto L6d
            return r2
        L6d:
            r5 = r6
            goto L26
        L6f:
            com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension$buildFullLoadMoreData$1 r4 = new com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension$buildFullLoadMoreData$1
            r4.<init>(r8)
            goto L12
        L75:
            return r4
        L76:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension.buildFullLoadMoreData(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void checkFirstInsertIdValid(StoryFeedResponse storyFeedResponse, String str, String str2) {
        Context context;
        Aweme aweme;
        String aid;
        Lazy lazy = StoryDetailFeedInsertIdValidCheck.LIZ;
        if (((Boolean) StoryDetailFeedInsertIdValidCheck.LIZ.getValue()).booleanValue() && storyFeedResponse.status_code == 0 && str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            List<Aweme> data = storyFeedResponse.getData();
            if (data == null || (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) data)) == null || (aid = aweme.getAid()) == null || aid.length() == 0 || !Intrinsics.areEqual(aid, str)) {
                SocialLog socialLog = SocialLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insert story aweme not found: insertIds = ");
                sb.append(str);
                socialLog.LIZLLL("StoryMoment", StringBuilderCache.release(sb));
                Lazy lazy2 = StoryDetailFeedInsertIdValidText.LIZ;
                String str3 = (String) StoryDetailFeedInsertIdValidText.LIZ.getValue();
                if (str3 != null && StringExtKt.isNotNullOrEmpty(str3)) {
                    InterfaceC2264641Ddj interfaceC2264641Ddj = this.view;
                    if (interfaceC2264641Ddj == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("view");
                    } else {
                        Fragment fragment = interfaceC2264641Ddj.getFragment();
                        if (fragment != null && (context = fragment.getContext()) != null) {
                            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS178S1100000_1(context, str3, 8));
                        }
                    }
                }
                C1853500yDx.LIZIZ.LIZLLL(str2, str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("awe_color_ring_work_lost", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("insert_id", str), TuplesKt.to("insert_uid", str2)), "com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension", "com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension.StoryFeedDataExtension", "checkFirstInsertIdValid", "(Lcom/ss/android/ugc/aweme/aggregation/story/detailfeed/model/StoryFeedResponse;Ljava/lang/String;Ljava/lang/String;)V", "0");
            }
        }
    }
}
