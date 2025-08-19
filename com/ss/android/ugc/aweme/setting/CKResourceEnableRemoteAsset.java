package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("enable_ckresource_support_remote_asset")
/* loaded from: classes17.dex */
public final class CKResourceEnableRemoteAsset {

    @Group(isDefault = true, value = "不开启")
    public static final boolean DISABLE = false;

    @Group("开启")
    public static final boolean ENABLED = true;
    public static final CKResourceEnableRemoteAsset INSTANCE = new CKResourceEnableRemoteAsset();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(828));

    @JvmStatic
    public static final boolean isEnabled() {
        return INSTANCE.getEnable();
    }

    private final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
