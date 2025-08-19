package com.ss.android.ugc.aweme.search.component.ui.input.plus;

import X.C08RM;
import X.C0K2P;
import X.C1201500hGL;
import X.C1201820hGr;
import X.C1202310hHe;
import X.C1202650hIC;
import X.C1202670hIE;
import X.C1203040hIp;
import Y.ACListenerS63S0100000_26;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import java.util.List;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputPlusPresenter extends BaseAiInputPresenter {
    public View i;
    public DuxImageView j;

    public final void b0() {
        boolean zAreEqual;
        InputMode value;
        NextLiveData<InputMode> nextLiveData;
        MutableLiveData<C1202310hHe> mutableLiveData;
        C1202310hHe value2;
        List<String> list;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<String> nextLiveData3;
        String value3;
        NextLiveData<Boolean> nextLiveData4;
        C1203040hIp c1203040hIpV = V();
        if (c1203040hIpV != null && (nextLiveData4 = c1203040hIpV.a) != null) {
            zAreEqual = Intrinsics.areEqual(nextLiveData4.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            View view = this.i;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData3 = c1202650hICZ.d) != null && (value3 = nextLiveData3.getValue()) != null && value3.length() > 0) {
            View view2 = this.i;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        C1201500hGL c1201500hGLW = W();
        if (c1201500hGLW != null && (nextLiveData2 = c1201500hGLW.a) != null && Intrinsics.areEqual(nextLiveData2.getValue(), Boolean.TRUE)) {
            View view3 = this.i;
            if (view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && c1202650hICZ2.Yk1()) {
            View view4 = this.i;
            if (view4 != null) {
                view4.setVisibility(8);
                return;
            }
            return;
        }
        C1203040hIp c1203040hIpV2 = V();
        if (c1203040hIpV2 != null && (mutableLiveData = c1203040hIpV2.d) != null && (value2 = mutableLiveData.getValue()) != null && (list = value2.LJ) != null && list.contains("image_input")) {
            View view5 = this.i;
            if (view5 != null) {
                view5.setVisibility(8);
                return;
            }
            return;
        }
        C1201820hGr c1201820hGrA0 = a0();
        if (c1201820hGrA0 != null && (nextLiveData = c1201820hGrA0.h) != null) {
            value = nextLiveData.getValue();
        } else {
            value = null;
        }
        if (value == InputMode.VOICE) {
            View view6 = this.i;
            if (view6 != null) {
                view6.setVisibility(0);
                return;
            }
            return;
        }
        View view7 = this.i;
        if (view7 == null) {
            return;
        }
        view7.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        String str;
        String str2;
        String str3;
        MutableLiveData<C1202310hHe> mutableLiveData;
        NextLiveData<String> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<InputMode> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        NextLiveData<Boolean> nextLiveData5;
        NextLiveData<Boolean> nextLiveData6;
        String str4;
        String str5;
        String str6;
        this.j = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.s1v);
        boolean z = true;
        if (C08RM.LIZ != 1) {
            z = false;
        }
        String str7 = null;
        if (!z && !C08RM.LIZIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.s1w);
            this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            AiInputButtonShowEvent aiInputButtonShowEvent = new AiInputButtonShowEvent();
            C1202670hIE c1202670hIEX = X();
            if (c1202670hIEX != null) {
                str4 = c1202670hIEX.b;
            } else {
                str4 = null;
            }
            aiInputButtonShowEvent.LJJIJIIJI(str4);
            C1202670hIE c1202670hIEX2 = X();
            if (c1202670hIEX2 != null) {
                str5 = c1202670hIEX2.e;
            } else {
                str5 = null;
            }
            aiInputButtonShowEvent.LJLJLLL(str5);
            aiInputButtonShowEvent.LJLL("plus_sign");
            C1202670hIE c1202670hIEX3 = X();
            if (c1202670hIEX3 != null && (str6 = c1202670hIEX3.g) != null) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                C1202670hIE c1202670hIEX4 = X();
                if (c1202670hIEX4 != null) {
                    str7 = c1202670hIEX4.f;
                }
                PageFinder pageFinderVia = PageFinder.via(str7);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                aiInputButtonShowEvent.LJJIIZ(btmSDK.createReportParams(str6, pageFinderVia));
            }
            aiInputButtonShowEvent.post();
        } else {
            DuxImageView duxImageView = this.j;
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.__res_0x7f085377);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.s1w);
            this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            AiInputButtonShowEvent aiInputButtonShowEvent2 = new AiInputButtonShowEvent();
            C1202670hIE c1202670hIEX5 = X();
            if (c1202670hIEX5 != null) {
                str = c1202670hIEX5.b;
            } else {
                str = null;
            }
            aiInputButtonShowEvent2.LJJIJIIJI(str);
            C1202670hIE c1202670hIEX6 = X();
            if (c1202670hIEX6 != null) {
                str2 = c1202670hIEX6.e;
            } else {
                str2 = null;
            }
            aiInputButtonShowEvent2.LJLJLLL(str2);
            aiInputButtonShowEvent2.LJLL("overt_shoot");
            C1202670hIE c1202670hIEX7 = X();
            if (c1202670hIEX7 != null && (str3 = c1202670hIEX7.g) != null) {
                BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                C1202670hIE c1202670hIEX8 = X();
                if (c1202670hIEX8 != null) {
                    str7 = c1202670hIEX8.f;
                }
                PageFinder pageFinderVia2 = PageFinder.via(str7);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                aiInputButtonShowEvent2.LJJIIZ(btmSDK2.createReportParams(str3, pageFinderVia2));
            }
            aiInputButtonShowEvent2.post();
        }
        View view = this.i;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS63S0100000_26(this, 54));
        }
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData6 = c1202650hICZ.g) != null) {
            nextLiveData6.observe(getQContext().lifecycleOwner(), new C0K2P(new ALambdaS910S0100000_26(this, 487)));
        }
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData5 = c1202650hICZ2.o) != null) {
            nextLiveData5.observe(getQContext().lifecycleOwner(), new C0K2P(new ALambdaS910S0100000_26(this, 488)));
        }
        C1203040hIp c1203040hIpV = V();
        if (c1203040hIpV != null && (nextLiveData4 = c1203040hIpV.a) != null) {
            nextLiveData4.observe(getQContext().lifecycleOwner(), new C0K2P(new ALambdaS910S0100000_26(this, 489)));
        }
        C1201820hGr c1201820hGrA0 = a0();
        if (c1201820hGrA0 != null && (nextLiveData3 = c1201820hGrA0.h) != null) {
            nextLiveData3.observe(getQContext().lifecycleOwner(), new C0K2P(new ALambdaS910S0100000_26(this, 490)));
        }
        C1201500hGL c1201500hGLW = W();
        if (c1201500hGLW != null && (nextLiveData2 = c1201500hGLW.a) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C0K2P(new ALambdaS910S0100000_26(this, 491)));
        }
        C1202650hIC c1202650hICZ3 = Z();
        if (c1202650hICZ3 != null && (nextLiveData = c1202650hICZ3.d) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C0K2P(new ALambdaS910S0100000_26(this, 492)));
        }
        C1203040hIp c1203040hIpV2 = V();
        if (c1203040hIpV2 != null && (mutableLiveData = c1203040hIpV2.d) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C0K2P(new ALambdaS910S0100000_26(this, 486)));
        }
    }
}
