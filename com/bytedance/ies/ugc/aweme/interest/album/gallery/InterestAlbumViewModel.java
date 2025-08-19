package com.bytedance.ies.ugc.aweme.interest.album.gallery;

import X.C0M01;
import X.C0XH1;
import X.C374370EfI;
import X.C411820Fyb;
import X.C565400Lzj;
import X.C847670X7a;
import android.net.Uri;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.aweme.interest.api.GetAlbumMediaListResponse;
import com.bytedance.ies.ugc.aweme.interest.api.InterestAlbumApi;
import com.bytedance.ies.ugc.aweme.interest.api.MediaInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes6.dex */
public final class InterestAlbumViewModel extends EzListViewModel<Long, C565400Lzj> implements EzPagingSource<Long, C565400Lzj> {
    public final MutableStateFlow<GetAlbumMediaListResponse> d;
    public final MutableStateFlow<InterestStatusEnum> e;
    public final MutableStateFlow<List<MediaInfo>> f;
    public final MutableStateFlow<Boolean> g;
    public final List<Uri> h;
    public final InterestAlbumApi i;
    public String j;
    public String k;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public Function2<? super Integer, ? super String, Unit> f7722m;

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel", f = "InterestAlbumViewModel.kt", i = {0}, l = {134}, m = "loadMore", n = {"this"}, s = {"L$0"})
    /* renamed from: com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel$loadMore$1, reason: invalid class name */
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
            return InterestAlbumViewModel.this.loadMore((C0XH1<Long>) null, this);
        }
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel", f = "InterestAlbumViewModel.kt", i = {0}, l = {113}, m = "refresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel$refresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2428791 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2428791(Continuation<? super C2428791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InterestAlbumViewModel.this.refresh(null, this);
        }
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object getKey() {
        return EzPagingSource.DefaultImpls.getKey(this);
    }

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<Long, C565400Lzj> providePagingConfig() {
        return new EzPagingConfig(16, 8, this);
    }

    public final void fl1() {
        for (C565400Lzj c565400Lzj : getData().getData()) {
            c565400Lzj.LIZ.setValue(dl1(c565400Lzj.LIZIZ));
        }
    }

    public InterestAlbumViewModel() {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
        this.d = StateFlowKt.MutableStateFlow(null);
        this.e = StateFlowKt.MutableStateFlow(InterestStatusEnum.LOADING);
        this.f = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this.g = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.h = new ArrayList();
        InterestAlbumApi.LIZ.getClass();
        this.i = C411820Fyb.LIZ();
        this.j = "";
        this.k = "";
    }

    public final SelectedState dl1(MediaInfo mediaInfo) {
        if (this.g.getValue().booleanValue()) {
            if (CollectionsKt___CollectionsKt.contains(this.f.getValue(), mediaInfo)) {
                return SelectedState.SELECTED;
            }
            return SelectedState.UNSELECTED;
        }
        return SelectedState.HIDE;
    }

    public final List<C565400Lzj> bl1(GetAlbumMediaListResponse getAlbumMediaListResponse) {
        List<MediaInfo> mediaList;
        if (getAlbumMediaListResponse != null && (mediaList = getAlbumMediaListResponse.getMediaList()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : mediaList) {
                if (((MediaInfo) obj).getMediaType() == 1) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                MediaInfo mediaInfo = (MediaInfo) it.next();
                C565400Lzj c565400Lzj = new C565400Lzj();
                c565400Lzj.LIZIZ = mediaInfo;
                c565400Lzj.LIZJ = this.f7722m;
                c565400Lzj.LIZ.setValue(dl1(mediaInfo));
                arrayList2.add(c565400Lzj);
            }
            return arrayList2;
        }
        return null;
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadLatest(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, C565400Lzj>> continuation) {
        EzPagingResult.Companion.getClass();
        return EzPagingResult.Companion.LIZ();
    }

    public final Object cl1(C0M01 c0m01, Continuation<? super GetAlbumMediaListResponse> continuation) {
        return this.i.getAlbumMediaList(MapsKt__MapsKt.mapOf(TuplesKt.to("album_id", c0m01.LIZ), TuplesKt.to("activity_id", c0m01.LIZIZ), TuplesKt.to("offset", String.valueOf(c0m01.LIZJ)), TuplesKt.to("count", String.valueOf(c0m01.LIZLLL))), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object el1(long r7, kotlin.coroutines.Continuation<? super kotlin.Result<com.bytedance.ies.ugc.aweme.interest.api.GetAlbumMediaListResponse>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel$onRequest$1
            if (r0 == 0) goto L20
            r5 = r9
            com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel$onRequest$1 r5 = (com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel$onRequest$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L2e
            if (r0 != r3) goto L26
            goto L43
        L20:
            com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel$onRequest$1 r5 = new com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel$onRequest$1
            r5.<init>(r6, r9)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0M01 r2 = new X.0M01     // Catch: java.lang.Throwable -> L4c
            java.lang.String r1 = r6.j     // Catch: java.lang.Throwable -> L4c
            java.lang.String r0 = r6.k     // Catch: java.lang.Throwable -> L4c
            r2.<init>(r1, r0, r7)     // Catch: java.lang.Throwable -> L4c
            r5.label = r3     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r1 = r6.cl1(r2, r5)     // Catch: java.lang.Throwable -> L4c
            if (r1 != r4) goto L46
            return r4
        L43:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L4c
        L46:
            com.bytedance.ies.ugc.aweme.interest.api.GetAlbumMediaListResponse r1 = (com.bytedance.ies.ugc.aweme.interest.api.GetAlbumMediaListResponse) r1     // Catch: java.lang.Throwable -> L4c
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L4c
            return r1
        L4c:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.int27.al.gal.InterestAlbumViewModel"
            java.lang.String r2 = "onRequest-gIAlu-s"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel.el1(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadMore(X.C0XH1<java.lang.Long> r7, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Long, X.C565400Lzj>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel.AnonymousClass1
            if (r0 == 0) goto L59
            r5 = r8
            com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel$loadMore$1 r5 = (com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L59
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L3c
            if (r0 != r2) goto La0
            java.lang.Object r1 = r5.L$0
            com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel r1 = (com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel) r1
            kotlin.ResultKt.throwOnFailure(r4)
            kotlin.Result r4 = (kotlin.Result) r4
            java.lang.Object r4 = r4.m1875unboximpl()
        L2c:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto L5f
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            r0.getClass()
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion.LIZ()
            return r0
        L3c:
            kotlin.ResultKt.throwOnFailure(r4)
            Key r0 = r7.LIZIZ
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L54
            long r0 = r0.longValue()
        L49:
            r5.L$0 = r6
            r5.label = r2
            java.lang.Object r4 = r6.el1(r0, r5)
            if (r4 != r3) goto L57
            return r3
        L54:
            r0 = 0
            goto L49
        L57:
            r1 = r6
            goto L2c
        L59:
            com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel$loadMore$1 r5 = new com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel$loadMore$1
            r5.<init>(r8)
            goto L12
        L5f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            r3 = 0
            if (r0 == 0) goto L9e
            r0 = r3
        L67:
            com.bytedance.ies.ugc.aweme.interest.api.GetAlbumMediaListResponse r0 = (com.bytedance.ies.ugc.aweme.interest.api.GetAlbumMediaListResponse) r0
            java.util.List r2 = r1.bl1(r0)
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r1 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto L76
            r4 = r3
        L76:
            com.bytedance.ies.ugc.aweme.interest.api.GetAlbumMediaListResponse r4 = (com.bytedance.ies.ugc.aweme.interest.api.GetAlbumMediaListResponse) r4
            if (r4 == 0) goto L9c
            boolean r0 = r4.getHasMore()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L82:
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 == 0) goto L8e
            if (r4 == 0) goto L8e
            java.lang.Long r3 = r4.getOffset()
        L8e:
            if (r2 != 0) goto L94
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L94:
            r1.getClass()
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion.LIZIZ(r3, r2)
            return r0
        L9c:
            r0 = r3
            goto L82
        L9e:
            r0 = r4
            goto L67
        La0:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel.loadMore(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c3  */
    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refresh(X.C0XH1<java.lang.Long> r7, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Long, X.C565400Lzj>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel.C2428791
            if (r0 == 0) goto Lc3
            r4 = r8
            com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel$refresh$1 r4 = (com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel.C2428791) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lc3
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto La5
            if (r0 != r2) goto Ld4
            java.lang.Object r5 = r4.L$0
            com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel r5 = (com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel) r5
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r4 = r1.m1875unboximpl()
        L2c:
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r4)
            r3 = 0
            if (r1 == 0) goto L4e
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto L9d
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r1
            if (r1 == 0) goto L9d
            int r1 = r1.getErrorCode()
            com.bytedance.ies.ugc.aweme.interest.api.AlbumErrorCode r0 = com.bytedance.ies.ugc.aweme.interest.api.AlbumErrorCode.ACTIVITY_INVALID
            int r0 = r0.getValue()
            if (r1 != r0) goto L9d
            kotlinx.coroutines.flow.MutableStateFlow<com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestStatusEnum> r1 = r5.e
            com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestStatusEnum r0 = com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestStatusEnum.INVALID
            r1.setValue(r0)
        L4e:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r4)
            if (r0 == 0) goto Lca
            com.bytedance.ies.ugc.aweme.interest.api.GetAlbumMediaListResponse r4 = (com.bytedance.ies.ugc.aweme.interest.api.GetAlbumMediaListResponse) r4
            kotlinx.coroutines.flow.MutableStateFlow<com.bytedance.ies.ugc.aweme.interest.api.GetAlbumMediaListResponse> r0 = r5.d
            r0.setValue(r4)
            java.util.List r2 = r5.bl1(r4)
            if (r2 == 0) goto L95
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L95
            kotlinx.coroutines.flow.MutableStateFlow<com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestStatusEnum> r1 = r5.e
            com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestStatusEnum r0 = com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestStatusEnum.HIDE
            r1.setValue(r0)
        L6e:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r1 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            if (r4 == 0) goto L93
            boolean r0 = r4.getHasMore()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L7a:
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 == 0) goto L91
            if (r4 == 0) goto L91
            java.lang.Long r0 = r4.getOffset()
        L86:
            if (r2 != 0) goto L8c
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L8c:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = r1.success(r3, r0, r2)
            return r0
        L91:
            r0 = r3
            goto L86
        L93:
            r0 = r3
            goto L7a
        L95:
            kotlinx.coroutines.flow.MutableStateFlow<com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestStatusEnum> r1 = r5.e
            com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestStatusEnum r0 = com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestStatusEnum.EMPTY
            r1.setValue(r0)
            goto L6e
        L9d:
            kotlinx.coroutines.flow.MutableStateFlow<com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestStatusEnum> r1 = r5.e
            com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestStatusEnum r0 = com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestStatusEnum.ERROR
            r1.setValue(r0)
            goto L4e
        La5:
            kotlin.ResultKt.throwOnFailure(r1)
            Key r0 = r7.LIZIZ
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto Lbd
            long r0 = r0.longValue()
        Lb2:
            r4.L$0 = r6
            r4.label = r2
            java.lang.Object r4 = r6.el1(r0, r4)
            if (r4 != r3) goto Lc0
            return r3
        Lbd:
            r0 = 0
            goto Lb2
        Lc0:
            r5 = r6
            goto L2c
        Lc3:
            com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel$refresh$1 r4 = new com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel$refresh$1
            r4.<init>(r8)
            goto L12
        Lca:
            com.bytedance.ies.ezlist.paging.EzPagingResult$Companion r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion
            r0.getClass()
            com.bytedance.ies.ezlist.paging.EzPagingResult$Success r0 = com.bytedance.ies.ezlist.paging.EzPagingResult.Companion.LIZ()
            return r0
        Ld4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel.refresh(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
