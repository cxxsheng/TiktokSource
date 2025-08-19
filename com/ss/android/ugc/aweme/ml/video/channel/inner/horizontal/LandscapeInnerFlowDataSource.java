package com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal;

import X.C1B3Z;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataFilterManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.InnerFlowParams;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LandscapeInnerFlowDataSource implements ILandscapeDataSource {
    public LandscapeListData LIZ;
    public LandscapeListData LIZIZ;
    public final C1B3Z LIZJ;
    public final DataFilterManager LIZLLL;
    public final InnerFlowParams LJ;
    public final boolean LJFF;
    public boolean LJI;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal.LandscapeInnerFlowDataSource", f = "LandscapeInnerFlowDataSource.kt", i = {}, l = {101}, m = "loadMore", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal.LandscapeInnerFlowDataSource$loadMore$1, reason: invalid class name */
    /* loaded from: classes5.dex */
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
            return LandscapeInnerFlowDataSource.this.loadMore(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final Object getKey() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final boolean hasPre() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final Object loadLatest(Continuation<? super List<? extends QModel>> continuation) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final Object refresh(Continuation<? super List<? extends QModel>> continuation) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final LandscapeListData getInputListData() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final LandscapeListData getOutputListData() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final boolean hasMore() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final AsyncQListDataSource getAsyncQListDataSource() {
        return ILandscapeDataSource.DefaultImpls.getAsyncQListDataSource(this);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final void setInputListData(LandscapeListData landscapeListData) {
        this.LIZ = landscapeListData;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final void setOutputListData(LandscapeListData landscapeListData) {
        this.LIZIZ = landscapeListData;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final boolean checkItemValid(Aweme aweme) {
        return ILandscapeDataSource.DefaultImpls.checkItemValid(this, aweme);
    }

    public LandscapeInnerFlowDataSource(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZJ = new C1B3Z();
        this.LIZLLL = new DataFilterManager(ProfileManager.VERSION, true);
        this.LJ = new InnerFlowParams(aweme, true);
        this.LJFF = true;
        this.LJI = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.kiwi.model.QModel>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal.LandscapeInnerFlowDataSource.AnonymousClass1
            if (r0 == 0) goto L5a
            r6 = r8
            com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal.LandscapeInnerFlowDataSource$loadMore$1 r6 = (com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal.LandscapeInnerFlowDataSource.AnonymousClass1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5a
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L29
            if (r0 != r4) goto L60
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            if (r1 != 0) goto L28
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L28:
            return r1
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = r7.LJI
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType r3 = com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType.FIRST_REQUEST_LANDSCAPE
        L32:
            r0 = 0
            r7.LJI = r0
            X.1B3Z r1 = r7.LIZJ
            com.ss.android.ugc.aweme.ml.video.channel.repository.params.InnerFlowParams r0 = r7.LJ
            r0.LJ(r3)
            X.1B3e r0 = r0.LIZIZ()
            kotlinx.coroutines.flow.Flow r2 = r1.LIZIZ(r0)
            com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal.LandscapeInnerFlowDataSource$loadMore$$inlined$transform$1 r1 = new com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal.LandscapeInnerFlowDataSource$loadMore$$inlined$transform$1
            r0 = 0
            r1.<init>(r2, r0, r7, r3)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.flow(r1)
            r6.label = r4
            java.lang.Object r1 = kotlinx.coroutines.flow.FlowKt.firstOrNull(r0, r6)
            if (r1 != r5) goto L22
            return r5
        L57:
            com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType r3 = com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType.LOAD_MORE_LANDSCAPE
            goto L32
        L5a:
            com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal.LandscapeInnerFlowDataSource$loadMore$1 r6 = new com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal.LandscapeInnerFlowDataSource$loadMore$1
            r6.<init>(r8)
            goto L12
        L60:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal.LandscapeInnerFlowDataSource.loadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
