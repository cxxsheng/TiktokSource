package com.ss.android.ugc.aweme.playlet.related;

import X.AbstractC554310Lhq;
import X.C1696500u8j;
import X.C554320Lhr;
import X.C554370Lhw;
import X.InterfaceC1696640u8x;
import X.InterfaceC1696690u92;
import Y.AFunctionS465S0100000_33;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowDataSet;
import com.ss.android.ugc.aweme.playlet.related.RelatedSeriesFlow;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RelatedSeriesFlow extends AbstractC554310Lhq<SeriesFlowDataSet> {
    public InterfaceC1696690u92 A;
    public final InterfaceC1696640u8x u;
    public final int v;
    public final String w;
    public final Lazy x;
    public long y;
    public long z;

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw ql1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.w);
        sb.append('_');
        sb.append(this.v);
        return new SeriesFlowDataSet(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        if (!NetworkStateManager.getInstance().LIZ()) {
            xl1();
        } else {
            Fl1(2).subscribe(new Observer<PlayletList>() { // from class: X.0u8z
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.a.xl1();
                    InterfaceC1696690u92 interfaceC1696690u92 = this.a.A;
                    if (interfaceC1696690u92 != null) {
                        interfaceC1696690u92.onLoadFailed();
                    }
                    this.a.A = null;
                }

                @Override // io.reactivex.Observer
                public final void onNext(PlayletList playletList) {
                    PlayletList list = playletList;
                    Intrinsics.checkNotNullParameter(list, "list");
                    RelatedSeriesFlow relatedSeriesFlow = this.a;
                    List<Aweme> list2 = list.awemeList;
                    boolean z = true;
                    if (list.hasMore != 1) {
                        z = false;
                    }
                    relatedSeriesFlow.yl1(list2, z);
                    InterfaceC1696690u92 interfaceC1696690u92 = this.a.A;
                    if (interfaceC1696690u92 != null) {
                        interfaceC1696690u92.onLoadSuccess();
                    }
                    this.a.A = null;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
        if (!NetworkStateManager.getInstance().LIZ()) {
            Al1();
        } else {
            Fl1(1).subscribe(new Observer<PlayletList>() { // from class: X.0u90
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.a.Al1();
                    InterfaceC1696690u92 interfaceC1696690u92 = this.a.A;
                    if (interfaceC1696690u92 != null) {
                        interfaceC1696690u92.onLoadFailed();
                    }
                    this.a.A = null;
                }

                @Override // io.reactivex.Observer
                public final void onNext(PlayletList playletList) {
                    PlayletList p0 = playletList;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    RelatedSeriesFlow relatedSeriesFlow = this.a;
                    List<Aweme> list = p0.awemeList;
                    boolean z = true;
                    if (p0.hasMore != 1) {
                        z = false;
                    }
                    relatedSeriesFlow.Bl1(list, z);
                    InterfaceC1696690u92 interfaceC1696690u92 = this.a.A;
                    if (interfaceC1696690u92 != null) {
                        interfaceC1696690u92.onLoadSuccess();
                    }
                    this.a.A = null;
                }
            });
        }
    }

    public final Observable<PlayletList> Fl1(int i) {
        long j;
        String str = this.w;
        if (str == null) {
            str = null;
        }
        if (i == 2) {
            j = this.z;
        } else {
            j = this.y;
        }
        Observable<PlayletList> map = this.u.LIZ(i, j, Integer.valueOf(this.v), str).map(new AFunctionS465S0100000_33(new ALambdaS133S0101000_33(i, this, 17), 18));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        Observable map2 = this.u.LIZ(2, 0L, Integer.valueOf(this.v), this.w).map(new AFunctionS465S0100000_33(new ALambdaS917S0100000_33(this, 594), 18));
        if (map2 != null) {
            map2.subscribe(new Observer<PlayletList>() { // from class: X.0u8y
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.a.bC0();
                    InterfaceC1696690u92 interfaceC1696690u92 = this.a.A;
                    if (interfaceC1696690u92 != null) {
                        interfaceC1696690u92.onLoadFailed();
                    }
                    this.a.A = null;
                }

                @Override // io.reactivex.Observer
                public final void onNext(PlayletList playletList) {
                    boolean z;
                    PlayletList list = playletList;
                    Intrinsics.checkNotNullParameter(list, "list");
                    RelatedSeriesFlow relatedSeriesFlow = this.a;
                    List<Aweme> list2 = list.awemeList;
                    boolean z2 = false;
                    if (list.hasMore == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (list.minCursor != 0) {
                        z2 = true;
                    }
                    relatedSeriesFlow.Dl1(list2, z, z2);
                    InterfaceC1696690u92 interfaceC1696690u92 = this.a.A;
                    if (interfaceC1696690u92 != null) {
                        interfaceC1696690u92.onLoadSuccess();
                    }
                    this.a.A = null;
                }
            });
        }
    }

    public final void Gl1(boolean z, InterfaceC1696690u92 interfaceC1696690u92) {
        this.A = interfaceC1696690u92;
        if (z) {
            if (!Intrinsics.areEqual(BaseDataFlowViewModel.this.c.getValue(), Boolean.TRUE)) {
                qU(null);
            }
        } else {
            if (Intrinsics.areEqual(BaseDataFlowViewModel.this.e.getValue(), Boolean.TRUE)) {
                return;
            }
            rl1(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelatedSeriesFlow(C1696500u8j inject, int i, String seriesId) {
        super(new C554320Lhr(false, false, false, false, 31));
        Intrinsics.checkNotNullParameter(inject, "inject");
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        this.u = inject;
        this.v = i;
        this.w = seriesId;
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(351));
    }
}
