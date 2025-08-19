package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.AbstractC1076190e0E;
import X.C0W41;
import X.C19457110xa;
import X.C1IUN;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FeedVideoAbstractModule extends FeedBottomActionClientModule {
    public final C19457110xa c = new AbstractC1076190e0E() { // from class: X.10xa
        @Override // X.InterfaceC816740Vu9
        public final boolean shouldShow(VideoItemParams videoItemParams) {
            Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
            return false;
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d09d9;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedVideoAbstractModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 39998;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final boolean LJJIJ(QModel qModel) {
        Aweme aweme;
        VideoItemParams videoItemParams;
        VideoItemParams videoItemParams2;
        boolean z = qModel instanceof VideoItemParams;
        String eventType = null;
        if (z && (videoItemParams2 = (VideoItemParams) qModel) != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        if (C0W41.LIZ(aweme)) {
            C1IUN c1iun = C1IUN.LIZJ;
            if (z && (videoItemParams = (VideoItemParams) qModel) != null) {
                eventType = videoItemParams.getEventType();
            }
            if (c1iun.d(eventType)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
