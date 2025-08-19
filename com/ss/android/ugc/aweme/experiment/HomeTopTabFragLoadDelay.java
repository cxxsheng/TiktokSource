package com.ss.android.ugc.aweme.experiment;

import X.C1BXN;
import X.C8327037a;
import android.text.TextUtils;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

@ABKey("hp_tab_frag_load_delay")
/* loaded from: classes12.dex */
public final class HomeTopTabFragLoadDelay {

    @Group(isDefault = true, value = "默认关闭")
    public static final C8327037a LIZ = new C8327037a(null, null, null);
    public static final Lazy LIZIZ;
    public static final Map<String, Boolean> LIZJ;

    public static boolean LIZ() {
        List<String> listLIZIZ;
        Lazy lazy = LIZIZ;
        if (!Intrinsics.areEqual(((C8327037a) lazy.getValue()).LIZ(), Boolean.TRUE) || (listLIZIZ = ((C8327037a) lazy.getValue()).LIZIZ()) == null || !(!listLIZIZ.isEmpty())) {
            return false;
        }
        return true;
    }

    static {
        new C8327037a(Boolean.TRUE, CollectionsKt__CollectionsKt.mutableListOf("homepage_follow", "homepage_familiar", "homepage_mall", "homepage_tablive"), CollectionsKt__CollectionsKt.mutableListOf("homepage_home", "homepage_mall", "homepage_familiar", "homepage_notification", "homepage_profile"));
        LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS297S0000000_1.get$arr$(232));
        LIZJ = new LinkedHashMap();
    }

    public static boolean LIZIZ(String str) {
        boolean z;
        boolean zBooleanValue;
        String str2;
        if (!((C8327037a) LIZIZ.getValue()).LIZJ(str)) {
            return false;
        }
        String[] strArr = HpTopTabLoadDelayBlackList.LIZ;
        if (!TextUtils.isEmpty(str)) {
            Object[] objArr = (Object[]) HpTopTabLoadDelayBlackList.LIZIZ.getValue();
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            if (ArraysKt___ArraysKt.contains((String[]) objArr, str2)) {
                return false;
            }
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        Map<String, Boolean> map = LIZJ;
        Boolean bool = (Boolean) ((LinkedHashMap) map).get(str);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (((Number) HpTopTabFragLoadAvoid.LIZ.getValue()).intValue() == 1 && !C1BXN.LIZIZ.A7()) {
                z = true;
            } else {
                z = false;
            }
            map.put(str, Boolean.valueOf(z));
            Boolean bool2 = (Boolean) ((LinkedHashMap) map).get(str);
            if (bool2 == null) {
                return false;
            }
            zBooleanValue = bool2.booleanValue();
        }
        if (zBooleanValue) {
            return false;
        }
        return true;
    }
}
