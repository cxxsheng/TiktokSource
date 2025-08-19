package com.ss.android.ugc.aweme.contact.experiment;

import X.C20958082v;
import X.C960760b03;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("feed_contact_permission_card_exit_frequency_config")
/* loaded from: classes33.dex */
public final class FeedContactPermissionCardExitFrequencyConfigSettings {
    public static final C960760b03 LIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final Object LIZIZ;
    public static final Lazy LIZJ;

    static {
        C960760b03 c960760b03 = new C960760b03(2, 30L, 3, 14L);
        LIZ = c960760b03;
        LIZIZ = new C20958082v().LIZ(c960760b03);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(168));
    }
}
