package com.ss.android.ugc.aweme.o.oplayer.modules.multispeed;

import X.C0Y56;
import X.C1683910toQ;
import X.C1683920toR;
import X.C1683990toY;
import X.C23529093s;
import X.InterfaceC1684230tow;
import X.InterfaceC2334408yZ;
import X.InterfaceC2363391HWs;
import Y.AObjectS170S0100000_33;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OVideoMultiSpeedPresenter extends OBasePlayerPresenter {
    public final DClientConfig b;
    public final C1683920toR c;
    public final Lazy d;
    public float e;
    public final C1683910toQ f;
    public final AObjectS170S0100000_33 g;

    public final C23529093s T() {
        return (C23529093s) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QArchLiveData<Boolean> qArchLiveData;
        this.a = null;
        C23529093s c23529093sT = T();
        if (c23529093sT != null && (qArchLiveData = c23529093sT.n) != null) {
            qArchLiveData.removeObserver(this.g);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0toQ] */
    public OVideoMultiSpeedPresenter(DClientConfig clientConfig) {
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.b = clientConfig;
        this.c = clientConfig.LJIILIIL;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 718));
        this.e = 1.0f;
        this.f = new InterfaceC2363391HWs() { // from class: X.0toQ
            @Override // X.InterfaceC2363391HWs
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LIZJ() {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJIJIIJI(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLJ(MotionEvent motionEvent) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLL(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLIIZ(MotionEvent motionEvent) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLILIL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public void onTouchEvent(MotionEvent motionEvent) {
                C2334508ya.onTouchEvent(this, motionEvent);
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJIZ(ScrollMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJLJJL(ScrollMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLILLL(C09F6 scaleParams) {
                Intrinsics.checkNotNullParameter(scaleParams, "scaleParams");
            }

            @Override // X.InterfaceC2363391HWs
            public final void onLongPress(MotionEvent e) {
                QArchLiveData<Boolean> qArchLiveData;
                Intrinsics.checkNotNullParameter(e, "e");
                C23529093s c23529093sT = this.a.T();
                if (c23529093sT != null && (qArchLiveData = c23529093sT.n) != null) {
                    qArchLiveData.setValue(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void onUp(MotionEvent motionEvent) {
                QArchLiveData<Boolean> qArchLiveData;
                C23529093s c23529093sT;
                QArchLiveData<Boolean> qArchLiveData2;
                C23529093s c23529093sT2 = this.a.T();
                if (c23529093sT2 != null && (qArchLiveData = c23529093sT2.n) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE) && (c23529093sT = this.a.T()) != null && (qArchLiveData2 = c23529093sT.n) != null) {
                    qArchLiveData2.setValue(Boolean.FALSE);
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLJJIJIIJIL(MotionEvent motionEvent, TouchSide touchSide) {
                Intrinsics.checkNotNullParameter(touchSide, "touchSide");
            }
        };
        this.g = new AObjectS170S0100000_33(this, 311);
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1683990toY c1683990toY;
        QArchLiveData<Boolean> qArchLiveData;
        super.onBind(qModel);
        if (!(qModel instanceof C0Y56)) {
            return;
        }
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        InterfaceC2334408yZ gesture = null;
        if (interfaceC1684230tow != null) {
            gesture = interfaceC1684230tow.getGesture();
        }
        if ((gesture instanceof C1683990toY) && (c1683990toY = (C1683990toY) gesture) != null) {
            C1683920toR c1683920toR = this.c;
            if (c1683920toR != null) {
                if (c1683920toR.LIZ) {
                    c1683990toY.LL(this.f);
                } else if (c1683920toR.LIZIZ) {
                    c1683990toY.LJJL(this.f);
                }
            }
            C23529093s c23529093sT = T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.n) != null) {
                qArchLiveData.observeForever(this.g);
            }
        }
    }
}
