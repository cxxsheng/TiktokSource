package com.ss.android.ugc.aweme.socialrelation.settings;

import X.C192221101w;
import X.C192222101x;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("social_relation_data_config")
/* loaded from: classes33.dex */
public final class SocialRelationDataSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(717));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS336S0000000_38.get$arr$(716));

    public static boolean LIZ(String str) {
        C192221101w c192221101w;
        Map<String, C192221101w> mapLIZ = ((C192222101x) LIZ.getValue()).LIZ();
        if (mapLIZ != null && (c192221101w = mapLIZ.get("mate_state")) != null) {
            return c192221101w.LIZ(str);
        }
        return false;
    }
}
