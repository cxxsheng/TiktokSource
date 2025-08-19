package com.ss.android.ugc.aweme.search.component.ui.input.voice;

import X.AbstractViewOnTouchListenerC1201650hGa;
import X.C0K2Q;
import X.C1201810hGq;
import X.C1201820hGr;
import X.C1202650hIC;
import X.C2014707o6;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiVoiceInputExperiment;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.component.ui.input.state.VoiceInputEndEvent;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputVoiceBoxPresenter extends BaseAiInputPresenter {
    public final BaseAiInputConfig i;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public final SearchAiVoiceInputExperiment.Config f12085m = SearchAiVoiceInputExperiment.LIZ;
    public final AiInputVoiceBoxPresenter$voiceInputBoxTouchListener$1 n = new AbstractViewOnTouchListenerC1201650hGa() { // from class: com.ss.android.ugc.aweme.search.component.ui.input.voice.AiInputVoiceBoxPresenter$voiceInputBoxTouchListener$1
        public final int d;

        {
            int pressInterval;
            SearchAiVoiceInputExperiment.Config config = this.e.f12085m;
            if (config != null) {
                pressInterval = config.getPressInterval();
            } else {
                pressInterval = 50;
            }
            this.d = pressInterval;
        }

        @Override // X.AbstractViewOnTouchListenerC1201650hGa
        public final void LIZ(MotionEvent event) {
            NextLiveData<VoiceInputEndEvent> nextLiveData;
            Intrinsics.checkNotNullParameter(event, "event");
            C1201820hGr c1201820hGrA0 = this.e.a0();
            if (c1201820hGrA0 != null && (nextLiveData = c1201820hGrA0.d) != null) {
                nextLiveData.setValue(VoiceInputEndEvent.TOUCH_CANCEL);
            }
        }

        @Override // X.AbstractViewOnTouchListenerC1201650hGa
        public final void LIZIZ(MotionEvent event) {
            boolean shouldInterceptLogin;
            Intrinsics.checkNotNullParameter(event, "event");
            BaseAiInputConfig baseAiInputConfig = this.e.i;
            if (baseAiInputConfig != null) {
                shouldInterceptLogin = baseAiInputConfig.getShouldInterceptLogin();
            } else {
                shouldInterceptLogin = false;
            }
            C2014707o6.LIZ(QPresenterKt.getActivity(this.e), shouldInterceptLogin, new ALambdaS857S0100000_26(this.e, 862));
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
                if (z) {
                    C1201820hGr c1201820hGrA0 = this.e.a0();
                    if (c1201820hGrA0 != null && (nextLiveData2 = c1201820hGrA0.e) != null) {
                        nextLiveData2.setValue(Unit.INSTANCE);
                        return;
                    }
                    return;
                }
                C1201820hGr c1201820hGrA02 = this.e.a0();
                if (c1201820hGrA02 == null || (nextLiveData = c1201820hGrA02.f) == null) {
                    return;
                }
                nextLiveData.setValue(Unit.INSTANCE);
            }
        }

        @Override // X.AbstractViewOnTouchListenerC1201650hGa
        public final void LIZLLL(MotionEvent event) {
            VoiceInputEndEvent voiceInputEndEvent;
            NextLiveData<VoiceInputEndEvent> nextLiveData;
            Intrinsics.checkNotNullParameter(event, "event");
            if (this.b) {
                if (System.currentTimeMillis() - this.a > this.d) {
                    voiceInputEndEvent = VoiceInputEndEvent.NORMAL;
                } else {
                    voiceInputEndEvent = VoiceInputEndEvent.TOUCH_INSUFFICIENT;
                }
            } else {
                voiceInputEndEvent = VoiceInputEndEvent.TOUCH_OUTSIDE;
            }
            C1201820hGr c1201820hGrA0 = this.e.a0();
            if (c1201820hGrA0 != null && (nextLiveData = c1201820hGrA0.d) != null) {
                nextLiveData.setValue(voiceInputEndEvent);
            }
        }
    };
    public final AiInputVoiceBoxPresenter$voiceInputAlphaTouchMaskTouchListener$1 o = new AiInputVoiceBoxPresenter$voiceInputAlphaTouchMaskTouchListener$1(this);
    public final C1201810hGq p = new C1201810hGq(this);

    public final void b0() {
        InputMode value;
        C1202650hIC c1202650hICZ;
        C1202650hIC c1202650hICZ2;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<String> nextLiveData2;
        NextLiveData<InputMode> nextLiveData3;
        C1201820hGr c1201820hGrA0 = a0();
        String value2 = null;
        if (c1201820hGrA0 != null && (nextLiveData3 = c1201820hGrA0.h) != null) {
            value = nextLiveData3.getValue();
        } else {
            value = null;
        }
        if (value == InputMode.MANUAL) {
            C1202650hIC c1202650hICZ3 = Z();
            if (c1202650hICZ3 != null && (nextLiveData2 = c1202650hICZ3.d) != null) {
                value2 = nextLiveData2.getValue();
            }
            if ((value2 == null || value2.length() == 0) && (((c1202650hICZ = Z()) == null || (nextLiveData = c1202650hICZ.f3062m) == null || !Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) && ((c1202650hICZ2 = Z()) == null || !c1202650hICZ2.Yk1()))) {
                View view = this.k;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = this.l;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(0);
                return;
            }
        }
        View view3 = this.k;
        if (view3 != null) {
            view3.setVisibility(4);
        }
        View view4 = this.l;
        if (view4 != null) {
            view4.setVisibility(4);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.search.component.ui.input.voice.AiInputVoiceBoxPresenter$voiceInputBoxTouchListener$1] */
    public AiInputVoiceBoxPresenter(BaseAiInputConfig baseAiInputConfig) {
        this.i = baseAiInputConfig;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Unit> nextLiveData;
        NextLiveData<InputMode> nextLiveData2;
        MutableLiveData<String> mutableLiveData;
        NextLiveData<String> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4z9_res_0x7f0ac8c8);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.n);
        }
        View viewFindViewByIdFromParent = getQuery().findViewByIdFromParent(R.id._4z7_res_0x7f0ac8c6);
        this.k = viewFindViewByIdFromParent;
        if (viewFindViewByIdFromParent != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewByIdFromParent, this.o);
        }
        View viewFindViewByIdFromParent2 = getQuery().findViewByIdFromParent(R.id.znr);
        this.l = viewFindViewByIdFromParent2;
        if (viewFindViewByIdFromParent2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewByIdFromParent2, this.p);
        }
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData4 = c1202650hICZ.f3062m) != null) {
            nextLiveData4.observe(QPresenterKt.getActivity(this), new C0K2Q(new ALambdaS910S0100000_26(this, 493)));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData3 = c1202650hICZ2.d) != null) {
            nextLiveData3.observe(QPresenterKt.getActivity(this), new C0K2Q(new ALambdaS910S0100000_26(this, 494)));
        }
        C1202650hIC c1202650hICZ3 = Z();
        if (c1202650hICZ3 != null && (mutableLiveData = c1202650hICZ3.n) != null) {
            mutableLiveData.observe(QPresenterKt.getActivity(this), new C0K2Q(new ALambdaS910S0100000_26(this, 495)));
        }
        C1201820hGr c1201820hGrA0 = a0();
        if (c1201820hGrA0 != null && (nextLiveData2 = c1201820hGrA0.h) != null) {
            nextLiveData2.observe(QPresenterKt.getActivity(this), new C0K2Q(new ALambdaS910S0100000_26(this, 496)));
        }
        C1201820hGr c1201820hGrA02 = a0();
        if (c1201820hGrA02 != null && (nextLiveData = c1201820hGrA02.g) != null) {
            nextLiveData.observe(QPresenterKt.getActivity(this), new C0K2Q(new ALambdaS910S0100000_26(this, 497)));
        }
    }
}
