package com.ss.android.ugc.aweme.flowfeed.utils;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes12.dex */
public final class b {

    public class a implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ View a;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
        }

        public a(View view) {
            this.a = view;
        }
    }

    public static void LIZ(View view) {
        if (view == null) {
            return;
        }
        view.animate().scaleX(0.8f).scaleY(0.8f).setDuration(80L).withEndAction(new a(view)).start();
    }
}
