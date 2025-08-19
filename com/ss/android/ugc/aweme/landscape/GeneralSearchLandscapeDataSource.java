package com.ss.android.ugc.aweme.landscape;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS10S3000000_26;

/* loaded from: classes20.dex */
public final class GeneralSearchLandscapeDataSource implements ILandscapeDataSource {
    public int LIZ;
    public boolean LIZIZ = true;
    public final Lazy LIZJ;
    public String LIZLLL;
    public LandscapeListData LJ;
    public LandscapeListData LJFF;

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final Object getKey() {
        return "GeneralSearchLandscape";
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
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final LandscapeListData getOutputListData() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final boolean hasMore() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    public final AsyncQListDataSource getAsyncQListDataSource() {
        return ILandscapeDataSource.DefaultImpls.getAsyncQListDataSource(this);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final void setInputListData(LandscapeListData landscapeListData) {
        this.LJ = landscapeListData;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final void setOutputListData(LandscapeListData landscapeListData) {
        this.LJFF = landscapeListData;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
    public final boolean checkItemValid(Aweme aweme) {
        return ILandscapeDataSource.DefaultImpls.checkItemValid(this, aweme);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0280  */
    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.kiwi.model.QModel>> r23) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.landscape.GeneralSearchLandscapeDataSource.loadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public GeneralSearchLandscapeDataSource(String str, String str2, String str3) {
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS10S3000000_26(str, str2, str3, 1));
    }
}
