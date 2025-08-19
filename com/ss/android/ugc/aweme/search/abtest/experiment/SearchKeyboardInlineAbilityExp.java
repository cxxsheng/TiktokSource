package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C1164560gIl;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("search_keyboard_inline_ability")
/* loaded from: classes20.dex */
public final class SearchKeyboardInlineAbilityExp {

    @Group(isDefault = true, value = "开启inline模式")
    public static final C1164560gIl LIZ = new C1164560gIl(true, "", "", "sohu", "");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(533));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(534));

    public static C1164560gIl LIZ() {
        return (C1164560gIl) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), "default_input_method");
        if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString == null) {
            return false;
        }
        String lowerCase = strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) LIZ().LJ(), false, 2, (Object) null)) {
            return false;
        }
        return true;
    }
}
