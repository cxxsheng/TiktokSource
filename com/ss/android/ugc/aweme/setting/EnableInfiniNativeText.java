package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("enable_infini_native_text")
/* loaded from: classes.dex */
public final class EnableInfiniNativeText {

    @Group(isDefault = true, value = "不开启")
    public static final int GROUP_DISABLE = 0;

    @Group("根据字数规则landing")
    public static final int GROUP_LANDING_BY_RULE = 1;

    @Group("始终landing在 自定义模版")
    public static final int GROUP_LANDING_DIY = 2;
    public static final EnableInfiniNativeText INSTANCE = new EnableInfiniNativeText();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((EnableInfiniNativeText$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.EnableInfiniNativeText$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            int intValue = ABManager.getInstance().getIntValue(true, "enable_infini_native_text", 31744, 0);
            if (intValue != 1 && intValue != 2) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    @JvmStatic
    public static /* synthetic */ void getEnable$annotations() {
    }

    public static final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    @JvmStatic
    public static final boolean landingToDiy() {
        if (ABManager.getInstance().getIntValue(true, "enable_infini_native_text", 31744, 0) == 2) {
            return true;
        }
        return false;
    }
}
