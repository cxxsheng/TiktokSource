package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("tools_cover_edit_support_image_move")
/* loaded from: classes33.dex */
public final class EnableCoverEditImageMove {

    @Group(isDefault = true, value = "不支持")
    public static final boolean DISABLE = false;
    public static final EnableCoverEditImageMove INSTANCE = new EnableCoverEditImageMove();

    public final boolean getDISABLE() {
        return DISABLE;
    }

    public final boolean isAllowed() {
        return ABManager.getInstance().getBooleanValue(true, "tools_cover_edit_support_image_move", 31744, false);
    }
}
