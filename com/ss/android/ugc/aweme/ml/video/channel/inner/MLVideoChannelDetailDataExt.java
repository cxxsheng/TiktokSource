package com.ss.android.ugc.aweme.ml.video.channel.inner;

import X.C0M0H;
import X.C2078607yP;
import X.C2181581AJl;
import X.C2181591AJm;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoInnerPageRebuildSettings;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PreloadSetting;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.CacheType;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.InnerCacheManager;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class MLVideoChannelDetailDataExt extends CommonDataExtension<DetailFeedParam, Aweme> {
    public List<? extends Aweme> cache;
    public boolean isFirstRequest = true;
    public MLVideoInnerFlowRepository repository;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt", f = "MLVideoChannelDetailDataExt.kt", i = {}, l = {64}, m = "doLoadMore$suspendImpl", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt$doLoadMore$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MLVideoChannelDetailDataExt.doLoadMore$suspendImpl(MLVideoChannelDetailDataExt.this, (Continuation<? super List<? extends Aweme>>) this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt", f = "MLVideoChannelDetailDataExt.kt", i = {}, l = {53}, m = "doRefresh$suspendImpl", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt$doRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432801 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2432801(Continuation<? super C2432801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MLVideoChannelDetailDataExt.doRefresh$suspendImpl(MLVideoChannelDetailDataExt.this, (Continuation<? super List<? extends Aweme>>) this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object buildFullLoadMoreData(List<? extends Aweme> list, Continuation<? super List<? extends Aweme>> continuation) {
        return buildFullLoadMoreData$suspendImpl(this, list, continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadLatest(Continuation<? super List<? extends Aweme>> continuation) {
        return super.doLoadLatest(continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return doLoadMore$suspendImpl(this, continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return doRefresh$suspendImpl(this, continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return true;
    }

    public final List<Aweme> getCache() {
        return this.cache;
    }

    public MLVideoInnerFlowRepository getRepository() {
        return this.repository;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        c0m0h.LIZIZ = PreloadSetting.LIZ().LIZJ();
        c0m0h.LIZJ = true;
        c0m0h.LIZLLL = true;
        return c0m0h;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        MLVideoInnerFlowRepository mLVideoInnerFlowRepository;
        List list;
        C2181591AJm.LIZ = null;
        final Aweme injectData = getInjectData();
        if (injectData == null) {
            return null;
        }
        if (IPadUIService.LIZ.getInstance().LJ().LJ()) {
            mLVideoInnerFlowRepository = new MLVideoInnerFlowRepository(injectData) { // from class: X.1AJk
                public final C1B3Y LJ;

                @Override // com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository
                public final FlowUseCase LIZ() {
                    return this.LJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(injectData);
                    Intrinsics.checkNotNullParameter(injectData, "aweme");
                    this.LJ = new C1B3Y();
                }
            };
        } else {
            mLVideoInnerFlowRepository = new MLVideoInnerFlowRepository(injectData);
        }
        setRepository(mLVideoInnerFlowRepository);
        if (MLVideoInnerPageRebuildSettings.LIZ() && (list = InnerCacheManager.LIZ) != null && (!list.isEmpty())) {
            InnerCacheManager.LIZ = null;
            CrashlyticsWrapper.log(4, "MLVInnerPage", "销毁重建数据恢复");
            return list;
        }
        List<? extends Aweme> list2 = InnerCacheManager.LIZ;
        List listLJ = InnerCacheManager.LJ(CacheType.Normal, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJ) {
            if (!Intrinsics.areEqual(((Aweme) obj).getAid(), injectData.getAid())) {
                arrayList.add(obj);
            }
        }
        this.cache = arrayList;
        List<Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        if (mutableList != null) {
            mutableList.add(0, injectData);
            return mutableList;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(injectData);
    }

    public final void setCache(List<? extends Aweme> list) {
        this.cache = list;
    }

    public void setRepository(MLVideoInnerFlowRepository mLVideoInnerFlowRepository) {
        this.repository = mLVideoInnerFlowRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object doLoadMore$suspendImpl(com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt r6, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r7) {
        /*
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt.AnonymousClass1
            if (r0 == 0) goto L5b
            r5 = r7
            com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt$doLoadMore$1 r5 = (com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5b
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L29
            if (r0 != r3) goto L61
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            if (r1 != 0) goto L28
        L24:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L28:
            return r1
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = r6.isFirstRequest
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType r2 = com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType.FIRST_REQUEST_INNER
        L32:
            r0 = 0
            r6.isFirstRequest = r0
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r6.getFeedParam()
            java.util.HashMap r1 = r0.getLogExtra()
            java.lang.String r0 = "play_method"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r0 = "auto"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository r0 = r6.getRepository()
            if (r0 == 0) goto L24
            r5.label = r3
            java.lang.Object r1 = r0.LIZIZ(r2, r1, r5)
            if (r1 != r4) goto L22
            return r4
        L58:
            com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType r2 = com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType.LOAD_MORE_INNER
            goto L32
        L5b:
            com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt$doLoadMore$1 r5 = new com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt$doLoadMore$1
            r5.<init>(r7)
            goto L12
        L61:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt.doLoadMore$suspendImpl(com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object doRefresh$suspendImpl(com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt r5, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt.C2432801
            if (r0 == 0) goto L3e
            r4 = r6
            com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt$doRefresh$1 r4 = (com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt.C2432801) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r2 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L29
            if (r1 != r0) goto L44
            kotlin.ResultKt.throwOnFailure(r2)
        L22:
            if (r2 != 0) goto L28
        L24:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L28:
            return r2
        L29:
            kotlin.ResultKt.throwOnFailure(r2)
            com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoInnerFlowRepository r2 = r5.getRepository()
            if (r2 == 0) goto L24
            com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType r1 = com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType.FIRST_REQUEST_INNER
            r4.label = r0
            r0 = 0
            java.lang.Object r2 = r2.LIZIZ(r1, r0, r4)
            if (r2 != r3) goto L22
            return r3
        L3e:
            com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt$doRefresh$1 r4 = new com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt$doRefresh$1
            r4.<init>(r6)
            goto L12
        L44:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt.doRefresh$suspendImpl(com.ss.android.ugc.aweme.ml.video.channel.inner.MLVideoChannelDetailDataExt, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList] */
    public static Object buildFullLoadMoreData$suspendImpl(MLVideoChannelDetailDataExt mLVideoChannelDetailDataExt, List<? extends Aweme> list, Continuation<? super List<? extends Aweme>> continuation) {
        ?? EmptyList;
        Object next;
        boolean z;
        List<Aweme> listV3 = mLVideoChannelDetailDataExt.getFeedContext().feedDataContext().v3();
        ArrayList arrayList = new ArrayList();
        List<? extends Aweme> list2 = mLVideoChannelDetailDataExt.cache;
        int i = 0;
        if (list2 != null) {
            List<? extends Aweme> list3 = InnerCacheManager.LIZ;
            CacheType type = CacheType.Normal;
            Intrinsics.checkNotNullParameter(type, "type");
            C2181581AJl c2181581AJl = (C2181581AJl) ((Map) InnerCacheManager.LIZIZ.getValue()).get(type);
            if (c2181581AJl != null) {
                synchronized (c2181581AJl) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list2) {
                        Aweme aweme = (Aweme) obj;
                        Iterator it = CollectionsKt___CollectionsKt.toList(c2181581AJl.LIZ.LIZIZ).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((Aweme) next).getAid(), aweme.getAid())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (next != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            arrayList2.add(obj);
                        }
                    }
                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        String aid = ((Aweme) it2.next()).getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        EmptyList.add(aid);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            int size = listV3.size();
            if (!EmptyList.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : listV3) {
                    if (!CollectionsKt___CollectionsKt.contains(EmptyList, ((Aweme) obj2).getAid())) {
                        arrayList3.add(obj2);
                    }
                }
                arrayList.addAll(arrayList3);
            } else {
                arrayList.addAll(listV3);
            }
            int size2 = arrayList.size();
            if (size2 < size) {
                i = size - size2;
            }
            mLVideoChannelDetailDataExt.cache = null;
        } else {
            Boxing.boxBoolean(arrayList.addAll(listV3));
        }
        arrayList.addAll(list);
        C2181591AJm.LIZ = new C2078607yP(i, list.size());
        return arrayList;
    }
}
