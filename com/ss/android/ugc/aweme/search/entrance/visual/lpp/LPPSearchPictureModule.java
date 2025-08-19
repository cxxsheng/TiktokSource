package com.ss.android.ugc.aweme.search.entrance.visual.lpp;

import X.C1090710eNe;
import X.C1090720eNf;
import X.C1093580eSH;
import X.C13E4;
import X.C1655810t56;
import X.C19QB;
import X.C21629419e5;
import X.C841600Wt9;
import X.InterfaceC19895112m2;
import X.InterfaceC2238708j8;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.search_picture.ab.AlbumPictureSearchTitleSetting;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VSearchTextConfigLongPressAlbum;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchAlbumLongPressForSnapshotExp;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchAlbumLongPressForSnapshotFix;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisualSearchLongPressEntranceBlockHardAdOnly;
import com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class LPPSearchPictureModule extends LPSVisualSearchBaseModule {
    public static final Lazy<Integer> y = FeedDescExternalKt.LIZLLL(AFLambdaS322S0000000_24.get$arr$(584));
    public final Function1<View, Unit> w = new ALambdaS910S0100000_26(this, 525);
    public final LPPFeedbackAndControlSpace x = LPPFeedbackAndControlSpace.PRIORITY_SEARCH_PICTURE;

    @Override // com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPSVisualSearchBaseModule
    public final String LJJJJL() {
        return "long_press";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPSearchPictureModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPSVisualSearchBaseModule
    public final Integer LJJJJI() {
        return LJJLIIIJILLIZJL(LJIL());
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

    @Override // com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPSVisualSearchBaseModule, com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
        super.LJJIIJ();
        if (((Boolean) VisionSearchAlbumLongPressForSnapshotExp.LIZ.getValue()).booleanValue()) {
            DuxRadiusImageView duxRadiusImageView = this.k;
            if (duxRadiusImageView != null) {
                duxRadiusImageView.setVisibility(0);
            }
            if (LJJLIIIJ(LJIL()) != null) {
                LJJJLZIJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        String string;
        this.s = true;
        Aweme aweme = getAweme();
        String str = LJIL().b;
        String strLJJJJZI = LJJJJZI((String) AlbumPictureSearchTitleSetting.LIZ.getValue());
        Bundle extras = LJIL().getExtras();
        if (extras != null) {
            string = extras.getString("column_type");
        } else {
            string = null;
        }
        FeedSearchPictureTracker.LIZJ(aweme, str, "long_press", strLJJJJZI, string, LJJJJLI());
        if (((Boolean) VisionSearchAlbumLongPressForSnapshotExp.LIZ.getValue()).booleanValue() && this.f12115t) {
            LJJJLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPSVisualSearchBaseModule
    public final String LJJJJLL(Aweme aweme) {
        return VSearchTextConfigLongPressAlbum.LIZ.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPSVisualSearchBaseModule
    public final String LJJJJZ(Aweme aweme) {
        return VSearchTextConfigLongPressAlbum.LIZ.LIZIZ(aweme);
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

    public final IFeedViewHolder LJJLIIIIJ(LongPressPanelParams longPressPanelParams) {
        BaseFeedViewHolder baseFeedViewHolder;
        VideoItemParams videoItemParams;
        InterfaceC19895112m2 interfaceC19895112m2;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = longPressPanelParams.C;
        IFeedViewHolder curFeedViewHolder = null;
        if ((interfaceC2238708j8 instanceof InterfaceC19895112m2) && (interfaceC19895112m2 = (InterfaceC19895112m2) interfaceC2238708j8) != null) {
            curFeedViewHolder = interfaceC19895112m2.getCurFeedViewHolder();
        }
        if (!AggregatedPlayerRefactorExperiment.LIZJ(curFeedViewHolder) && (curFeedViewHolder instanceof VideoViewHolder) && (baseFeedViewHolder = (BaseFeedViewHolder) curFeedViewHolder) != null && (videoItemParams = baseFeedViewHolder.getVideoItemParams()) != null && videoItemParams.LJJJLL()) {
            return ((BaseFeedViewHolder) curFeedViewHolder).getCurrentViewHolder();
        }
        return curFeedViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!PhotosService.LIZIZ.LJIIL(params.getAweme())) {
            return 8;
        }
        if (LJJLIIIJ(params) == null) {
            LJJJLIIL(FeedSearchPictureTracker.UnShownReason.EMPTY_FRAME_IMAGE);
            return 8;
        }
        if (C19QB.LIZ(params.getAweme(), "search_picture")) {
            LJJJLIIL(FeedSearchPictureTracker.UnShownReason.GOV_MEDIA_SHIELD);
            return 8;
        }
        if (PrivacyPermissionService.LIZIZ.LIZ(params.getAweme())) {
            LJJJLIIL(FeedSearchPictureTracker.UnShownReason.OTHER);
            return 8;
        }
        if (((Boolean) VisualSearchLongPressEntranceBlockHardAdOnly.LIZ.getValue()).booleanValue() && C13E4.LIZJ(params.getAweme(), params.b)) {
            LJJJLIIL(FeedSearchPictureTracker.UnShownReason.HARD_AD_SHIELD);
            return 8;
        }
        if (C1093580eSH.LIZIZ.LIZIZ().LJIIIIZZ(getAweme(), params.b)) {
            return 8;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0048 A[PHI: r1
      0x0048: PHI (r1v4 android.graphics.Bitmap) = 
      (r1v0 android.graphics.Bitmap)
      (r1v1 android.graphics.Bitmap)
      (r1v3 android.graphics.Bitmap)
      (r1v6 android.graphics.Bitmap)
     binds: [B:19:0x0035, B:23:0x0046, B:17:0x0031, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap LJJLIIIJ(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r4) {
        /*
            r3 = this;
            android.graphics.Bitmap r0 = r3.g
            r2 = 1
            if (r0 == 0) goto Lb
            boolean r0 = r0.isRecycled()
            if (r0 != r2) goto L56
        Lb:
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r3.LJJLIIIIJ(r4)
            if (r0 == 0) goto L27
            X.0t56 r0 = r0.getFeedFamiliarVM()
            if (r0 == 0) goto L27
            X.0t56 r0 = r0.Yk1()
            kotlin.jvm.functions.Function0<android.graphics.Bitmap> r0 = r0.D
            if (r0 == 0) goto L27
            java.lang.Object r1 = r0.invoke()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            if (r1 != 0) goto L48
        L27:
            kotlin.jvm.functions.Function0<android.graphics.Bitmap> r0 = r4.M
            if (r0 == 0) goto L33
            java.lang.Object r1 = r0.invoke()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            if (r1 != 0) goto L48
        L33:
            android.graphics.Bitmap r1 = r3.u
            if (r1 != 0) goto L48
            com.ss.android.ugc.aweme.search.ISearchService$Companion r0 = com.ss.android.ugc.aweme.search.ISearchService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.ISearchService r0 = com.ss.android.ugc.aweme.search.ISearchService.Companion.LIZIZ()
            if (r0 == 0) goto L56
            android.graphics.Bitmap r1 = r0.LLILLIZIL()
            if (r1 == 0) goto L56
        L48:
            boolean r0 = r1.isRecycled()
            if (r0 != 0) goto L56
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565
            android.graphics.Bitmap r0 = r1.copy(r0, r2)
            r3.g = r0
        L56:
            android.graphics.Bitmap r0 = r3.g
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPPSearchPictureModule.LJJLIIIJ(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams):android.graphics.Bitmap");
    }

    public final Integer LJJLIIIJILLIZJL(LongPressPanelParams longPressPanelParams) {
        Integer value;
        Integer numInvoke;
        C1655810t56 feedFamiliarVM;
        QLiveData<Integer> qLiveData;
        if (this.h == null) {
            IFeedViewHolder iFeedViewHolderLJJLIIIIJ = LJJLIIIIJ(longPressPanelParams);
            Integer numValueOf = null;
            if (iFeedViewHolderLJJLIIIIJ != null && (feedFamiliarVM = iFeedViewHolderLJJLIIIIJ.getFeedFamiliarVM()) != null && (qLiveData = feedFamiliarVM.Yk1().z) != null) {
                value = qLiveData.getValue();
            } else {
                value = null;
            }
            this.h = value;
            if (value == null) {
                Function0<Integer> function0 = longPressPanelParams.N;
                if (function0 != null) {
                    numInvoke = function0.invoke();
                } else {
                    numInvoke = null;
                }
                this.h = numInvoke;
            }
            if (this.h == null) {
                Bundle extras = longPressPanelParams.getExtras();
                if (extras != null) {
                    numValueOf = Integer.valueOf(extras.getInt("snapshotTimeMs", 0));
                }
                this.h = numValueOf;
            }
        }
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.e2(LJJJJZI((String) AlbumPictureSearchTitleSetting.LIZ.getValue()));
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082eaf, false);
        if (((Boolean) VisionSearchAlbumLongPressForSnapshotExp.LIZ.getValue()).booleanValue()) {
            longPressPanelCommonItemViewLIZ.P1(new ALambdaS499S0200000_26(context, this, 80));
            longPressPanelCommonItemViewLIZ.E1(this.l);
        } else {
            longPressPanelCommonItemViewLIZ.f2();
        }
        if (((Boolean) VisionSearchAlbumLongPressForSnapshotFix.LIZ.getValue()).booleanValue()) {
            LJJLIIIJILLIZJL(LJIL());
        }
        LJJIJL(longPressPanelCommonItemViewLIZ, this.w);
        return longPressPanelCommonItemViewLIZ;
    }
}
