package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.AnonymousClass1454;
import X.C19452010wl;
import X.C21621719cq;
import X.C819830Vz8;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class FeedTitleRootModule extends FeedBasicModeModule {
    public final View a;
    public VideoItemParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedTitleRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final /* bridge */ /* synthetic */ QIPresenter presenter() {
        return null;
    }

    public FeedTitleRootModule(View view) {
        this.a = view;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        String eventType;
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        VideoItemParams videoItemParams = this.b;
        Aweme aweme = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = this.b;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        }
        if (anonymousClass1454.LJIIJJI(aweme, eventType)) {
            return true;
        }
        return super.handleVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        boolean z = qModel instanceof VideoItemParams;
        if (z) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        this.b = videoItemParams;
        if (z) {
            VideoItemParams videoItemParams2 = (VideoItemParams) qModel;
            if ((videoItemParams2.LJJJJIZL() && !C19452010wl.LIZIZ.LIZLLL().LJ()) || C21621719cq.LJIILLIIL(videoItemParams2.getAweme()) || C819830Vz8.LIZ(videoItemParams2)) {
                return 8;
            }
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = this.a;
        if (view == null) {
            View view2 = new View(context);
            EnsureManager.ensureNotReachHere("layout_author_info should not be null");
            return view2;
        }
        return view;
    }
}
