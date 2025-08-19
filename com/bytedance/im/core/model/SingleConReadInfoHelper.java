package com.bytedance.im.core.model;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SingleConReadInfoHelper extends MultiInstanceBaseObject {
    public final String a;
    public final boolean b;
    public final int c;
    public final long d;
    public List<Message> e;
    public final Lazy f;

    public final void g3() {
        if (getIMClient().getOptions().isOpenReadInfoQuery && this.b) {
            getConvReadInfoHelper().updateNetReadInfo(CollectionsKt__CollectionsJVMKt.listOf(this.a), "message_model");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleConReadInfoHelper(IMSdkContext imSdkContext, String cid, boolean z) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.a = cid;
        this.b = z;
        this.c = 1;
        this.d = getIMClient().getOptions().messageModelReadIndexQueryInterval;
        this.e = new ArrayList();
        g3();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 87));
    }
}
