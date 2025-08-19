package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("ep_read_dav_cache_switch")
/* loaded from: classes33.dex */
public final class EpReadDavCache {

    @Group("not read DAV cache")
    public static final boolean DISABLE = false;

    @Group(isDefault = true, value = "read DAV cache")
    public static final boolean ENABLE = true;
    public static final EpReadDavCache INSTANCE = new EpReadDavCache();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(661));

    @JvmStatic
    public static final boolean isEnable() {
        return INSTANCE.getEnable();
    }

    private final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
