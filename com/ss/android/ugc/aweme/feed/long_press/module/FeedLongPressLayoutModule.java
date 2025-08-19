package com.ss.android.ugc.aweme.feed.long_press.module;

import X.C14L0;
import X.C21621719cq;
import X.C21629519e6;
import X.C2264311DdC;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.feed.long_press.presenter.FeedLongPressLayoutPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedLongPressLayoutModule extends FeedBasicModeModule {
    public final FeedLongPressLayoutPresenter a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedLongPressLayoutModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.post(new Object() { // from class: X.0tRT
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedLongPressLayoutModule(LegacyParams legacyParams) {
        super(R.id.p2w);
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.a = new FeedLongPressLayoutPresenter(legacyParams);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Integer momentStoryMerge;
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (!C21621719cq.LJIL(videoItemParams.LJJJIL()) && !C21621719cq.LJIIL(videoItemParams.LJJJIL())) {
                SocialFamiliarSettingData socialFamiliarSettingData = C2264311DdC.LIZIZ.LJIIJJI().get();
                if ((socialFamiliarSettingData == null || (momentStoryMerge = socialFamiliarSettingData.getMomentStoryMerge()) == null || momentStoryMerge.intValue() != 1) && (MomentService.INSTANCE.LJIIJJI(videoItemParams) || C21629519e6.LJJLIIIJILLIZJL(videoItemParams.getAweme()))) {
                    return 8;
                }
            } else {
                return 8;
            }
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14L0.LIZ(context, R.layout.__res_0x7f0d089e);
    }
}
