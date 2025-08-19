package com.ss.android.ugc.aweme.longervideo.landscape.datasource;

import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedResponse;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlinx.coroutines.Job;

/* loaded from: classes45.dex */
public final class LandscapeDefaultDataSource implements ILandscapeDataSource {
    public static final Lazy<Boolean> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(662));
    public SsResponse<LandscapeFeedResponse> LIZ;
    public LandscapeListData LIZIZ;
    public LandscapeListData LIZJ;
    public Job LIZLLL;
    public List<? extends QModel> LJFF;
    public boolean LJ = true;
    public long LJI = -1;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.datasource.LandscapeDefaultDataSource", f = "LandscapeDefaultDataSource.kt", i = {0, 0, 1}, l = {90, 100}, m = "loadMore", n = {"this", "firstLoadMoreCall", "this"}, s = {"L$0", "J$0", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.datasource.LandscapeDefaultDataSource$loadMore$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public long J$0;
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
            return LandscapeDefaultDataSource.this.loadMore(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final Object getKey() {
        return "LandscapeDefault";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final boolean hasMore() {
        return true;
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
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final LandscapeListData getOutputListData() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final AsyncQListDataSource getAsyncQListDataSource() {
        return ILandscapeDataSource.DefaultImpls.getAsyncQListDataSource(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ() {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.datasource.LandscapeDefaultDataSource.LIZJ():java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final void setInputListData(LandscapeListData landscapeListData) {
        this.LIZIZ = landscapeListData;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final void setOutputListData(LandscapeListData landscapeListData) {
        this.LIZJ = landscapeListData;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final boolean checkItemValid(Aweme aweme) {
        return ILandscapeDataSource.DefaultImpls.checkItemValid(this, aweme);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.kiwi.model.QModel>> r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.datasource.LandscapeDefaultDataSource.loadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
