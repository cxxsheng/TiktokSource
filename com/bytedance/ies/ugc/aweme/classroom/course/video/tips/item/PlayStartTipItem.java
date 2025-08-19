package com.bytedance.ies.ugc.aweme.classroom.course.video.tips.item;

import X.AbstractC843550WwI;
import X.C843500WwD;
import X.C843710WwY;
import X.C844120WxD;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.TipType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class PlayStartTipItem extends AbstractC843550WwI {
    public final Lazy LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayStartTipItem(QContext qContext) {
        super(qContext);
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(this, qContext, 22));
    }

    @Override // X.AbstractC843550WwI
    public final void LJI(Long l) {
        if (l != null && l.longValue() > 500) {
            LIZIZ().ml1((CharSequence) this.LJ.getValue(), TipType.DEFAULT, 3300L, C843500WwD.LIZ, R.drawable.__res_0x7f080fe2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            C844120WxD.LIZIZ(((C843710WwY) this.LIZLLL.getValue()).Zk1(), false);
        }
    }
}
