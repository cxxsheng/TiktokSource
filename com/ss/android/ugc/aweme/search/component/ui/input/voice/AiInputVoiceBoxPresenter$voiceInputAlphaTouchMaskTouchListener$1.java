package com.ss.android.ugc.aweme.search.component.ui.input.voice;

import X.AbstractViewOnTouchListenerC1201650hGa;
import X.C1201820hGr;
import X.C2014707o6;
import X.RunnableC1201840hGt;
import android.view.MotionEvent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiVoiceInputExperiment;
import com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig;
import com.ss.android.ugc.aweme.search.component.ui.input.state.VoiceInputEndEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputVoiceBoxPresenter$voiceInputAlphaTouchMaskTouchListener$1 extends AbstractViewOnTouchListenerC1201650hGa {
    public boolean d;
    public final long e;
    public final RunnableC1201840hGt f;
    public final /* synthetic */ AiInputVoiceBoxPresenter g;

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LJ() {
        super.LJ();
        QmiHandler.removeCallbacks2(SearchTool.LJII(), this.f);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hGt] */
    public AiInputVoiceBoxPresenter$voiceInputAlphaTouchMaskTouchListener$1(final AiInputVoiceBoxPresenter aiInputVoiceBoxPresenter) {
        long pressInputboxInterval;
        this.g = aiInputVoiceBoxPresenter;
        SearchAiVoiceInputExperiment.Config config = aiInputVoiceBoxPresenter.f12085m;
        if (config != null) {
            pressInputboxInterval = config.getPressInputboxInterval();
        } else {
            pressInputboxInterval = 450;
        }
        this.e = pressInputboxInterval;
        this.f = new Runnable() { // from class: X.0hGt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NextLiveData<Unit> nextLiveData;
                this.a.d = true;
                C1201820hGr c1201820hGrA0 = aiInputVoiceBoxPresenter.a0();
                if (c1201820hGrA0 != null && (nextLiveData = c1201820hGrA0.c) != null) {
                    nextLiveData.setValue(Unit.INSTANCE);
                }
            }
        };
    }

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LIZIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.d = false;
        SearchTool.LJII().postDelayed(this.f, this.e);
    }

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LIZ(MotionEvent event) {
        C1201820hGr c1201820hGrA0;
        NextLiveData<VoiceInputEndEvent> nextLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        QmiHandler.removeCallbacks2(SearchTool.LJII(), this.f);
        if (this.d && (c1201820hGrA0 = this.g.a0()) != null && (nextLiveData = c1201820hGrA0.d) != null) {
            nextLiveData.setValue(VoiceInputEndEvent.TOUCH_CANCEL);
        }
    }

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LIZJ(MotionEvent event) {
        boolean z;
        NextLiveData<Unit> nextLiveData;
        NextLiveData<Unit> nextLiveData2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getY() >= 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.b) {
            this.b = z;
            if (this.d) {
                if (z) {
                    C1201820hGr c1201820hGrA0 = this.g.a0();
                    if (c1201820hGrA0 != null && (nextLiveData2 = c1201820hGrA0.e) != null) {
                        nextLiveData2.setValue(Unit.INSTANCE);
                        return;
                    }
                    return;
                }
                C1201820hGr c1201820hGrA02 = this.g.a0();
                if (c1201820hGrA02 == null || (nextLiveData = c1201820hGrA02.f) == null) {
                    return;
                }
                nextLiveData.setValue(Unit.INSTANCE);
                return;
            }
            if (z) {
                return;
            }
            QmiHandler.removeCallbacks2(SearchTool.LJII(), this.f);
        }
    }

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LIZLLL(MotionEvent event) {
        boolean shouldInterceptLogin;
        NextLiveData<VoiceInputEndEvent> nextLiveData;
        NextLiveData<VoiceInputEndEvent> nextLiveData2;
        Intrinsics.checkNotNullParameter(event, "event");
        QmiHandler.removeCallbacks2(SearchTool.LJII(), this.f);
        if (System.currentTimeMillis() - this.a > this.e && this.d) {
            if (this.b) {
                C1201820hGr c1201820hGrA0 = this.g.a0();
                if (c1201820hGrA0 != null && (nextLiveData2 = c1201820hGrA0.d) != null) {
                    nextLiveData2.setValue(VoiceInputEndEvent.NORMAL);
                    return;
                }
                return;
            }
            C1201820hGr c1201820hGrA02 = this.g.a0();
            if (c1201820hGrA02 == null || (nextLiveData = c1201820hGrA02.d) == null) {
                return;
            }
            nextLiveData.setValue(VoiceInputEndEvent.TOUCH_OUTSIDE);
            return;
        }
        if (!this.b) {
            return;
        }
        BaseAiInputConfig baseAiInputConfig = this.g.i;
        if (baseAiInputConfig != null) {
            shouldInterceptLogin = baseAiInputConfig.getShouldInterceptLogin();
        } else {
            shouldInterceptLogin = false;
        }
        C2014707o6.LIZ(QPresenterKt.getActivity(this.g), shouldInterceptLogin, new ALambdaS857S0100000_26(this.g, 861));
    }
}
