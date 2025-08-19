package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_ep_global_business_board")
/* loaded from: classes17.dex */
public final class EpBusinessBoard {

    @Group(isDefault = true, value = "Not_upload")
    public static final boolean DISABLE = false;

    @Group("Upload")
    public static final boolean ENABLED = true;
    public static final EpBusinessBoard INSTANCE = new EpBusinessBoard();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "enable_ep_global_business_board", 31744, false);
    }
}
