package com.ss.android.ugc.aweme.feed.quick.uimodule;

import Y.AObjectS191S0200000_19;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.FeedMusicAndRightButtonHideAB;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.module.XiGuaFeedAvatarModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.module.XiGuaFeedCommentModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.module.XiGuaFeedDiggModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.module.XiGuaFeedShareModule;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.FeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.PadFeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedAvatarModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedCollectModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedCommentModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedDiggModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedMusicCoverModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedReplyModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedShareModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class FeedRightModule extends QUIModule {
    public final View b;
    public final FeedRootModuleConfig d;
    public final int a = 2;
    public final int c = 0;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedRightModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        int i = this.a;
        boolean z2 = true;
        if (i == 1 || i == 2) {
            FeedRootModuleConfig feedRootModuleConfig = this.d;
            if (!feedRootModuleConfig.LJJIII && feedRootModuleConfig.LJIJ) {
                arrayList.add(new FeedAvatarModule(this.c));
            }
            FeedRootModuleConfig feedRootModuleConfig2 = this.d;
            if (!feedRootModuleConfig2.LJJIII && feedRootModuleConfig2.LJIJI) {
                arrayList.add(new FeedDiggModule(R.id.f6p, this.c));
            }
            FeedRootModuleConfig feedRootModuleConfig3 = this.d;
            if (feedRootModuleConfig3.LJJIII) {
                z = false;
            } else {
                z = feedRootModuleConfig3.LJIJJ;
            }
            if (z) {
                arrayList.add(new FeedCommentModule(R.id.comment_layout, this.c));
            }
            FeedRootModuleConfig feedRootModuleConfig4 = this.d;
            if (!feedRootModuleConfig4.LJJIII && feedRootModuleConfig4.LJIJJ) {
                arrayList.add(new FeedReplyModule(R.id.comment_layout));
            }
            FeedRootModuleConfig feedRootModuleConfig5 = this.d;
            if (!feedRootModuleConfig5.LIZLLL && !feedRootModuleConfig5.LJFF && !feedRootModuleConfig5.LJIILIIL) {
                arrayList.add(FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZLLL());
            }
            FeedRootModuleConfig feedRootModuleConfig6 = this.d;
            if (!feedRootModuleConfig6.LJJIII && feedRootModuleConfig6.LJIJJLI) {
                arrayList.add(new FeedShareModule(R.id.w6m, this.c));
            }
            if (this.d.LJJIII) {
                arrayList.add(new XiGuaFeedAvatarModule(this.c));
            }
            if (this.d.LJJIII) {
                arrayList.add(new XiGuaFeedCommentModule(R.id.comment_layout, this.c));
            }
            if (this.d.LJJIII) {
                arrayList.add(new XiGuaFeedDiggModule(this.c));
            }
            if (this.d.LJJIII) {
                arrayList.add(new XiGuaFeedShareModule(this.c));
            }
            if (this.d.LJIL && !((Boolean) FeedMusicAndRightButtonHideAB.LJ.getValue()).booleanValue()) {
                arrayList.add(new FeedCollectModule(this.c));
            }
            if (this.d.LJJ && !((Boolean) FeedMusicAndRightButtonHideAB.LIZLLL.getValue()).booleanValue()) {
                arrayList.add(new FeedMusicCoverModule());
            } else if (this.d.LJ || ((Boolean) FeedMusicAndRightButtonHideAB.LIZLLL.getValue()).booleanValue()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id._4ld_res_0x7f0ac674).setVisibility(8);
            }
            MuteModeService muteModeService = MuteModeService.LIZIZ;
            if (muteModeService.isMuteExperimentOpen()) {
                if (!FeedRightAreaSizeHelper.LIZ() && !PadFeedRightAreaSizeHelper.LIZLLL()) {
                    z2 = false;
                }
                arrayList.add(muteModeService.LJFF(z2));
            }
            this.d.getClass();
            AwemePaasTargetUtilsKt.call(new AObjectS191S0200000_19(arrayList, this, 4));
        }
        return arrayList;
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

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        return this.b;
    }

    public FeedRightModule(View view, FeedRootModuleConfig feedRootModuleConfig) {
        this.b = view;
        this.d = feedRootModuleConfig;
    }
}
