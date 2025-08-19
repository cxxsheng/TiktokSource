package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_sdk_db_schema_check")
/* loaded from: classes.dex */
public final class ImSdkDbSchemaCheckExperiment {

    @Group(isDefault = true, value = "关闭")
    public static final boolean DISABLE = false;

    @Group("开启")
    public static final boolean ENABLE = true;
    public static final ImSdkDbSchemaCheckExperiment INSTANCE = new ImSdkDbSchemaCheckExperiment();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Boolean>() { // from class: com.bytedance.ies.im.core.exp.ImSdkDbSchemaCheckExperiment.isEnable.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_sdk_db_schema_check", 31744, false));
        }
    });

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
