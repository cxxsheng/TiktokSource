package com.ss.android.ugc.aweme.base.module.keysegment;

import X.C21629519e6;
import X.C871460Y0n;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoKeySegment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class VideoSmartSummaryModule extends SearchBaseUIModule {
    public final ViewGroup i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VideoSmartSummaryModule";
    }

    public VideoSmartSummaryModule() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C871460Y0n c871460Y0n = new C871460Y0n();
        LJJ(c871460Y0n);
        return c871460Y0n;
    }

    public VideoSmartSummaryModule(ViewGroup viewGroup) {
        super(null, 0, null, null, 15);
        this.i = viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        VideoAbstract videoAbstract;
        Integer position;
        VideoKeySegment videoKeySegment = null;
        if (qModel instanceof SearchCardParams) {
            searchCardParams = (SearchCardParams) qModel;
        } else {
            searchCardParams = null;
        }
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null || C21629519e6.LJJJIL(aweme)) {
            return 8;
        }
        SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
        if (searchExtraStruct2 != null) {
            videoKeySegment = searchExtraStruct2.getVideoKeySegment();
        }
        if (videoKeySegment == null && (((searchExtraStruct = aweme.getSearchExtraStruct()) == null || searchExtraStruct.getVideoNotes() == null) && ((videoAbstract = aweme.videoAbstract) == null || (position = videoAbstract.getPosition()) == null || position.intValue() != 2))) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d3210);
            ViewGroup viewGroup3 = this.i;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            float f = 16;
            layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            viewGroup3.addView(viewLJIIZILJ, layoutParams);
            return viewLJIIZILJ;
        }
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d3210);
    }
}
