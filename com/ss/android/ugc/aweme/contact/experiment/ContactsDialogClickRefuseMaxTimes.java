package com.ss.android.ugc.aweme.contact.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("contacts_alert_click_refuse_max_times")
/* loaded from: classes33.dex */
public final class ContactsDialogClickRefuseMaxTimes {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(165));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
