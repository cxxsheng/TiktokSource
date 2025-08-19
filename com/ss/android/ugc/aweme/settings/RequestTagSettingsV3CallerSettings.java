package com.ss.android.ugc.aweme.settings;

import X.C8288035n;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("request_tag_settings_v3_callers")
/* loaded from: classes12.dex */
public final class RequestTagSettingsV3CallerSettings {

    @Group("默认")
    public static final C8288035n LIZ = new C8288035n(true, CollectionsKt__CollectionsKt.mutableListOf("all"));
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(853));
        LIZIZ = lazy;
        LIZJ = ((C8288035n) lazy.getValue()).LIZIZ();
    }
}
