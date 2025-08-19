package com.ss.android.ugc.aweme.feed.widget.livetabrecom;

import X.C23611096w;
import X.C921650Zyy;
import X.C925070a4U;
import X.C925390a50;
import X.C933560aIB;
import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.live.ILiveChannelService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.xtab.newtab.service.LiveChannelServiceImpl;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public /* synthetic */ class PreviewTabLiveGuideWidget$showDialogAction$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public PreviewTabLiveGuideWidget$showDialogAction$1$2(Object obj) {
        super(0, obj, PreviewTabLiveGuideWidget.class, "onButtonClick", "onButtonClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Long lValueOf;
        String str;
        String str2;
        PreviewTabLiveGuideWidget previewTabLiveGuideWidget = (PreviewTabLiveGuideWidget) this.receiver;
        previewTabLiveGuideWidget.x = true;
        C925390a50.LIZ(previewTabLiveGuideWidget);
        Lazy lazy = LiveExitGuidePreviewShowKeva.LIZ;
        Room room = previewTabLiveGuideWidget.q;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        String roomId = String.valueOf(lValueOf);
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C925070a4U.LIZIZ.LJ(new C23611096w(roomId));
        Room room2 = previewTabLiveGuideWidget.q;
        if (room2 != null) {
            LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, room2);
            VHPreviewContext vHPreviewContextEh = previewTabLiveGuideWidget.Eh();
            String str3 = "";
            if (vHPreviewContextEh == null || (str = vHPreviewContextEh.j) == null) {
                str = "";
            }
            liveLogParamFromRoom.LIZ = str;
            liveLogParamFromRoom.LIZIZ = "live_cell";
            VHPreviewContext vHPreviewContextEh2 = previewTabLiveGuideWidget.Eh();
            if (vHPreviewContextEh2 != null && (str2 = vHPreviewContextEh2.o) != null) {
                str3 = str2;
            }
            liveLogParamFromRoom.LIZJ("request_id", str3);
            liveLogParamFromRoom.LIZJ("event_page", "leavescene");
            liveLogParamFromRoom.LJ = "click";
            previewTabLiveGuideWidget.ui(liveLogParamFromRoom);
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZIZ("livesdk_tablive_guide_click", liveLogParamFromRoom);
        }
        Bundle bundle = new Bundle();
        bundle.putString("tablive_guide_id", previewTabLiveGuideWidget.w);
        bundle.putString("tablive_guide_anchor_id", previewTabLiveGuideWidget.wi());
        ILiveChannelService iLiveChannelServiceLIZIZ = LiveChannelServiceImpl.LIZIZ();
        if (iLiveChannelServiceLIZIZ != null) {
            iLiveChannelServiceLIZIZ.LIZ(bundle);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("live_tab_enter_method", "feed_preview");
        C933560aIB.LJ(bundle2, "feed_preview");
        previewTabLiveGuideWidget.x = false;
    }
}
