package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.related_video;

import X.C1090680eNb;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.RelatedVideoServiceImpl;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPAddWatchLaterModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDanmakuSettingModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDanmakuSwitchModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSaveVideoModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterEntranceInRelatedVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelFeedbackModuleInRelatedVideo extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelFeedbackModuleInRelatedVideo";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final List<QUIModule> LJJIJLIJ() {
        Aweme aweme;
        ShareExtService shareExtServiceExtService;
        ArrayList arrayList = new ArrayList();
        List<QUIModule> listLJ = RelatedVideoServiceImpl.LIZ().LJ();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
        for (QUIModule qUIModule : listLJ) {
            Intrinsics.checkNotNull(qUIModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule");
            arrayList2.add(qUIModule);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            LongPressPanelAbsModule longPressPanelAbsModule = (LongPressPanelAbsModule) it.next();
            if (!Intrinsics.areEqual(longPressPanelAbsModule.LJJIFFI(), "RelatedShareMoreModule")) {
                arrayList.add(longPressPanelAbsModule);
            }
        }
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        LJIL();
        if (iDanmakuServiceLIZ.v0(LJIL().getAweme())) {
            IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
            int iU = iDanmakuServiceLIZ2.U();
            if (iU == -1) {
                iU = 1;
            }
            LPPDanmakuSwitchModule lPPDanmakuSwitchModule = new LPPDanmakuSwitchModule();
            LPPDanmakuSettingModule lPPDanmakuSettingModule = new LPPDanmakuSettingModule();
            if (iU < 0) {
                arrayList.add(0, lPPDanmakuSwitchModule);
                arrayList.add(1, lPPDanmakuSettingModule);
            } else if (iU < arrayList.size()) {
                arrayList.add(iU, lPPDanmakuSwitchModule);
                arrayList.add(iU + 1, lPPDanmakuSettingModule);
            } else {
                arrayList.add(lPPDanmakuSwitchModule);
                arrayList.add(lPPDanmakuSettingModule);
            }
        }
        if (((Boolean) WatchLaterEntranceInRelatedVideo.LJ.getValue()).booleanValue()) {
            arrayList.add(1, new LPPAddWatchLaterModule());
        }
        LongPressPanelParams longPressPanelParamsLJIL = LJIL();
        String str = null;
        if (longPressPanelParamsLJIL != null && (aweme = longPressPanelParamsLJIL.getAweme()) != null && (shareExtServiceExtService = ShareProxyService.extService()) != null) {
            LongPressPanelParams longPressPanelParamsLJIL2 = LJIL();
            if (longPressPanelParamsLJIL2 != null) {
                str = longPressPanelParamsLJIL2.b;
            }
            if (shareExtServiceExtService.needDownloadAction(aweme, str)) {
                LPPSaveVideoModule lPPSaveVideoModule = new LPPSaveVideoModule();
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    arrayList.add(size, lPPSaveVideoModule);
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        List<QUIModule> subModules = getSubModules();
        if (subModules != null && !subModules.isEmpty()) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelFeedbackModuleInRelatedVideo(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPPanelSpace.PRIORITY_FEEDBACK_CONTROL;
    }
}
