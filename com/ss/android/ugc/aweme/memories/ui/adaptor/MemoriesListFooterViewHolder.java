package com.ss.android.ugc.aweme.memories.ui.adaptor;

import Y.ACListenerS9S0201000_16;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MemoriesListFooterViewHolder extends MemoriesBaseViewHolder {
    public static final /* synthetic */ int e = 0;
    public final Lazy c;
    public final Lazy d;

    public final DoubleColorBallAnimationView o2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DoubleColorBallAnimationView) value;
    }

    @Override // com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder
    public final void k2() {
        if (o2().getVisibility() == 0) {
            o2().LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder
    public final void l2() {
        if (o2().getVisibility() == 0) {
            o2().e = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesListFooterViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(itemView, 360));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(itemView, 359));
    }

    @Override // com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder
    public final void j2(MemoriesAdapter memoriesAdapter, Memento memento, int i) {
        Intrinsics.checkNotNullParameter(memento, "memento");
        if (memoriesAdapter == null) {
            return;
        }
        if (memento.getItemType() == -2) {
            Object value = this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((View) value).setVisibility(8);
            o2().setVisibility(0);
            o2().LIZIZ();
            return;
        }
        if (memento.getItemType() != -1) {
            return;
        }
        Object value2 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(0);
        o2().setVisibility(8);
        Object value3 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value3, new ACListenerS9S0201000_16(memoriesAdapter, i, this, 6));
    }
}
