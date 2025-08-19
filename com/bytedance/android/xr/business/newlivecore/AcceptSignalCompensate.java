package com.bytedance.android.xr.business.newlivecore;

import X.C1817110xHG;
import X.C1822620xQ9;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable;
import com.bytedance.android.xr.xrsdk_api.model.VoipSEISyncInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class AcceptSignalCompensate implements IXrMsgObservable {
    public static final /* synthetic */ int a = 0;

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable
    public final void onRTMMsgSendResult(long j, int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable
    public final void onReceiveSEISyncInfo(VoipSEISyncInfo voipSEISyncInfo, boolean z) {
        Intrinsics.checkNotNullParameter(voipSEISyncInfo, "voipSEISyncInfo");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable
    public final void onReceiveRTMInfo(XrMsgModel model, String str, boolean z) {
        String content;
        Intrinsics.checkNotNullParameter(model, "model");
        Integer type = model.getType();
        int value = XrMsgType.ACCEPT_COMPENSATE.getValue();
        if (type == null || type.intValue() != value || str == null || (content = model.getContent()) == null) {
            return;
        }
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(content);
        if (xrRoomInfoLIZJ == null) {
            return;
        }
        C1822620xQ9.LIZ(new ALambdaS212S1100000_36(xrRoomInfoLIZJ, str, 2));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tag", "receive");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_xr_accept_compensate", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.business.newlivecore.AcceptSignalCompensate", "com.bytedance.android.xr.business.newlivecore.AcceptSignalCompensate$Companion", "logEvent", "(Ljava/lang/String;)V", "0");
    }
}
