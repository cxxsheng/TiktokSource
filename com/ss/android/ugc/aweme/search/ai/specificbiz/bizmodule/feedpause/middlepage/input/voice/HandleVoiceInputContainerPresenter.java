package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.input.voice;

import X.AbstractViewOnTouchListenerC1201650hGa;
import X.C1201390hGA;
import X.C1201600hGV;
import X.C1201610hGW;
import X.C1201620hGX;
import X.C1202160hHP;
import X.C1381930lxM;
import X.C954003hP;
import X.InterfaceC1201170hFo;
import X.RunnableC953503hK;
import Y.AObserverS256S0100000_26;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiVoiceInputExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.input.voice.HandleVoiceInputContainerPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.presenter.BaseAiPauseMiddlePresenter;
import com.ss.android.ugc.aweme.search.asr.ui.AsrVisualizerView;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.component.ui.input.state.VoiceInputEndEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class HandleVoiceInputContainerPresenter extends BaseAiPauseMiddlePresenter {
    public long c;
    public AsrVisualizerView h;
    public View i;
    public DuxTextView j;
    public String b = "";
    public final SearchAiVoiceInputExperiment.Config d = SearchAiVoiceInputExperiment.LIZ;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 603));
    public final C1201610hGW f = new AbstractViewOnTouchListenerC1201650hGa() { // from class: X.0hGW
        public final int d;

        @Override // X.AbstractViewOnTouchListenerC1201650hGa
        public final void LIZ(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.e.U(VoiceInputEndEvent.TOUCH_CANCEL);
        }

        {
            int pressInterval;
            SearchAiVoiceInputExperiment.Config config = this.e.d;
            if (config != null) {
                pressInterval = config.getPressInterval();
            } else {
                pressInterval = 50;
            }
            this.d = pressInterval;
        }

        @Override // X.AbstractViewOnTouchListenerC1201650hGa
        public final void LIZLLL(MotionEvent event) {
            VoiceInputEndEvent voiceInputEndEvent;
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
            this.e.U(voiceInputEndEvent);
        }

        @Override // X.AbstractViewOnTouchListenerC1201650hGa
        public final void LIZIZ(MotionEvent event) {
            NextLiveData<Boolean> nextLiveData;
            Intrinsics.checkNotNullParameter(event, "event");
            HandleVoiceInputContainerPresenter handleVoiceInputContainerPresenter = this.e;
            handleVoiceInputContainerPresenter.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append('_');
            sb.append(TeaAgent.getServerDeviceId());
            handleVoiceInputContainerPresenter.b = StringBuilderCache.release(sb);
            handleVoiceInputContainerPresenter.V().LIZ.LJIIL(handleVoiceInputContainerPresenter.b);
            handleVoiceInputContainerPresenter.V().LJI();
            if (handleVoiceInputContainerPresenter.V().LIZ.LJIIZILJ() && handleVoiceInputContainerPresenter.V().LIZIZ) {
                C1201600hGV c1201600hGVT = handleVoiceInputContainerPresenter.T();
                if (c1201600hGVT != null && (nextLiveData = c1201600hGVT.k) != null) {
                    nextLiveData.setValue(Boolean.TRUE);
                }
                handleVoiceInputContainerPresenter.c = System.currentTimeMillis();
                View view = handleVoiceInputContainerPresenter.i;
                if (view != null) {
                    view.setVisibility(0);
                }
                AsrVisualizerView asrVisualizerView = handleVoiceInputContainerPresenter.h;
                if (asrVisualizerView != null) {
                    asrVisualizerView.setBackgroundResource(R.drawable.__res_0x7f080a38);
                }
                DuxTextView duxTextView = handleVoiceInputContainerPresenter.j;
                if (duxTextView != null) {
                    duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(QPresenterKt.getActivity(handleVoiceInputContainerPresenter), R.color.__res_0x7f0617fa));
                }
                DuxTextView duxTextView2 = handleVoiceInputContainerPresenter.j;
                if (duxTextView2 != null) {
                    duxTextView2.setText(R.string.__res_0x7f117838);
                }
            }
            handleVoiceInputContainerPresenter.W();
        }

        @Override // X.AbstractViewOnTouchListenerC1201650hGa
        public final void LIZJ(MotionEvent event) {
            boolean z;
            NextLiveData<Boolean> nextLiveData;
            NextLiveData<Boolean> nextLiveData2;
            Intrinsics.checkNotNullParameter(event, "event");
            if (event.getY() >= 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z != this.b) {
                this.b = z;
                if (z) {
                    HandleVoiceInputContainerPresenter handleVoiceInputContainerPresenter = this.e;
                    AsrVisualizerView asrVisualizerView = handleVoiceInputContainerPresenter.h;
                    if (asrVisualizerView != null) {
                        asrVisualizerView.setBackgroundResource(R.drawable.__res_0x7f080a38);
                    }
                    DuxTextView duxTextView = handleVoiceInputContainerPresenter.j;
                    if (duxTextView != null) {
                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(QPresenterKt.getActivity(handleVoiceInputContainerPresenter), R.color.__res_0x7f0617fa));
                    }
                    DuxTextView duxTextView2 = handleVoiceInputContainerPresenter.j;
                    if (duxTextView2 != null) {
                        duxTextView2.setText(R.string.__res_0x7f117838);
                    }
                    C1201600hGV c1201600hGVT = handleVoiceInputContainerPresenter.T();
                    if (c1201600hGVT != null && (nextLiveData2 = c1201600hGVT.k) != null && Intrinsics.areEqual(nextLiveData2.getValue(), Boolean.TRUE)) {
                        handleVoiceInputContainerPresenter.W();
                        return;
                    }
                    return;
                }
                HandleVoiceInputContainerPresenter handleVoiceInputContainerPresenter2 = this.e;
                AsrVisualizerView asrVisualizerView2 = handleVoiceInputContainerPresenter2.h;
                if (asrVisualizerView2 != null) {
                    asrVisualizerView2.setBackgroundResource(R.drawable.__res_0x7f080a3a);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMoveOutside: ");
                sb.append(System.currentTimeMillis() - handleVoiceInputContainerPresenter2.c);
                C1200500hEj.LIZIZ("VoiceInputMode", StringBuilderCache.release(sb));
                DuxTextView duxTextView3 = handleVoiceInputContainerPresenter2.j;
                if (duxTextView3 != null) {
                    duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(QPresenterKt.getActivity(handleVoiceInputContainerPresenter2), R.color.__res_0x7f061bb8));
                }
                DuxTextView duxTextView4 = handleVoiceInputContainerPresenter2.j;
                if (duxTextView4 != null) {
                    duxTextView4.setText(R.string.__res_0x7f117839);
                }
                C1201600hGV c1201600hGVT2 = handleVoiceInputContainerPresenter2.T();
                if (c1201600hGVT2 == null || (nextLiveData = c1201600hGVT2.k) == null || !Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
                    return;
                }
                handleVoiceInputContainerPresenter2.W();
            }
        }
    };
    public final RunnableC953503hK g = new Runnable() { // from class: X.03hK
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            HandleVoiceInputContainerPresenter handleVoiceInputContainerPresenter = this.a;
            String string = QPresenterKt.getActivity(handleVoiceInputContainerPresenter).getString(R.string.__res_0x7f11783c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            handleVoiceInputContainerPresenter.getClass();
            DuxToastV2.INSTANCE.LJFF(QPresenterKt.getActivity(handleVoiceInputContainerPresenter), new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        }
    };

    public final C1201390hGA V() {
        return (C1201390hGA) this.e.getValue();
    }

    public final void W() {
        C1381930lxM.LIZ(getQContext().activity(), 50L);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1201600hGV c1201600hGVT = T();
        if (c1201600hGVT != null) {
            c1201600hGVT.l = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._3_v_res_0x7f0ac4a3);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w1x);
        this.h = (AsrVisualizerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._40a_res_0x7f0ac8cd);
        C1201600hGV c1201600hGVT = T();
        if (c1201600hGVT != null) {
            c1201600hGVT.l = this.f;
        }
        InterfaceC1201170hFo interfaceC1201170hFo = V().LIZ;
        interfaceC1201170hFo.LIZ().observe(interfaceC1201170hFo.getActivity(), new AObserverS256S0100000_26(this, 52));
        V().LIZ.LJIILJJIL().observe(QPresenterKt.getActivity(this), new C954003hP(new ALambdaS910S0100000_26(this, 329)));
    }

    public final void U(VoiceInputEndEvent voiceInputEndEvent) {
        NextLiveData<InputMode> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        int i = C1201620hGX.LIZ[voiceInputEndEvent.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    if (i == 5) {
                        V().LIZ();
                        LJ();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    V().LJII();
                }
            } else {
                V().LJII();
                String string = QPresenterKt.getActivity(this).getString(R.string.__res_0x7f11783a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DuxToastV2.INSTANCE.LJFF(QPresenterKt.getActivity(this), new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
            }
        } else {
            V().LIZ();
            W();
            SearchAiVoiceInputExperiment.Config config = this.d;
            if (config != null && config.getEnablePressInputboxStartAsr()) {
                C1201600hGV c1201600hGVT = T();
                if (c1201600hGVT != null && (nextLiveData = c1201600hGVT.i) != null) {
                    nextLiveData.getValue();
                }
                C1202160hHP c1202160hHP = InputMode.Companion;
            }
        }
        C1201600hGV c1201600hGVT2 = T();
        if (c1201600hGVT2 != null && (nextLiveData2 = c1201600hGVT2.k) != null) {
            nextLiveData2.setValue(Boolean.FALSE);
        }
        QmiHandler.removeCallbacks2(SearchTool.LJII(), this.g);
        View view = this.i;
        if (view != null) {
            view.setVisibility(4);
        }
        AsrVisualizerView asrVisualizerView = this.h;
        if (asrVisualizerView != null) {
            asrVisualizerView.setAudioData(new byte[0]);
        }
        if (this.c > 0) {
            System.currentTimeMillis();
        }
        this.b = "";
        V().LIZ.LJIIL("");
        this.c = 0L;
    }
}
