package com.bytedance.android.livesdk.livecommerce.playback.list.card;

import X.C0OGG;
import X.C0OGK;
import X.C0OGM;
import X.C2330211G3c;
import X.C291500BNx;
import Y.AObjectS152S0100000_14;
import Y.ASListenerS7S0100000_14;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class PlaybackPromotionListContainerPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy<C291500BNx> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackPromotionListContainerPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 150));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(270));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C0OGG c0ogg;
        RecyclerView recyclerView = (RecyclerView) getQuery().view();
        recyclerView.setLayoutManager(new LinearLayoutManager(getFragment().getContext(), 1, false));
        recyclerView.setAdapter(new C0OGG(getFragment(), ((C0OGK) this.a.getValue()).d));
        recyclerView.addItemDecoration(this.b.getValue());
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof C0OGG) {
            c0ogg = (C0OGG) adapter;
        } else {
            c0ogg = null;
        }
        recyclerView.addOnScrollListener(new ASListenerS7S0100000_14(this, 4));
        ((LiveData) ((C0OGK) this.a.getValue()).i.getValue()).observe(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(c0ogg, 4));
        C2330211G3c.LIZJ((QStateViewModel) this.a.getValue(), getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C0OGM.class), new ALambdaS898S0100000_14(c0ogg, 95));
    }
}
