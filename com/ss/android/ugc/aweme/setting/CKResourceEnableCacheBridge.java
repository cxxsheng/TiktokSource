package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("ckresource_enable_cache_bridge")
/* loaded from: classes37.dex */
public final class CKResourceEnableCacheBridge {

    @Group(isDefault = true, value = "don't use")
    public static final boolean DISABLE = false;

    @Group("use ck cache")
    public static final boolean ENABLED = true;
    public static final CKResourceEnableCacheBridge INSTANCE = new CKResourceEnableCacheBridge();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(595));

    @JvmStatic
    public static final boolean isEnabled() {
        return INSTANCE.getEnable();
    }

    private final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
