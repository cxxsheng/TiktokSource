package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("p_im_sdk_conv_and_msg_load_opt")
/* loaded from: classes.dex */
public final class ImSdkConvAndMsgLoadOptExperiment {

    @Group("关闭")
    public static final boolean DISABLE = false;

    @Group(isDefault = true, value = "开启")
    public static final boolean ENABLE = true;
    public static final ImSdkConvAndMsgLoadOptExperiment INSTANCE = new ImSdkConvAndMsgLoadOptExperiment();
    public static final boolean isEnable = true;
}
