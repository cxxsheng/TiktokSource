package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C409300FuX;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("im_digg_animator_config_settings")
/* loaded from: classes2.dex */
public final class ABNewDiggAnimatorInfoSetting {
    public static final ABNewDiggAnimatorInfoSetting LIZ = new ABNewDiggAnimatorInfoSetting();

    @Group(isDefault = true, value = "默认规则")
    public static final C409300FuX LIZIZ;
    public static final Lazy LIZJ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(0, 1);
        linkedHashMap.put(1, 2);
        linkedHashMap.put(2, 3);
        linkedHashMap.put(3, 4);
        linkedHashMap.put(4, 5);
        linkedHashMap.put(5, 4);
        LIZIZ = new C409300FuX(500L, linkedHashMap, 35L);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(264));
    }

    public static int LIZ(int i) {
        Integer num;
        Map<Integer, Integer> mapLIZ = ((C409300FuX) LIZJ.getValue()).LIZ();
        if (mapLIZ != null && (num = mapLIZ.get(Integer.valueOf(i))) != null) {
            return num.intValue();
        }
        return 1;
    }
}
