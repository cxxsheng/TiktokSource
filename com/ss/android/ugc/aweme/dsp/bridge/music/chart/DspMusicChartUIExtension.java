package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes6.dex */
public final class DspMusicChartUIExtension extends DetailFeedUIExtension<DetailFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfigUiConfig = super.uiConfig();
        if (detailUIConfigUiConfig == null) {
            detailUIConfigUiConfig = new DetailUIConfig();
        }
        Boolean bool = Boolean.FALSE;
        detailUIConfigUiConfig.LIZIZ = bool;
        detailUIConfigUiConfig.LIZJ = bool;
        detailUIConfigUiConfig.LIZ = bool;
        return detailUIConfigUiConfig;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        return new MusicChartBottomUIModule(i, getDetailFeedContext());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule topUIModule(int i) {
        return new MusicChartTopUIModule(i, getDetailFeedContext());
    }
}
