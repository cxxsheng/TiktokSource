package com.bytedance.android.shopping.sameproduct.viewholder;

import X.AbstractViewOnClickListenerC324150CgU;
import X.C0D26;
import X.C0D91;
import X.C1047603wV;
import X.C291270BNa;
import X.C339110DBa;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class SimilarApiErrorVH extends JediSimpleViewHolder<C339110DBa> implements C0D91 {
    public final Lazy a;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(C339110DBa item) {
        final C1047603wV c1047603wV;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        if ((view instanceof C1047603wV) && (c1047603wV = (C1047603wV) view) != null) {
            final SameProductViewModel viewModel = (SameProductViewModel) this.a.getValue();
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            c1047603wV.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1047603wV.a, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DAX
                @Override // X.AbstractViewOnClickListenerC324150CgU
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    SameProductViewModel sameProductViewModel = viewModel;
                    if (sameProductViewModel.o) {
                        sameProductViewModel.Yk1();
                    }
                    SameProductViewModel sameProductViewModel2 = viewModel;
                    if (sameProductViewModel2.p) {
                        sameProductViewModel2.Zk1();
                    }
                    c1047603wV.setVisibility(8);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, null, 3);
                }
            });
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SimilarApiErrorVH(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(new C1047603wV(context));
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SameProductViewModel.class);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 69));
        C0D26 c0d26 = C291270BNa.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c0d26.getClass();
        C0D26.LIZIZ(itemView, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, new RecyclerView.LayoutParams(-1, -2));
    }
}
