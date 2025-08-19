package com.ss.android.ugc.aweme.search.entrance.visual.lpp;

import X.C1090710eNe;
import X.C1090720eNf;
import X.C1093580eSH;
import X.C13E4;
import X.C19QB;
import X.C841600Wt9;
import X.InterfaceC1659530tB6;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPJXCustomConfigOpt;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VSearchTextConfigLongPressVideo;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchLongPressForVideoMemoryOpt;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchVideoLongpressBlockList;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchVideoLongpressTextExperiment;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisualSearchLongPressEntranceBlockHardAdOnly;
import com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class LPPSearchVideoSnapshotModule extends LPSVisualSearchBaseModule {
    public final Function1<View, Unit> w = new ALambdaS910S0100000_26(this, 526);
    public final LPPFeedbackAndControlSpace x = LPPFeedbackAndControlSpace.PRIORITY_SEARCH_VIDEO_SNAPSHOT;

    @Override // com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPSVisualSearchBaseModule
    public final String LJJJJL() {
        return "video_visual_longpress";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPSearchVideoSnapshotModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPSVisualSearchBaseModule, com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
        super.LJJIIJ();
        DuxRadiusImageView duxRadiusImageView = this.k;
        if (duxRadiusImageView != null) {
            duxRadiusImageView.setVisibility(0);
        }
        ((Handler) this.i.getValue()).post(new Runnable() { // from class: com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPPSearchVideoSnapshotModule$onBind$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:51:0x0102  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 335
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPPSearchVideoSnapshotModule$onBind$1.run():void");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPSVisualSearchBaseModule, com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIJIIJIL() {
        super.LJJIJIIJIL();
        if (((Boolean) VisionSearchLongPressForVideoMemoryOpt.LIZ.getValue()).booleanValue()) {
            Bitmap bitmap = this.g;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.g = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPSVisualSearchBaseModule
    public final boolean LJJJIL() {
        Bundle extras = LJIL().getExtras();
        boolean z = false;
        if (extras != null && extras.getBoolean("v_search_is_from_dual", false)) {
            z = true;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        String string;
        this.s = true;
        Aweme aweme = getAweme();
        String str = LJIL().b;
        String str2 = (String) VisionSearchVideoLongpressTextExperiment.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(str2, "<get-text>(...)");
        String strLJJJJZI = LJJJJZI(str2);
        Bundle extras = LJIL().getExtras();
        if (extras != null) {
            string = extras.getString("column_type");
        } else {
            string = null;
        }
        FeedSearchPictureTracker.LIZJ(aweme, str, "video_visual_longpress", strLJJJJZI, string, LJJJJLI());
        if (this.f12115t) {
            LJJJLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPSVisualSearchBaseModule
    public final String LJJJJLL(Aweme aweme) {
        return VSearchTextConfigLongPressVideo.LIZ.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPSVisualSearchBaseModule
    public final String LJJJJZ(Aweme aweme) {
        return VSearchTextConfigLongPressVideo.LIZ.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIZI(Context context) {
        String itemTitle;
        Intrinsics.checkNotNullParameter(context, "context");
        C1090720eNf c1090720eNfLIZ = C1090710eNe.LIZ(context, LJIL());
        LPPModuleItemStruct lPPModuleItemStruct = this.e;
        if (lPPModuleItemStruct == null || (itemTitle = lPPModuleItemStruct.getItemTitle()) == null) {
            itemTitle = "识图";
        }
        c1090720eNfLIZ.L1(itemTitle);
        c1090720eNfLIZ.E1(R.drawable.__res_0x7f082ead);
        LJJIJIL(c1090720eNfLIZ, this.w);
        return c1090720eNfLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        ISearchService iSearchServiceLIZIZ;
        IFeedViewHolder currentViewHolderP;
        IFeedPlayerView feedPlayerView;
        Intrinsics.checkNotNullParameter(params, "params");
        if (PhotosService.LIZIZ.LJIIL(params.getAweme()) || ((Boolean) LPPJXCustomConfigOpt.LIZ.getValue()).booleanValue()) {
            return 8;
        }
        if (C19QB.LIZ(params.getAweme(), "search_picture")) {
            LJJJLIIL(FeedSearchPictureTracker.UnShownReason.GOV_MEDIA_SHIELD);
            return 8;
        }
        if (PrivacyPermissionService.LIZIZ.LIZ(getAweme())) {
            LJJJLIIL(FeedSearchPictureTracker.UnShownReason.OTHER);
            return 8;
        }
        String[] strArr = VisionSearchVideoLongpressBlockList.LIZ;
        String enterFrom = params.b;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!(!ArraysKt___ArraysKt.contains((String[]) VisionSearchVideoLongpressBlockList.LIZIZ.getValue(), enterFrom))) {
            LJJJLIIL(FeedSearchPictureTracker.UnShownReason.OTHER);
            return 8;
        }
        if (!NetworkUtils.isNetworkAvailable(LJIJ().LIZIZ())) {
            LJJJLIIL(FeedSearchPictureTracker.UnShownReason.NET_ERROR);
            return 8;
        }
        if (((Boolean) VisualSearchLongPressEntranceBlockHardAdOnly.LIZ.getValue()).booleanValue()) {
            if (C13E4.LIZJ(params.getAweme(), params.b)) {
                LJJJLIIL(FeedSearchPictureTracker.UnShownReason.HARD_AD_SHIELD);
                return 8;
            }
        } else {
            Aweme aweme = getAweme();
            if (aweme == null || aweme.isAd()) {
                LJJJLIIL(FeedSearchPictureTracker.UnShownReason.HARD_AD_SHIELD);
                return 8;
            }
        }
        InterfaceC1659530tB6 interfaceC1659530tB6LIZLLL = params.LIZLLL();
        if (interfaceC1659530tB6LIZLLL == null || (currentViewHolderP = interfaceC1659530tB6LIZLLL.getCurrentViewHolderP()) == null || (feedPlayerView = currentViewHolderP.getFeedPlayerView()) == null || feedPlayerView.getVideoView() == null) {
            ISearchService.LIZ.getClass();
            ISearchService iSearchServiceLIZIZ2 = ISearchService.Companion.LIZIZ();
            if ((iSearchServiceLIZIZ2 == null || iSearchServiceLIZIZ2.LLZLLLL() == null) && ((iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ()) == null || iSearchServiceLIZIZ.LLILLIZIL() == null)) {
                LJJJLIIL(FeedSearchPictureTracker.UnShownReason.EMPTY_FRAME_IMAGE);
                return 8;
            }
        }
        if (C1093580eSH.LIZIZ.LIZIZ().LJIIIIZZ(getAweme(), params.b)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        String str = (String) VisionSearchVideoLongpressTextExperiment.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-text>(...)");
        longPressPanelCommonItemViewLIZ.e2(LJJJJZI(str));
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082eaf, false);
        longPressPanelCommonItemViewLIZ.P1(new ALambdaS249S0300000_26(context, this, longPressPanelCommonItemViewLIZ, 21));
        LJJIJL(longPressPanelCommonItemViewLIZ, this.w);
        return longPressPanelCommonItemViewLIZ;
    }
}
