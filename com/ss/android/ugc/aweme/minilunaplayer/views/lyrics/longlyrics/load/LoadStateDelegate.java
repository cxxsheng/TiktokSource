package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.load;

import X.AbstractC1363360lTP;
import X.C510070Jsg;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.minilunaplayer.views.base.FadingEdgeFrameLayout;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.IndicatorAndLyricsViewModel;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.LongLyricsRecyclerView;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LoadStateDelegate extends AbstractC1363360lTP<IndicatorAndLyricsViewModel> {
    public FadingEdgeFrameLayout LIZLLL;
    public LongLyricsRecyclerView LJ;

    @Override // X.AbstractC1363360lTP
    public final void LIZJ() {
        MutableLiveData<Boolean> mutableLiveData;
        IndicatorAndLyricsViewModel indicatorAndLyricsViewModel = (IndicatorAndLyricsViewModel) this.LIZJ;
        if (indicatorAndLyricsViewModel != null && (mutableLiveData = indicatorAndLyricsViewModel.f) != null) {
            C510070Jsg.LIZ(this.LIZIZ, mutableLiveData, new ALambdaS930S0100000_46(this, 571));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadStateDelegate(MDBaseFragment hostFragment) {
        super(IndicatorAndLyricsViewModel.class, hostFragment);
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
    }

    @Override // X.AbstractC1363360lTP
    public final void LIZIZ(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LIZLLL = (FadingEdgeFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tlj);
        this.LJ = (LongLyricsRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tlt);
    }
}
