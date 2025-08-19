package com.ss.android.ugc.aweme.publish.settingsmanager.monitor;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;

/* loaded from: classes11.dex */
public abstract class SettingUseDataMonitor {
    public final TransmitHandler LIZ;
    public final Function0<Unit> LIZIZ;
    public volatile Boolean LIZJ;

    public abstract Pair<Boolean, String> LIZ();

    public abstract boolean LIZIZ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SettingUseMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SettingUseMode[] $VALUES;
        public static final SettingUseMode CLOSE;
        public static final SettingUseMode OPEN_BY_DEFAULT;
        public static final SettingUseMode OPEN_BY_USER;
        public static final SettingUseMode UNKNOWN;
        public static final SettingUseMode UN_INIT;
        public final String uniqueName;

        public static EnumEntries<SettingUseMode> getEntries() {
            return $ENTRIES;
        }

        public final String getUniqueName() {
            return this.uniqueName;
        }

        public static SettingUseMode[] values() {
            return (SettingUseMode[]) $VALUES.clone();
        }

        static {
            SettingUseMode settingUseMode = new SettingUseMode("UNKNOWN", 0, "unknown");
            UNKNOWN = settingUseMode;
            SettingUseMode settingUseMode2 = new SettingUseMode("UN_INIT", 1, "un_init");
            UN_INIT = settingUseMode2;
            SettingUseMode settingUseMode3 = new SettingUseMode("CLOSE", 2, "none");
            CLOSE = settingUseMode3;
            SettingUseMode settingUseMode4 = new SettingUseMode("OPEN_BY_USER", 3, "open_by_user");
            OPEN_BY_USER = settingUseMode4;
            SettingUseMode settingUseMode5 = new SettingUseMode("OPEN_BY_DEFAULT", 4, "open_by_default");
            OPEN_BY_DEFAULT = settingUseMode5;
            SettingUseMode[] settingUseModeArr = {settingUseMode, settingUseMode2, settingUseMode3, settingUseMode4, settingUseMode5};
            $VALUES = settingUseModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(settingUseModeArr);
        }

        public static SettingUseMode valueOf(String str) {
            return (SettingUseMode) Enum.valueOf(SettingUseMode.class, str);
        }

        public SettingUseMode(String str, int i, String str2) {
            this.uniqueName = str2;
        }
    }

    public SettingUseDataMonitor() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SettingUseDataMonitor_<init>_handler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new ALambdaS849S0100000_18(this, 33);
    }
}
