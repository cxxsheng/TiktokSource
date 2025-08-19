package kotlin.jvm.internal;

import X.C1546760qFD;
import X.C1546800qFH;
import X.C1546810qFI;
import X.C1546850qFM;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import com.bytedance.salamander.anniex.SLContainerTiming;
import com.lynx.tasm.base.TraceEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class ALambdaS13S1000100_31 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        MonitorManager.LJJL(str, map).LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "jsb_register_start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS13S1000100_31 aLambdaS13S1000100_31) {
        TraceEvent.enableTrace();
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.RenderSSREnd;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS13S1000100_31 aLambdaS13S1000100_31) {
        TraceEvent.enableTrace();
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.RenderSSRStart;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS13S1000100_31 aLambdaS13S1000100_31) {
        TraceEvent.enableTrace();
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.RequestHydrateUrlEnd;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS13S1000100_31 aLambdaS13S1000100_31) {
        TraceEvent.enableTrace();
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.RequestHydrateUrlStart;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS13S1000100_31 aLambdaS13S1000100_31) {
        TraceEvent.enableTrace();
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.RequestSSRUrlEnd;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS13S1000100_31 aLambdaS13S1000100_31) {
        TraceEvent.enableTrace();
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.RequestSSRUrlStart;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS13S1000100_31 aLambdaS13S1000100_31) {
        TraceEvent.enableTrace();
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.SSRHydrateEnd;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS13S1000100_31 aLambdaS13S1000100_31) {
        TraceEvent.enableTrace();
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.SSRHydrateStart;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS13S1000100_31 aLambdaS13S1000100_31) {
        ContainerStandardMonitorWrapper.INSTANCE.collect(aLambdaS13S1000100_31.s0, "prepare_engine_load_end", Long.valueOf(aLambdaS13S1000100_31.j1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        MonitorManager.LJJL(str, map).LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "read_template_start");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        c1546810qFILJJL.LIZLLL(Long.valueOf(aLambdaS13S1000100_31.j1), "jsb_register_end");
        MonitorManager.LIZIZ(aLambdaS13S1000100_31.s0, MonitorManager.LIZJ).LIZJ(Long.valueOf(c1546810qFILJJL.LJ("jsb_register_start", "jsb_register_end")), "jsb_register");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        MonitorManager.LJJL(str, map).LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "page_start");
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str2 = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.EngineViewLoadStart;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str2, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        long j = aLambdaS13S1000100_31.j1;
        c1546810qFILJJL.LIZJ(Long.valueOf(j), "containerInitTime");
        c1546810qFILJJL.LIZJ(Long.valueOf(j), "prepare_component_start");
        ContainerStandardMonitorWrapper.INSTANCE.collect(aLambdaS13S1000100_31.s0, "prepare_component_start", Long.valueOf(aLambdaS13S1000100_31.j1));
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str2 = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.PrepareEngineStart;
        long j2 = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str2, sLContainerTiming, j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        long j = aLambdaS13S1000100_31.j1;
        c1546810qFILJJL.LIZJ(Long.valueOf(j), "containerInitTime");
        c1546810qFILJJL.LIZJ(Long.valueOf(j), "prepare_component_start");
        ContainerStandardMonitorWrapper.INSTANCE.collect(aLambdaS13S1000100_31.s0, "prepare_component_start", Long.valueOf(aLambdaS13S1000100_31.j1));
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str2 = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.PrepareEngineStart;
        long j2 = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str2, sLContainerTiming, j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        c1546810qFILJJL.LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "render_template_end");
        MonitorManager.LIZIZ(aLambdaS13S1000100_31.s0, MonitorManager.LIZJ).LIZJ(Long.valueOf(c1546810qFILJJL.LJ("render_template_start", "render_template_end")), "render_template_main");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        MonitorManager.LJJL(str, map).LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "lynx_page_start");
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str2 = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.EngineViewLoadStart;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str2, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        TraceEvent.enableTrace();
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        c1546810qFILJJL.LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "lynx_first_screen");
        C1546800qFH c1546800qFHLIZIZ = MonitorManager.LIZIZ(aLambdaS13S1000100_31.s0, MonitorManager.LIZJ);
        c1546800qFHLIZIZ.LIZJ(Long.valueOf(c1546810qFILJJL.LJ("render_template_start", "lynx_first_screen")), "lynx_render");
        c1546800qFHLIZIZ.LIZJ(Long.valueOf(c1546810qFILJJL.LJ("containerInitTime", "lynx_first_screen")), "first_screen");
        MonitorManager.LIZ(aLambdaS13S1000100_31.s0).addAndGet(2);
        MonitorManager.LJJIL(aLambdaS13S1000100_31.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        c1546810qFILJJL.LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "prepare_template_start");
        ContainerStandardMonitorWrapper.INSTANCE.collect(aLambdaS13S1000100_31.s0, "prepare_template_start", Long.valueOf(aLambdaS13S1000100_31.j1));
        ContainerStandardMonitorWrapper.LIZ(aLambdaS13S1000100_31.s0, "enableForest", ProfileManager.VERSION);
        C1546850qFM c1546850qFM = (C1546850qFM) ((LinkedHashMap) MonitorManager.LJIIJ).get(aLambdaS13S1000100_31.s0);
        if (c1546850qFM != null) {
            c1546850qFM.LJ = "load_template_start";
        }
        MonitorManager.LIZIZ(aLambdaS13S1000100_31.s0, MonitorManager.LIZJ).LIZJ(Long.valueOf(c1546810qFILJJL.LJ("prepare_component_end", "prepare_template_start")), "kitcreate_to_rl");
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str2 = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.PrepareTemplateStart;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str2, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        c1546810qFILJJL.LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "prepare_template_end");
        ContainerStandardMonitorWrapper.INSTANCE.collect(aLambdaS13S1000100_31.s0, "prepare_template_end", Long.valueOf(aLambdaS13S1000100_31.j1));
        C1546850qFM c1546850qFM = (C1546850qFM) ((LinkedHashMap) MonitorManager.LJIIJ).get(aLambdaS13S1000100_31.s0);
        if (c1546850qFM != null) {
            c1546850qFM.LJ = "load_template_end";
        }
        MonitorManager.LIZIZ(aLambdaS13S1000100_31.s0, MonitorManager.LIZJ).LIZJ(Long.valueOf(c1546810qFILJJL.LJ("prepare_template_start", "prepare_template_end")), "download_template");
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str2 = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.PrepareTemplateEnd;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str2, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        MonitorManager.LJJL(str, map).LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "page_load");
        ContainerStandardMonitorWrapper.INSTANCE.collect(aLambdaS13S1000100_31.s0, "prepare_engine_load_start", Long.valueOf(aLambdaS13S1000100_31.j1));
        LinkedHashMap linkedHashMap = (LinkedHashMap) MonitorManager.LJIIJ;
        C1546850qFM c1546850qFM = (C1546850qFM) linkedHashMap.get(aLambdaS13S1000100_31.s0);
        if (c1546850qFM != null) {
            c1546850qFM.LIZJ = "cancel";
        }
        C1546850qFM c1546850qFM2 = (C1546850qFM) linkedHashMap.get(aLambdaS13S1000100_31.s0);
        if (c1546850qFM2 != null) {
            c1546850qFM2.LIZJ = "load_template_start";
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        c1546810qFILJJL.LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "prepare_init_data_end");
        ContainerStandardMonitorWrapper.INSTANCE.collect(aLambdaS13S1000100_31.s0, "prepare_init_data_end", Long.valueOf(aLambdaS13S1000100_31.j1));
        MonitorManager.LIZIZ(aLambdaS13S1000100_31.s0, MonitorManager.LIZJ).LIZJ(Long.valueOf(c1546810qFILJJL.LJ("prepare_init_data_start", "prepare_init_data_end")), "schema_convert");
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str2 = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.PrepareGlobalPropsEnd;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str2, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        long jCurrentTimeMillis;
        TraceEvent.enableTrace();
        LinkedHashMap linkedHashMap = (LinkedHashMap) MonitorManager.LJIIJ;
        C1546850qFM c1546850qFM = (C1546850qFM) linkedHashMap.get(aLambdaS13S1000100_31.s0);
        if (c1546850qFM != null) {
            c1546850qFM.LIZJ = "success";
        }
        C1546850qFM c1546850qFM2 = (C1546850qFM) linkedHashMap.get(aLambdaS13S1000100_31.s0);
        if (c1546850qFM2 != null) {
            c1546850qFM2.LJ = "load_success";
        }
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        MonitorManager.LJJL(str, map).LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "lynx_load_success");
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str2 = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.EngineViewLoadEnd;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str2, sLContainerTiming, j);
        C1546760qFD c1546760qFD = (C1546760qFD) ((LinkedHashMap) map).get(aLambdaS13S1000100_31.s0);
        if (c1546760qFD != null && (!c1546760qFD.LIZ("open_time"))) {
            String str3 = aLambdaS13S1000100_31.s0;
            if (c1546760qFD.LIZ("prepare_init_data_start")) {
                jCurrentTimeMillis = c1546760qFD.LIZIZ("prepare_init_data_start");
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            SLMonitorCompat.LIZLLL(str3, SLContainerTiming.OpenTime, jCurrentTimeMillis);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        c1546810qFILJJL.LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "prepare_init_data_end");
        ContainerStandardMonitorWrapper.INSTANCE.collect(aLambdaS13S1000100_31.s0, "prepare_init_data_end", Long.valueOf(aLambdaS13S1000100_31.j1));
        MonitorManager.LIZIZ(aLambdaS13S1000100_31.s0, MonitorManager.LIZJ).LIZJ(Long.valueOf(c1546810qFILJJL.LJ("prepare_init_data_start", "prepare_init_data_end")), "schema_convert");
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str2 = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.PrepareGlobalPropsEnd;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str2, sLContainerTiming, j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        ContainerStandardMonitorWrapper.INSTANCE.collect(aLambdaS13S1000100_31.s0, "engineview_render_start", Long.valueOf(aLambdaS13S1000100_31.j1));
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        c1546810qFILJJL.LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "render_template_start");
        C1546800qFH c1546800qFHLIZIZ = MonitorManager.LIZIZ(aLambdaS13S1000100_31.s0, MonitorManager.LIZJ);
        c1546800qFHLIZIZ.LIZJ(Long.valueOf(c1546810qFILJJL.LJ("read_template_end", "render_template_start")), "rl_to_render");
        c1546800qFHLIZIZ.LIZJ(Long.valueOf(c1546810qFILJJL.LJ("containerInitTime", "render_template_start")), "create_to_start_render");
        MonitorManager.LIZ(aLambdaS13S1000100_31.s0).set(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS13S1000100_31 aLambdaS13S1000100_31) throws JSONException {
        long jCurrentTimeMillis;
        LinkedHashMap linkedHashMap = (LinkedHashMap) MonitorManager.LJIIJ;
        C1546850qFM c1546850qFM = (C1546850qFM) linkedHashMap.get(aLambdaS13S1000100_31.s0);
        if (c1546850qFM != null) {
            c1546850qFM.LIZJ = "success";
        }
        C1546850qFM c1546850qFM2 = (C1546850qFM) linkedHashMap.get(aLambdaS13S1000100_31.s0);
        if (c1546850qFM2 != null) {
            c1546850qFM2.LJ = "load_success";
        }
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS13S1000100_31.s0;
        monitorManager.getClass();
        MonitorManager.LJJL(str, map).LIZJ(Long.valueOf(aLambdaS13S1000100_31.j1), "page_finish");
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str2 = aLambdaS13S1000100_31.s0;
        SLContainerTiming sLContainerTiming = SLContainerTiming.EngineViewLoadEnd;
        long j = aLambdaS13S1000100_31.j1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZLLL(str2, sLContainerTiming, j);
        C1546760qFD c1546760qFD = (C1546760qFD) ((LinkedHashMap) map).get(aLambdaS13S1000100_31.s0);
        if (c1546760qFD != null && (!c1546760qFD.LIZ("open_time"))) {
            String str3 = aLambdaS13S1000100_31.s0;
            if (c1546760qFD.LIZ("prepare_init_data_start")) {
                jCurrentTimeMillis = c1546760qFD.LIZIZ("prepare_init_data_start");
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            SLMonitorCompat.LIZLLL(str3, SLContainerTiming.OpenTime, jCurrentTimeMillis);
        }
        if (Intrinsics.areEqual(MonitorManager.LJJJLZIJ(aLambdaS13S1000100_31.s0).LIZ, "unknown")) {
            SLMonitorCompat.LIZLLL(aLambdaS13S1000100_31.s0, SLContainerTiming.PrepareTemplateEnd, System.currentTimeMillis());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1000100_31(String str, long j, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.j1 = j;
    }
}
