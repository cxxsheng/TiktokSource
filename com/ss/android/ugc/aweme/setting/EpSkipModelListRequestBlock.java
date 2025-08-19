package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_ep_skip_model_list_request_block")
/* loaded from: classes33.dex */
public final class EpSkipModelListRequestBlock {

    @Group(isDefault = true, value = "Not_Skip")
    public static final boolean DISABLE = false;

    @Group("Skip")
    public static final boolean ENABLED = true;
    public static final EpSkipModelListRequestBlock INSTANCE = new EpSkipModelListRequestBlock();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "enable_ep_skip_model_list_request_block", 31744, false);
    }
}
