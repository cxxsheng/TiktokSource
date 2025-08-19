package com.bytedance.android.shopping.store.mall.follows.presenter;

import X.C0NKF;
import Y.AObjectS152S0100000_14;
import Y.ASListenerS7S0100000_14;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.util.ECFMPLynxLoadResult;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStorePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FollowStorePresenter extends BaseFollowStorePresenter<C0NKF> {
    public String d;

    @Override // com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStorePresenter
    public final ECHybridListEngine LLJL() {
        ECHybridListEngine eCHybridListEngineLLJL = super.LLJL();
        List<Function3<Long, Long, ECFMPLynxLoadResult, Unit>> firstScreenCallbacks = eCHybridListEngineLLJL.getRecyclerView().getFirstScreenCallbacks();
        if (firstScreenCallbacks != null) {
            firstScreenCallbacks.add(new ALambdaS1001S0100000_14(this, 13));
        }
        eCHybridListEngineLLJL.getRecyclerView().addOnScrollListener(new ASListenerS7S0100000_14(this, 16));
        LLJJL().h.observe(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(eCHybridListEngineLLJL, 243));
        return eCHybridListEngineLLJL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowStorePresenter(Fragment fragment) {
        super(C0NKF.class, fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStorePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<Boolean> first;
        super.onBind(qModel);
        ECUserService eCUserService = ECUserService.INSTANCE;
        this.d = eCUserService.getCurrentUserId();
        Pair<MutableLiveData<Boolean>, Object> pairObserveCurrentUserLoginStatus = eCUserService.observeCurrentUserLoginStatus();
        if (pairObserveCurrentUserLoginStatus != null && (first = pairObserveCurrentUserLoginStatus.getFirst()) != null) {
            first.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 244));
        }
    }
}
