package com.ss.android.ugc.aweme.discover.lynx;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "will be remove, use AnnieX")
/* loaded from: classes20.dex */
public final class LynxSSRCommonProps {
    public static final JSONObject LIZ;
    public static final Lazy LIZIZ;

    public static String LIZ() throws JSONException {
        JSONObject jSONObject = LIZ;
        jSONObject.put("fontScale", Float.valueOf(LargeFontModeService.LIZ().getCurrentFontScale()));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    static {
        JSONObject jSONObject = new JSONObject();
        LIZ = jSONObject;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(173));
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        jSONObject.put("isPad", PadCommonServiceImpl.LIZJ().isPad() ? 1 : 0);
        jSONObject.put("screenWidth", UIUtils.px2dip(applicationContext, UIUtils.getScreenWidth(applicationContext)));
    }
}
