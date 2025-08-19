package com.ss.android.ugc.aweme.mate.apply;

import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MateApplyFooterViewHolder extends EzFooterViewHolder {
    public final Lazy c;
    public final Lazy d;

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void h2() {
        RelationLog.i("Social_Friends_MateApplyFooterViewHolder", "onInitState called");
        o2();
    }

    public final DoubleColorBallAnimationView l2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DoubleColorBallAnimationView) value;
    }

    public final DuxTextView m2() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public final void o2() {
        RelationLog.i("Social_Friends_MateApplyFooterViewHolder", "stopLoading called");
        ViewExtensionsKt.makeGone(l2());
        l2().stopAnimate();
        ViewExtensionsKt.LJIIIIZZ(m2());
    }

    public MateApplyFooterViewHolder() {
        super(R.layout.__res_0x7f0d23bf, false);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, BuildConfig.VERSION_CODE));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 505));
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void i2() {
        RelationLog.i("Social_Friends_MateApplyFooterViewHolder", "onLoadError called");
        o2();
        m2().setText(R.string.__res_0x7f112c87);
        ViewExtensionFunctionsKt.onDebounceClick(500L, m2(), new ALambdaS904S0100000_20(this, 248));
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void k2() {
        RelationLog.i("Social_Friends_MateApplyFooterViewHolder", "onLoading called");
        RelationLog.i("Social_Friends_MateApplyFooterViewHolder", "startLoading called");
        ViewExtensionsKt.LJIIIIZZ(l2());
        l2().startAnimate();
        ViewExtensionsKt.makeGone(m2());
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void j2(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadSuccess called with hasMore: ");
        sb.append(z);
        RelationLog.i("Social_Friends_MateApplyFooterViewHolder", StringBuilderCache.release(sb));
        m2().setText(R.string.__res_0x7f11226e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(m2(), null);
        if (z) {
            RelationLog.i("Social_Friends_MateApplyFooterViewHolder", "reset called");
            ViewExtensionsKt.makeGone(l2());
            l2().stopAnimate();
            ViewExtensionsKt.makeGone(m2());
            return;
        }
        o2();
    }
}
