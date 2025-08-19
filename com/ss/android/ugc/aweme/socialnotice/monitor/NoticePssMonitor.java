package com.ss.android.ugc.aweme.socialnotice.monitor;

import X.InterfaceC2241121Cgt;
import android.os.SystemClock;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NoticePssMonitor implements InterfaceC2241121Cgt {
    public final String LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public final Lazy LJ;

    public final ConcurrentHashMap<String, String> LIZLLL() {
        return (ConcurrentHashMap) this.LJ.getValue();
    }

    @Override // X.InterfaceC2241121Cgt
    public final void start() {
        this.LIZIZ = 0L;
        this.LIZLLL = -1L;
        this.LIZJ = false;
        LIZLLL().clear();
        this.LIZJ = true;
        this.LIZIZ = SystemClock.uptimeMillis();
    }

    @Override // X.InterfaceC2241121Cgt
    public final void LIZ(Map<String, String> reportExtraParam) {
        Intrinsics.checkNotNullParameter(reportExtraParam, "reportExtraParam");
        LIZLLL().putAll(reportExtraParam);
    }

    public NoticePssMonitor(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZLLL = -1L;
        this.LJ = LazyKt__LazyJVMKt.lazy((NoticePssMonitor$reportParam$2) new Function0<ConcurrentHashMap<String, String>>() { // from class: com.ss.android.ugc.aweme.socialnotice.monitor.NoticePssMonitor$reportParam$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ConcurrentHashMap<String, String> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
    }

    @Override // X.InterfaceC2241121Cgt
    public final void LIZIZ(String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (!this.LIZJ) {
            return;
        }
        LIZLLL().put(stage, String.valueOf(SystemClock.uptimeMillis() - this.LIZIZ));
    }

    @Override // X.InterfaceC2241121Cgt
    public final void stop(boolean z) {
        if (!this.LIZJ) {
            return;
        }
        this.LIZLLL = SystemClock.uptimeMillis() - this.LIZIZ;
        if (z) {
            LIZLLL().put(Scene.SCENE_SERVICE, this.LIZ);
            LIZLLL().put("duration", String.valueOf(this.LIZLLL));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_performance_monitor", LIZLLL(), "com.ss.android.ugc.aweme.socialnotice.monitor.NoticePssMonitor", "com.ss.android.ugc.aweme.socialnotice.monitor.NoticePssMonitor", "report", "()V", "0");
        }
        this.LIZIZ = 0L;
        this.LIZLLL = -1L;
        this.LIZJ = false;
        LIZLLL().clear();
    }

    @Override // X.InterfaceC2241121Cgt
    public final void LIZJ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZLLL().put(key, value);
    }
}
