package com.hihonor.push.sdk;

import android.content.Context;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class s {
    public final Context a;
    public a0 b = new a0();

    public class a implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Callable a;
        public final /* synthetic */ HonorPushCallback b;

        @Override // java.lang.Runnable
        public void run() throws Exception {
            try {
                Object objCall = this.a.call();
                s sVar = s.this;
                HonorPushCallback honorPushCallback = this.b;
                sVar.getClass();
                b1.a(new t(sVar, honorPushCallback, objCall));
            } catch (ApiException e) {
                s.a(s.this, this.b, e.getErrorCode(), e.getMessage());
            } catch (Exception unused) {
                s sVar2 = s.this;
                HonorPushCallback honorPushCallback2 = this.b;
                HonorPushErrorEnum honorPushErrorEnum = HonorPushErrorEnum.ERROR_INTERNAL_ERROR;
                s.a(sVar2, honorPushCallback2, honorPushErrorEnum.getErrorCode(), honorPushErrorEnum.getMessage());
            }
        }

        public a(Callable callable, HonorPushCallback honorPushCallback) {
            this.a = callable;
            this.b = honorPushCallback;
        }
    }

    public s(Context context) {
        this.a = context;
    }

    public final <T> void a(Callable<T> callable, HonorPushCallback<T> honorPushCallback) {
        a aVar = new a(callable, honorPushCallback);
        b1 b1Var = b1.d;
        if (b1Var.b == null) {
            synchronized (b1Var.c) {
                if (b1Var.b == null) {
                    b1Var.b = b1Var.b();
                }
            }
        }
        b1Var.b.execute(aVar);
    }

    public static void a(s sVar, HonorPushCallback honorPushCallback, int i, String str) {
        sVar.getClass();
        b1.a(new u(sVar, honorPushCallback, i, str));
    }
}
