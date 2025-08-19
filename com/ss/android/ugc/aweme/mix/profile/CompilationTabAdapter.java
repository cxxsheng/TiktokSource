package com.ss.android.ugc.aweme.mix.profile;

import X.AbstractC20209813vh;
import X.C407400FrT;
import X.C554750LiY;
import X.C554960Lit;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CompilationTabAdapter extends AbstractC20209813vh<C407400FrT, RecyclerView.ViewHolder> {
    public final Fragment c;
    public final Lazy d;

    @Override // X.AbstractC20209813vh
    public final boolean LLLLJI() {
        return !BaseDataFlowViewModel.this.q;
    }

    public CompilationTabAdapter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = fragment;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 617));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        C554960Lit c554960Lit;
        CompilationFlow compilationFlow;
        LiveData liveDataOl1;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder instanceof C554960Lit) && (c554960Lit = (C554960Lit) holder) != null && (compilationFlow = c554960Lit.k) != null && (liveDataOl1 = compilationFlow.ol1()) != null) {
            liveDataOl1.removeObserver(c554960Lit.f1656m);
        }
    }

    @Override // X.AbstractC20209813vh
    public final boolean LLLLIL(C407400FrT c407400FrT, C407400FrT c407400FrT2) {
        String str;
        C407400FrT oldItem = c407400FrT;
        C407400FrT newItem = c407400FrT2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        MixStruct mixStructLIZIZ = oldItem.LIZIZ();
        String str2 = null;
        if (mixStructLIZIZ != null) {
            str = mixStructLIZIZ.mixId;
        } else {
            str = null;
        }
        MixStruct mixStructLIZIZ2 = newItem.LIZIZ();
        if (mixStructLIZIZ2 != null) {
            str2 = mixStructLIZIZ2.mixId;
        }
        return Intrinsics.areEqual(str, str2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == -1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0a23, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C554750LiY(this.c, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0a22, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C554960Lit(this.c, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0179  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r24, int r25) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.profile.CompilationTabAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
