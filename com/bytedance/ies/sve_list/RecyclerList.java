package com.bytedance.ies.sve_list;

import X.C19659011p3;
import X.C19672911rI;
import X.InterfaceC19672311rC;
import X.InterfaceC19673111rK;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes35.dex */
public class RecyclerList<Props extends C19659011p3<Item>, Item extends InterfaceC19673111rK, RV extends RecyclerView> extends PureWidget<Props> {
    public RV c;
    public SVEAdapter<Item, RV> d;
    public final Function2<Integer, SVEAdapter<Item, RV>, RecyclerViewItemWidget<? extends Item>> e;
    public final Function1<RV, Unit> f;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d35bf;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public RV uh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.zlg);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "contentView.findViewById(R.id.sve_recycler_list)");
        return (RV) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public void onMount() {
        Function1<RV, Unit> function1;
        super.onMount();
        this.c = (RV) uh();
        SVEAdapter<Item, RV> sVEAdapter = new SVEAdapter<>(this.e, this);
        this.d = sVEAdapter;
        RV rv = this.c;
        if (rv != null) {
            rv.setAdapter(sVEAdapter);
        }
        RV rv2 = this.c;
        if (rv2 != null && (function1 = this.f) != null) {
            function1.invoke(rv2);
        }
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, X.InterfaceC19672311rC
    public final List<InterfaceC19672311rC<?>> og() {
        int itemCount;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        ArrayList arrayList = new ArrayList();
        SVEAdapter<Item, RV> sVEAdapter = this.d;
        if (sVEAdapter != null) {
            itemCount = sVEAdapter.getItemCount();
        } else {
            itemCount = 0;
        }
        IntRange intRange = new IntRange(0, itemCount);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                RV rv = this.c;
                if (rv != null && (viewHolderFindViewHolderForAdapterPosition = rv.findViewHolderForAdapterPosition(first)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof C19672911rI)) {
                    arrayList.add(viewHolderFindViewHolderForAdapterPosition);
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C19672911rI) it.next()).a);
        }
        return arrayList2;
    }

    @Override // X.InterfaceC19672311rC
    /* renamed from: vh, reason: merged with bridge method [inline-methods] */
    public void J4(Props props) {
        if (uh().isComputingLayout()) {
            return;
        }
        k2(props, RecyclerList$onUpdate$1.INSTANCE, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 167));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerList(Function2<? super Integer, ? super SVEAdapter<Item, RV>, ? extends RecyclerViewItemWidget<? extends Item>> function2, Function1<? super RV, Unit> function1) {
        super(null);
        this.e = function2;
        this.f = function1;
    }
}
