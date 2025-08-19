package com.bytedance.ies.ugc.aweme.horizon.feed.uimodule;

import X.C14L0;
import X.C1664950tJq;
import X.C1670090tS8;
import X.C21629519e6;
import X.C818060VwH;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchOptAB2;
import com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.story.module.FamiliarLayoutServiceImpl;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentAsNoteExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.multicomponent.ab.FeedFormsDescTagBgColorOptimize;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PhotosTagModule extends FamiliarFeedModule {
    public final C818060VwH a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhotosTagModule";
    }

    @Override // com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule
    public final QIPresenter LJIJ() {
        return this.a;
    }

    public /* synthetic */ PhotosTagModule() {
        this(R.id.u6z, null);
    }

    @Override // com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule
    public final int LJIIZILJ() {
        FamiliarLayoutServiceImpl.LJ().LIZ();
        return R.layout.__res_0x7f0d10a1;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        C1670090tS8.LIZ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yk2), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yk8), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yk__res_0x7f0aa08e), view, null);
        if (FeedFormsDescTagBgColorOptimize.LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zxk)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f084bc6);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        Aweme aweme2;
        if (qModel == null || !(qModel instanceof VideoItemParams) || ((aweme = (videoItemParams = (VideoItemParams) qModel).getAweme()) != null && aweme.animatedImageInfo != null)) {
            return 8;
        }
        if ((!PhotoFirstLaunchOptAB2.LIZ().getTagModule() || (((aweme2 = videoItemParams.getAweme()) != null && aweme2.isOriginText) || C1664950tJq.LJFF(aweme2).length() > 0)) && !videoItemParams.LJJJLIIL() && !C21629519e6.LJJJZ(videoItemParams.getAweme()) && ((C1664950tJq.LJII(videoItemParams.getAweme()) || videoItemParams.getAweme().isOriginText) && !CoCreatorUtils.LJFF(videoItemParams.getAweme()))) {
            if (C21629519e6.LJJIIZ(videoItemParams.getAweme()) && ((Number) PoiCommentAsNoteExperiment.TagType.LIZ.getValue()).intValue() == 1) {
                return 8;
            }
            return 0;
        }
        return 8;
    }

    public PhotosTagModule(int i, ViewGroup.LayoutParams layoutParams) {
        super(i, layoutParams);
        this.a = new C818060VwH();
    }

    @Override // com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJIIZILJ();
        return C14L0.LIZ(context, R.layout.__res_0x7f0d10a1);
    }
}
