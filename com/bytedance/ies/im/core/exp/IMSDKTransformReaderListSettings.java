package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("p_im_sdk_transform_reader_list")
/* loaded from: classes.dex */
public final class IMSDKTransformReaderListSettings {

    @Group(isDefault = true, value = "默认开启")
    public static final boolean ENABLE = true;
    public static final IMSDKTransformReaderListSettings INSTANCE = new IMSDKTransformReaderListSettings();
}
