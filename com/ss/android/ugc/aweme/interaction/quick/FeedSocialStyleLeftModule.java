package com.ss.android.ugc.aweme.interaction.quick;

import X.C1066860dlB;
import X.C21621719cq;
import X.C21629519e6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedTagRootModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedSocialStyleLeftModule extends FeedBasicModeModule {
    public final View a;
    public final FeedRootModuleConfig b;
    public final BaseFeedPageParams c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedSocialStyleLeftModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (ABManager.getInstance().getIntValue(true, "new_story_feed_interaction_style", 31744, -1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            arrayList.add(new FeedStoryCommentBarrageModule());
            arrayList.add(new FeedStoryDiggModule());
            if (this.b.LJFF() && SettingsManager.getInstance().getBooleanValue("new_story_interaction_enable_taglayout", false)) {
                arrayList.add(new FeedTagRootModule(this.c.LIZIZ(), R.id.yoi));
            }
            arrayList.add(new FeedSocialAnchorModule(R.id.ikx, this.c, this.b));
            FeedRootModuleConfig feedRootModuleConfig = this.b;
            if (feedRootModuleConfig.LJJI && !feedRootModuleConfig.LIZIZ()) {
                arrayList.add(new FeedSocialDescRootModule(this.b));
            }
        } else if (ABManager.getInstance().getIntValue(true, "new_story_feed_interaction_style", 31744, -1) == 2) {
            arrayList.add(new FeedSocialAnchorModule(R.id.ikw, this.c, this.b));
            arrayList.add(new FeedStoryDiggModule());
            if (this.b.LJFF() && SettingsManager.getInstance().getBooleanValue("new_story_interaction_enable_taglayout", false)) {
                arrayList.add(new FeedTagRootModule(this.c.LIZIZ(), R.id.yoi));
            }
            arrayList.add(new FeedStoryCommentListModule());
            FeedRootModuleConfig feedRootModuleConfig2 = this.b;
            if (feedRootModuleConfig2.LJJI && !feedRootModuleConfig2.LIZIZ()) {
                arrayList.add(new FeedSocialDescRootModule(this.b));
                return arrayList;
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        IPinchViewModel pinchViewModel;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams != null) {
            Aweme aweme = videoItemParams.getAweme();
            FragmentActivity activity = videoItemParams.fragment.getActivity();
            if (activity != null && C21621719cq.LJIILLIIL(aweme) && !C21629519e6.LJIJI(aweme) && !ComplianceServiceProvider.teenModeService().isTeenModeON() && !videoItemParams.LJJJLIIL() && (((pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(activity, videoItemParams.getEventType())) == null || !pinchViewModel.Zj()) && C1066860dlB.LIZ.LJ(aweme))) {
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS850S0100000_19(this, 516));
                return 0;
            }
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS850S0100000_19(this, 515));
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d356b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedSocialStyleLeftModule(View rootView, FeedRootModuleConfig mFeedRootModuleConfig, BaseFeedPageParams mBaseFeedPageParams) {
        super(R.id.yoh);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(mFeedRootModuleConfig, "mFeedRootModuleConfig");
        Intrinsics.checkNotNullParameter(mBaseFeedPageParams, "mBaseFeedPageParams");
        this.a = rootView;
        this.b = mFeedRootModuleConfig;
        this.c = mBaseFeedPageParams;
    }
}
