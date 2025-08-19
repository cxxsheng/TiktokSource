package com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.panel;

import X.C2227308hI;
import X.C840370WrA;
import X.C840390WrC;
import X.C840420WrF;
import X.InterfaceC840380WrB;
import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class AiIdeaPanel$resultAdapter$1 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C840370WrA a;
    public final ArrayList<C840420WrF> b = new ArrayList<>();
    public final ArrayList<C840420WrF> c = new ArrayList<>();
    public final /* synthetic */ C840390WrC d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public final void LLLLIL() {
        int i;
        Iterator<C840420WrF> it = this.c.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i2 = 0;
        while (true) {
            int i3 = 3;
            if (!it.hasNext()) {
                break;
            }
            C840420WrF next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (!this.a.i2(next)) {
                i3 = 2;
            }
            i2 += i3;
        }
        Iterator<C840420WrF> it2 = this.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            C840420WrF next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            C840420WrF c840420WrF = next2;
            if (this.a.i2(c840420WrF)) {
                i = 3;
            } else {
                i = 2;
            }
            i2 += i;
            if (i2 > 6) {
                break;
            }
            this.c.add(c840420WrF);
            it2.remove();
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C840370WrA c840370WrA;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C840370WrA) && (c840370WrA = (C840370WrA) holder) != null) {
            InterfaceC840380WrB interfaceC840380WrB = this.d.LIZ;
            C840420WrF c840420WrF = c840370WrA.e;
            if (c840420WrF == null) {
                return;
            }
            interfaceC840380WrB.LJFF(c840420WrF);
        }
    }

    public final void LLLLJI(C840420WrF c840420WrF) {
        if (c840420WrF == null) {
            return;
        }
        if (!this.c.contains(c840420WrF) && !this.b.contains(c840420WrF)) {
            return;
        }
        this.c.remove(c840420WrF);
        this.b.remove(c840420WrF);
        LLLLIL();
    }

    public AiIdeaPanel$resultAdapter$1(C840390WrC c840390WrC, FragmentActivity fragmentActivity) {
        this.d = c840390WrC;
        this.a = new C840370WrA(c840390WrC, fragmentActivity, null, 6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C840390WrC c840390WrC = this.d;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C840370WrA(c840390WrC, context, new ALambdaS904S0100000_20(this.d, 290), 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C840370WrA c840370WrA;
        C840420WrF c840420WrF;
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof C840370WrA) || (c840370WrA = (C840370WrA) holder) == null || (c840420WrF = (C840420WrF) CollectionsKt___CollectionsKt.getOrNull(this.c, i)) == null) {
            return;
        }
        c840370WrA.e = c840420WrF;
        c840370WrA.b.setText(c840420WrF.LIZIZ);
        TextView textView = c840370WrA.b;
        if (c840420WrF.LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        textView.setMaxWidth(c840370WrA.h2(z));
        if (c840420WrF.LIZJ == null) {
            c840370WrA.d.setVisibility(8);
            return;
        }
        c840370WrA.d.setVisibility(0);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(c840420WrF.LIZJ));
        lightenImageRequestBuilderLoad.with(c840370WrA.a);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLoad.callerId("SearchAiIdeaPanel");
        lightenImageRequestBuilderLoad.into(c840370WrA.d);
        lightenImageRequestBuilderLoad.display();
    }
}
