package com.ss.android.ugc.aweme.base.module.player.filings;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.ugc.aweme.SeriesIcpStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SeriesFilingsModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SeriesFilingsModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SeriesFilingsPresenter();
    }

    public SeriesFilingsModule() {
        super(null, R.id.lk0, new ViewGroup.LayoutParams(-2, -2), null, 9);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        SeriesStructV2 seriesStructV2;
        SeriesIcpStruct seriesIcpStruct;
        String str;
        if (!(qModel instanceof SearchCardParams)) {
            return super.visibility(qModel);
        }
        Aweme aweme = ((SearchCardParams) qModel).f8617m;
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (seriesIcpStruct = seriesStructV2.seriesIcp) != null && (str = seriesIcpStruct.icpNumber) != null && str.length() != 0) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setVisibility(8);
        duxTextView.setGravity(8388613);
        duxTextView.setIncludeFontPadding(false);
        return duxTextView;
    }
}
