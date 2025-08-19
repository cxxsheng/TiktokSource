package com.ss.android.ugc.aweme.basic.gecko.experiment;

import X.C1000970c2u;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("nearby_gecko_channel_config")
/* loaded from: classes17.dex */
public final class NearbyGeckoChannelConfig {

    @Group(isDefault = true, value = "默认值")
    public static final C1000970c2u LIZ;
    public static final Lazy LIZIZ;

    static {
        C1000970c2u c1000970c2u = new C1000970c2u(false, null);
        c1000970c2u.LIZLLL();
        c1000970c2u.LIZJ(CollectionsKt__CollectionsKt.arrayListOf("nearby_diamond", "nearby_dual"));
        LIZ = c1000970c2u;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(203));
    }

    public static boolean LIZ(String channel) {
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Lazy lazy = LIZIZ;
        if (!((C1000970c2u) lazy.getValue()).LIZIZ() || (listLIZ = ((C1000970c2u) lazy.getValue()).LIZ()) == null || !listLIZ.contains(channel)) {
            return false;
        }
        return true;
    }
}
