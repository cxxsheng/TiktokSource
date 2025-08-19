package com.bytedance.bdp.service.plug.log.alog;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BdpLogServiceImpl implements BdpLogService {
    public static final /* synthetic */ int d = 0;
    public boolean a = true;
    public final Lazy b = LazyKt__LazyJVMKt.lazy((BdpLogServiceImpl$isMultiInstance$2) new Function0<Boolean>() { // from class: com.bytedance.bdp.service.plug.log.alog.BdpLogServiceImpl$isMultiInstance$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_alog_config");
            if (settingJson != null) {
                return Boolean.valueOf(settingJson.optBoolean("multiple_instance", false));
            }
            return Boolean.FALSE;
        }
    });
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(250));

    @Override // com.bytedance.bdp.serviceapi.defaults.log.BdpLogService
    public final long getALogSimpleWriteFuncAddr() {
        return ALog.getALogSimpleWriteFuncAddr();
    }

    public final ALog.LogInstance LIZ() {
        return (ALog.LogInstance) this.c.getValue();
    }

    public final boolean LIZIZ() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.log.BdpLogService
    public final void flush() {
        if (this.a) {
            if (LIZIZ() && LIZ() != null) {
                ALog.LogInstance logInstanceLIZ = LIZ();
                if (logInstanceLIZ != null) {
                    logInstanceLIZ.LIZ.LIZ();
                    return;
                }
                return;
            }
            ALog.asyncFlush();
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.log.BdpLogService
    public final void isEnabled(boolean z) {
        this.a = z;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.log.BdpLogService
    public final List<String> getALogFiles(long j) {
        List<String> listLIZ;
        long j2 = 1000;
        long j3 = j / j2;
        long jCurrentTimeMillis = System.currentTimeMillis() / j2;
        if (LIZIZ() && LIZ() != null) {
            ALog.LogInstance logInstanceLIZ = LIZ();
            if (logInstanceLIZ == null || (listLIZ = logInstanceLIZ.LIZ(j3, jCurrentTimeMillis)) == null) {
                return new ArrayList();
            }
            return listLIZ;
        }
        List<String> aLogFiles = ALog.getALogFiles(j3, jCurrentTimeMillis);
        Intrinsics.checkNotNullExpressionValue(aLogFiles, "{\n            ALog.getAL…, endTimeSecon)\n        }");
        return aLogFiles;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.log.BdpLogService
    public final void d(String str, String str2) {
        if (this.a) {
            if (LIZIZ() && LIZ() != null) {
                ALog.LogInstance logInstanceLIZ = LIZ();
                if (logInstanceLIZ != null) {
                    logInstanceLIZ.d(str, str2);
                    return;
                }
                return;
            }
            ALog.d(str, str2);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.log.BdpLogService
    public final void e(String str, String str2) {
        if (this.a) {
            if (LIZIZ() && LIZ() != null) {
                ALog.LogInstance logInstanceLIZ = LIZ();
                if (logInstanceLIZ != null) {
                    logInstanceLIZ.e(str, str2);
                    return;
                }
                return;
            }
            ALog.e(str, str2);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.log.BdpLogService
    public final void i(String str, String str2) {
        if (this.a) {
            if (LIZIZ() && LIZ() != null) {
                ALog.LogInstance logInstanceLIZ = LIZ();
                if (logInstanceLIZ != null) {
                    logInstanceLIZ.i(str, str2);
                    return;
                }
                return;
            }
            ALog.i(str, str2);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.log.BdpLogService
    public final void w(String str, String str2) {
        if (this.a) {
            if (LIZIZ() && LIZ() != null) {
                ALog.LogInstance logInstanceLIZ = LIZ();
                if (logInstanceLIZ != null) {
                    logInstanceLIZ.w(str, str2);
                    return;
                }
                return;
            }
            ALog.w(str, str2);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.log.BdpLogService
    public final void writeAsyncLog(int i, String str, String str2, long j, long j2) {
        if (!this.a) {
            return;
        }
        int i2 = 3;
        if (i != 3) {
            i2 = 4;
            if (i != 4) {
                i2 = 5;
                if (i != 5) {
                    i2 = 6;
                    if (i != 6) {
                        i2 = 2;
                    }
                }
            }
        }
        if (LIZIZ() && LIZ() != null) {
            ALog.LogInstance logInstanceLIZ = LIZ();
            if (logInstanceLIZ != null && logInstanceLIZ.LIZ != null) {
                logInstanceLIZ.LIZ.LJIJ(ALog.level2AlogCoreLevel(i2), str, j, str2, j2);
                return;
            }
            return;
        }
        if (!ALog.checkPrioAndTag(i2, str)) {
            return;
        }
        ALog.writeAsyncLog(i2, str, str2, j, j2);
    }
}
