package com.bytedance.android.shopping.store.shopfeed.presenter;

import X.AbstractC615760Nyl;
import X.C0NK1;
import X.C0NMO;
import X.C344370DVg;
import X.C613810Nvc;
import Y.AObserverS244S0100000_14;
import Y.ASListenerS7S0100000_14;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.store.shopfeed.list.ShopFeedLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopMomentFlowListPresenter extends QPresenter {
    public static final /* synthetic */ int i = 0;
    public final Fragment a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public C0NK1 e;
    public C0NK1 f;
    public C0NK1 g;
    public final ASListenerS7S0100000_14 h;

    public ECShopMomentFlowListPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 528));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 527));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 526));
        this.h = new ASListenerS7S0100000_14(this, 20);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        final RecyclerView recyclerView = (RecyclerView) C0NMO.LIZ(getQuery().find(R.id.x8m));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new ShopFeedLayoutManager(getQContext().context()));
            recyclerView.setItemAnimator(null);
            recyclerView.addOnScrollListener(this.h);
            RecyclerView.Adapter adapter = (RecyclerView.Adapter) this.d.getValue();
            adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0Nyo
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeInserted(int i2, int i3) {
                    if (i2 == 0) {
                        recyclerView.scrollToPosition(0);
                    }
                }
            });
            recyclerView.setAdapter(adapter);
            try {
                ((C344370DVg) this.c.getValue()).attachToRecyclerView(recyclerView);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.shopfeed.pre.ECShopMomentFlowListPresenter", "initRecyclerView", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        LiveData<PagedList<AbstractC615760Nyl>> liveData = ((C613810Nvc) this.b.getValue()).h;
        if (liveData != null) {
            liveData.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObserverS244S0100000_14(this, 4));
        }
    }
}
