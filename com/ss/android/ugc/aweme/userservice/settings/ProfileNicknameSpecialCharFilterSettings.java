package com.ss.android.ugc.aweme.userservice.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@SettingsKey("profile_name_map_rule")
/* loaded from: classes30.dex */
public final class ProfileNicknameSpecialCharFilterSettings {

    @Group(isDefault = true)
    public static final Map<String, String> LIZ;
    public static final Lazy LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("\t", "");
        linkedHashMap.put("\n", "");
        linkedHashMap.put("\u000b", "");
        linkedHashMap.put("\f", "");
        linkedHashMap.put("\r", "");
        linkedHashMap.put("\u2028", "");
        linkedHashMap.put("\u2029", "");
        LIZ = linkedHashMap;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(250));
    }
}
