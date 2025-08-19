package com.ss.android.ugc.aweme.account.network.ttaccount;

import X.AbstractC802490VTg;
import X.C0VP8;
import X.C0VRZ;
import X.C0VTA;
import X.C410001br;
import X.C800460VLl;
import X.InterfaceC802540VTl;
import X.InterfaceC802560VTn;
import X.InterfaceC803320VWl;
import X.InterfaceC803840VYl;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.TTAccountConfig;
import com.ss.android.common.applog.AppLog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.monitor.AccountMonitorManager;
import com.ss.android.ugc.aweme.account.utils.AccountSDKExternalDependUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class TTAccountConfigImpl implements TTAccountConfig {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(314));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((TTAccountConfigImpl$mMonitor$2) new Function0<C410001br>() { // from class: com.ss.android.ugc.aweme.account.network.ttaccount.TTAccountConfigImpl$mMonitor$2
        /* JADX WARN: Type inference failed for: r0v0, types: [X.01br] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C410001br invoke() {
            return new InterfaceC802540VTl() { // from class: X.01br
                @Override // X.InterfaceC802540VTl
                public final void LIZ(long j, String str) {
                    AppLog.setSessionKey(str);
                }

                @Override // X.InterfaceC802540VTl
                public void onEvent(String str, JSONObject jSONObject) {
                    Float f;
                    Map<String, Float> mapLIZ = ((C01QU) AccountMonitorManager.AccountMonitorSettings.LIZIZ.getValue()).LIZ();
                    if (mapLIZ != null && (f = mapLIZ.get(str)) != null) {
                        f.floatValue();
                        if (f.floatValue() < 1.0f) {
                            if (f.floatValue() > 0.0f) {
                                String deviceId = DeviceRegisterManager.getDeviceId();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("setting contain eventName=");
                                sb.append(str);
                                sb.append(", hash=");
                                sb.append(deviceId.hashCode() % 1000);
                                sb.append(", hit=");
                                float f2 = 1000;
                                sb.append(f.floatValue() * f2);
                                CrashlyticsWrapper.log("AccountMonitorManager", StringBuilderCache.release(sb));
                                if (deviceId.hashCode() % 1000 >= f.floatValue() * f2) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.account.network.ttaccount.TTAccountConfigImpl", "com.ss.android.ugc.aweme.account.network.ttaccount.TTAccountConfigImpl$mMonitor$2$1", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                }
            };
        }
    });

    @Override // com.ss.android.TTAccountConfig
    public final void LJ() {
    }

    @Override // com.ss.android.TTAccountConfig
    public final void isLocalTest() {
    }

    @Override // com.ss.android.TTAccountConfig
    public final InterfaceC802560VTn LIZJ() {
        return new InterfaceC802560VTn() { // from class: X.0VTe
            @Override // X.InterfaceC802560VTn
            public final void init() {
            }
        };
    }

    @Override // com.ss.android.TTAccountConfig
    public final C0VP8 LJFF() {
        return AccountSDKExternalDependUtil.LIZ;
    }

    @Override // com.ss.android.TTAccountConfig
    public final InterfaceC803840VYl getLogger() {
        return new InterfaceC803840VYl() { // from class: X.08EF
            @Override // X.InterfaceC803840VYl
            public final void d(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                CrashlyticsWrapper.log(3, tag, msg);
            }

            @Override // X.InterfaceC803840VYl
            public final void i(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                CrashlyticsWrapper.log(4, tag, msg);
            }

            @Override // X.InterfaceC803840VYl
            public final void v(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                CrashlyticsWrapper.log(2, tag, msg);
            }

            @Override // X.InterfaceC803840VYl
            public final void e(String tag, String msg, Throwable th) {
                String strRelease;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(msg);
                if (th != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('\n');
                    sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = "";
                }
                sb.append(strRelease);
                CrashlyticsWrapper.log(6, tag, StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC803840VYl
            public final void w(String tag, String msg, Throwable th) {
                String strRelease;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(msg);
                if (th != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('\n');
                    sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = "";
                }
                sb.append(strRelease);
                CrashlyticsWrapper.log(5, tag, StringBuilderCache.release(sb));
            }
        };
    }

    @Override // com.ss.android.TTAccountConfig
    public final String host() {
        return "aweme.snssdk.com";
    }

    @Override // com.ss.android.TTAccountConfig
    public final InterfaceC803320VWl LIZIZ() {
        return new AbstractC802490VTg() { // from class: X.0VTf
            @Override // X.InterfaceC803320VWl
            public final void LIZIZ() {
            }
        };
    }

    @Override // com.ss.android.TTAccountConfig
    public final Context getApplicationContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.ss.android.TTAccountConfig
    public final C0VRZ LIZ() {
        return (C0VTA) this.LIZ.getValue();
    }

    @Override // com.ss.android.TTAccountConfig
    public final boolean LIZLLL() {
        C800460VLl.LJ().LJIILIIL();
        return true;
    }

    @Override // com.ss.android.TTAccountConfig
    public final InterfaceC802540VTl getMonitor() {
        return (C410001br) this.LIZIZ.getValue();
    }
}
