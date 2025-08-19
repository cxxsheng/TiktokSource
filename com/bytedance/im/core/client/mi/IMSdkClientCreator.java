package com.bytedance.im.core.client.mi;

import com.bytedance.im.core.dependency.IStaticDependency;
import com.bytedance.im.core.internal.utils.GsonUtil;

/* loaded from: classes.dex */
public class IMSdkClientCreator {
    public static void injectStaticDependency(IStaticDependency iStaticDependency) {
        GsonUtil.LIZ = iStaticDependency.getGsonDependency();
    }
}
