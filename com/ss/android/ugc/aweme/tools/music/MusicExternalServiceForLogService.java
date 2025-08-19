package com.ss.android.ugc.aweme.tools.music;

import X.C1DQS;
import X.C1G59;
import X.C432510Gqs;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.music.model.MobClick;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class MusicExternalServiceForLogService implements C1DQS {
    @Override // X.C1DQS
    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJII(C432510Gqs.LIZIZ, "Music", msg);
    }

    @Override // X.C1DQS
    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C432510Gqs.LIZIZ, "Music", msg);
    }

    @Override // X.C1DQS
    public final void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LIZLLL(C432510Gqs.LIZIZ, "Music", msg);
    }

    @Override // X.C1DQS
    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        C1G59.LIZJ(C432510Gqs.LIZIZ, str);
    }

    @Override // X.C1DQS
    public final void e(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        C1G59.LJI(C432510Gqs.LIZIZ, str);
    }

    @Override // X.C1DQS
    public final void ensureNotReachHere(String str) {
        Throwable th = new Throwable();
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(th, str);
    }

    @Override // X.C1DQS
    public final void i(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        C1G59.LJIILIIL(C432510Gqs.LIZIZ, str);
    }

    @Override // X.C1DQS
    public final void LIZJ(Function1 putParams) {
        Intrinsics.checkNotNullParameter(putParams, "putParams");
        final HashMap map = new HashMap();
        putParams.invoke(map);
        CreativeMonitorExperiment.LJII("tool_performance_show_music_wave", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.music.MusicExternalServiceForLogService.onEventV3.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) map);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C1DQS
    public void onEvent(MobClick mobClick) {
        Intrinsics.checkNotNullParameter(mobClick, "mobClick");
        String eventName = mobClick.getEventName();
        Intrinsics.checkNotNullExpressionValue(eventName, "getEventName(...)");
        CreativeMonitorExperiment.LJII(eventName, new ALambdaS926S0100000_42(mobClick, LivePhotoEditExperiments.DEFAULT));
    }

    @Override // X.C1DQS
    public final void onEventV3(String eventName, final Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        CreativeMonitorExperiment.LJII(eventName, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.music.MusicExternalServiceForLogService.onEventV3.2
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

    @Override // X.C1DQS
    public final void onEventV3(String eventName, JSONObject json) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(json, "json");
        CreativeMonitorExperiment.LJII(eventName, new ALambdaS896S0100000_12(json, 1078));
    }

    @Override // X.C1DQS
    public final void monitorCommonLog(String logtype, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(logtype, "logtype");
        CreativeMonitorExperiment.LJIIJJI(str, jSONObject);
    }

    @Override // X.C1DQS
    public final void monitorStatusRate(String serviceName, int i, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        CreativeMonitorExperiment.LJIIIZ(i, serviceName, jSONObject);
    }
}
