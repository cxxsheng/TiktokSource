package com.ss.android.ugc.aweme.listen.datasource;

import X.AbstractC20140113kS;
import X.C091A;
import X.C1670660tT3;
import X.C1699130uCy;
import X.C554320Lhr;
import Y.AActionS600S0100000_40;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.service.IMixDataService;
import com.ss.android.ugc.aweme.mix.service.MixDataService;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ListenFeedCompilationItem extends AbstractC20140113kS {
    public boolean f;
    public SingleEmitter<Boolean> g;
    public Long h;
    public final CompilationFlow i;
    public final long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f10978m;

    @Override // X.C20140813kZ, com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 1;
    }

    @Override // X.C20140813kZ
    public final Aweme getAweme() {
        return this.f10978m;
    }

    @Override // X.C20140813kZ
    public final int LIZ() {
        if (this.k == this.j) {
            return this.c;
        }
        return 0;
    }

    @Override // X.C20140813kZ
    public final int hashCode() {
        return this.f10978m.getMixId().hashCode();
    }

    @Override // X.AbstractC20140113kS
    public final boolean LIZIZ() {
        Long lValueOf;
        MixStatisStruct mixStatisStruct;
        MixStruct mixInfo = this.f10978m.getMixInfo();
        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
            lValueOf = Long.valueOf(mixStatisStruct.updatedToEpisode);
        } else {
            lValueOf = null;
        }
        long j = this.k - 1;
        CompilationFlow compilationFlow = this.i;
        if (lValueOf == null || 1 > j || j > lValueOf.longValue() || compilationFlow == null) {
            return false;
        }
        if (compilationFlow.Ql1(j)) {
            return true;
        }
        return BaseDataFlowViewModel.this.r;
    }

    public final void LIZJ(long j) {
        Aweme awemeIl1;
        CompilationFlow compilationFlow = this.i;
        if (compilationFlow != null && j != this.k && (awemeIl1 = compilationFlow.Il1(j)) != null) {
            this.f10978m = awemeIl1;
            this.k = j;
            if (C1670660tT3.LIZ(awemeIl1)) {
                this.l = j;
            }
        }
    }

    public final Single<Boolean> LJ(final int i) {
        LiveData liveDataOl1;
        if (!this.f) {
            this.f = true;
            CompilationFlow compilationFlow = this.i;
            if (compilationFlow != null && (liveDataOl1 = compilationFlow.ol1()) != null) {
                liveDataOl1.observeForever(new C091A(new ALambdaS924S0100000_40(this, 155)));
            }
        }
        Single<Boolean> singleDoOnDispose = Single.create(new SingleOnSubscribe() { // from class: X.13tU
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Boolean> emitter) {
                Long lValueOf;
                MixStatisStruct mixStatisStruct;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                MixStruct mixInfo = this.LIZ.f10978m.getMixInfo();
                if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
                    lValueOf = Long.valueOf(mixStatisStruct.updatedToEpisode);
                } else {
                    lValueOf = null;
                }
                long j = i;
                CompilationFlow compilationFlow2 = this.LIZ.i;
                if (lValueOf != null && 1 <= j && j <= lValueOf.longValue() && compilationFlow2 != null) {
                    if (compilationFlow2.Ql1(j)) {
                        this.LIZ.LIZJ(j);
                        emitter.onSuccess(Boolean.TRUE);
                        return;
                    }
                    ListenFeedCompilationItem listenFeedCompilationItem = this.LIZ;
                    SingleEmitter<Boolean> singleEmitter = listenFeedCompilationItem.g;
                    if (singleEmitter != null) {
                        singleEmitter.onSuccess(Boolean.FALSE);
                    }
                    listenFeedCompilationItem.g = emitter;
                    this.LIZ.h = Long.valueOf(j);
                    long j2 = this.LIZ.k;
                    if (j < j2) {
                        if (BaseDataFlowViewModel.this.r) {
                            compilationFlow2.sl1(null);
                            return;
                        }
                    } else if (j > j2 && BaseDataFlowViewModel.this.q) {
                        compilationFlow2.rl1(null);
                        return;
                    }
                    emitter.onSuccess(Boolean.FALSE);
                    return;
                }
                emitter.onSuccess(Boolean.FALSE);
            }
        }).doOnDispose(new AActionS600S0100000_40(this, 2));
        Intrinsics.checkNotNullExpressionValue(singleDoOnDispose, "doOnDispose(...)");
        return singleDoOnDispose;
    }

    @Override // X.C20140813kZ
    public final boolean equals(Object obj) {
        if (!(obj instanceof ListenFeedCompilationItem)) {
            return false;
        }
        ListenFeedCompilationItem listenFeedCompilationItem = (ListenFeedCompilationItem) obj;
        if (!C1699130uCy.LJIILIIL(listenFeedCompilationItem.f10978m)) {
            return false;
        }
        return Intrinsics.areEqual(this.f10978m.getMixId(), listenFeedCompilationItem.f10978m.getMixId());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenFeedCompilationItem(int i, int i2, Aweme initialAweme) {
        long j;
        long j2;
        long j3;
        MixStatisStruct mixStatisStruct;
        MixStatisStruct mixStatisStruct2;
        MixStatisStruct mixStatisStruct3;
        super(i, i2, initialAweme);
        Intrinsics.checkNotNullParameter(initialAweme, "initialAweme");
        MixStruct mixInfo = initialAweme.getMixInfo();
        if (mixInfo != null && (mixStatisStruct3 = mixInfo.statis) != null) {
            j = mixStatisStruct3.currentEpisode;
        } else {
            j = 0;
        }
        this.j = j;
        MixStruct mixInfo2 = initialAweme.getMixInfo();
        if (mixInfo2 != null && (mixStatisStruct2 = mixInfo2.statis) != null) {
            j2 = mixStatisStruct2.currentEpisode;
        } else {
            j2 = 1;
        }
        this.k = j2;
        MixStruct mixInfo3 = initialAweme.getMixInfo();
        if (mixInfo3 != null && (mixStatisStruct = mixInfo3.statis) != null) {
            j3 = mixStatisStruct.currentEpisode;
        } else {
            j3 = 1;
        }
        this.l = j3;
        this.f10978m = initialAweme;
        MixStruct mixInfo4 = initialAweme.getMixInfo();
        if (mixInfo4 != null) {
            IMixDataService iMixDataServiceLIZJ = MixDataService.LIZJ();
            String str = mixInfo4.mixId;
            str = str == null ? "" : str;
            MixStatisStruct mixStatisStruct4 = mixInfo4.statis;
            CompilationFlow compilationFlowLIZIZ = iMixDataServiceLIZJ.LIZIZ(str, mixInfo4, mixStatisStruct4 != null ? mixStatisStruct4.currentEpisode : 1L, CollectionsKt__CollectionsJVMKt.listOf(initialAweme), new C554320Lhr(false, false, false, false, 31));
            this.i = compilationFlowLIZIZ;
            if (compilationFlowLIZIZ != null) {
                compilationFlowLIZIZ.Hl1(false);
            }
        }
    }
}
