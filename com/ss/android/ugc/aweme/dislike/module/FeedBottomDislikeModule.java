package com.ss.android.ugc.aweme.dislike.module;

import X.C21577819Px;
import X.C942450aWW;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.dislike.FeedDislikeHelperKt;
import com.ss.android.ugc.aweme.dislike.presenter.FeedBottomDislikeUIPresenter;
import com.ss.android.ugc.aweme.dislike.presenter.FeedLeftBottomDislikeEventPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DisplayStatus;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.ugc.aweme.StandardBarInfoStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomDislikeModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomDislikeModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_AND_GUEST_STATE;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.DISLIKE_NEW.getNameValue();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJI;
    }

    public FeedBottomDislikeModule() {
        super((Object) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("feed_dislike", 1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new FeedLeftBottomDislikeEventPresenter());
        qGroupPresenter.add(new FeedBottomDislikeUIPresenter());
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return super.handleVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d07ed);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dis1.mod.fee359", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d07ed, viewGroup, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        Aweme aweme2;
        List<StandardBarInfoStruct> list;
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        Lazy lazy = FeedDislikeHelperKt.LIZ;
        if ((params instanceof VideoItemParams) && params != null) {
            if (params.getAweme().isNormalVideo() && ((aid = params.getAweme().getAid()) == null || !FeedDislikeHelperKt.LIZJ.contains(aid))) {
                ComplianceServiceProvider.businessService().isGuestMode();
            }
            if (C942450aWW.LIZ.LIZIZ() == 2 && TextUtils.equals(params.getEventType(), "homepage_hot") && params.getAweme().isNormalVideo() && (aweme2 = params.getAweme()) != null && (list = aweme2.standardBarInfoList) != null) {
                for (StandardBarInfoStruct standardBarInfoStruct : list) {
                    if (standardBarInfoStruct.standardBarId == 1 && standardBarInfoStruct.bizScene == 5) {
                        String aid2 = params.getAweme().getAid();
                        if ((aid2 == null || !FeedDislikeHelperKt.LIZJ.contains(aid2)) && !params.isBasicMode) {
                            return 0;
                        }
                        return 8;
                    }
                }
                return 8;
            }
            return 8;
        }
        return 8;
    }
}
