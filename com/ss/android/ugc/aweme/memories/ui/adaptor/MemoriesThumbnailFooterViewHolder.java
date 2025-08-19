package com.ss.android.ugc.aweme.memories.ui.adaptor;

import X.C736230Sna;
import Y.ACListenerS9S0201000_16;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryWhiteSelectedBGEnable;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MemoriesThumbnailFooterViewHolder extends MemoriesBaseViewHolder {
    public static final /* synthetic */ int e = 0;
    public final Lazy c;
    public final Lazy d;

    public final ImageView o2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThumbnailFooterViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(itemView, 362));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(itemView, 361));
    }

    @Override // com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder
    public final void j2(MemoriesAdapter memoriesAdapter, Memento memento, int i) {
        SimpleDraweeView simpleDraweeView;
        Intrinsics.checkNotNullParameter(memento, "memento");
        if (memento.getItemType() == -4) {
            ImageView imageViewO2 = o2();
            if (imageViewO2 instanceof SmartImageView) {
                simpleDraweeView = (SimpleDraweeView) imageViewO2;
            } else {
                simpleDraweeView = null;
            }
            if (simpleDraweeView != null) {
                GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                if (hierarchy != null) {
                    hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(C736230Sna.LIZ(6.0f)));
                    hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                }
                simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f0829d3);
                simpleDraweeView.setScaleX(0.7f);
                simpleDraweeView.setScaleY(0.7f);
            }
            DraweeView draweeView = (DraweeView) this.d.getValue();
            if (draweeView != null) {
                GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy();
                if (genericDraweeHierarchy != null) {
                    genericDraweeHierarchy.setRoundingParams(RoundingParams.fromCornersRadius(C736230Sna.LIZ(6.0f)));
                    genericDraweeHierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                    genericDraweeHierarchy.setBackgroundImage(draweeView.getResources().getDrawable(R.drawable.__res_0x7f080dc4));
                }
                draweeView.setVisibility(0);
            }
            o2().setTag(R.id.zyh, Boolean.TRUE);
        } else {
            if (PastMemoryWhiteSelectedBGEnable.LIZ()) {
                o2().setImageResource(R.drawable.__res_0x7f080b7a);
            } else {
                o2().setImageResource(R.drawable.__res_0x7f080b79);
            }
            o2().setScaleX(1.0f);
            o2().setScaleY(1.0f);
            o2().setTag(R.id.zyh, Boolean.FALSE);
            ImageView imageView = (ImageView) this.d.getValue();
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(o2(), new ACListenerS9S0201000_16(memoriesAdapter, i, this, 7));
    }
}
