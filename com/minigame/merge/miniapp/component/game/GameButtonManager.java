package com.minigame.merge.miniapp.component.game;

import X.C1465405hh;
import X.C1801440wrz;
import X.C1801570wsC;
import android.util.SparseArray;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes30.dex */
public class GameButtonManager extends ContextService<BdpAppContext> {
    public C1465405hh a;
    public SparseArray<GameButton> b;
    public int c;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public boolean isRendered() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public GameButtonManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.b = new SparseArray<>();
        this.c = 0;
    }

    public GameButton getButton(int i) {
        return this.b.get(i);
    }

    public void set(C1465405hh c1465405hh) {
        this.a = c1465405hh;
        this.b = new SparseArray<>();
        this.c = 0;
    }

    public synchronized int addToParentView(GameButton gameButton) {
        int i = this.c + 1;
        this.c = i;
        this.b.put(i, gameButton);
        gameButton.LIZ(this.a);
        return this.c;
    }

    public synchronized boolean removeButton(int i) {
        final GameButton gameButton = this.b.get(i);
        if (gameButton == null) {
            return false;
        }
        this.b.remove(i);
        final ViewGroup viewGroup = (ViewGroup) gameButton.LIZ.getParent();
        if (viewGroup != null) {
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wsD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, gameButton.LIZ);
                }
            });
        }
        return true;
    }

    public synchronized boolean setVisible(int i, boolean z) {
        final GameButton gameButton = this.b.get(i);
        final int i2 = 0;
        if (gameButton == null) {
            return false;
        }
        if (!z) {
            i2 = 8;
        }
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wsE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                gameButton.LIZ.setVisibility(i2);
            }
        });
        return true;
    }

    public synchronized boolean updateButton(int i, C1801440wrz c1801440wrz, C1801570wsC c1801570wsC) {
        if (c1801440wrz != null) {
            GameButton gameButton = this.b.get(i);
            if (gameButton != null) {
                gameButton.LIZJ(c1801440wrz, c1801570wsC);
                return true;
            }
        }
        return false;
    }
}
