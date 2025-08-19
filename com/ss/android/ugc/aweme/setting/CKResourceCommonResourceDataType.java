package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_ckresource_common_resource_data_type")
/* loaded from: classes36.dex */
public final class CKResourceCommonResourceDataType {
    public static final CKResourceCommonResourceDataType INSTANCE = new CKResourceCommonResourceDataType();

    @Group("TYPE_A")
    public static final int TYPE_A = 1;

    @Group("TYPE_B")
    public static final int TYPE_B = 2;

    @Group("TYPE_C")
    public static final int TYPE_C = 3;

    @Group(isDefault = true, value = "TYPE_NONE")
    public static final int TYPE_NONE = 0;

    @JvmStatic
    public static final int getDataType() {
        return ABManager.getInstance().getIntValue(true, "enable_ckresource_common_resource_data_type", 31744, 0);
    }
}
