package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import X.C1840080xsJ;
import X.C575850MbU;
import X.InterfaceC1838970xqW;
import X.InterfaceC1840100xsL;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MangoContactSelectHelper$getSharePanelInviteInterceptor$1 implements ICellInterceptorPanelEventListener {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final /* synthetic */ InterfaceC1840100xsL LIZIZ;
    public final /* synthetic */ C575850MbU LIZJ;

    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
    public final void LIZJ(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
    public void onPanelEvent(PanelEvent panelEvent) {
        ICellInterceptorPanelEventListener.DefaultImpls.onPanelEvent(this, panelEvent);
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
    public final void onShow(BottomSheetDialog bottomSheetDialog) {
        ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
    public final void LIZ(DmtStatusView statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
    public final void LJ(PanelEvent panelEvent) {
        Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
    }

    public MangoContactSelectHelper$getSharePanelInviteInterceptor$1(C1840080xsJ c1840080xsJ, C575850MbU c575850MbU) {
        this.LIZIZ = c1840080xsJ;
        this.LIZJ = c575850MbU;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
    public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
        Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
        if (!this.LIZ.compareAndSet(false, true)) {
            return true;
        }
        int i = panelEventBeforeInterceptor.LIZ;
        if (i != 4) {
            if (i != 6) {
                this.LIZ.set(false);
                return true;
            }
            this.LIZIZ.LIZ(panelEventBeforeInterceptor.getImContact(), interfaceC1838970xqW);
            this.LIZ.set(false);
            return true;
        }
        IMGrowthAsyncExtKt.LIZ(EmptyCoroutineContext.INSTANCE, new MangoContactSelectHelper$getSharePanelInviteInterceptor$1$onClick$1(this.LIZJ, panelEventBeforeInterceptor, bottomSheetDialog, interfaceC1838970xqW, this.LIZIZ, this, null));
        return true;
    }
}
