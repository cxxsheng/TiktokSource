package com.ss.android.ugc.aweme.lego.common;

import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.component.RuntimeStateLogger;

/* loaded from: classes21.dex */
public final class BootStateMachine {
    public static final BootStateMachine INSTANCE = new BootStateMachine();
    public static BootState bootState = BootState.COLD_BOOT_BEGIN;

    public final BootState getBootState$lego_release() {
        return bootState;
    }

    public final void bootReset$lego_release() {
        if (bootState != BootState.COLD_BOOT_BEGIN) {
            bootState = BootState.HOT_BOOT_BEGIN;
        }
    }

    public final boolean isBootFinish$lego_release() {
        if (bootState != BootState.COLD_BOOT_END && bootState != BootState.HOT_BOOT_END) {
            return false;
        }
        return true;
    }

    public final boolean isColdBoot() {
        if (bootState != BootState.COLD_BOOT_BEGIN && bootState != BootState.COLD_BOOT_END) {
            return false;
        }
        return true;
    }

    public final void bootFinish$lego_release() {
        if (bootState == BootState.COLD_BOOT_BEGIN) {
            bootState = BootState.COLD_BOOT_END;
            RuntimeStateLogger runtimeStateLogger = Lego.INSTANCE.getRuntimeStateLogger();
            if (runtimeStateLogger != null) {
                runtimeStateLogger.log(RuntimeState.COLD_BOOT_END);
            }
            MainHandler mainHandler = MainHandler.INSTANCE;
            LegoHandler.sendMsg$default(mainHandler, 1207, 1000L, false, 4, null);
            LegoHandler.sendMsg$default(mainHandler, 1208, 5000L, false, 4, null);
        }
        if (bootState == BootState.HOT_BOOT_BEGIN) {
            bootState = BootState.HOT_BOOT_END;
        }
    }
}
