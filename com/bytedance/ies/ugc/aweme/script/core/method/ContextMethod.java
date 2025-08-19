package com.bytedance.ies.ugc.aweme.script.core.method;

import android.content.Context;

/* loaded from: classes.dex */
public abstract class ContextMethod implements IMethod {
    public Context context;

    public abstract Object invoke(Context context, Object obj);

    public ContextMethod(Context context) {
        this.context = context;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IMethod
    public Object invoke(Object obj) {
        return invoke(this.context, obj);
    }
}
