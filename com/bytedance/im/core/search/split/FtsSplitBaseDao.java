package com.bytedance.im.core.search.split;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class FtsSplitBaseDao extends MultiInstanceBaseObject {
    public final FtsSplitDBProxy g3() {
        return (FtsSplitDBProxy) getInstance(FtsSplitDBProxy.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FtsSplitBaseDao(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
