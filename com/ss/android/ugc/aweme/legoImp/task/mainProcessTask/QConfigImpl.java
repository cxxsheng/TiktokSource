package com.ss.android.ugc.aweme.legoImp.task.mainProcessTask;

import X.C331901Ak;
import X.C385001Uv;
import X.InterfaceC1672800tWV;
import X.InterfaceC816060Vt3;
import android.os.Handler;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.cloudcontrol.QVsyncFrameMinLimitAB;
import com.ss.android.ugc.aweme.degrade.experiment.FeedHighPerfModeExp;
import com.ss.android.ugc.aweme.experiment.AsyncQueryCacheThreadSafeOpt;
import com.ss.android.ugc.aweme.experiment.QContextLifecycleLeakFix;
import com.ss.android.ugc.aweme.experiment.QLiveDataMemLeakFix;
import com.ss.android.ugc.aweme.kiwi.extension.QConfig;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class QConfigImpl implements QConfig {
    public static volatile QConfigImpl LIZ;

    public static QConfigImpl LJIIJJI() {
        if (LIZ == null) {
            synchronized (QConfigImpl.class) {
                if (LIZ == null) {
                    LIZ = new QConfigImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
    public final Handler LIZIZ() {
        return LegoExecutor.INSTANCE.getUIResource();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
    public final boolean LIZJ() {
        boolean z = C331901Ak.LIZ;
        return C331901Ak.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
    public final InterfaceC1672800tWV LJFF() {
        return new InterfaceC1672800tWV() { // from class: X.0jG6
            @Override // X.InterfaceC1672800tWV
            public final void openMonitor() {
            }

            @Override // X.InterfaceC1672800tWV
            public final int LIZ() {
                int i = C352801Il.LIZ;
                return C352801Il.LIZ;
            }

            @Override // X.InterfaceC1672800tWV
            public final int LIZIZ() {
                return C352801Il.LIZ * 50;
            }

            @Override // X.InterfaceC1672800tWV
            public final void LIZJ(C1278240jG7 params) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.LJ) {
                    StackTraceElement[] stackTraceElementArr = params.LIZLLL;
                    if (stackTraceElementArr != null) {
                        Ensure.ensureNotReachHere(new Throwable(C1278270jGA.LIZIZ(stackTraceElementArr)), "lego-error");
                        return;
                    }
                    return;
                }
                StackTraceElement[] stackTraceElementArr2 = params.LIZLLL;
                if (stackTraceElementArr2 == null) {
                    return;
                }
                EventBody eventBodyWrapBlock = EventBody.wrapBlock(C1278270jGA.LIZIZ(stackTraceElementArr2));
                eventBodyWrapBlock.addFilter("lego", "true");
                eventBodyWrapBlock.put("log_type", "jankData");
                eventBodyWrapBlock.addCustom("start time ", String.valueOf(params.LIZIZ));
                eventBodyWrapBlock.addCustom("isPoor", String.valueOf(C464000I1j.LIZIZ()));
                long j = params.LIZJ;
                long j2 = params.LIZIZ;
                if (j - j2 <= 0) {
                    return;
                }
                eventBodyWrapBlock.put("block_duration", Long.valueOf(j - j2));
                EventUploadQueue.enqueue(eventBodyWrapBlock);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
    public final InterfaceC816060Vt3 LJI() {
        return new InterfaceC816060Vt3() { // from class: X.01RP
            @Override // X.InterfaceC816060Vt3
            public final int LIZ() {
                return ((Number) FeedHighPerfModeExp.LJ.getValue()).intValue();
            }

            @Override // X.InterfaceC816060Vt3
            public final Set<String> LIZIZ() {
                return (Set) FeedHighPerfModeExp.LJFF.getValue();
            }

            @Override // X.InterfaceC816060Vt3
            public final Set<String> LIZJ() {
                return (Set) FeedHighPerfModeExp.LJI.getValue();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
    public final String channel() {
        return AppContextManager.INSTANCE.getChannel();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
    public final int LJIIIIZZ() {
        Lazy lazy = QVsyncFrameMinLimitAB.LIZ;
        return ((Number) QVsyncFrameMinLimitAB.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
    public final boolean LJIIIZ() {
        Lazy lazy = QLiveDataMemLeakFix.LIZ;
        return ((Boolean) QLiveDataMemLeakFix.LIZIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
    public final boolean LJIIJ() {
        Lazy lazy = AsyncQueryCacheThreadSafeOpt.LIZ;
        return ((Boolean) AsyncQueryCacheThreadSafeOpt.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
    public final boolean LIZ() {
        return C385001Uv.LJ("ab_repo_cold_boot").LIZ("fix_quick_module_view_add_error", "com/ss/android/ugc/aweme/settings/QuickFixModuleViewAddErrorSettings", "default", false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
    public final boolean LIZLLL() {
        if (((Number) QContextLifecycleLeakFix.LIZ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
    public final boolean LJII() {
        return C385001Uv.LJ("ab_repo_cold_boot").LIZ("quick_insight_enabled", "com/ss/android/ugc/aweme/settings/QuickInsightEnabledSettings", "default", false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.extension.QConfig
    public final void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.e("QuickUploadLog", msg);
    }
}
