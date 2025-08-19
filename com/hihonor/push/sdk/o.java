package com.hihonor.push.sdk;

import com.hihonor.push.framework.aidl.entity.BooleanResult;
import com.hihonor.push.sdk.common.data.ApiException;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class o implements Callable<Boolean> {
    public final /* synthetic */ s a;

    @Override // java.util.concurrent.Callable
    public Boolean call() throws ApiException {
        this.a.b.getClass();
        try {
            c1 c1Var = new c1("up_msg_query_push_status", null);
            c1Var.e = b.a();
            return Boolean.valueOf(((BooleanResult) b.a(z.c.a(c1Var))).getStatus());
        } catch (Exception e) {
            throw b.a(e);
        }
    }

    public o(s sVar) {
        this.a = sVar;
    }
}
