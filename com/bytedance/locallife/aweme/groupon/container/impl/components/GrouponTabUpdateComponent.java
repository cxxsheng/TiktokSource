package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1B2O;
import X.C507130Jnw;
import X.C976230bP0;
import X.C976280bP5;
import X.C977960bRn;
import X.C981220bX3;
import X.C983430bac;
import X.C997000bwV;
import X.InterfaceC973680bKt;
import X.InterfaceC975880bOR;
import X.InterfaceC980940bWb;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.manager.GrouponTabUpdateManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.task.UpdateTabData;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NodeRefresh;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponTabUpdateComponent extends AbstractC981210bX2 {
    public final GrouponTabUpdateManager i;
    public Integer j;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        Disposable disposable;
        GrouponTabUpdateManager grouponTabUpdateManager = this.i;
        Disposable disposable2 = grouponTabUpdateManager.LIZIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = grouponTabUpdateManager.LIZIZ) != null) {
            disposable.dispose();
        }
        ScheduledFuture<?> scheduledFuture = grouponTabUpdateManager.LIZLLL;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        grouponTabUpdateManager.LIZJ.shutdownNow();
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZIZ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZIZ(params);
        GrouponTabUpdateManager grouponTabUpdateManager = this.i;
        grouponTabUpdateManager.getClass();
        grouponTabUpdateManager.LJI = false;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZJ(C981220bX3 params) {
        List<Integer> refreshTabIds;
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZJ(params);
        GrouponTabUpdateManager grouponTabUpdateManager = this.i;
        grouponTabUpdateManager.getClass();
        grouponTabUpdateManager.LJI = true;
        if (grouponTabUpdateManager.LJII != null) {
            UpdateTabData updateTabData = grouponTabUpdateManager.LJII;
            if (updateTabData != null) {
                refreshTabIds = updateTabData.getRefreshTabIds();
            } else {
                refreshTabIds = null;
            }
            grouponTabUpdateManager.LJII = null;
            grouponTabUpdateManager.LIZ(refreshTabIds);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponTabUpdateComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.i = new GrouponTabUpdateManager(nearbyC2Context, pageAbility);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        C983430bac viewModel;
        MutableLiveData<Pair<Integer, Boolean>> mutableLiveData;
        ViewModelProvider viewModelProviderOf;
        C976280bP5 c976280bP5;
        MutableLiveData<NodeRefresh> mutableLiveData2;
        MutableLiveData<UpdateTabData> mutableLiveData3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C977960bRn c977960bRnLIZ = C976230bP0.LIZ(this.c);
        if (c977960bRnLIZ != null && (mutableLiveData3 = c977960bRnLIZ.b) != null) {
            mutableLiveData3.observe(this.d, new C507130Jnw(new ALambdaS907S0100000_23(this, 106)));
        }
        C1B2O c1b2o = this.c;
        if (c1b2o != null && c1b2o.getActivity() != null && (viewModelProviderOf = ViewModelProviders.of(c1b2o)) != null && (c976280bP5 = (C976280bP5) viewModelProviderOf.get(C976280bP5.class)) != null && (mutableLiveData2 = c976280bP5.a) != null) {
            mutableLiveData2.observe(this.d, new C507130Jnw(new ALambdaS907S0100000_23(this, 107)));
        }
        InterfaceC975880bOR interfaceC975880bORLIZ = C997000bwV.LIZIZ.LIZ(this.a.getLifecycleOwner());
        if (interfaceC975880bORLIZ != null && (viewModel = interfaceC975880bORLIZ.getViewModel()) != null && (mutableLiveData = viewModel.LJII) != null) {
            mutableLiveData.observe(this.d, new C507130Jnw(new ALambdaS907S0100000_23(this, 108)));
        }
    }
}
