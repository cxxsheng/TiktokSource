package com.ss.android.ugc.aweme.localize.biz.imbizinfo;

import X.C378870EmY;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@SettingsKey("im_contact_uc_config_android")
/* loaded from: classes54.dex */
public final class IMContactUCAndroidSettings {
    public static final C378870EmY LIZ;

    @Group(isDefault = true, value = "默认")
    public static final C378870EmY LIZIZ;
    public static final Lazy LIZJ;

    public static C378870EmY LIZ() {
        return (C378870EmY) LIZJ.getValue();
    }

    static {
        C378870EmY c378870EmY = new C378870EmY();
        LIZ = c378870EmY;
        LIZIZ = c378870EmY;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(257));
    }
}
