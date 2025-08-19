package com.ss.android.ugc.aweme.privacy.exp;

import X.C781802uj;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("close_recommend_config")
/* loaded from: classes12.dex */
public final class CloseRecommendPageSettings {

    @Group
    public static final C781802uj LIZ = new C781802uj(null, null, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS297S0000000_1.get$arr$(783));

    public static String LIZIZ() {
        return LIZ(((C781802uj) LIZIZ.getValue()).LIZLLL(), "推荐可能认识的人给我");
    }

    public static String LIZ(String str, String str2) {
        if (str == null || str.length() == 0) {
            return str2;
        }
        return str;
    }
}
