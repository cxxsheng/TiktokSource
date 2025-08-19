package com.ss.android.ugc.aweme.o.oplayer.modules.gesture;

import X.C0Y56;
import X.C1683980toX;
import X.C1683990toY;
import X.C23529093s;
import X.C23530093t;
import X.C2363361HWp;
import X.InterfaceC1684230tow;
import X.InterfaceC2334408yZ;
import X.InterfaceC2363391HWs;
import X.InterfaceC2363401HWt;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.DVideoGestureContainer;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DVideoGesturePresenter extends OBasePlayerPresenter {
    public final C1683980toX b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 599));
    public final C23530093t d = new InterfaceC2363391HWs() { // from class: X.093t
        @Override // X.InterfaceC2363391HWs
        public final void LIZIZ() {
            QArchLiveData<Boolean> qArchLiveData;
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.b) != null) {
                qArchLiveData.setValue(Boolean.TRUE);
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void LIZJ() {
            QArchLiveData<Boolean> qArchLiveData;
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.b) != null) {
                qArchLiveData.setValue(Boolean.FALSE);
            }
        }

        @Override // X.InterfaceC2363391HWs
        public void onTouchEvent(MotionEvent motionEvent) {
            QArchLiveData<MotionEvent> qArchLiveData;
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.f1309m) != null) {
                qArchLiveData.setValue(motionEvent);
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void onUp(MotionEvent motionEvent) {
            QArchLiveData<MotionEvent> qArchLiveData;
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.l) != null) {
                qArchLiveData.setValue(motionEvent);
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void LJJIZ(ScrollMode mode) {
            QArchLiveData<Boolean> qArchLiveData;
            Intrinsics.checkNotNullParameter(mode, "mode");
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.c) != null) {
                qArchLiveData.setValue(Boolean.FALSE);
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void LJJLJ(MotionEvent motionEvent) {
            QArchLiveData<Unit> qArchLiveData;
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.i) != null) {
                qArchLiveData.setValue(Unit.INSTANCE);
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void LJLJJL(ScrollMode mode) {
            QArchLiveData<Boolean> qArchLiveData;
            Intrinsics.checkNotNullParameter(mode, "mode");
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.c) != null) {
                qArchLiveData.setValue(Boolean.TRUE);
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void LLIIZ(MotionEvent motionEvent) {
            QArchLiveData<Unit> qArchLiveData;
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.h) != null) {
                qArchLiveData.setValue(Unit.INSTANCE);
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void LLILLL(C09F6 scaleParams) {
            QArchLiveData<C09F6> qArchLiveData;
            Intrinsics.checkNotNullParameter(scaleParams, "scaleParams");
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.a) != null) {
                qArchLiveData.setValue(scaleParams);
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void onLongPress(MotionEvent e) {
            QArchLiveData<MotionEvent> qArchLiveData;
            Intrinsics.checkNotNullParameter(e, "e");
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.j) != null) {
                qArchLiveData.setValue(e);
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void LLJJIJIIJIL(MotionEvent motionEvent, TouchSide touchSide) {
            QArchLiveData<Pair<MotionEvent, TouchSide>> qArchLiveData;
            Intrinsics.checkNotNullParameter(touchSide, "touchSide");
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.k) != null) {
                qArchLiveData.setValue(TuplesKt.to(motionEvent, touchSide));
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void LJJIJIIJI(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            QArchLiveData<Float> qArchLiveData;
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.g) != null) {
                qArchLiveData.setValue(Float.valueOf(f));
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void LJJL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            QArchLiveData<Float> qArchLiveData;
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.e) != null) {
                qArchLiveData.setValue(Float.valueOf(f));
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void LLILIL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            QArchLiveData<Float> qArchLiveData;
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.f) != null) {
                qArchLiveData.setValue(Float.valueOf(f));
            }
        }

        @Override // X.InterfaceC2363391HWs
        public final void LJJLL(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            QArchLiveData<Pair<Float, Float>> qArchLiveData;
            C23529093s c23529093sT = this.a.T();
            if (c23529093sT != null && (qArchLiveData = c23529093sT.d) != null) {
                qArchLiveData.setValue(TuplesKt.to(Float.valueOf(f), Float.valueOf(f2)));
            }
        }
    };

    public final C23529093s T() {
        return (C23529093s) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        DVideoGestureContainer dVideoGestureContainer;
        this.a = null;
        View view = getView();
        if ((view instanceof DVideoGestureContainer) && (dVideoGestureContainer = (DVideoGestureContainer) view) != null) {
            dVideoGestureContainer.setDetector(null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.093t] */
    public DVideoGesturePresenter(C1683980toX c1683980toX) {
        this.b = c1683980toX;
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1683980toX c1683980toX;
        DVideoGestureContainer dVideoGestureContainer;
        InterfaceC2334408yZ gesture;
        C1683990toY c1683990toY;
        super.onBind(qModel);
        if ((qModel instanceof C0Y56) && (c1683980toX = this.b) != null && c1683980toX.LIZ) {
            View view = getView();
            if (!(view instanceof DVideoGestureContainer) || (dVideoGestureContainer = (DVideoGestureContainer) view) == null || dVideoGestureContainer.getDetector() != null) {
                return;
            }
            InterfaceC1684230tow interfaceC1684230tow = this.a;
            if (interfaceC1684230tow != null) {
                gesture = interfaceC1684230tow.getGesture();
            } else {
                gesture = null;
            }
            if ((gesture instanceof C1683990toY) && (c1683990toY = (C1683990toY) gesture) != null) {
                C2363361HWp c2363361HWp = new C2363361HWp(getQContext().context(), c1683990toY.d);
                c2363361HWp.LJFF = new ALambdaS835S0100000_4(this, 600);
                C1683980toX params = this.b;
                Intrinsics.checkNotNullParameter(params, "params");
                c2363361HWp.LIZIZ = params;
                c1683990toY.e = c2363361HWp;
                InterfaceC2363401HWt interfaceC2363401HWt = c1683990toY.f;
                if (interfaceC2363401HWt != null) {
                    Intrinsics.checkNotNull(interfaceC2363401HWt);
                    c2363361HWp.LJ = interfaceC2363401HWt;
                    c1683990toY.f = null;
                }
                c1683990toY.LL(this.d);
                dVideoGestureContainer.setEnableDetectChildTouch(true);
                dVideoGestureContainer.setDetector(c2363361HWp);
            }
        }
    }
}
