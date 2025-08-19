package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_effectplatform_use_preload_resource")
/* loaded from: classes.dex */
public final class EffectPlatformEnablePreloadResource {

    @Group(isDefault = true, value = "关闭")
    public static final boolean CLOSE = false;
    public static final EffectPlatformEnablePreloadResource INSTANCE = new EffectPlatformEnablePreloadResource();

    @JvmStatic
    public static final boolean open() {
        return ABManager.getInstance().getBooleanValue(true, "enable_effectplatform_use_preload_resource", 31744, false);
    }
}
