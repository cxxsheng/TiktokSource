package com.ss.android.ugc.aweme.aggregation.story.module.newstyle;

import X.C1079770e60;
import X.C14L0;
import X.C21629519e6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.story.NewStoryNewStyleShowMessageExp;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedSocialMessageModule extends FeedBasicModeModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedSocialMessageModule";
    }

    public FeedSocialMessageModule() {
        super(R.id.ikf);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1079770e60();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        String authorUid;
        if (qModel == null) {
            return 8;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId())) {
            return 8;
        }
        Lazy lazy = NewStoryNewStyleShowMessageExp.LIZ;
        if (!((Boolean) NewStoryNewStyleShowMessageExp.LIZ.getValue()).booleanValue() && !C21629519e6.LJIJI(videoItemParams.getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14L0.LIZ(context, R.layout.__res_0x7f0d1169);
    }
}
