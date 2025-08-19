package com.ss.android.ugc.aweme.mute.api;

import X.C2003907mM;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("audio_focus_manage_bugfix_switch_settings")
/* loaded from: classes45.dex */
public final class AudioFocusManageBugfixSwitchSettings {

    @Group(isDefault = true)
    public static final C2003907mM LIZ = new C2003907mM(null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(772));

    public static List LIZ() {
        C2003907mM c2003907mM = (C2003907mM) LIZIZ.getValue();
        if (c2003907mM != null) {
            return c2003907mM.LIZ();
        }
        return null;
    }
}
