package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1233490i5w;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@SettingsKey("im_link_card_filter_email")
/* loaded from: classes21.dex */
public final class SendEmailShowOptimizeSetting {

    @Group(isDefault = true)
    public static final C1233490i5w LIZ = new C1233490i5w(1, "[a-zA-Z0-9\\+\\.\\_\\%\\-\\+]{1,256}\\@[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}(\\.[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25})+");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(950));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(949));

    @JvmStatic
    public static final boolean LIZ() {
        if (((C1233490i5w) LIZIZ.getValue()).LIZIZ() == 1) {
            return true;
        }
        return false;
    }
}
