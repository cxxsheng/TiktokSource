package com.bytedance.im.core.internal.db.splitdb.migrate;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SplitDBNewUser extends MultiInstanceBaseObject {
    public static final Companion a = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDBNewUser(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
