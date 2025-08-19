package com.bytedance.android.shopping.feed.viewholder;

import X.C0DCT;
import X.C0DF6;
import X.C339850DDw;
import X.InterfaceC340530DGm;
import Y.AObjectS147S0100000_7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class ProductFeedDividerVH extends JediSimpleViewHolder<C0DCT<C339850DDw>> implements InterfaceC340530DGm {
    public final Lazy a;
    public boolean b;

    @Override // X.InterfaceC340530DGm
    public final void LLLLIIIILLL(float f, boolean z) {
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(C0DCT<C339850DDw> c0dct) {
        ECUIParam uiParam;
        Integer showInternalListStyle;
        String str;
        C0DCT<C339850DDw> item = c0dct;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.widget.ProductFeedDividerView");
        C0DF6 c0df6 = (C0DF6) view;
        ProductFeedViewModel viewModel = (ProductFeedViewModel) this.a.getValue();
        c0df6.getClass();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        c0df6.g = viewModel;
        C339850DDw c339850DDw = item.LIZIZ;
        if (c339850DDw != null && (str = c339850DDw.LIZ) != null) {
            c0df6.setCopyWriting(str);
        }
        if (c0df6.getAdapter().y != 0) {
            c0df6.LIZ(R.id.oyt).setVisibility(0);
        } else {
            c0df6.LIZ(R.id.oyt).setVisibility(8);
        }
        c0df6.LIZIZ();
        if (!this.b) {
            AnchorV3Param anchorV3ParamAl1 = ((ProductFeedViewModel) this.a.getValue()).al1();
            if (anchorV3ParamAl1 != null && (uiParam = anchorV3ParamAl1.getUiParam()) != null && (showInternalListStyle = uiParam.getShowInternalListStyle()) != null && showInternalListStyle.intValue() == 0) {
                return;
            }
            ((ProductFeedViewModel) this.a.getValue()).o.observe(this, new AObjectS147S0100000_7(this, 106));
            this.b = true;
        }
    }

    public ProductFeedDividerVH(ViewGroup viewGroup, ProductFeedAdapter adapter) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0DF6 c0df6 = new C0DF6(context);
        c0df6.setAdapter(adapter);
        super(c0df6);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ProductFeedViewModel.class);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 32));
    }
}
