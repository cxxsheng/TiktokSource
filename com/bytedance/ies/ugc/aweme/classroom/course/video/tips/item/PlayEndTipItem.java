package com.bytedance.ies.ugc.aweme.classroom.course.video.tips.item;

import X.AbstractC843550WwI;
import X.AbstractC843600WwN;
import X.InterfaceC842820Wv7;
import X.InterfaceC843780Wwf;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.TipType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.VideoTipsViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.LongRange;

/* loaded from: classes14.dex */
public final class PlayEndTipItem extends AbstractC843550WwI {
    public final Function0<Boolean> LJ;
    public boolean LJFF;
    public final Lazy LJI;

    @Override // X.AbstractC843550WwI
    public final void LJ() {
        InterfaceC843780Wwf interfaceC843780WwfLIZJ;
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC843780Wwf interfaceC843780WwfLIZJ2;
        LIZIZ().kl1(TipType.PLAY_NEXT, TipType.PLAY_END);
        if (this.LJFF && (interfaceC843780WwfLIZJ = LIZJ()) != null && (videoStateInquirer = interfaceC843780WwfLIZJ.getVideoStateInquirer()) != null && videoStateInquirer.isLoop() && (interfaceC843780WwfLIZJ2 = LIZJ()) != null) {
            interfaceC843780WwfLIZJ2.setLoop(false);
        }
        this.LJFF = false;
    }

    @Override // X.AbstractC843550WwI
    public final LongRange LJII(long j) {
        return new LongRange(j - 5000, j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayEndTipItem(QContext qContext, Function0<Boolean> canPlayNext) {
        super(qContext);
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(canPlayNext, "canPlayNext");
        this.LJ = canPlayNext;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(this, qContext, 21));
    }

    @Override // X.AbstractC843550WwI
    public final void LJFF(long j, long j2) {
        InterfaceC842820Wv7 videoStateInquirer;
        if (this.LJFF) {
            return;
        }
        if (this.LJ.invoke().booleanValue()) {
            LIZIZ().ml1((CharSequence) this.LJI.getValue(), TipType.PLAY_NEXT, null, new AbstractC843600WwN() { // from class: X.0WwG
                @Override // X.AbstractC843600WwN
                public final boolean LIZ(C843460Ww9 currentTip, C843460Ww9 newTip) {
                    Intrinsics.checkNotNullParameter(currentTip, "currentTip");
                    Intrinsics.checkNotNullParameter(newTip, "newTip");
                    if (!C843500WwD.LIZ.LIZ(currentTip, newTip) && currentTip.LIZIZ != TipType.PLAY_END) {
                        return false;
                    }
                    return true;
                }
            }, R.drawable.__res_0x7f080fe2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return;
        }
        InterfaceC843780Wwf interfaceC843780WwfLIZJ = LIZJ();
        if (interfaceC843780WwfLIZJ == null || (videoStateInquirer = interfaceC843780WwfLIZJ.getVideoStateInquirer()) == null || !videoStateInquirer.isLoop()) {
            return;
        }
        VideoTipsViewModel videoTipsViewModelLIZIZ = LIZIZ();
        FragmentActivity fragmentActivityActivity = this.LIZ.activity();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("本课时即将播放完毕 ");
        sb.append((int) Math.ceil((j2 - j) / 1000.0d));
        sb.append('s');
        String strRelease = StringBuilderCache.release(sb);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ(strRelease, new AbsoluteSizeSpan(iRoundToInt), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.__res_0x7f060096))));
        videoTipsViewModelLIZIZ.ml1(SpannedString.valueOf(spannableStringBuilder), TipType.PLAY_END, null, new AbstractC843600WwN() { // from class: X.0WwF
            @Override // X.AbstractC843600WwN
            public final boolean LIZ(C843460Ww9 currentTip, C843460Ww9 newTip) {
                Intrinsics.checkNotNullParameter(currentTip, "currentTip");
                Intrinsics.checkNotNullParameter(newTip, "newTip");
                if (!C843510WwE.LIZ.LIZ(currentTip, newTip) && currentTip.LIZIZ != TipType.PLAY_NEXT) {
                    return false;
                }
                return true;
            }
        }, R.drawable.__res_0x7f080fe2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
