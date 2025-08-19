package com.ss.android.ugc.aweme.friend_video_share.feed;

import Y.ACListenerS45S0100000_8;
import android.content.Context;
import android.view.View;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FriendVideoShareDetailFeedUIExtension extends DetailFeedUIExtension<FriendVideoShareFeedParams> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        Boolean bool = Boolean.FALSE;
        detailUIConfig.LIZ = bool;
        detailUIConfig.LIZIZ = bool;
        detailUIConfig.LIZJ = bool;
        detailUIConfig.setShowTitle(bool);
        detailUIConfig.LJI = bool;
        detailUIConfig.LJII = bool;
        detailUIConfig.setDisableCoinPendant(true);
        return detailUIConfig;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        return new FriendVideoShareDetailFeedBottomUIModule(i, getDetailFeedContext());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule topUIModule(int i) {
        return new FriendVideoShareDetailFeedTopUIModule(i, getDetailFeedContext());
    }

    private final View createEmptyView(Context context) {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(context, null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.title(R.string.__res_0x7f116154);
        builder.desc(R.string.__res_0x7f11133f);
        builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f117687, new ACListenerS45S0100000_8(this, 6));
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    private final View createErrorView(Context context) {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(context, null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.title(R.string.__res_0x7f116154);
        builder.desc(R.string.__res_0x7f11133f);
        builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f117687, new ACListenerS45S0100000_8(this, 7));
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public void initStatusView(DmtStatusView statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        super.initStatusView(statusView);
        Context contextP = getFeedContext().getContextP();
        if (contextP != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(contextP);
            builderCreateDefaultBuilder.setErrorView(createErrorView(contextP));
            builderCreateDefaultBuilder.setEmptyView(createEmptyView(contextP));
            builderCreateDefaultBuilder.setColorMode(1);
            statusView.setBuilder(builderCreateDefaultBuilder);
            statusView.setForceDarkTheme(Boolean.TRUE);
        }
    }
}
