package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1190020gxp;
import X.C13E4;
import X.C19QB;
import X.C841600Wt9;
import X.InterfaceC1659530tB6;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombar.provider.VideoDeconstructSearchExtra;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.BottomBarTitle;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisualSearchLongPressEntranceBlockHardAdOnly;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPDeconstructSearchModule extends LongPressPanelAbsModule {
    public final BottomBarInfo g;
    public final LPPFeedbackAndControlSpace h;
    public int i;
    public final Lazy j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPDeconstructSearchModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        String eventType;
        String aid;
        FeedParam feedParamP;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        InterfaceC1659530tB6 interfaceC1659530tB6LIZLLL = LJIL().LIZLLL();
        String reason = null;
        if (interfaceC1659530tB6LIZLLL != null && (feedPlayerContext = interfaceC1659530tB6LIZLLL.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            Integer num = (Integer) iPlayerManagerLJIIJ.execCommand(PlayerCommand.Getter.PlayTimeSync.INSTANCE);
            if (num != null && num.intValue() > 0) {
                this.i = num.intValue();
            } else if (iPlayerManagerLJIIJ != null) {
                Long lValueOf = Long.valueOf(iPlayerManagerLJIIJ.getCurrentPosition());
                if (lValueOf.longValue() > 0) {
                    this.i = (int) lValueOf.longValue();
                }
            }
        }
        VideoDeconstructSearchExtra videoDeconstructSearchExtra = (VideoDeconstructSearchExtra) this.j.getValue();
        InterfaceC1659530tB6 interfaceC1659530tB6LIZLLL2 = LJIL().LIZLLL();
        if (interfaceC1659530tB6LIZLLL2 != null && (feedParamP = interfaceC1659530tB6LIZLLL2.getFeedParamP()) != null) {
            eventType = feedParamP.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme = LJIL().getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        DeconstructEntity deconstructEntity = (DeconstructEntity) this.k.getValue();
        if (deconstructEntity != null) {
            reason = deconstructEntity.getReason();
        }
        C1190020gxp.LIZLLL(videoDeconstructSearchExtra, eventType, aid, reason, "longpress", Integer.valueOf(this.i));
    }

    public LPPDeconstructSearchModule(BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        this.g = barInfo;
        this.h = LPPFeedbackAndControlSpace.PRIORITY_SEARCH_VIDEO;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 478));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 479));
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (PhotosService.LIZIZ.LJIIL(params.getAweme()) || C19QB.LIZ(params.getAweme(), "search_picture") || PrivacyPermissionService.LIZIZ.LIZ(getAweme()) || !NetworkUtils.isNetworkAvailable(LJIJ().LIZIZ())) {
            return 8;
        }
        if (((Boolean) VisualSearchLongPressEntranceBlockHardAdOnly.LIZ.getValue()).booleanValue()) {
            if (C13E4.LIZJ(params.getAweme(), params.b)) {
                return 8;
            }
        } else {
            Aweme aweme = getAweme();
            if (aweme == null || aweme.isAd()) {
                return 8;
            }
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        StringBuilder sb = StringBuilderCache.get();
        BottomBarTitle bottomBarTitle = this.g.title;
        String reason = null;
        if (bottomBarTitle != null) {
            str = bottomBarTitle.text;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append((char) 183);
        DeconstructEntity deconstructEntity = (DeconstructEntity) this.k.getValue();
        if (deconstructEntity != null) {
            reason = deconstructEntity.getReason();
        }
        sb.append(reason);
        longPressPanelCommonItemViewLIZ.e2(StringBuilderCache.release(sb));
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f083423, false);
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 422));
        return longPressPanelCommonItemViewLIZ;
    }
}
