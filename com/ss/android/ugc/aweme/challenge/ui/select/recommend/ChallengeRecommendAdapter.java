package com.ss.android.ugc.aweme.challenge.ui.select.recommend;

import X.C1332640kfr;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.model.LiveChallenge;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeRecommendAdapter extends RecyclerView.Adapter<C1332640kfr> {
    public final BehaviorSubject<Challenge> a;
    public final CompositeDisposable b;
    public final ChallengeSelectParams c;
    public final Function2<LiveChallenge, C1332640kfr, Unit> d;
    public List<? extends LiveChallenge> e;
    public final Lazy f;
    public final Lazy g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends LiveChallenge> list = this.e;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C1332640kfr holder = (C1332640kfr) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.o = null;
        Disposable disposable = holder.n;
        if (disposable != null) {
            holder.b.remove(disposable);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d064a, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1332640kfr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.b, this.c, (SparseIntArray) this.f.getValue(), (HashSet) this.g.getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x01af  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r16, int r17) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.select.recommend.ChallengeRecommendAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChallengeRecommendAdapter(BehaviorSubject<Challenge> currentChallengeSubject, CompositeDisposable compositeDisposable, ChallengeSelectParams params, Function2<? super LiveChallenge, ? super C1332640kfr, Unit> onChallengeSelect) {
        Intrinsics.checkNotNullParameter(currentChallengeSubject, "currentChallengeSubject");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onChallengeSelect, "onChallengeSelect");
        this.a = currentChallengeSubject;
        this.b = compositeDisposable;
        this.c = params;
        this.d = onChallengeSelect;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(89));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(150));
    }
}
