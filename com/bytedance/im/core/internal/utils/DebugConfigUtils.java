package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;

/* loaded from: classes37.dex */
public class DebugConfigUtils extends MultiInstanceBaseObject {
    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public final boolean isDebug() {
        return getOptions().debuggable;
    }

    public DebugConfigUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }
}
