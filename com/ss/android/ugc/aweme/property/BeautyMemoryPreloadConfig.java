package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.text.StringsKt__StringsKt;

@ABKey("beauty_memory_preload_config")
/* loaded from: classes9.dex */
public final class BeautyMemoryPreloadConfig {

    @Group(isDefault = true, value = "default")
    public static final BeautyMemoryPreloadConfigModel LIZ = new BeautyMemoryPreloadConfigModel();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(276));
    public static long LIZJ = -1;

    public static boolean LIZ(String str) {
        Lazy lazy = LIZIZ;
        if (!((BeautyMemoryPreloadConfigModel) lazy.getValue()).getEnable() || str == null || str.length() == 0) {
            return false;
        }
        if (((BeautyMemoryPreloadConfigModel) lazy.getValue()).getEnableShootWay().length() == 0 || StringsKt__StringsKt.split$default((CharSequence) ((BeautyMemoryPreloadConfigModel) lazy.getValue()).getEnableShootWay(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).contains(str)) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close not target shoot way current:");
        sb.append(str);
        StringBuilderCache.release(sb);
        return false;
    }
}
