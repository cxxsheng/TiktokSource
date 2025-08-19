package com.ss.android.ugc.aweme.feed.plato.business.music.card;

import X.C816080Vt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.FeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.PadFeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedVideoMusicBlockModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedAvatarModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedCommentModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedMusicCoverModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedShareModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeABKt;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MusicCardRightModule extends FeedBasicModeModule {
    public final View a;
    public final int b;
    public final QGroupPresenter2 c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MusicCardRightModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        boolean z = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._4ld_res_0x7f0ac674);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        List<QUIModule> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new FeedAvatarModule(this.b), new MusicCardFeedDiggModule(this.b), new MusicCardCollectModule(this.b), new FeedShareModule(R.id.w6m, this.b), new FeedCommentModule(R.id.comment_layout, this.b), new FeedVideoMusicBlockModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), new FeedMusicCoverModule());
        if (ListenAwemeABKt.LIZ()) {
            listMutableListOf.add(C816080Vt5.LIZ.LJIIJ());
        }
        MuteModeService muteModeService = MuteModeService.LIZIZ;
        if (muteModeService.isMuteExperimentOpen()) {
            if (FeedRightAreaSizeHelper.LIZ() || PadFeedRightAreaSizeHelper.LIZLLL()) {
                z = true;
            }
            QUIModule qUIModuleLJFF = muteModeService.LJFF(z);
            if (qUIModuleLJFF != null) {
                listMutableListOf.add(qUIModuleLJFF);
            }
        }
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null) {
            return super.visibility(qModel);
        }
        if ((qModel instanceof VideoItemParams) && ((VideoItemParams) qModel).LJJJLZIJ()) {
            return 8;
        }
        return super.visibility(qModel);
    }

    public MusicCardRightModule(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.a = root;
        this.b = 0;
        new FeedPlayerModule();
        this.c = new QGroupPresenter2();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.ius);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
