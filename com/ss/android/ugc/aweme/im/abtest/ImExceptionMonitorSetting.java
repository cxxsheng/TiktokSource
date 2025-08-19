package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_exception_monitor_setting")
/* loaded from: classes37.dex */
public final class ImExceptionMonitorSetting {

    @Group(isDefault = true, value = "默认")
    public static final MonitorConfig LIZ = new MonitorConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(345));

    public static ImMsgStateConfig LIZ() {
        ImMsgStateConfig imMsgStateConfig = LIZJ().getImMsgStateConfig();
        if (imMsgStateConfig == null) {
            return new ImMsgStateConfig();
        }
        return imMsgStateConfig;
    }

    public static ImNetStateConfig LIZIZ() {
        ImNetStateConfig imNetStateConfig = LIZJ().getImNetStateConfig();
        if (imNetStateConfig == null) {
            return new ImNetStateConfig();
        }
        return imNetStateConfig;
    }

    public static MonitorConfig LIZJ() {
        return (MonitorConfig) LIZIZ.getValue();
    }

    public static boolean LIZLLL() {
        if (ImExceptionMonitorExp.LIZ() && LIZJ().getEnable() > 0) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        if (ImExceptionMonitorExp.LIZ() && (LIZJ().getEnable() & 8) == 8) {
            return true;
        }
        return false;
    }

    public static boolean LJFF() {
        if (ImExceptionMonitorExp.LIZ() && (LIZJ().getEnable() & 16) == 16) {
            return true;
        }
        return false;
    }
}
