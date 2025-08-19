package com.ss.android.ugc.aweme.feed.settings;

import X.C20035713Ku;
import X.C20035813Kv;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("tabland_guide_backhot_setting_config")
/* loaded from: classes36.dex */
public final class TabLandGuideBackHotSettings {

    @Group(isDefault = true, value = "跨Tab跳转引导回推荐页组件默认配置")
    public static final C20035713Ku LIZ = new C20035713Ku();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(445));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(443));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(444));

    public static C20035813Kv LIZ(String str) {
        if (str.length() == 0) {
            return null;
        }
        C20035813Kv[] c20035813KvArrLIZ = ((C20035713Ku) LIZIZ.getValue()).LIZ();
        if (c20035813KvArrLIZ != null && c20035813KvArrLIZ.length != 0) {
            return (C20035813Kv) ((Map) LIZLLL.getValue()).get(str);
        }
        Lazy lazy = LIZJ;
        C20035813Kv c20035813Kv = (C20035813Kv) ((ConcurrentHashMap) lazy.getValue()).get(str);
        if (c20035813Kv != null) {
            return c20035813Kv;
        }
        C20035813Kv c20035813Kv2 = new C20035813Kv();
        c20035813Kv2.LJII(str);
        ((ConcurrentHashMap) lazy.getValue()).put(str, c20035813Kv2);
        return c20035813Kv2;
    }
}
