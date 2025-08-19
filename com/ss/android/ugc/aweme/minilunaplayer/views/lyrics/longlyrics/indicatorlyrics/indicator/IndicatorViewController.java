package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.indicator;

import X.InterfaceC2198891Auy;
import X.InterfaceC2198901Auz;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class IndicatorViewController implements InterfaceC2198891Auy {
    public final LongLyricsTheme LIZ;
    public IndicatorView LIZIZ;
    public InterfaceC2198901Auz LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC2198891Auy
    public final Integer LIZ() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        IndicatorView indicatorView = this.LIZIZ;
        if (indicatorView != null) {
            layoutParams = indicatorView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
            return null;
        }
        return Integer.valueOf(marginLayoutParams.topMargin);
    }

    public IndicatorViewController(LongLyricsTheme mLyricsTheme) {
        Intrinsics.checkNotNullParameter(mLyricsTheme, "mLyricsTheme");
        this.LIZ = mLyricsTheme;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 873));
    }
}
