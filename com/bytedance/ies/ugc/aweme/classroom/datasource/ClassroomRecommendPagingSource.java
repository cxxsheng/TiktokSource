package com.bytedance.ies.ugc.aweme.classroom.datasource;

import X.C0XH1;
import X.C842390WuQ;
import X.C845170Wyu;
import X.InterfaceC780500Ucn;
import X.InterfaceC842400WuR;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.bytedance.ies.ugc.aweme.classroom.bean.Banner;
import com.bytedance.ies.ugc.aweme.classroom.bean.Block;
import com.bytedance.ies.ugc.aweme.classroom.bean.Cell;
import com.bytedance.ies.ugc.aweme.classroom.bean.Goods;
import com.bytedance.ies.ugc.aweme.classroom.bean.Item;
import com.bytedance.ies.ugc.aweme.classroom.bean.RecommendListResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ClassroomRecommendPagingSource implements EzPagingSource<String, InterfaceC780500Ucn> {
    public final Long a;
    public final String b;
    public final Function0<List<InterfaceC780500Ucn>> c;
    public int d;

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource", f = "ClassroomRecommendPagingSource.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "loadMore", n = {"this"}, s = {"L$0"})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource$loadMore$1, reason: invalid class name */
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
            return ClassroomRecommendPagingSource.this.loadMore(null, this);
        }
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource", f = "ClassroomRecommendPagingSource.kt", i = {0}, l = {74}, m = "refresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2428771 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2428771(Continuation<? super C2428771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ClassroomRecommendPagingSource.this.refresh(null, this);
        }
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object getKey() {
        return EzPagingSource.DefaultImpls.getKey(this);
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadLatest(C0XH1<String> c0xh1, Continuation<? super EzPagingResult<String, InterfaceC780500Ucn>> continuation) {
        return EzPagingResult.Companion.success(null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public final List<InterfaceC842400WuR> LIZ(RecommendListResponse recommendListResponse, String str) {
        List<Cell> dataList;
        Goods goods;
        List<Banner> bannerList;
        Banner banner;
        ArrayList arrayList = new ArrayList();
        if (recommendListResponse != null && (dataList = recommendListResponse.getDataList()) != null) {
            for (Cell cell : dataList) {
                Block block = cell.getBlock();
                if (block != null && (bannerList = block.getBannerList()) != null && (banner = (Banner) CollectionsKt___CollectionsKt.firstOrNull((List) bannerList)) != null) {
                    arrayList.add(new C842390WuQ(banner));
                }
                Item item = cell.getItem();
                if (item != null && (goods = item.getGoods()) != null) {
                    int i = this.d;
                    this.d = i + 1;
                    arrayList.add(new C845170Wyu(goods, str, Integer.valueOf(i)));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadMore(X.C0XH1<java.lang.String> r11, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.String, X.InterfaceC780500Ucn>> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource.AnonymousClass1
            if (r0 == 0) goto L26
            r3 = r12
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource$loadMore$1 r3 = (com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource.AnonymousClass1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L26
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r8 = r3.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r4 = 0
            r6 = 0
            r5 = 1
            if (r0 == 0) goto L34
            if (r0 != r5) goto L2c
            java.lang.Object r7 = r3.L$0
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource r7 = (com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource) r7
            goto L86
        L26:
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource$loadMore$1 r3 = new com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource$loadMore$1
            r3.<init>(r12)
            goto L12
        L2c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            Key r9 = r11.LIZIZ
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L3f
            java.lang.String r9 = ""
        L3f:
            java.lang.String r2 = r10.b
            java.lang.String r1 = "ep_"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r2, r1, r6, r0, r4)
            if (r0 == 0) goto L4d
            java.lang.String r8 = r10.b
            goto L4f
        L4d:
            java.lang.String r8 = "ep_hot_course"
        L4f:
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi.LIZ     // Catch: java.lang.Exception -> Lba
            X.0UdA r0 = com.bytedance.ies.ugc.aweme.classroom.api.RecommendListRequestParams.Companion     // Catch: java.lang.Exception -> Lba
            r0.getClass()     // Catch: java.lang.Exception -> Lba
            com.bytedance.ies.ugc.aweme.classroom.api.RecommendListRequestParams r2 = new com.bytedance.ies.ugc.aweme.classroom.api.RecommendListRequestParams     // Catch: java.lang.Exception -> Lba
            r2.<init>()     // Catch: java.lang.Exception -> Lba
            r2.cursor(r9)     // Catch: java.lang.Exception -> Lba
            r0 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> Lba
            r2.courseId(r0)     // Catch: java.lang.Exception -> Lba
            java.lang.Long r0 = r10.a     // Catch: java.lang.Exception -> Lba
            r2.courseId(r0)     // Catch: java.lang.Exception -> Lba
            int r0 = r11.LIZ     // Catch: java.lang.Exception -> Lba
            r2.count(r0)     // Catch: java.lang.Exception -> Lba
            r2.sourcePage(r8)     // Catch: java.lang.Exception -> Lba
            com.bytedance.ies.ugc.aweme.classroom.api.RecommendListRequestParams$RecommendScene r0 = com.bytedance.ies.ugc.aweme.classroom.api.RecommendListRequestParams.RecommendScene.COURSE_PAGE     // Catch: java.lang.Exception -> Lba
            r2.scenes(r0)     // Catch: java.lang.Exception -> Lba
            r3.L$0 = r10     // Catch: java.lang.Exception -> Lba
            r3.label = r5     // Catch: java.lang.Exception -> Lba
            java.lang.Object r8 = com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi.LIZ(r2, r3)     // Catch: java.lang.Exception -> Lba
            if (r8 != r7) goto L84
            return r7
        L84:
            r7 = r10
            goto L89
        L86:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> Lba
        L89:
            com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse r8 = (com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse) r8     // Catch: java.lang.Exception -> Lba
            java.lang.Object r3 = r8.getData()     // Catch: java.lang.Exception -> Lba
            com.bytedance.ies.ugc.aweme.classroom.bean.RecommendListResponse r3 = (com.bytedance.ies.ugc.aweme.classroom.bean.RecommendListResponse) r3     // Catch: java.lang.Exception -> Lba
            if (r3 == 0) goto L9a
            boolean r0 = r3.getHasMore()     // Catch: java.lang.Exception -> Lba
            if (r0 != r5) goto L9a
            r6 = 1
        L9a:
            if (r6 == 0) goto L9d
            goto L9f
        L9d:
            r2 = r4
            goto La3
        L9f:
            java.lang.String r2 = r3.getNextCursor()     // Catch: java.lang.Exception -> Lba
        La3:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r1 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion     // Catch: java.lang.Exception -> Lba
            com.bytedance.ies.ugc.aweme.classroom.api.BaseResponse$ServerTimeExtra r0 = r8.getExtra()     // Catch: java.lang.Exception -> Lba
            if (r0 == 0) goto Lb8
            java.lang.String r0 = r0.getLogid()     // Catch: java.lang.Exception -> Lba
        Laf:
            java.util.List r0 = r7.LIZ(r3, r0)     // Catch: java.lang.Exception -> Lba
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = r1.success(r4, r2, r0)     // Catch: java.lang.Exception -> Lba
            return r0
        Lb8:
            r0 = r4
            goto Laf
        Lba:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.cla.dat3.cla4"
            java.lang.String r2 = "lomor"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            com.bytedance.ies.ezlist.paging.EzPagingResult$Error r0 = r0.error(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource.loadMore(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refresh(X.C0XH1<java.lang.String> r12, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.String, X.InterfaceC780500Ucn>> r13) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource.refresh(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClassroomRecommendPagingSource(Long l, String sourcePage, Function0<? extends List<? extends InterfaceC780500Ucn>> getData) {
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        Intrinsics.checkNotNullParameter(getData, "getData");
        this.a = l;
        this.b = sourcePage;
        this.c = getData;
        this.d = 1;
    }
}
