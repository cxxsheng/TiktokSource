package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("delete_effect_meta_info_and_effect_image")
/* loaded from: classes9.dex */
public final class DeleteEffectMetaInfoAndEffectImage {

    @Group("删除")
    public static final boolean DELETE = true;
    public static final DeleteEffectMetaInfoAndEffectImage INSTANCE = new DeleteEffectMetaInfoAndEffectImage();

    @Group(isDefault = true, value = "线上")
    public static final boolean ONLINE = false;

    @JvmStatic
    public static final boolean delete() {
        if (ABManager.getInstance().getBooleanValue(true, "delete_effect_meta_info_and_effect_image", 31744, false)) {
            return true;
        }
        return false;
    }
}
