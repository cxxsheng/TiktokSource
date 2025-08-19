package com.ss.android.ugc.aweme.profile.experiment;

import X.C19298810Vj;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("privacy_settings_toast")
/* loaded from: classes33.dex */
public final class BlockItSeeMeTextExperiment {

    @Group(isDefault = true, value = "默认")
    public static final C19298810Vj LIZ = C19298810Vj.LJ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(516));

    public static C19298810Vj LIZ() {
        return (C19298810Vj) LIZIZ.getValue();
    }
}
