package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationCheckEventUtils extends MultiInstanceBaseObject {
    public final int a;

    public final boolean g3() {
        if (System.currentTimeMillis() - getSPUtils().o3() < this.a) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationCheckEventUtils(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 172800000;
    }

    public final void h3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logId: ");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
    }
}
