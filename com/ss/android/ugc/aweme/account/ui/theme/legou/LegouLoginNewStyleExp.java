package com.ss.android.ugc.aweme.account.ui.theme.legou;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("legou_login_new_style_exp")
/* loaded from: classes17.dex */
public final class LegouLoginNewStyleExp {

    @Group(isDefault = true, value = "线上")
    public static final LegouLoginNewStyleConfig LIZ;
    public static final Lazy LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    static {
        LegouLoginNewStyleConfig legouLoginNewStyleConfig = new LegouLoginNewStyleConfig(null, null, null, null, null, null);
        legouLoginNewStyleConfig.setHeadUrlBig("https://lf3-static.bytednsdoc.com/obj/eden-cn/nuptlogps/legou/new-ecomer-lottie/legou_login_bg_url_3.png");
        legouLoginNewStyleConfig.setBtnLottieUrl("https://lf3-static.bytednsdoc.com/obj/eden-cn/nuptlogps/legou/new-ecomer-lottie/legou_login_hands_lottie.json");
        legouLoginNewStyleConfig.setThemeIds(new ArrayList());
        ThemeIdConfig themeIdConfig = new ThemeIdConfig(null, null);
        themeIdConfig.setThemeId("legou_login_guide");
        themeIdConfig.setBtnBgUrl("https://lf3-static.bytednsdoc.com/obj/eden-cn/nuptlogps/legou/new-ecomer-lottie/legou_login_btn_bg_new_3.png");
        ThemeIdConfig themeIdConfig2 = new ThemeIdConfig(null, null);
        themeIdConfig2.setThemeId("legou_login_stream_guide");
        themeIdConfig2.setBtnBgUrl("https://lf3-static.bytednsdoc.com/obj/eden-cn/7140eh7phbozbps/login_btn_bg_url_8.png");
        List<ThemeIdConfig> themeIds = legouLoginNewStyleConfig.getThemeIds();
        Intrinsics.checkNotNull(themeIds);
        themeIds.add(themeIdConfig);
        List<ThemeIdConfig> themeIds2 = legouLoginNewStyleConfig.getThemeIds();
        Intrinsics.checkNotNull(themeIds2);
        themeIds2.add(themeIdConfig2);
        LIZ = legouLoginNewStyleConfig;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(138));
    }
}
