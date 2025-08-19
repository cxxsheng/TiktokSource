package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import org.json.JSONObject;

@SettingsKey("im_one_card_message_ui_config")
/* loaded from: classes13.dex */
public final class SettingsOneCardConfig {
    public static final Map<String, Integer> LIZ;
    public static final Lazy LIZIZ;
    public static final ConcurrentHashMap<String, JSONObject> LIZJ;

    static {
        Integer numValueOf = Integer.valueOf(R.color.__res_0x7f060198);
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("BGTertiary", Integer.valueOf(R.color.__res_0x7f060005)), TuplesKt.to("BGTertiary2", Integer.valueOf(R.color.__res_0x7f060056)), TuplesKt.to("BGInput", Integer.valueOf(R.color.BGInput)), TuplesKt.to("BGInputReverse", Integer.valueOf(R.color.BGInputReverse)), TuplesKt.to("BGPlaceholderDefault", Integer.valueOf(R.color.__res_0x7f060040)), TuplesKt.to("BGBrand", Integer.valueOf(R.color.__res_0x7f060018)), TuplesKt.to("TextReverse", Integer.valueOf(R.color.TextReverse)), TuplesKt.to("TextReverse2", Integer.valueOf(R.color.TextReverse2)), TuplesKt.to("TextReverse4", Integer.valueOf(R.color.__res_0x7f060192)), TuplesKt.to("TextPrimary", Integer.valueOf(R.color.TextPrimary)), TuplesKt.to("TextSecondary", Integer.valueOf(R.color.TextSecondary)), TuplesKt.to("TextQuaternary", Integer.valueOf(R.color.__res_0x7f060187)), TuplesKt.to("LineReverse2", Integer.valueOf(R.color.LineReverse2)), TuplesKt.to("LineReverse3", Integer.valueOf(R.color.__res_0x7f0601ee)), TuplesKt.to("LinePrimary", Integer.valueOf(R.color.__res_0x7f0600f2)), TuplesKt.to("LinePrimary2", Integer.valueOf(R.color.__res_0x7f0600f3)), TuplesKt.to("TextReverse3", Integer.valueOf(R.color.TextReverse3)), TuplesKt.to("TextTertiary", numValueOf), TuplesKt.to("TextTertiary2", Integer.valueOf(R.color.__res_0x7f06028c)), TuplesKt.to("Primary", Integer.valueOf(R.color.__res_0x7f060156)), TuplesKt.to("TextTertiary", numValueOf));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(675));
        LIZJ = new ConcurrentHashMap<>();
    }
}
