package com.ss.android.ugc.aweme.search.component.ui.input.core;

import X.C08RM;
import X.C0K2M;
import X.C1201500hGL;
import X.C1201820hGr;
import X.C1202650hIC;
import X.C938603ev;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.content.SendBtnType;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputSendPresenter extends BaseAiInputPresenter {
    public View i;

    public final void b0() {
        InputMode value;
        NextLiveData<SendBtnType> nextLiveData;
        NextLiveData<SendBtnType> nextLiveData2;
        NextLiveData<Boolean> nextLiveData3;
        NextLiveData<SendBtnType> nextLiveData4;
        NextLiveData<SendBtnType> nextLiveData5;
        NextLiveData<String> nextLiveData6;
        NextLiveData<SendBtnType> nextLiveData7;
        NextLiveData<InputMode> nextLiveData8;
        C1201820hGr c1201820hGrA0 = a0();
        String value2 = null;
        if (c1201820hGrA0 != null && (nextLiveData8 = c1201820hGrA0.h) != null) {
            value = nextLiveData8.getValue();
        } else {
            value = null;
        }
        if (value == InputMode.VOICE) {
            C1202650hIC c1202650hICZ = Z();
            if (c1202650hICZ != null && (nextLiveData7 = c1202650hICZ.j) != null) {
                nextLiveData7.setValue(SendBtnType.GONE);
                return;
            }
            return;
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData6 = c1202650hICZ2.d) != null) {
            value2 = nextLiveData6.getValue();
        }
        if (value2 != null && value2.length() != 0) {
            C1202650hIC c1202650hICZ3 = Z();
            if (c1202650hICZ3 != null && (nextLiveData5 = c1202650hICZ3.j) != null) {
                nextLiveData5.setValue(SendBtnType.NORMAL);
                return;
            }
            return;
        }
        C1201500hGL c1201500hGLW = W();
        if (c1201500hGLW != null && (nextLiveData3 = c1201500hGLW.a) != null && Intrinsics.areEqual(nextLiveData3.getValue(), Boolean.TRUE)) {
            C1202650hIC c1202650hICZ4 = Z();
            if (c1202650hICZ4 == null || (nextLiveData4 = c1202650hICZ4.j) == null) {
                return;
            }
            nextLiveData4.setValue(SendBtnType.HALF_ALPHA);
            return;
        }
        C1202650hIC c1202650hICZ5 = Z();
        if (c1202650hICZ5 != null && c1202650hICZ5.Yk1()) {
            C1202650hIC c1202650hICZ6 = Z();
            if (c1202650hICZ6 == null || (nextLiveData2 = c1202650hICZ6.j) == null) {
                return;
            }
            nextLiveData2.setValue(SendBtnType.HALF_ALPHA);
            return;
        }
        C1202650hIC c1202650hICZ7 = Z();
        if (c1202650hICZ7 == null || (nextLiveData = c1202650hICZ7.j) == null) {
            return;
        }
        nextLiveData.setValue(SendBtnType.GONE);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewGroup.LayoutParams layoutParams;
        NextLiveData<SendBtnType> nextLiveData;
        NextLiveData<String> nextLiveData2;
        NextLiveData<InputMode> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xrz);
        if (C08RM.LIZ() || C08RM.LIZIZ()) {
            View view = this.i;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.height = (int) C938603ev.LIZ(28);
                marginLayoutParams.width = (int) C938603ev.LIZ(28);
            }
            View view2 = this.i;
            if (view2 != null) {
                view2.setBackgroundResource(R.drawable.__res_0x7f08532d);
            }
            View view3 = this.i;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
            }
            View view4 = this.i;
            if (view4 != null) {
                view4.requestLayout();
            }
        }
        View view5 = this.i;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.search.component.ui.input.core.AiInputSendPresenter.onBind.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    ViewEventTracker.onViewClick(view6);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view6);
                    } else {
                        OperateMonitor.onClick(view6, AnonymousClass1.class.getName());
                        LIZ(this, view6);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:140:0x0207  */
                /* JADX WARN: Removed duplicated region for block: B:157:0x0234  */
                /* JADX WARN: Removed duplicated region for block: B:183:0x027e  */
                /* JADX WARN: Removed duplicated region for block: B:186:0x02a1  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.ss.android.ugc.aweme.search.component.ui.input.core.AiInputSendPresenter.AnonymousClass1 r22, android.view.View r23) {
                    /*
                        Method dump skipped, instructions count: 779
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.component.ui.input.core.AiInputSendPresenter.AnonymousClass1.LIZ(com.ss.android.ugc.aweme.search.component.ui.input.core.AiInputSendPresenter$onBind$1, android.view.View):void");
                }
            });
        }
        C1201500hGL c1201500hGLW = W();
        if (c1201500hGLW != null && (nextLiveData4 = c1201500hGLW.a) != null) {
            nextLiveData4.observe(getQContext().lifecycleOwner(), new C0K2M(new ALambdaS910S0100000_26(this, 465)));
        }
        C1201820hGr c1201820hGrA0 = a0();
        if (c1201820hGrA0 != null && (nextLiveData3 = c1201820hGrA0.h) != null) {
            nextLiveData3.observe(getQContext().lifecycleOwner(), new C0K2M(new ALambdaS910S0100000_26(this, 466)));
        }
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData2 = c1202650hICZ.d) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C0K2M(new ALambdaS910S0100000_26(this, 467)));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData = c1202650hICZ2.j) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C0K2M(new ALambdaS910S0100000_26(this, 468)));
        }
        b0();
    }
}
