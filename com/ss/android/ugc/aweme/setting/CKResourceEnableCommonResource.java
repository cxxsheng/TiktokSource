package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("enable_ckresource_support_common_resource")
/* loaded from: classes.dex */
public final class CKResourceEnableCommonResource {

    @Group(isDefault = true, value = "不开启")
    public static final boolean DISABLE = false;

    @Group("开启")
    public static final boolean ENABLED = true;
    public static final CKResourceEnableCommonResource INSTANCE = new CKResourceEnableCommonResource();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((CKResourceEnableCommonResource$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.CKResourceEnableCommonResource$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_ckresource_support_common_resource", 31744, false));
        }
    });

    @JvmStatic
    public static final boolean isEnabled() {
        return INSTANCE.getEnable();
    }

    private final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
