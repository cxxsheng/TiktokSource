package com.ss.android.ugc.aweme.publish;

import X.C16YZ;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IPublishAnchorExtensionMobService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS123S1200000_42;
import kotlin.jvm.internal.ALambdaS15S2300000_42;
import kotlin.jvm.internal.ALambdaS69S1300000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class PublishAnchorExtensionMobServiceImpl implements IPublishAnchorExtensionMobService {
    public static volatile PublishAnchorExtensionMobServiceImpl LIZIZ;
    public boolean LIZ;

    public static PublishAnchorExtensionMobServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (PublishAnchorExtensionMobServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PublishAnchorExtensionMobServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishAnchorExtensionMobService
    public final boolean getHasUserOperate() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishAnchorExtensionMobService
    public final void setHasUserOperate(boolean z) {
        this.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishAnchorExtensionMobService
    public final void mobClickAggregateAnchorEntrance(ExtensionMisc extensionMisc) {
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        CreativeMonitorExperiment.LJII("click_aggregate_anchor_entrance", new ALambdaS926S0100000_42(extensionMisc, 467));
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishAnchorExtensionMobService
    public final void mobQuitAnchorList(ExtensionMisc extensionMisc) {
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        CreativeMonitorExperiment.LJII("quit_anchor_list", new ALambdaS926S0100000_42(extensionMisc, 468));
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishAnchorExtensionMobService
    public final void mobShowAggregateAnchorEntrance(ExtensionMisc extensionMisc) {
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        CreativeMonitorExperiment.LJII("show_aggregate_anchor_entrance", new ALambdaS926S0100000_42(extensionMisc, 469));
    }

    public static void LIZ(String str, EventMapBuilder eventMapBuilder) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1583150968) {
                if (iHashCode != 1382194030) {
                    if (iHashCode == 1600382610 && str.equals("awtevpmmurz2w6kh")) {
                        eventMapBuilder.appendParam("anchor_type", "dreamina");
                        return;
                    }
                    return;
                }
                if (!str.equals("aw7c4z4ej0o3efzd")) {
                    return;
                }
                eventMapBuilder.appendParam("anchor_type", "lv");
                return;
            }
            if (!str.equals("awbojmysanphc8b0")) {
                return;
            }
            eventMapBuilder.appendParam("anchor_type", "retouch");
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishAnchorExtensionMobService
    public final void mobClickSingleAnchorEntrance(ExtensionMisc extensionMisc, Integer num, String enterFrom) {
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("click_single_anchor_entrance", new ALambdaS123S1200000_42(extensionMisc, num, enterFrom, 10));
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishAnchorExtensionMobService
    public final void mobRemoveAnchorContent(ExtensionMisc extensionMisc, Integer num, String enterFrom) {
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("remove_anchor_content", new ALambdaS69S1300000_42(extensionMisc, this, num, enterFrom, 8));
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishAnchorExtensionMobService
    public final void mobAddAnchorContent(ExtensionMisc extensionMisc, Integer num, String str) {
        CommerceModel commerceModel;
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        C16YZ publishExtensionDataContainer = extensionMisc.getPublishExtensionDataContainer();
        if (publishExtensionDataContainer != null) {
            C16YZ publishExtensionDataContainer2 = extensionMisc.getPublishExtensionDataContainer();
            if (publishExtensionDataContainer2 == null || (commerceModel = publishExtensionDataContainer2.getCommerceModel()) == null) {
                commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
            }
            commerceModel.setAddAnchor(true);
            commerceModel.setHasUserOperateAnchor(this.LIZ);
            commerceModel.setAnchorType(String.valueOf(num));
            publishExtensionDataContainer.setCommerceModel(commerceModel);
        }
        CreativeMonitorExperiment.LJII("add_anchor_content", new ALambdaS69S1300000_42(extensionMisc, this, num, str, 7));
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IPublishAnchorExtensionMobService
    public final void mobShowSingleAnchorEntrance(ExtensionMisc extensionMisc, Integer num, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("show_single_anchor_entrance", new ALambdaS15S2300000_42(extensionMisc, num, enterFrom, this, str, 1));
    }
}
