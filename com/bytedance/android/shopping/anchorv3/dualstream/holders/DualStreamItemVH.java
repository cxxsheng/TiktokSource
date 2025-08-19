package com.bytedance.android.shopping.anchorv3.dualstream.holders;

import X.C0D26;
import X.C0DY4;
import X.C291270BNa;
import Y.ACListenerS44S0100000_7;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.shopping.anchorv3.dualstream.DualStreamVM;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class DualStreamItemVH extends JediSimpleViewHolder<PromotionProductCommentDTO> {
    public final View a;
    public final Set<String> b;
    public final Lazy c;
    public final Function0<Unit> d;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(PromotionProductCommentDTO promotionProductCommentDTO) {
        PromotionProductCommentDTO item = promotionProductCommentDTO;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv3.dualstream.DualStreamItemView");
        ((C0DY4) view).LIZ(item, this.d);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DualStreamItemVH(View view, Set<String> watchList) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(watchList, "watchList");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(new C0DY4(context));
        this.a = view;
        this.b = watchList;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(DualStreamVM.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 13));
        this.d = new ALambdaS838S0100000_7(this, 192);
        C0D26 c0d26 = C291270BNa.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c0d26.getClass();
        C0D26.LIZIZ(itemView, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS44S0100000_7(this, 12));
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(PromotionProductCommentDTO promotionProductCommentDTO, int i, List list) {
        boolean z;
        long jLongValue;
        PromotionProductCommentDTO item = promotionProductCommentDTO;
        Intrinsics.checkNotNullParameter(item, "item");
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv3.dualstream.DualStreamItemView");
            C0DY4 c0dy4 = (C0DY4) view;
            Boolean liked = item.getLiked();
            Long likes = item.getLikes();
            if (likes != null) {
                jLongValue = likes.longValue();
            } else {
                jLongValue = 0;
            }
            c0dy4.LIZIZ(jLongValue, liked);
            return;
        }
        View view2 = this.itemView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv3.dualstream.DualStreamItemView");
        ((C0DY4) view2).LIZ(item, this.d);
    }
}
