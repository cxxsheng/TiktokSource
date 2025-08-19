package com.bytedance.ies.sve_list;

import X.C19659011p3;
import X.InterfaceC19673111rK;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes35.dex */
public class SimpleRecyclerList<Item extends InterfaceC19673111rK, RV extends RecyclerView> extends RecyclerList<C19659011p3<Item>, Item, RV> {
    public final Function2<Integer, SVEAdapter<Item, RV>, RecyclerViewItemWidget<? extends Item>> g;
    public final Function1<RV, Unit> h;

    @Override // com.bytedance.ies.sve_list.RecyclerList, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleRecyclerList(Function2<? super Integer, ? super SVEAdapter<Item, RV>, ? extends RecyclerViewItemWidget<? extends Item>> function2, Function1<? super RV, Unit> function1) {
        super(function2, function1);
        this.g = function2;
        this.h = function1;
    }
}
