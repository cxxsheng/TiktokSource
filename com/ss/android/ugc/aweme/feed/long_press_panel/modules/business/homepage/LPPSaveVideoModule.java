package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1086980eHd;
import X.C1090710eNe;
import X.C1090720eNf;
import X.C1280360jJX;
import X.C21629519e6;
import X.C2272281Dq3;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.LongPressPanelRemoveDownloadBtnExp;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.service.ImAwemeDetailService;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPSaveVideoModule extends LongPressPanelAbsModule {
    public static final LPPFeedbackAndControlSpace h = LPPFeedbackAndControlSpace.PRIORITY_SAVE_VIDEO;
    public final LPPFeedbackAndControlSpace g = h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPSaveVideoModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIZI(Context context) {
        String itemTitle;
        Intrinsics.checkNotNullParameter(context, "context");
        C1090720eNf c1090720eNfLIZ = C1090710eNe.LIZ(context, LJIL());
        c1090720eNfLIZ.E1(R.drawable.__res_0x7f082b49);
        LPPModuleItemStruct lPPModuleItemStruct = this.e;
        if (lPPModuleItemStruct == null || (itemTitle = lPPModuleItemStruct.getItemTitle()) == null) {
            itemTitle = "保存";
        }
        c1090720eNfLIZ.L1(itemTitle);
        LJJIJL(c1090720eNfLIZ, new ALambdaS908S0100000_24(this, 448));
        return c1090720eNfLIZ;
    }

    public static int LJJIZ(LongPressPanelParams longPressPanelParams) {
        int i;
        int i2 = 8;
        boolean z = false;
        if (C21629519e6.LJJLIIIJLLLLLLLZ(longPressPanelParams.getAweme())) {
            i = 8;
        } else {
            i = 0;
        }
        if (Intrinsics.areEqual(longPressPanelParams.b, "chat_setting") || Intrinsics.areEqual(longPressPanelParams.b, "trending_detail_page") || Intrinsics.areEqual(longPressPanelParams.i, "search_result_all_cover") || Intrinsics.areEqual(longPressPanelParams.i, "search_result_video_cover")) {
            i = 0;
        }
        if (Intrinsics.areEqual(longPressPanelParams.b, "school_detail")) {
            i = 8;
        }
        if (!C2272281Dq3.LIZIZ.LIZLLL(longPressPanelParams.getAweme()) && (i2 = i) == 0) {
            z = true;
        }
        C1086980eHd.LIZ(longPressPanelParams.getAweme(), longPressPanelParams.b, z);
        return i2;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        ShareExtService shareExtServiceExtService;
        Intrinsics.checkNotNullParameter(params, "params");
        if (LJIL().j != LongPressPanelOccasion.EXTRA_MSG_FAKE && LJIL().c != LongPressPanelSubSceneEnum.LOCAL_MEDIA) {
            Aweme aweme = getAweme();
            if (aweme != null && (shareExtServiceExtService = ShareProxyService.extService()) != null && shareExtServiceExtService.needDownloadAction(aweme, getEnterFrom())) {
                if (C21629519e6.LJJJJLL(aweme) || !((Boolean) LongPressPanelRemoveDownloadBtnExp.LIZ.getValue()).booleanValue()) {
                    return LJJIZ(params);
                }
                return 8;
            }
            return 8;
        }
        return LJJIZ(params);
    }

    public final void LJJIL(View view) {
        if (C21629519e6.LJJIZ(LJIL().getAweme())) {
            ((ImAwemeDetailService) IMProxy.get().getAwemeDetailService()).LIZ(LJIL().getAweme(), "long_press");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("chat_type", LJIL().y.getExtras().getString("chat_type"));
            eventMapBuilderNewBuilder.appendParam("click_type", "download");
            eventMapBuilderNewBuilder.appendParam("enter_method", LJIL().LIZJ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_share_album_content_more_panel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSaveVideoModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSaveVideoModule", "mobClickShareAlbumContentMorePanel", "()V", "0");
            return;
        }
        C1086980eHd.LIZ = "long_press_download";
        String strLIZJ = LJIL().LIZJ();
        Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
        C1086980eHd.LIZJ = strLIZJ;
        String str = LJIL().b;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        C1086980eHd.LIZIZ = str;
        Aweme aweme = LJIL().getAweme();
        if (aweme != null) {
            ShareExtService shareExtServiceExtService = ShareProxyService.extService();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
            String str2 = LJIL().b;
            String str3 = C1086980eHd.LIZJ;
            if (TextUtils.isEmpty(str3) || Intrinsics.areEqual(str3, "long_press")) {
                ShareUtilImpl.LJJJLIIL().LJJJJIZL();
                str3 = "long_press_download";
            }
            DownloadAction downloadActionLJIJJ = shareExtServiceExtService.LJIJJ(activityLIZIZ, aweme, str2, str3, null);
            if (downloadActionLJIJJ != null) {
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                downloadActionLJIJJ.execute(context2, LJIL().y);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.e2("保存至相册");
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082b49, false);
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 449));
        return longPressPanelCommonItemViewLIZ;
    }
}
