package com.ss.android.ugc.aweme.analysis;

import X.InterfaceC588202Az;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.experiment.QPerformanceOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LogOnLogListener implements InterfaceC588202Az {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LogOnLogListener$isEnableOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.analysis.LogOnLogListener$isEnableOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_alog_print_console", 31744, false));
        }
    });

    @Override // X.InterfaceC588202Az
    public final /* synthetic */ void LIZ() {
    }

    @Override // X.InterfaceC588202Az
    public final void LIZIZ(String str, Throwable th) {
    }

    @Override // X.InterfaceC588202Az
    public final void LIZJ(String str, String str2, Exception exc) {
    }

    @Override // X.InterfaceC588202Az
    public final void LIZLLL(int i, String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC588202Az
    public final /* synthetic */ void LJ() {
    }

    @Override // X.InterfaceC588202Az
    public final String getLogTag() {
        return "system_log";
    }

    @Override // X.InterfaceC588202Az
    public final /* synthetic */ void init() {
    }

    @Override // X.InterfaceC588202Az
    public final boolean isEnable() {
        if (QPerformanceOptAB.LIZ()) {
            return ((Boolean) this.LIZ.getValue()).booleanValue();
        }
        return ABManager.getInstance().getBooleanValue(true, "enable_alog_print_console", 31744, false);
    }
}
