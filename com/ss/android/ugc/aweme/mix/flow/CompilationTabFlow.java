package com.ss.android.ugc.aweme.mix.flow;

import X.C407400FrT;
import X.C554320Lhr;
import X.C554370Lhw;
import Y.AActionS577S0100000_13;
import Y.AConsumerS100S0100000_13;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.api.ProfileCompilationTabApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CompilationTabFlow extends BaseDataFlowViewModel<C407400FrT, C554370Lhw<C407400FrT>> {
    public Long A;
    public long B;
    public boolean C;
    public final int u;
    public int v;
    public final Lazy w;
    public CompositeDisposable x;
    public String y;
    public String z;

    public CompilationTabFlow() {
        this(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void fl1() {
        this.x.dispose();
        this.x = new CompositeDisposable();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void jl1() {
        this.x.dispose();
        this.x = new CompositeDisposable();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.x.dispose();
        this.x.clear();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw<C407400FrT> ql1() {
        final AFLambdaS362S0000000_9 aFLambdaS362S0000000_9 = AFLambdaS362S0000000_9.get$arr$(159);
        return new C554370Lhw<C407400FrT>(aFLambdaS362S0000000_9) { // from class: X.0Liv
            @Override // X.C554370Lhw
            public final void LIZLLL(List<C407400FrT> list) {
                MixStatisStruct mixStatisStruct;
                Intrinsics.checkNotNullParameter(list, "list");
                Iterator<C407400FrT> it = list.iterator();
                while (it.hasNext()) {
                    MixStruct mixStructLIZIZ = it.next().LIZIZ();
                    if (mixStructLIZIZ == null || (mixStatisStruct = mixStructLIZIZ.statis) == null || mixStatisStruct.updatedToEpisode < 1) {
                        it.remove();
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        if (this.C) {
            return;
        }
        this.C = true;
        this.x.add(((ProfileCompilationTabApi) this.w.getValue()).getProfileCompilations(this.y, this.B, this.u, this.v, this.z, this.A).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnTerminate(new AActionS577S0100000_13(this, 7)).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 568), 91), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 569), 91)));
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        if (this.C) {
            return;
        }
        this.C = true;
        this.x.add(((ProfileCompilationTabApi) this.w.getValue()).getProfileCompilations(this.y, this.B, this.u, this.v, this.z, this.A).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnTerminate(new AActionS577S0100000_13(this, 8)).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 570), 91), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 571), 91)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationTabFlow(int i, int i2) {
        int i3;
        super(new C554320Lhr(false, false, false, false, 27));
        i = (i2 & 1) != 0 ? 4 : i;
        if ((i2 & 2) != 0) {
            i3 = 5;
        } else {
            i3 = 0;
        }
        this.u = i;
        this.v = i3;
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(338));
        this.x = new CompositeDisposable();
        this.y = "";
    }
}
