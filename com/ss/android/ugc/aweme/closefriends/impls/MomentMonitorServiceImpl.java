package com.ss.android.ugc.aweme.closefriends.impls;

import X.C521030KOs;
import X.InterfaceC1771890w6K;
import android.util.Log;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class MomentMonitorServiceImpl implements InterfaceC1771890w6K {
    @Override // X.InterfaceC1771890w6K
    public final void ensureNotReachHere(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(t2, "");
    }

    @Override // X.InterfaceC1771890w6K
    public final void LIZ(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        ToolsLogUtil.e(C521030KOs.LIZIZ, "moment_camera", Log.getStackTraceString(t2));
    }

    @Override // X.InterfaceC1771890w6K
    public final void e(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ToolsLogUtil.e(C521030KOs.LIZIZ, tag, msg);
    }

    @Override // X.InterfaceC1771890w6K
    public final void i(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ToolsLogUtil.i(C521030KOs.LIZIZ, tag, msg);
    }

    @Override // X.InterfaceC1771890w6K
    public final void onEventV3(String eventName, final Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        CreativeMonitorExperiment.LJII(eventName, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.impls.MomentMonitorServiceImpl.onEventV3.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(map);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1771890w6K
    public final void w(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ToolsLogUtil.w(C521030KOs.LIZIZ, tag, msg);
    }

    @Override // X.InterfaceC1771890w6K
    public final void onEventV3(String eventName, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        CreativeMonitorExperiment.LJII(eventName, new ALambdaS896S0100000_12(jsonObject, 165));
    }
}
