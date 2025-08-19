package com.bytedance.android.shopping.anchorv3.dualstream.holders;

import X.C0D26;
import X.C291270BNa;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentNpsCardView;
import com.bytedance.android.shopping.anchorv3.dualstream.DualStreamVM;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class DualNpsItemVH extends JediSimpleViewHolder<PromotionProductCommentSurveyDTO> {
    public final View a;
    public final Lazy b;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DualNpsItemVH(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(new CommentNpsCardView(context, null, 6));
        this.a = view;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(DualStreamVM.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 12));
        C0D26 c0d26 = C291270BNa.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c0d26.getClass();
        C0D26.LIZIZ(itemView, true);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO) {
        PromotionProductCommentSurveyDTO item = promotionProductCommentSurveyDTO;
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv3.comment.widget.CommentNpsCardView");
        ((CommentNpsCardView) view).LIZ(item, "scene_buyer_show", ((DualStreamVM) this.b.getValue()).b);
        ECSPService.INSTANCE.setLong("key_consumer_show_expired_time", System.currentTimeMillis() + 604800000);
    }
}
