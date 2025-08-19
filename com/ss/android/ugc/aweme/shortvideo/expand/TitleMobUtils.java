package com.ss.android.ugc.aweme.shortvideo.expand;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS12S1110000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TitleMobUtils {
    public static final void LIZLLL(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        CreativeMonitorExperiment.LJII("post_page_title_mv_click", new ALambdaS893S0100000_9(publishData, 541));
    }

    public static final void LJ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        CreativeMonitorExperiment.LJII("post_page_title_mv_show", new ALambdaS893S0100000_9(publishData, 542));
    }

    public static final void LIZ(EditReportModel editReportModel, String creationId, boolean z) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (editReportModel == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("click_tag_button", new ALambdaS12S1110000_9(editReportModel, creationId, z, 2));
    }

    public static final void LIZIZ(EditReportModel editReportModel, String creationId, boolean z) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (editReportModel == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("click_at_button", new ALambdaS12S1110000_9(editReportModel, creationId, z, 3));
    }

    public static final void LIZJ(final String creationId, final boolean z, final boolean z2) {
        final String strLJJIIJ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
        if (iPoiMobServiceLJJIJIL == null || (strLJJIIJ = iPoiMobServiceLJJIJIL.LJJIIJ()) == null) {
            strLJJIIJ = "";
        }
        CreativeMonitorExperiment.LJII("video_edit_status_page_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.expand.TitleMobUtils$mobOnMaskShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", creationId);
                creativeMobEvent.appendParam("user_type", strLJJIIJ);
                boolean z3 = z;
                String str2 = ProfileManager.VERSION;
                if (!z3) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                creativeMobEvent.appendParam("if_add_poi_show", str);
                if (!z2) {
                    str2 = "0";
                }
                creativeMobEvent.appendParam("if_sug_show", str2);
                return Unit.INSTANCE;
            }
        });
    }
}
