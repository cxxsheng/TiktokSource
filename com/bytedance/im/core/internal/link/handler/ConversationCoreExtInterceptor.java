package com.bytedance.im.core.internal.link.handler;

import X.InterfaceC20377714hg;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationCoreExtInterceptor extends MultiInstanceBaseObject {
    public final HashMap<String, InterfaceC20377714hg> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationCoreExtInterceptor(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new HashMap<>();
    }
}
