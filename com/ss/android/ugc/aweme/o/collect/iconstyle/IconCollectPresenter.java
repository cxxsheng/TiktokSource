package com.ss.android.ugc.aweme.o.collect.iconstyle;

import X.C1074740dxt;
import X.C1341550kuE;
import X.C1345880l1D;
import X.InterfaceC1319840kLD;
import Y.ACListenerS65S0100000_28;
import Y.AObjectS165S0100000_28;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter;
import com.ss.android.ugc.aweme.o.collect.core.CollectViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes22.dex */
public final class IconCollectPresenter extends BaseCollectPresenter {
    public final C1345880l1D j;
    public final IntRange k;
    public final IntRange l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f11459m;
    public Boolean n;
    public final AObjectS165S0100000_28 o;
    public final ACListenerS65S0100000_28 p;

    public IconCollectPresenter(C1345880l1D config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.j = config;
        this.k = new IntRange(0, 40);
        this.l = new IntRange(40, 64);
        this.o = new AObjectS165S0100000_28(this, 94);
        this.p = new ACListenerS65S0100000_28(this, 65);
    }

    @Override // com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter
    public final void LJJIJIIJIL(QModel model, InterfaceC1319840kLD collectParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(collectParams, "collectParams");
        super.LJJIJIIJIL(model, collectParams);
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS859S0100000_28(this, 476));
    }

    @Override // com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter
    public final void LJJIJL(QModel model, InterfaceC1319840kLD collectParams) {
        MutableLiveData<C1341550kuE> mutableLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(collectParams, "collectParams");
        super.LJJIJL(model, collectParams);
        CollectViewModel collectViewModel = this.i;
        if (collectViewModel != null && (mutableLiveData = collectViewModel.d) != null) {
            mutableLiveData.removeObserver(this.o);
        }
        this.n = null;
    }

    @Override // com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter
    public final void LJJIJIL(QModel model, InterfaceC1319840kLD collectParams) {
        DuxTextView.TextSpec textSpecInvoke;
        DuxTextView duxTextView;
        MutableLiveData<C1341550kuE> mutableLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(collectParams, "collectParams");
        super.LJJIJIL(model, collectParams);
        this.n = null;
        CollectViewModel collectViewModel = this.i;
        if (collectViewModel != null && (mutableLiveData = collectViewModel.d) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), this.o);
        }
        Function1<QModel, DuxTextView.TextSpec> function1 = this.j.LIZIZ;
        if (function1 != null && (textSpecInvoke = function1.invoke(model)) != null && (duxTextView = (DuxTextView) getQuery().LJIIJ(R.id.d5x).LJJIJL()) != null) {
            duxTextView.setTextSpec(textSpecInvoke);
        }
        Function2<QModel, C1074740dxt, Unit> function2 = this.j.LIZJ;
        if (function2 != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) getQuery().LJIIJ(R.id.d68).LJJIJL();
            FrameLayout frameLayout = (FrameLayout) getQuery().LJIIJ(R.id.d5v).LJJIJL();
            getQuery().LJIIJ(R.id.d5n).LJJIJL();
            function2.invoke(model, new C1074740dxt(constraintLayout, frameLayout, (ImageView) getQuery().LJIIJ(R.id.d66).LJJIJL(), (DuxTextView) getQuery().LJIIJ(R.id.d5x).LJJIJL()));
        }
    }
}
