package com.bytedance.android.xferrari.effect.impl;

import X.C1825030xU2;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

@SettingsKey("xr_sticker_filter_config")
/* loaded from: classes31.dex */
public final class XrStickerFilterByLabelsSetting {

    @Group(isDefault = true)
    public static final C1825030xU2 LIZ = new C1825030xU2(null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(22));

    public static boolean LIZ() {
        Long[] lArrLIZ = ((C1825030xU2) LIZIZ.getValue()).LIZ();
        if (lArrLIZ == null || lArrLIZ.length == 0) {
            return false;
        }
        return true;
    }

    public static JSONObject LIZIZ() {
        Lazy lazy = LIZIZ;
        Long[] lArrLIZ = ((C1825030xU2) lazy.getValue()).LIZ();
        if (lArrLIZ != null && lArrLIZ.length != 0) {
            return FormatExtensionKtKt.toJSONObject(lazy.getValue());
        }
        return null;
    }

    public static boolean LIZJ(String str) {
        Long[] lArrLIZ;
        if (str != null && (lArrLIZ = ((C1825030xU2) LIZIZ.getValue()).LIZ()) != null) {
            for (Long l : lArrLIZ) {
                long jLongValue = l.longValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(':');
                sb.append(jLongValue);
                sb.append('}');
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }
}
