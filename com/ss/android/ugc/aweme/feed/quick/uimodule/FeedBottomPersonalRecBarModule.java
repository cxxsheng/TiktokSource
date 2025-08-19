package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C0ISE;
import X.C1693080u3D;
import X.C1694520u5X;
import X.C1919470zwM;
import X.C19948712ug;
import X.C2077707yG;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.experiment.FeedPersonalRecommendBeat;
import com.ss.android.ugc.aweme.feed.experiment.PersonalRecommendBottomBarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomPersonalRecBarPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.CircleTipStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomPersonalRecBarModule extends FeedBottomBaseModule {
    public final FeedBottomPersonalRecBarPresenter d;
    public final boolean e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomPersonalRecBarModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.PERSONAL_RECOMMEND.getNameValue();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return BottomBarName.PERSONAL_RECOMMEND.getPriority();
    }

    public FeedBottomPersonalRecBarModule() {
        super((Object) null);
        this.d = new FeedBottomPersonalRecBarPresenter();
        this.e = ComplianceServiceProvider.businessService().isPersonalRecommendOn();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d08df);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.fee327", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d08df, viewGroup, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        FeedParam feedParamLJJ;
        CircleTipStruct circleTipStruct;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.e) {
            return 8;
        }
        PersonalRecommendBottomBarConfig.LIZ.getClass();
        if (PersonalRecommendBottomBarConfig.LIZ() && Intrinsics.areEqual(eventType, "homepage_hot") && (feedParamLJJ = params.LJJ()) != null && !feedParamLJJ.isInFsMode() && (ActivityStack.getTopActivity() instanceof IMainActivity)) {
            this.d.getClass();
            if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn() && !aweme.isLive() && (((circleTipStruct = aweme.circleInfo) == null || circleTipStruct.contentType != 1 || aweme.getLiveRoom() == null) && !C2077707yG.LIZ(aweme) && aweme.getAwemeType() != 108 && aweme.getAwemeType() != 147 && aweme.getAwemeType() != -1 && !aweme.isMeteor() && !aweme.isNotFreeSeriesAweme() && !C1693080u3D.LIZLLL(aweme) && aweme.adChargeConfig == null && !C1693080u3D.LJIIJ(aweme) && !C1694520u5X.LIZIZ.LJIIJJI(aweme) && !RelationService.INSTANCE.isRecUserBigCard(aweme))) {
                float fLIZJ = C19948712ug.LIZJ(C0ISE.LIZIZ, "u_continue_skip", 0.0f);
                int iLJ = PersonalRecommendBottomBarConfig.LIZIZ.LJ();
                if (PersonalRecommendBottomBarConfig.LIZ()) {
                    iLJ = ((C1919470zwM) PersonalRecommendBottomBarConfig.LIZJ.getValue()).LJ();
                }
                if (fLIZJ == iLJ && FeedPersonalRecommendBeat.LJ.LIZIZ()) {
                    return 0;
                }
            }
        }
        return 8;
    }
}
