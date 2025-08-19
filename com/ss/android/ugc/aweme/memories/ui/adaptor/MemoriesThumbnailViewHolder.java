package com.ss.android.ugc.aweme.memories.ui.adaptor;

import Y.ACListenerS9S0201000_16;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MementoExtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesThumbnailViewHolder extends MemoriesBaseViewHolder {
    public static final /* synthetic */ int f = 0;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    @Override // com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder
    public final SmartImageView getCoverView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThumbnailViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 344));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 551));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 552));
    }

    @Override // com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder
    public final void h2(Memento item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.h2(item);
        if (item.getPlayerAweme() instanceof LocalThemeVideoMemoryAweme) {
            View view = (View) this.e.getValue();
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = (View) this.e.getValue();
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder
    public final void j2(MemoriesAdapter memoriesAdapter, Memento memento, int i) {
        String string;
        Intrinsics.checkNotNullParameter(memento, "memento");
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        View view = (View) value;
        if (MementoExtKt.isVideo(memento)) {
            string = this.itemView.getContext().getString(R.string.__res_0x7f1123aa);
        } else {
            string = this.itemView.getContext().getString(R.string.__res_0x7f1123a9);
        }
        view.setContentDescription(string);
        h2(memento);
        Object value2 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value2, new ACListenerS9S0201000_16(memoriesAdapter, i, this, 8));
    }

    @Override // com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder
    public final void i2(MemoriesAdapter memoriesAdapter, Memento memento, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(memento, "memento");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.i2(memoriesAdapter, memento, i, payloads);
        if (memento.getPlayerAweme() instanceof LocalThemeVideoMemoryAweme) {
            View view = (View) this.e.getValue();
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = (View) this.e.getValue();
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }
}
