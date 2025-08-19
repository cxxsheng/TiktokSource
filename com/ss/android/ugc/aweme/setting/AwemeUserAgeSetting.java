package com.ss.android.ugc.aweme.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@SettingsKey("ies_aweme_user_age")
/* loaded from: classes.dex */
public final class AwemeUserAgeSetting {
    public static final AwemeUserAgeSetting INSTANCE = new AwemeUserAgeSetting();

    @Group(isDefault = true)
    public static final String DEFAULT = "2";

    public final String getDEFAULT() {
        return DEFAULT;
    }

    public final String age() {
        try {
            String stringValue = SettingsManager.getInstance().getStringValue("ies_aweme_user_age", "2");
            Intrinsics.checkNotNull(stringValue);
            return stringValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.awe117", "age", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }

    public final int getValue() {
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(age());
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 2;
    }
}
