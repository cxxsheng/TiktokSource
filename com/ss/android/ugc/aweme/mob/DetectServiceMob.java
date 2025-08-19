package com.ss.android.ugc.aweme.mob;

import X.C549030LYk;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.detect.DetectScene;
import com.ss.android.ugc.aweme.detect.DetectType;
import com.ss.android.ugc.aweme.port.in.common.DetectError;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS83S0110000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DetectServiceMob {
    public C549030LYk LIZ;
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public long LIZLLL = -1;
    public long LJ = -1;
    public DetectError LJFF;

    public final void LIZIZ(boolean z) {
        CreativeMonitorExperiment.LJII("tools_material_sdk_detect_result", new ALambdaS83S0110000_13(z, this, 11));
    }

    public final void LIZJ(boolean z) {
        this.LIZLLL = System.currentTimeMillis();
        CreativeMonitorExperiment.LJII("tools_material_sdk_detect_state", new ALambdaS83S0110000_13(z, this, 12));
    }

    public final void LIZ(EventMapBuilder eventMapBuilder) {
        String value;
        String str;
        DetectScene detectScene;
        DetectType type;
        String value2;
        DetectScene detectScene2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        C549030LYk c549030LYk = this.LIZ;
        String str2 = "";
        if (c549030LYk == null || (detectScene2 = c549030LYk.LIZ) == null || (value = detectScene2.getValue()) == null) {
            value = "";
        }
        eventMapBuilder.appendParam(Scene.SCENE_SERVICE, value);
        C549030LYk c549030LYk2 = this.LIZ;
        if (c549030LYk2 != null && (detectScene = c549030LYk2.LIZ) != null && (type = detectScene.getType()) != null && (value2 = type.getValue()) != null) {
            str2 = value2;
        }
        eventMapBuilder.appendParam("detect_type", str2);
        C549030LYk c549030LYk3 = this.LIZ;
        if (c549030LYk3 != null && (str = c549030LYk3.LIZLLL) != null) {
            eventMapBuilder.appendParam("alg_effect_id", str);
        }
        DetectError detectError = this.LJFF;
        if (detectError != null) {
            eventMapBuilder.appendParam("error_code", detectError.getCode());
            eventMapBuilder.appendParam("error_msg", detectError.getMsg());
        }
    }
}
