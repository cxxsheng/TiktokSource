package com.hihonor.push.sdk;

import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.push.framework.aidl.IMessageEntity;
import com.hihonor.push.framework.aidl.entity.RequestHeader;
import com.hihonor.push.sdk.common.data.ApiException;

/* loaded from: classes3.dex */
public abstract class f1<TResult> {
    public n0<TResult> a;
    public final String b;
    public final IMessageEntity c;
    public final w d;
    public RequestHeader e;

    public abstract void a(ApiException apiException, Object obj);

    public f1(String str, IMessageEntity iMessageEntity) {
        this.b = str;
        this.c = iMessageEntity;
        this.d = w.a(str);
    }

    public final void b(ApiException apiException, Object obj) {
        if (this.a != null) {
            a(apiException, obj);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("This Task has been canceled, uri:");
        sb.append(this.b);
        StringBuilderCache.release(sb);
    }
}
