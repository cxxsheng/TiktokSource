package com.ss.android.ugc.aweme.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("source_hybrid_container_tag_enable")
/* loaded from: classes.dex */
public final class SourceHybridContainerTagSettings {
    public static final SourceHybridContainerTagSettings INSTANCE = new SourceHybridContainerTagSettings();

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final boolean get() {
        try {
            return SettingsManager.getInstance().getBooleanValue("source_hybrid_container_tag_enable", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.sou5", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
