package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C097B;
import X.C1670090tS8;
import X.C791890UvA;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.FeedChapterStyleExperiment;
import com.ss.android.ugc.aweme.feed.cocreate.FeedCocreateStatusTitleModule;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.chapter.FeedChapterTagModule;
import com.ss.android.ugc.aweme.feed.search_article.uimodule.FeedLongArticleTagModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedTitleTagModule extends QUIModule {
    public static final /* synthetic */ int e = 0;
    public final View a;
    public final VideoItemParams b;
    public final int c;
    public final FeedRootModuleConfig d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedTitleTagModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C791890UvA();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        int i;
        ArrayList arrayList = new ArrayList();
        int i2 = this.c;
        if (i2 == 1 || i2 == 2) {
            if (this.d.LJJIIJ) {
                Set<String> set = C097B.LIZ;
                if (C097B.LIZIZ(this.b.getEventType())) {
                    i = R.id.d1v;
                } else {
                    i = R.id.d1t;
                }
                arrayList.add(new FeedCocreateStatusTitleModule(i));
            }
            FeedRootModuleConfig feedRootModuleConfig = this.d;
            if (!feedRootModuleConfig.LIZJ && !feedRootModuleConfig.LJ && !feedRootModuleConfig.LIZLLL && !feedRootModuleConfig.LJFF && !feedRootModuleConfig.LJIILIIL) {
                arrayList.add(new FeedLivePhotoTagModule());
            }
        }
        int i3 = this.c;
        if (i3 == 1 || i3 == 3) {
            if (((Boolean) FeedChapterStyleExperiment.LIZIZ.getValue()).booleanValue()) {
                arrayList.add(new FeedChapterTagModule());
            }
            ILongVideoPlusService.LIZ.getClass();
            QUIModule qUIModuleLJIJI = ILongVideoPlusService.Companion.LIZ().LJIJI();
            if (qUIModuleLJIJI != null) {
                arrayList.add(qUIModuleLJIJI);
            }
            arrayList.add(new FeedLongArticleTagModule());
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1670090tS8.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u6z));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedTitleTagModule(View moduleView, VideoItemParams videoItemParams, FeedRootModuleConfig mFeedRootModuleConfig) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(moduleView, "moduleView");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(mFeedRootModuleConfig, "mFeedRootModuleConfig");
        this.a = moduleView;
        this.b = videoItemParams;
        this.c = 1;
        this.d = mFeedRootModuleConfig;
    }
}
