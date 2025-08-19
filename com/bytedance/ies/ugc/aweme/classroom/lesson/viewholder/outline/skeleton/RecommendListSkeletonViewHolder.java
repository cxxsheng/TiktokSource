package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.skeleton;

import X.C780510Uco;
import X.C842420WuT;
import Y.ACListenerS43S0100000_6;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RecommendListSkeletonViewHolder extends C842420WuT<C780510Uco> {
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    public RecommendListSkeletonViewHolder() {
        super(R.layout.__res_0x7f0d06af);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 252));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 251));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 253));
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i, List list) {
        C780510Uco item = (C780510Uco) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        if (item.LIZ) {
            View view = (View) this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(view, "<get-loadingView>(...)");
            ViewExtensionsKt.LJIIIIZZ(view);
            View view2 = (View) this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(view2, "<get-errorView>(...)");
            ViewExtensionsKt.makeGone(view2);
        } else {
            View view3 = (View) this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(view3, "<get-loadingView>(...)");
            ViewExtensionsKt.LJII(view3);
            View view4 = (View) this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(view4, "<get-errorView>(...)");
            ViewExtensionsKt.LJIIIIZZ(view4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.e.getValue(), new ACListenerS43S0100000_6(this, 341));
    }
}
