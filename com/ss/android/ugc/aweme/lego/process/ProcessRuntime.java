package com.ss.android.ugc.aweme.lego.process;

import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ProcessRuntime {
    public static final ProcessRuntime INSTANCE = new ProcessRuntime();
    public static int curProcess = 134217728;
    public static boolean unexpectedProcess;

    public final int currentProcess() {
        return curProcess;
    }

    public final int getCurProcess$lego_release() {
        return curProcess;
    }

    public final boolean getUnexpectedProcess$lego_release() {
        return unexpectedProcess;
    }

    public final void setCurProcess$lego_release(int i) {
        curProcess = i;
    }

    public final void setUnexpectedProcess$lego_release(boolean z) {
        unexpectedProcess = z;
    }

    public final boolean checkProcess(int i) {
        int i2 = curProcess;
        if (134217728 == i2) {
            if (!Lego.INSTANCE.isDebug()) {
                return false;
            }
            throw new RuntimeException("Lego 未初始化");
        }
        if (i2 != i) {
            return false;
        }
        return true;
    }

    public final boolean checkProcessMulti(int i) {
        int i2 = curProcess;
        if (134217728 == i2) {
            if (!Lego.INSTANCE.isDebug()) {
                return false;
            }
            throw new RuntimeException("Lego 未初始化");
        }
        if (i2 != (i & i2)) {
            return false;
        }
        return true;
    }

    public final boolean checkProcess$lego_release(LegoComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        int i = curProcess;
        if (134217728 == i) {
            if (!Lego.INSTANCE.isDebug()) {
                return false;
            }
            throw new RuntimeException("Lego 未初始化");
        }
        if (i != (component.targetProcess() & i)) {
            return false;
        }
        return true;
    }
}
