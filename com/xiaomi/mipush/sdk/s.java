package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.g;
import com.xiaomi.push.av;

/* loaded from: classes3.dex */
public class s {
    public static AbstractPushManager a(Context context, d dVar) {
        return b(context, dVar);
    }

    public static AbstractPushManager b(Context context, d dVar) {
        g.a aVarA = g.a(dVar);
        if (aVarA != null && !TextUtils.isEmpty(aVarA.a) && !TextUtils.isEmpty(aVarA.b)) {
            return (AbstractPushManager) av.a(aVarA.a, aVarA.b, context);
        }
        return null;
    }
}
