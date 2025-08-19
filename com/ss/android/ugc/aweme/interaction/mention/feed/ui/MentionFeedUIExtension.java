package com.ss.android.ugc.aweme.interaction.mention.feed.ui;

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
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.interaction.mention.experiment.MentionFeedBottomBarTypeExp;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.MentionFeedBottomCommentModule;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.MentionFeedBottomMsgModule;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.MentionFeedBottomUIModule;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.MentionFeedTopUIModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MentionFeedUIExtension extends DetailFeedUIExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        Boolean bool = Boolean.FALSE;
        detailUIConfig.LIZ = bool;
        detailUIConfig.LIZIZ = bool;
        detailUIConfig.LJII = bool;
        detailUIConfig.LJI = bool;
        detailUIConfig.LIZJ = bool;
        detailUIConfig.setShowTitle(bool);
        return detailUIConfig;
    }

    private final View createErrorView() {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getFeedContext().getContextP(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getFeedContext().getContextP());
        builder.title(R.string.__res_0x7f116154);
        builder.desc(R.string.__res_0x7f11133f);
        Context context = dmtDefaultView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f117687, new ACListenerS45S0100000_8(this, 73));
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule topUIModule(int i) {
        return new MentionFeedTopUIModule(i, getDetailFeedContext());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        int iLIZ = MentionFeedBottomBarTypeExp.LIZ();
        if (iLIZ != 0) {
            if (iLIZ != 1) {
                if (iLIZ != 2) {
                    return new MentionFeedBottomUIModule(i, getDetailFeedContext());
                }
                return new MentionFeedBottomMsgModule(i, getDetailFeedContext());
            }
            return new MentionFeedBottomCommentModule(i, getDetailFeedContext());
        }
        return new MentionFeedBottomUIModule(i, getDetailFeedContext());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public void initStatusView(DmtStatusView statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        super.initStatusView(statusView);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getFeedContext().getContextP());
        builderCreateDefaultBuilder.setErrorView(createErrorView());
        builderCreateDefaultBuilder.setEmptyView(createErrorView());
        builderCreateDefaultBuilder.setColorMode(1);
        statusView.setBuilder(builderCreateDefaultBuilder);
        statusView.setForceDarkTheme(Boolean.TRUE);
    }
}
