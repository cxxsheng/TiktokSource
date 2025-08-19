package com.ss.android.ugc.aweme.horizon.holder;

import X.C1662710tGE;
import X.C1662890tGW;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.horizon.base.HorizonItemViewModelOwner;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.holder.HorizonVHPresenter;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.viewmodel.CommonHorizonItemViewModel;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class CommonVHPresenter extends HorizonVHPresenter implements HorizonItemViewModelOwner {
    public final CommonHorizonParams k;
    public CommonHorizonStruct l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10405m;
    public final C1662710tGE n;
    public final HolderAbilityVM o;

    public void LJII() {
    }

    public abstract void LJIIIIZZ(CommonHorizonStruct commonHorizonStruct, int i);

    public final CommonHorizonItemViewModel LJI() {
        return (CommonHorizonItemViewModel) this.f10405m.getValue();
    }

    @Override // com.bytedance.android.horizon.base.HorizonItemViewModelOwner
    public final String getUniqueKey() {
        String uniqueKey;
        ICommonHorizonView commonHorizonView = this.k.getCommonHorizonView();
        if (commonHorizonView == null || (uniqueKey = commonHorizonView.getUniqueKey()) == null) {
            return "";
        }
        return uniqueKey;
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public void LIZLLL(boolean z) {
        this.i = null;
        this.l = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonVHPresenter(C1662890tGW vhContext) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        HorizonParams horizonParams = this.c;
        Intrinsics.checkNotNull(horizonParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams");
        this.k = (CommonHorizonParams) horizonParams;
        this.f10405m = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 463));
        ViewModel viewModel = new ViewModelProvider(this.d).get((Class<ViewModel>) C1662710tGE.class);
        Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
        this.n = (C1662710tGE) viewModel;
        ViewModel viewModel2 = new ViewModelProvider(this.d).get((Class<ViewModel>) HolderAbilityVM.class);
        Intrinsics.checkNotNullExpressionValue(viewModel2, "ViewModelProvider(innerOwner).get(VM::class.java)");
        this.o = (HolderAbilityVM) viewModel2;
    }

    @Override // X.InterfaceC1663700tHp
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LJ(i, (HorizonStruct) obj);
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter
    public final void LJ(int i, HorizonStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJ(i, data);
        this.h = i;
        CommonHorizonStruct commonHorizonStruct = (CommonHorizonStruct) data;
        this.l = commonHorizonStruct;
        LJII();
        LJIIIIZZ(commonHorizonStruct, i);
    }
}
