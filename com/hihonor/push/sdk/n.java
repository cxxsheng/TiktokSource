package com.hihonor.push.sdk;

import android.content.Context;
import com.hihonor.push.sdk.common.data.ApiException;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class n implements Callable<Void> {
    public final /* synthetic */ s a;

    @Override // java.util.concurrent.Callable
    public Void call() throws ApiException {
        s sVar = this.a;
        a0 a0Var = sVar.b;
        Context context = sVar.a;
        a0Var.getClass();
        try {
            d1 d1Var = new d1("up_msg_unregister_push_token", null);
            d1Var.e = b.a();
            b.a(z.c.a(d1Var));
            d.b.a(context, null);
            return null;
        } catch (Exception e) {
            throw b.a(e);
        }
    }

    public n(s sVar) {
        this.a = sVar;
    }
}
