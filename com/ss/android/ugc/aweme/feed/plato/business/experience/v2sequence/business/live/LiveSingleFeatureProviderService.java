package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.live;

import X.AbstractC8145030a;
import X.C037E;
import X.C1015990cR8;
import X.C1IO0;
import X.C1IO1;
import X.C1IO2;
import X.C1IO3;
import X.C1IO4;
import X.C1IO5;
import X.C1IO6;
import X.C1IO7;
import X.C1IO8;
import X.C1IO9;
import X.C1IOA;
import X.C1IOB;
import X.C1IOC;
import X.C1IOD;
import X.C1IOE;
import X.C1IOF;
import android.util.DisplayMetrics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartFeature;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class LiveSingleFeatureProviderService implements GlobalFeatureProviderService {
    public static volatile LiveSingleFeatureProviderService LIZIZ;

    public static LiveSingleFeatureProviderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (LiveSingleFeatureProviderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LiveSingleFeatureProviderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService
    public final Map<String, AbstractC8145030a> LIZ() {
        C1IO6 c1io6 = new AbstractC8145030a() { // from class: X.1IO6
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "is_free_flow";
            }

            @Override // X.AbstractC8145030a
            public final void LJIIIZ(C030M context) {
                String str;
                Intrinsics.checkNotNullParameter(context, "context");
                boolean zIsFreeFlow = LiveHostOuterService.LJ().isFreeFlow();
                C886603Rt<Value> c886603Rt = this.a;
                if (zIsFreeFlow) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                c886603Rt.LIZ(str);
            }
        };
        c1io6.getClass();
        C1IOA c1ioa = new C1IO3() { // from class: X.1IOA
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "gpu_rate";
            }
        };
        c1ioa.getClass();
        C1015990cR8 c1015990cR8 = new AbstractC8145030a() { // from class: X.0cR8
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "screen_size";
            }

            @Override // X.AbstractC8145030a
            public final void LJIIIZ(C030M context) {
                double dSqrt;
                Intrinsics.checkNotNullParameter(context, "context");
                C886603Rt<Value> c886603Rt = this.a;
                try {
                    DisplayMetrics displayMetrics = AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics();
                    double d = displayMetrics.widthPixels / displayMetrics.xdpi;
                    double d2 = displayMetrics.heightPixels / displayMetrics.ydpi;
                    dSqrt = Math.sqrt((d * d) + (d2 * d2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.l.LiveSingleFeatureUtil", "getScreenSizeInch", "java/lang/Exception", ProfileManager.VERSION);
                    dSqrt = 0.0d;
                }
                c886603Rt.LIZ(String.valueOf(dSqrt));
            }
        };
        c1015990cR8.getClass();
        C037E c037e = new AbstractC8145030a() { // from class: X.037E
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "os_platform";
            }

            @Override // X.AbstractC8145030a
            public final void LJIIIZ(C030M context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a.LIZ("android");
            }
        };
        c037e.getClass();
        C1IOF c1iof = new C1IO3() { // from class: X.1IOF
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "ui_fps";
            }
        };
        c1iof.getClass();
        C1IO5 c1io5 = C1IO5.c;
        c1io5.getClass();
        C1IO7 c1io7 = new C1IO3() { // from class: X.1IO7
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "app_launch_score";
            }
        };
        c1io7.getClass();
        C1IO9 c1io9 = new C1IO3() { // from class: X.1IO9
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "cur_volume";
            }
        };
        c1io9.getClass();
        C1IO0 c1io0 = new C1IO3() { // from class: X.1IO0
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "font_category";
            }

            @Override // X.C1IO3, X.AbstractC8145030a
            public final void LJIIIZ(C030M context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C886603Rt<Value> c886603Rt = this.a;
                Map<String, C1IJ0> map = C1IJ0.LJFF;
                c886603Rt.LIZ(C20123113hi.LIZ(AppContextManager.INSTANCE.getApplicationContext()));
            }
        };
        c1io0.getClass();
        C1IO1 c1io1 = new C1IO3() { // from class: X.1IO1
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "is_low_power_mode";
            }

            @Override // X.C1IO3, X.AbstractC8145030a
            public final void LJIIIZ(C030M context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a.LIZ(String.valueOf(C2371431Hla.LIZIZ(AppContextManager.INSTANCE.getApplicationContext())));
            }
        };
        c1io1.getClass();
        C1IOB c1iob = new C1IO3() { // from class: X.1IOB
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "is_wifi";
            }
        };
        c1iob.getClass();
        C1IO4 c1io4 = new AbstractC8145030a() { // from class: X.1IO4
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "battery_pct";
            }

            @Override // X.AbstractC8145030a
            public final void LJIIIZ(C030M context) throws NumberFormatException {
                float f;
                Intrinsics.checkNotNullParameter(context, "context");
                ISmartFeature.Companion.getClass();
                String feature = C13M6.LIZ().getFeature("battery_pct");
                if (feature != null) {
                    f = Float.parseFloat(feature);
                } else {
                    f = 0.0f;
                }
                this.a.LIZ(String.valueOf(f / 100.0f));
            }
        };
        c1io4.getClass();
        C1IO8 c1io8 = new C1IO3() { // from class: X.1IO8
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "battery_temperature";
            }
        };
        c1io8.getClass();
        C1IOE c1ioe = new C1IO3() { // from class: X.1IOE
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "thermal_status";
            }
        };
        c1ioe.getClass();
        C1IOC c1ioc = new C1IO3() { // from class: X.1IOC
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "memory_usage_rate";
            }
        };
        c1ioc.getClass();
        C1IO2 c1io2 = new C1IO3() { // from class: X.1IO2
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "cpu_rate";
            }
        };
        c1io2.getClass();
        C1IOD c1iod = new C1IO3() { // from class: X.1IOD
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "net_quality_lv";
            }
        };
        c1iod.getClass();
        return MapsKt__MapsKt.mapOf(TuplesKt.to("is_free_flow", c1io6), TuplesKt.to("gpu_rate", c1ioa), TuplesKt.to("screen_size", c1015990cR8), TuplesKt.to("os_platform", c037e), TuplesKt.to("ui_fps", c1iof), TuplesKt.to(C1IO5.d, c1io5), TuplesKt.to("app_launch_score", c1io7), TuplesKt.to("cur_volume", c1io9), TuplesKt.to("font_category", c1io0), TuplesKt.to("is_low_power_mode", c1io1), TuplesKt.to("is_wifi", c1iob), TuplesKt.to("battery_pct", c1io4), TuplesKt.to("battery_temperature", c1io8), TuplesKt.to("thermal_status", c1ioe), TuplesKt.to("memory_usage_rate", c1ioc), TuplesKt.to("cpu_rate", c1io2), TuplesKt.to("net_quality_lv", c1iod));
    }
}
