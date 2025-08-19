package com.ss.android.ugc.aweme.modules.videoInfo.mix;

import X.AbstractC554310Lhq;
import X.C555090Lj6;
import X.C556600LlX;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MixListComponent extends AbsPocketComponent<FlowAwemeSet, AbstractC554310Lhq<FlowAwemeSet>> {
    public final FragmentActivity g;
    public final Lazy h;
    public final C556600LlX i;
    public final C555090Lj6 j;

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.mix.AbsPocketComponent
    public final boolean LIZLLL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.mix.AbsPocketComponent, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.mix.AbsPocketComponent
    public final C555090Lj6 LIZIZ() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.mix.AbsPocketComponent
    public final AbstractC554310Lhq<FlowAwemeSet> LIZJ() {
        return this.i;
    }

    public final void LJ() {
        if (this.g.isFinishing()) {
            return;
        }
        this.h.getValue().getClass();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0LlX] */
    public MixListComponent(FragmentActivity fragmentActivity, MixStruct mixInfo) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(mixInfo, "mixInfo");
        this.g = fragmentActivity;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 643));
        this.h = lazy;
        lazy.getValue().getClass();
        this.i = new AbstractC554310Lhq<FlowAwemeSet>() { // from class: X.0LlX
            @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
            public final void kl1(HashMap<String, Object> map) {
            }

            @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
            public final void ll1(HashMap<String, Object> map) {
            }

            @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
            public final void ml1(HashMap<String, Object> map) {
            }

            @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
            public final C554370Lhw ql1() {
                return new FlowAwemeSet(0);
            }

            {
                new C554320Lhr(false, false, false, false, 31);
            }
        };
        C555090Lj6 c555090Lj6 = new C555090Lj6(fragmentActivity);
        lazy.getValue().getClass();
        c555090Lj6.setData(CollectionsKt__CollectionsKt.emptyList());
        this.j = c555090Lj6;
    }
}
