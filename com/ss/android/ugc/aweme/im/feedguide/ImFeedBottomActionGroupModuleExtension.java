package com.ss.android.ugc.aweme.im.feedguide;

import X.C20224513y4;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension;
import com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketService;
import com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.ab.ImFeedQuickShareNewFrameworkExp;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.IMFeedBottomBtnMigrateExp;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class ImFeedBottomActionGroupModuleExtension implements IExtendBottomActionUIModuleExtension {
    public static volatile ImFeedBottomActionGroupModuleExtension LIZ;

    public static ImFeedBottomActionGroupModuleExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (ImFeedBottomActionGroupModuleExtension.class) {
                if (LIZ == null) {
                    LIZ = new ImFeedBottomActionGroupModuleExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZ(String str) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZIZ(String str) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZJ(String str) {
        QUIModule qUIModuleLJIIJ;
        ArrayList arrayList = new ArrayList();
        if (!ArraysKt___ArraysKt.contains((String[]) IMFeedBottomBtnMigrateExp.LIZIZ.getValue(), "unread_video_im") && IMProxy.get().getExperimentService().LJLIIIL(str, false, true)) {
            C20224513y4.LIZIZ(arrayList, IMProxy.get().getFeedService().LJIILJJIL());
        }
        IRedPacketService iRedPacketServiceLIZJ = RedPacketService.LIZJ();
        if (iRedPacketServiceLIZJ != null && (qUIModuleLJIIJ = iRedPacketServiceLIZJ.LJIIJ()) != null) {
            arrayList.add(qUIModuleLJIIJ);
        }
        IExternalShareService shareService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService();
        if (((Number) ImFeedQuickShareNewFrameworkExp.LIZ.getValue()).intValue() != 1) {
            QUIModule qUIModuleLJJLIIIJJI = shareService.LJJLIIIJJI(str);
            if (qUIModuleLJJLIIIJJI != null) {
                arrayList.add(qUIModuleLJJLIIIJJI);
            }
            QUIModule qUIModuleLJJJJJL = shareService.LJJJJJL();
            if (qUIModuleLJJJJJL != null) {
                arrayList.add(qUIModuleLJJJJJL);
            }
            shareService.LJJJI();
            BeSharedPromoteFeedImShareGuideModule beSharedPromoteFeedImShareGuideModuleLJIJJLI = shareService.LJIJJLI(str);
            if (beSharedPromoteFeedImShareGuideModuleLJIJJLI != null) {
                arrayList.add(beSharedPromoteFeedImShareGuideModuleLJIJJLI);
            }
            FeedImShareGuideModuleV2 feedImShareGuideModuleV2LJJJIL = shareService.LJJJIL(str);
            if (feedImShareGuideModuleV2LJJJIL != null) {
                arrayList.add(feedImShareGuideModuleV2LJJJIL);
            }
        }
        QUIModule qUIModuleLJJLIIJ = shareService.LJJLIIJ(str);
        if (qUIModuleLJJLIIJ != null) {
            arrayList.add(qUIModuleLJJLIIJ);
        }
        return arrayList;
    }
}
