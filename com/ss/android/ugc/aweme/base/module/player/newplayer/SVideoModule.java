package com.ss.android.ugc.aweme.base.module.player.newplayer;

import X.C861700XkT;
import X.C861960Xkt;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayerPresenter;
import com.ss.android.ugc.aweme.base.module.player.mob.SearchVideoMobPresenter;
import com.ss.android.ugc.aweme.base.module.player.mob.SearchVideoPlayMobPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SVideoModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SVideoModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return new ArrayList();
    }

    public SVideoModule() {
        super(null, 0, null, null, 15);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        QGroupPresenter2 qGroupPresenter22 = new QGroupPresenter2();
        SearchVideoPlayerPresenter searchVideoPlayerPresenter = new SearchVideoPlayerPresenter();
        LJJ(searchVideoPlayerPresenter);
        qGroupPresenter22.add(searchVideoPlayerPresenter);
        qGroupPresenter22.add(new SearchVideoMobPresenter());
        if (!(!SearchIterationCodeSettings.LIZIZ("fix_search_mob_video_show"))) {
            qGroupPresenter22.add(new C861960Xkt());
        }
        qGroupPresenter22.add(new SearchVideoPlayMobPresenter());
        qGroupPresenter22.add(new C861700XkT());
        qGroupPresenter2.add(qGroupPresenter22);
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lk0)) == null) {
            return new FrameLayout(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
