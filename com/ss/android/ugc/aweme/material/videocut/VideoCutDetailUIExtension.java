package com.ss.android.ugc.aweme.material.videocut;

import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VideoCutDetailUIExtension extends DetailFeedUIExtension<VideoCutDetailFeedParamNew> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        detailUIConfig.LIZ = Boolean.FALSE;
        return detailUIConfig;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        return new VideoCutDetailBottomUIModule(i, getDetailFeedContext());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public void initStatusView(DmtStatusView statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.title(R.string.__res_0x7f1150e1);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getActivity());
        builder2.title(R.string.__res_0x7f11b48d);
        builderCreateDefaultBuilder.setErrorViewStatus(builder2.build());
        builderCreateDefaultBuilder.setColorMode(TiktokSkinHelper.isNightMode() ? 1 : 0);
        statusView.setBuilder(builderCreateDefaultBuilder);
    }
}
