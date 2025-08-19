package com.minigame.merge.miniapp.component.game;

import X.C1465405hh;
import X.C1801440wrz;
import X.C1801570wsC;
import android.view.View;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes30.dex */
public abstract class GameButton {
    public final View LIZ;
    public C1801440wrz LIZIZ;

    public abstract int LIZIZ();

    public abstract void LIZJ(C1801440wrz c1801440wrz, C1801570wsC c1801570wsC);

    public final void LIZ(final C1465405hh c1465405hh) {
        if (c1465405hh == null) {
            return;
        }
        AppBrandLogger.d("GameButton", Integer.valueOf(this.LIZIZ.d), Integer.valueOf(this.LIZIZ.e), Integer.valueOf(this.LIZIZ.b), Integer.valueOf(this.LIZIZ.c));
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0ws7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1465405hh c1465405hh2 = c1465405hh;
                View view = this.b.LIZ;
                C1801440wrz c1801440wrz = this.b.LIZIZ;
                c1465405hh2.addView(view, new C1465505hi(c1801440wrz.d, c1801440wrz.e, c1801440wrz.b, c1801440wrz.c));
            }
        });
    }

    public GameButton(View view, C1801440wrz c1801440wrz) {
        this.LIZ = view;
        this.LIZIZ = c1801440wrz;
    }
}
