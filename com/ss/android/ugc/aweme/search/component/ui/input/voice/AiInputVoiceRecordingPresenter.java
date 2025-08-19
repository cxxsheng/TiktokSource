package com.ss.android.ugc.aweme.search.component.ui.input.voice;

import X.C0X3B;
import X.C1201280hFz;
import X.C1201640hGZ;
import X.C1201820hGr;
import X.C1202670hIE;
import X.C1381930lxM;
import X.C14HI;
import X.C938603ev;
import X.C954103hQ;
import X.InterfaceC1201170hFo;
import X.RunnableC953703hM;
import Y.AObserverS256S0100000_26;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiVoiceInputExperiment;
import com.ss.android.ugc.aweme.search.asr.ui.AsrVisualizerView;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.component.ui.input.state.VoiceInputEndEvent;
import com.ss.android.ugc.aweme.search.component.ui.input.voice.AiInputVoiceRecordingPresenter;
import com.ss.android.ugc.aweme.search.component.ui.mob.AiVoiceBoardCloseEvent;
import com.ss.android.ugc.aweme.search.component.ui.mob.AiVoiceBoardTimeEvent;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiViewUtils;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputVoiceRecordingPresenter extends BaseAiInputPresenter {
    public long o;
    public AsrVisualizerView s;

    /* renamed from: t, reason: collision with root package name */
    public View f12087t;
    public DuxTextView u;
    public TextView v;
    public View w;
    public String i = "";
    public String j = "";
    public String k = "";
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public final String f12086m = "press";
    public String n = "";
    public final SearchAiVoiceInputExperiment.Config p = SearchAiVoiceInputExperiment.LIZ;
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 864));
    public final RunnableC953703hM r = new Runnable() { // from class: X.03hM
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            AiInputVoiceRecordingPresenter aiInputVoiceRecordingPresenter = this.a;
            String string = QPresenterKt.getActivity(aiInputVoiceRecordingPresenter).getString(R.string.__res_0x7f11783c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            aiInputVoiceRecordingPresenter.getClass();
            DuxToastV2.INSTANCE.LJFF(QPresenterKt.getActivity(aiInputVoiceRecordingPresenter), new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        }
    };
    public final String x = "AiInputVoiceRecordingPresenter";

    public final C1201280hFz c0() {
        return (C1201280hFz) this.q.getValue();
    }

    public final void e0() {
        C1381930lxM.LIZ(getQContext().activity(), 50L);
    }

    public final String d0() {
        InputMode value;
        NextLiveData<InputMode> nextLiveData;
        SearchAiVoiceInputExperiment.Config config = this.p;
        if (config != null && config.getEnablePressInputboxStartAsr()) {
            C1201820hGr c1201820hGrA0 = a0();
            if (c1201820hGrA0 != null && (nextLiveData = c1201820hGrA0.h) != null) {
                value = nextLiveData.getValue();
            } else {
                value = null;
            }
            if (value == InputMode.MANUAL) {
                return "ai_chat_keyboard";
            }
            return "ai_chat_vioce_button";
        }
        return "";
    }

    public final void b0(VoiceInputEndEvent voiceInputEndEvent) {
        long jCurrentTimeMillis;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Unit> nextLiveData2;
        int i = C1201640hGZ.LIZ[voiceInputEndEvent.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    if (i == 5) {
                        c0().LIZ();
                        C1201820hGr c1201820hGrA0 = a0();
                        if (c1201820hGrA0 != null && (nextLiveData2 = c1201820hGrA0.g) != null) {
                            nextLiveData2.setValue(Unit.INSTANCE);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    c0().LJII();
                }
            } else {
                c0().LJII();
                String string = QPresenterKt.getActivity(this).getString(R.string.__res_0x7f11783a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DuxToastV2.INSTANCE.LJFF(QPresenterKt.getActivity(this), new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
            }
        } else {
            c0().LIZ();
            e0();
            this.k = this.i;
            this.l = this.j;
            this.n = d0();
        }
        C1201820hGr c1201820hGrA02 = a0();
        if (c1201820hGrA02 != null && (nextLiveData = c1201820hGrA02.a) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
        QmiHandler.removeCallbacks2(SearchTool.LJII(), this.r);
        View view = this.f12087t;
        if (view != null) {
            view.setVisibility(4);
        }
        View view2 = this.w;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        AsrVisualizerView asrVisualizerView = this.s;
        if (asrVisualizerView != null) {
            asrVisualizerView.setVisibility(4);
        }
        AsrVisualizerView asrVisualizerView2 = this.s;
        if (asrVisualizerView2 != null) {
            asrVisualizerView2.setAudioData(new byte[0]);
        }
        if (this.o > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.o;
        } else {
            jCurrentTimeMillis = 0;
        }
        AiVoiceBoardCloseEvent aiVoiceBoardCloseEvent = new AiVoiceBoardCloseEvent();
        aiVoiceBoardCloseEvent.LJJI("biz_type", LiveAudienceAvatarConfig.DEFAULT);
        C1202670hIE c1202670hIEX = X();
        String str9 = null;
        if (c1202670hIEX != null) {
            str = c1202670hIEX.b;
        } else {
            str = null;
        }
        aiVoiceBoardCloseEvent.LJJIJIIJI(str);
        aiVoiceBoardCloseEvent.LJJJLL(d0());
        C1202670hIE c1202670hIEX2 = X();
        if (c1202670hIEX2 != null) {
            str2 = c1202670hIEX2.e;
        } else {
            str2 = null;
        }
        aiVoiceBoardCloseEvent.LJLJLJ(str2);
        aiVoiceBoardCloseEvent.LJJI("vos_id", this.i);
        aiVoiceBoardCloseEvent.LJJI("vos_touch_type", this.j);
        aiVoiceBoardCloseEvent.LJJI("has_search", "0");
        boolean z = C0X3B.LIZ;
        String str10 = "fluid_board";
        if (z) {
            str3 = "fluid_board";
        } else {
            str3 = "blank_board";
        }
        aiVoiceBoardCloseEvent.LJLJL(str3);
        C1202670hIE c1202670hIEX3 = X();
        if (c1202670hIEX3 != null && (str7 = c1202670hIEX3.g) != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            C1202670hIE c1202670hIEX4 = X();
            if (c1202670hIEX4 != null) {
                str8 = c1202670hIEX4.f;
            } else {
                str8 = null;
            }
            PageFinder pageFinderVia = PageFinder.via(str8);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            aiVoiceBoardCloseEvent.LJJIIZ(btmSDK.createReportParams(str7, pageFinderVia));
        }
        aiVoiceBoardCloseEvent.post();
        AiVoiceBoardTimeEvent aiVoiceBoardTimeEvent = new AiVoiceBoardTimeEvent();
        C1202670hIE c1202670hIEX5 = X();
        if (c1202670hIEX5 != null) {
            str4 = c1202670hIEX5.b;
        } else {
            str4 = null;
        }
        aiVoiceBoardTimeEvent.LJJIJIIJI(str4);
        aiVoiceBoardTimeEvent.LJJJLL(d0());
        C1202670hIE c1202670hIEX6 = X();
        if (c1202670hIEX6 != null) {
            str5 = c1202670hIEX6.e;
        } else {
            str5 = null;
        }
        aiVoiceBoardTimeEvent.LJLJLJ(str5);
        if (jCurrentTimeMillis > 0) {
            aiVoiceBoardTimeEvent.LJJI("board_show_time", String.valueOf(jCurrentTimeMillis));
        }
        if (!z) {
            str10 = "blank_board";
        }
        aiVoiceBoardTimeEvent.LJLJL(str10);
        C1202670hIE c1202670hIEX7 = X();
        if (c1202670hIEX7 != null && (str6 = c1202670hIEX7.g) != null) {
            BtmSDK btmSDK2 = BtmSDK.INSTANCE;
            C1202670hIE c1202670hIEX8 = X();
            if (c1202670hIEX8 != null) {
                str9 = c1202670hIEX8.f;
            }
            PageFinder pageFinderVia2 = PageFinder.via(str9);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            aiVoiceBoardTimeEvent.LJJIIZ(btmSDK2.createReportParams(str6, pageFinderVia2));
        }
        aiVoiceBoardTimeEvent.post();
        this.i = "";
        this.j = "";
        c0().LIZ.LJIIL("");
        this.o = 0L;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<Unit> nextLiveData;
        NextLiveData<Unit> nextLiveData2;
        NextLiveData<VoiceInputEndEvent> nextLiveData3;
        NextLiveData<Unit> nextLiveData4;
        this.f12087t = getQuery().findViewByIdFromParent(R.id._3_v_res_0x7f0ac4a3);
        this.u = (DuxTextView) getQuery().findViewByIdFromParent(R.id.w1x);
        TextView textView = (TextView) getQuery().findViewByIdFromParent(R.id._3);
        if (textView != null) {
            textView.setMaxWidth(C14HI.LIZIZ(textView.getContext(), null, null) - (UnitUtils.dp2px(40) * 2));
        } else {
            textView = null;
        }
        this.v = textView;
        DuxTextView duxTextView = this.u;
        if (duxTextView != null) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(QPresenterKt.getActivity(this), R.color.__res_0x7f060198));
        }
        DuxTextView duxTextView2 = this.u;
        if (duxTextView2 != null) {
            Lazy lazy = SearchAiViewUtils.LIZ;
            duxTextView2.setTextSize(0, SearchAiViewUtils.LIZLLL(C938603ev.LIZ(13)));
        }
        this.s = (AsrVisualizerView) getQuery().findViewByIdFromParent(R.id._40a_res_0x7f0ac8cd);
        this.w = getQuery().findViewByIdFromParent(R.id.i___res_0x7f0a3fd7);
        InterfaceC1201170hFo interfaceC1201170hFo = c0().LIZ;
        interfaceC1201170hFo.LIZ().observe(interfaceC1201170hFo.getActivity(), new AObserverS256S0100000_26(this, 88));
        c0().LIZ.LJIILJJIL().observe(QPresenterKt.getActivity(this), new C954103hQ(new ALambdaS910S0100000_26(this, LivePhotoEditExperiments.DEFAULT)));
        C1201820hGr c1201820hGrA0 = a0();
        if (c1201820hGrA0 != null && (nextLiveData4 = c1201820hGrA0.c) != null) {
            nextLiveData4.observe(QPresenterKt.getActivity(this), new C954103hQ(new ALambdaS910S0100000_26(this, 501)));
        }
        C1201820hGr c1201820hGrA02 = a0();
        if (c1201820hGrA02 != null && (nextLiveData3 = c1201820hGrA02.d) != null) {
            nextLiveData3.observe(QPresenterKt.getActivity(this), new C954103hQ(new ALambdaS910S0100000_26(this, 502)));
        }
        C1201820hGr c1201820hGrA03 = a0();
        if (c1201820hGrA03 != null && (nextLiveData2 = c1201820hGrA03.e) != null) {
            nextLiveData2.observe(QPresenterKt.getActivity(this), new C954103hQ(new ALambdaS910S0100000_26(this, 503)));
        }
        C1201820hGr c1201820hGrA04 = a0();
        if (c1201820hGrA04 != null && (nextLiveData = c1201820hGrA04.f) != null) {
            nextLiveData.observe(QPresenterKt.getActivity(this), new C954103hQ(new ALambdaS910S0100000_26(this, BuildConfig.VERSION_CODE)));
        }
    }
}
