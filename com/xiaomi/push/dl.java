package com.xiaomi.push;

import O.O;
import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class dl extends dk {
    public CallbackRunnable _d_p;

    @Override // com.xiaomi.push.ad.a
    /* renamed from: a */
    public String mo1257a() {
        return "23";
    }

    @Override // com.xiaomi.push.dk
    public gg a() {
        return gg.Storage;
    }

    @Override // com.xiaomi.push.dk
    public String b() {
        return O.C("ram:", i.m1690a(), ",rom:", i.m1695b(), "|ramOriginal:", i.c(), ",romOriginal:", i.d());
    }

    public dl(Context context, int i) {
        super(context, i);
    }
}
