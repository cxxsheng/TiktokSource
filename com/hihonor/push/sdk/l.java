package com.hihonor.push.sdk;

import android.content.Context;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class l {
    public static final l e = new l();
    public WeakReference<Context> a;
    public volatile boolean b = false;
    public volatile boolean c = false;
    public s d;

    public class a implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Runnable a;
        public final /* synthetic */ HonorPushCallback b;

        @Override // java.lang.Runnable
        public void run() {
            if (l.this.b) {
                this.a.run();
                return;
            }
            HonorPushCallback honorPushCallback = this.b;
            if (honorPushCallback == null) {
                return;
            }
            HonorPushErrorEnum honorPushErrorEnum = HonorPushErrorEnum.ERROR_NOT_INITIALIZED;
            honorPushCallback.onFailure(honorPushErrorEnum.getErrorCode(), honorPushErrorEnum.getMessage());
        }

        public a(Runnable runnable, HonorPushCallback honorPushCallback) {
            this.a = runnable;
            this.b = honorPushCallback;
        }
    }

    public Context a() {
        return this.a.get();
    }

    public boolean a(Context context) {
        if (HonorPushErrorEnum.SUCCESS.statusCode == b.b(context)) {
            return true;
        }
        return false;
    }

    public final void a(Runnable runnable, HonorPushCallback<?> honorPushCallback) {
        b1.a(new a(runnable, honorPushCallback));
    }
}
