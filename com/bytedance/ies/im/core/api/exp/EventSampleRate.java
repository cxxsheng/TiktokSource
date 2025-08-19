package com.bytedance.ies.im.core.api.exp;

import X.C03W5;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("im_core_event_sample_rate")
/* loaded from: classes12.dex */
public final class EventSampleRate {

    @Group(isDefault = true)
    public static final C03W5 LIZ = new C03W5(false, new ArrayList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(41));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(42));

    public static boolean LIZ(float f, String str) {
        if (!((C03W5) LIZIZ.getValue()).LIZ() || str == null || str.length() == 0) {
            return false;
        }
        Float fValueOf = (Float) ((Map) LIZJ.getValue()).get(str);
        if (fValueOf == null) {
            fValueOf = Float.valueOf(f);
        }
        if (fValueOf.floatValue() < 1.0d && Math.random() >= fValueOf.floatValue()) {
            return false;
        }
        return true;
    }
}
