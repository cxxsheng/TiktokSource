package com.ss.android.ugc.aweme.tools.draftui.drafttrans.da;

import X.C1382380ly5;
import X.InterfaceC1382320lxz;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS29S2000000_29;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS5S3000000_23;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS9S1010000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DraftTransMob implements InterfaceC1382320lxz {
    @Override // X.InterfaceC1382320lxz
    public final void LIZIZ(int i) {
        CreativeMonitorExperiment.LJII("click_draft_transfer_retry", new ALambdaS43S0001000_29(i, 15));
    }

    @Override // X.InterfaceC1382320lxz
    public final void LJFF(int i) {
        CreativeMonitorExperiment.LJII("click_start_draft_transfer", new ALambdaS43S0001000_29(i, 16));
    }

    @Override // X.InterfaceC1382320lxz
    public final void LJ(C1382380ly5 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII("show_draft_transfer_status", new ALambdaS913S0100000_29(data, 600));
    }

    @Override // X.InterfaceC1382320lxz
    public final void LJI(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("show_draft_qrcode", new ALambdaS67S1000000_16(enterMethod, 39));
    }

    @Override // X.InterfaceC1382320lxz
    public final void LIZ(String popupType, String linkType) {
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        CreativeMonitorExperiment.LJII("show_draft_abnormal_popup", new ALambdaS29S2000000_29(popupType, linkType, 2));
    }

    @Override // X.InterfaceC1382320lxz
    public final void LIZJ(String type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        CreativeMonitorExperiment.LJII("click_confirm_draft_transfer", new ALambdaS9S1010000_29(type, z, 2));
    }

    @Override // X.InterfaceC1382320lxz
    public final void LIZLLL(String status, String type) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(type, "type");
        CreativeMonitorExperiment.LJII("show_draft_link_status", new ALambdaS29S2000000_29(status, type, 1));
    }

    @Override // X.InterfaceC1382320lxz
    public final void LJII(String popupType, String linkType, String str) {
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        CreativeMonitorExperiment.LJII("click_draft_abnormal_popup", new ALambdaS5S3000000_23(popupType, linkType, str, 0));
    }

    @Override // X.InterfaceC1382320lxz
    public final void LJIIIIZZ(final int i, final String type, final String enterMethod, final boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("enter_draft_transferring_page", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.da.DraftTransMob$mobShowTransferring$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("link_type", type);
                creativeMobEvent.appendParam("draft_cnt", i);
                creativeMobEvent.appendParam("enter_method", enterMethod);
                creativeMobEvent.appendParam("is_same_system", z ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }
}
