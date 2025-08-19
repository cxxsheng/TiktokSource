package com.ss.android.ugc.aweme.contact.experiment;

import X.C20958082v;
import X.C959070axK;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("hot_feed_contact_card_insert_config")
/* loaded from: classes33.dex */
public final class HotFeedContactCardInsertConfigSettings {
    public static final C959070axK LIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final Object LIZIZ;
    public static final Lazy LIZJ;

    static {
        C959070axK c959070axK = new C959070axK(2, 2);
        LIZ = c959070axK;
        LIZIZ = new C20958082v().LIZ(c959070axK);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(171));
    }
}
