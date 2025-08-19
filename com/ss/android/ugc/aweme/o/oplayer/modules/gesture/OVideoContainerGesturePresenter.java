package com.ss.android.ugc.aweme.o.oplayer.modules.gesture;

import X.C0Y56;
import X.C1683980toX;
import X.C1683990toY;
import X.C2363361HWp;
import X.InterfaceC1684230tow;
import X.InterfaceC2334408yZ;
import android.view.View;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.DVideoGestureContainer;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OVideoContainerGesturePresenter extends OBasePlayerPresenter {
    public final C1683980toX b;

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        DVideoGestureContainer dVideoGestureContainer;
        this.a = null;
        View view = getView();
        if ((view instanceof DVideoGestureContainer) && (dVideoGestureContainer = (DVideoGestureContainer) view) != null) {
            dVideoGestureContainer.setDetector(null);
        }
    }

    public OVideoContainerGesturePresenter(C1683980toX c1683980toX) {
        this.b = c1683980toX;
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1683980toX c1683980toX;
        DVideoGestureContainer dVideoGestureContainer;
        C1683990toY c1683990toY;
        super.onBind(qModel);
        if ((qModel instanceof C0Y56) && (c1683980toX = this.b) != null && c1683980toX.LIZIZ) {
            View view = getView();
            InterfaceC2334408yZ gesture = null;
            if (!(view instanceof DVideoGestureContainer) || (dVideoGestureContainer = (DVideoGestureContainer) view) == null || dVideoGestureContainer.getDetector() != null) {
                return;
            }
            InterfaceC1684230tow interfaceC1684230tow = this.a;
            if (interfaceC1684230tow != null) {
                gesture = interfaceC1684230tow.getGesture();
            }
            if ((gesture instanceof C1683990toY) && (c1683990toY = (C1683990toY) gesture) != null) {
                C2363361HWp c2363361HWp = new C2363361HWp(getQContext().context(), c1683990toY.g);
                c2363361HWp.LJFF = new ALambdaS864S0100000_33(this, 716);
                C1683980toX params = this.b;
                Intrinsics.checkNotNullParameter(params, "params");
                c2363361HWp.LIZIZ = params;
                dVideoGestureContainer.setEnableDetectChildTouch(true);
                dVideoGestureContainer.setDetector(c2363361HWp);
                c1683990toY.h = c2363361HWp;
            }
        }
    }
}
