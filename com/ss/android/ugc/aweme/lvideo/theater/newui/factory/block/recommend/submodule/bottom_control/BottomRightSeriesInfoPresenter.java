package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom_control;

import X.C09FV;
import X.C2383509Fm;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes45.dex */
public final class BottomRightSeriesInfoPresenter extends C09FV {
    public boolean d;
    public boolean e;

    public final DuxTextView c0() {
        return (DuxTextView) getQuery().find(R.id.sru).viewNullable();
    }

    public final void b0() {
        Aweme aweme;
        Aweme aweme2;
        SeriesStructV2 seriesStructV2 = null;
        if (this.e) {
            if (this.d) {
                DuxTextView duxTextViewC0 = c0();
                if (duxTextViewC0 != null) {
                    ViewExtensionsKt.makeGone(duxTextViewC0);
                    return;
                }
                return;
            }
            DuxTextView duxTextViewC02 = c0();
            C2383509Fm c2383509Fm = this.b;
            if (c2383509Fm != null && (aweme2 = c2383509Fm.b) != null) {
                seriesStructV2 = aweme2.seriesInfo;
            }
            d0(duxTextViewC02, seriesStructV2);
            return;
        }
        DuxTextView duxTextViewC03 = c0();
        C2383509Fm c2383509Fm2 = this.b;
        if (c2383509Fm2 != null && (aweme = c2383509Fm2.b) != null) {
            seriesStructV2 = aweme.seriesInfo;
        }
        d0(duxTextViewC03, seriesStructV2);
    }

    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        StateFlow<Boolean> stateFlow;
        DuxTextView duxTextViewC0;
        MutableStateFlow<Boolean> mutableStateFlow;
        Intrinsics.checkNotNullParameter(model, "model");
        LVTPlayerViewModel lVTPlayerViewModelV = V();
        if (lVTPlayerViewModelV != null && (mutableStateFlow = lVTPlayerViewModelV.b) != null) {
            Z(mutableStateFlow, new BottomRightSeriesInfoPresenter$onBindInner$1(this, null));
        }
        HolderRootVM holderRootVMU = U();
        if (holderRootVMU != null) {
            stateFlow = holderRootVMU.f;
        } else {
            stateFlow = null;
        }
        Z(stateFlow, new BottomRightSeriesInfoPresenter$onBindInner$2(this, null));
        if (LVTheaterLargeFontAdaptationExp.LIZ() && (duxTextViewC0 = c0()) != null) {
            duxTextViewC0.setTextSize(2, 12.0f);
        }
    }

    public static void d0(DuxTextView duxTextView, SeriesStructV2 seriesStructV2) {
        if (seriesStructV2 == null) {
            if (duxTextView != null) {
                ViewExtensionsKt.makeGone(duxTextView);
            }
        } else {
            if (duxTextView == null) {
                return;
            }
            SeriesStatsStruct seriesStatsStruct = seriesStructV2.stats;
            if (seriesStatsStruct != null) {
                long j = seriesStatsStruct.totalEpisode;
                if (j > 1) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((char) 20840);
                    sb.append(j);
                    sb.append((char) 38598);
                    duxTextView.setText(StringBuilderCache.release(sb));
                    return;
                }
            }
            ViewExtensionsKt.makeGone(duxTextView);
        }
    }
}
