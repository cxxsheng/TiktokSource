package kotlin.jvm.internal;

import X.C1546810qFI;
import X.C1546850qFM;
import android.webkit.WebView;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.ies.bullet.core.BulletRLContext;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import com.bytedance.salamander.anniex.SLContainerTiming;
import com.lynx.tasm.LynxView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class ALambdaS37S1100100_31 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S1100100_31 aLambdaS37S1100100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS37S1100100_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        c1546810qFILJJL.LIZJ(Long.valueOf(aLambdaS37S1100100_31.j2), "prepare_component_end");
        MonitorManager.LIZIZ(aLambdaS37S1100100_31.s0, MonitorManager.LIZJ).LIZJ(Long.valueOf(c1546810qFILJJL.LJ("prepare_component_start", "prepare_component_end")), "create_lynxview");
        ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
        String str2 = aLambdaS37S1100100_31.s0;
        long j = aLambdaS37S1100100_31.j2;
        LynxView lynxView = (LynxView) aLambdaS37S1100100_31.l1;
        containerStandardMonitorWrapper.collect(str2, "prepare_component_end", Long.valueOf(j));
        ContainerStandardMonitorWrapper.LIZIZ(str2, lynxView, "lynx");
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str3 = aLambdaS37S1100100_31.s0;
        LynxView lynxView2 = (LynxView) aLambdaS37S1100100_31.l1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZJ(lynxView2, str3);
        SLMonitorCompat.LIZLLL(aLambdaS37S1100100_31.s0, SLContainerTiming.PrepareEngineEnd, aLambdaS37S1100100_31.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S1100100_31 aLambdaS37S1100100_31) throws JSONException, InterruptedException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS37S1100100_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        c1546810qFILJJL.LIZJ(Long.valueOf(aLambdaS37S1100100_31.j2), "prepare_template_end");
        ContainerStandardMonitorWrapper.INSTANCE.collect(aLambdaS37S1100100_31.s0, "prepare_template_end", Long.valueOf(aLambdaS37S1100100_31.j2));
        C1546850qFM c1546850qFM = (C1546850qFM) ((LinkedHashMap) MonitorManager.LJIIJ).get(aLambdaS37S1100100_31.s0);
        if (c1546850qFM != null) {
            c1546850qFM.LJ = "load_template_end";
        }
        MonitorManager.LJJJLZIJ(aLambdaS37S1100100_31.s0).setResFrom(((BulletRLContext) aLambdaS37S1100100_31.l1).LIZ);
        MonitorManager.LIZIZ(aLambdaS37S1100100_31.s0, MonitorManager.LIZJ).LIZJ(Long.valueOf(c1546810qFILJJL.LJ("prepare_template_start", "prepare_template_end")), "download_template");
        BulletRLContext bulletRLContextLJJJLZIJ = MonitorManager.LJJJLZIJ(aLambdaS37S1100100_31.s0);
        String str2 = aLambdaS37S1100100_31.s0;
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        long j = bulletRLContextLJJJLZIJ.LIZJ;
        String str3 = bulletRLContextLJJJLZIJ.LIZ;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LJ(j, str2, str3);
        SLMonitorCompat.LIZLLL(aLambdaS37S1100100_31.s0, SLContainerTiming.PrepareTemplateEnd, aLambdaS37S1100100_31.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS37S1100100_31 aLambdaS37S1100100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        Map<String, C1546810qFI> map = MonitorManager.LIZIZ;
        String str = aLambdaS37S1100100_31.s0;
        monitorManager.getClass();
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(str, map);
        c1546810qFILJJL.LIZJ(Long.valueOf(aLambdaS37S1100100_31.j2), "prepare_component_end");
        MonitorManager.LIZIZ(aLambdaS37S1100100_31.s0, MonitorManager.LIZJ).LIZJ(Long.valueOf(c1546810qFILJJL.LJ("prepare_component_start", "prepare_component_end")), "create_webview");
        ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
        String str2 = aLambdaS37S1100100_31.s0;
        long j = aLambdaS37S1100100_31.j2;
        WebView webView = (WebView) aLambdaS37S1100100_31.l1;
        containerStandardMonitorWrapper.collect(str2, "prepare_component_end", Long.valueOf(j));
        ContainerStandardMonitorWrapper.LIZIZ(str2, webView, "web");
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str3 = aLambdaS37S1100100_31.s0;
        WebView webView2 = (WebView) aLambdaS37S1100100_31.l1;
        sLMonitorCompat.getClass();
        SLMonitorCompat.LJFF(webView2, str3);
        SLMonitorCompat.LIZLLL(aLambdaS37S1100100_31.s0, SLContainerTiming.PrepareEngineEnd, aLambdaS37S1100100_31.j2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S1100100_31(String str, long j, BulletRLContext bulletRLContext, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = bulletRLContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S1100100_31(String str, long j, WebView webView, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = webView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S1100100_31(String str, long j, LynxView lynxView, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = lynxView;
    }
}
