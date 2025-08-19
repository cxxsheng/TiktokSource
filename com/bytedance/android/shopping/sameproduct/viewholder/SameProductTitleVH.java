package com.bytedance.android.shopping.sameproduct.viewholder;

import X.C0D26;
import X.C0D60;
import X.C0D91;
import X.C0DBX;
import X.C291270BNa;
import X.ViewOnClickListenerC1233404lN;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class SameProductTitleVH extends C0D60<C0DBX> implements C0D91 {
    public final Lazy b;

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SameProductTitleVH(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(new ViewOnClickListenerC1233404lN(context), false);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SameProductViewModel.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 68));
        C0D26 c0d26 = C291270BNa.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c0d26.getClass();
        C0D26.LIZIZ(itemView, true);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object item) {
        ViewOnClickListenerC1233404lN viewOnClickListenerC1233404lN;
        PageStyle pageStyle;
        Integer authorCommissionSwitch;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        if ((view instanceof ViewOnClickListenerC1233404lN) && (viewOnClickListenerC1233404lN = (ViewOnClickListenerC1233404lN) view) != null) {
            InnerFlowPageStyleDTO innerFlowPageStyleDTO = ((SameProductViewModel) this.b.getValue()).c;
            if (innerFlowPageStyleDTO != null && (pageStyle = innerFlowPageStyleDTO.getPageStyle()) != null && (authorCommissionSwitch = pageStyle.getAuthorCommissionSwitch()) != null && authorCommissionSwitch.intValue() == 1) {
                viewOnClickListenerC1233404lN.a.setVisibility(0);
                viewOnClickListenerC1233404lN.b.setVisibility(0);
            } else {
                viewOnClickListenerC1233404lN.a.setVisibility(8);
                viewOnClickListenerC1233404lN.b.setVisibility(8);
            }
        }
    }
}
