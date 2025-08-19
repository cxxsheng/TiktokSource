package com.hihonor.push.sdk;

import com.hihonor.push.sdk.common.data.ApiException;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class q implements Callable<Void> {
    public final /* synthetic */ s a;

    @Override // java.util.concurrent.Callable
    public Void call() throws ApiException {
        this.a.b.a(false);
        return null;
    }

    public q(s sVar) {
        this.a = sVar;
    }
}
