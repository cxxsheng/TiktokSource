package com.minigame.merge.miniapp.popup;

import X.C0J9U;
import X.C1801160wrX;
import X.C1801180wrZ;
import X.InterfaceC1797330wlM;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import java.util.PriorityQueue;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpPopupService extends ContextService<BdpAppContext> {
    public static final C1801180wrZ Companion = new Object() { // from class: X.0wrZ
    };
    public final C1801160wrX a;
    public final PriorityQueue<InterfaceC1797330wlM> mQueue;
    public InterfaceC1797330wlM mShowingTask;
    public volatile Boolean mSwitchOn;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.mQueue.clear();
    }

    public final void showTopTask(InterfaceC1797330wlM interfaceC1797330wlM) {
        if (interfaceC1797330wlM == null) {
            return;
        }
        interfaceC1797330wlM.onShow();
        interfaceC1797330wlM.setFirstShow(false);
        this.mShowingTask = interfaceC1797330wlM;
    }

    public final void submit(final InterfaceC1797330wlM interfaceC1797330wlM) {
        if (interfaceC1797330wlM == null) {
            return;
        }
        if (C0J9U.LIZ()) {
            addInUiThread(interfaceC1797330wlM);
        } else {
            C0J9U.LIZLLL(new Runnable() { // from class: X.0wrY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.addInUiThread(interfaceC1797330wlM);
                }
            }, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpPopupService(BdpAppContext ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.mQueue = new PriorityQueue<>();
        BdpPool.runOnAsyncIfMain(new ALambdaS536S0200000_11(ctx, this, 92));
        this.a = new C1801160wrX(this);
    }

    public final void addInUiThread(InterfaceC1797330wlM interfaceC1797330wlM) {
        String str;
        Boolean bool = this.mSwitchOn;
        if (bool == null) {
            this.mSwitchOn = Boolean.FALSE;
        } else if (bool.booleanValue()) {
            interfaceC1797330wlM.setTimestamp(TimeMeter.currentMillis());
            if (this.mQueue.add(interfaceC1797330wlM)) {
                interfaceC1797330wlM.bindServiceListener(this.a);
                AppBrandLogger.d("bdp.popup.service", "addInUiThread:", interfaceC1797330wlM);
                InterfaceC1797330wlM interfaceC1797330wlMPeek = this.mQueue.peek();
                if (this.mQueue.size() != 1 && !Intrinsics.areEqual(interfaceC1797330wlMPeek, interfaceC1797330wlM)) {
                    if (!interfaceC1797330wlMPeek.isShowing()) {
                        AppBrandLogger.e("bdp.popup.service", "addInUiThread Top Not Showing:", interfaceC1797330wlMPeek);
                        this.a.LIZ(interfaceC1797330wlMPeek);
                        return;
                    }
                    return;
                }
                InterfaceC1797330wlM interfaceC1797330wlM2 = this.mShowingTask;
                if (interfaceC1797330wlM2 != null) {
                    interfaceC1797330wlM2.onHide();
                }
                showTopTask(interfaceC1797330wlMPeek);
                Object[] objArr = new Object[2];
                objArr[0] = "addInUiThread Trigger Show:";
                if (this.mQueue.size() == 1) {
                    str = "showNow";
                } else {
                    str = "refresh";
                }
                objArr[1] = str;
                AppBrandLogger.d("bdp.popup.service", objArr);
                return;
            }
            return;
        }
        interfaceC1797330wlM.onShow();
    }
}
