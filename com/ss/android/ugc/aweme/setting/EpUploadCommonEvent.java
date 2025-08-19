package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_ep_use_common_event")
/* loaded from: classes17.dex */
public final class EpUploadCommonEvent {

    @Group("Not_upload")
    public static final boolean DISABLE = false;

    @Group(isDefault = true, value = "Upload")
    public static final boolean ENABLED = true;
    public static final EpUploadCommonEvent INSTANCE = new EpUploadCommonEvent();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "enable_ep_use_common_event", 31744, true);
    }
}
