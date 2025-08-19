package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt;

import X.C01N3;
import X.C08IT;
import X.C08VK;
import X.C08W8;
import X.C0MZ8;
import X.C1707880uR5;
import X.C1717290ugG;
import X.C2171008Vt;
import X.InterfaceC2170908Vs;
import X.RunnableC2170708Vq;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusUI;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbReadSendStatusOptExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ImImageView;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ReadSendStatusUI extends BasicReadSendStatusUI {
    public ImImageView i;
    public final RunnableC2170708Vq j;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI
    public final void LJ() {
        super.LJ();
        ThreadUtils.LIZ(this.j);
        if (this.e) {
            Collection<View> collection = C08IT.LIZ;
            ImImageView imImageView = this.i;
            if (imImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                imImageView = null;
            }
            C08IT.LIZ(imImageView);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI
    public final void LJFF(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.y04);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImImageView imImageView = (ImImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.i = imImageView;
        ImImageView imImageView2 = null;
        if (imImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            imImageView = null;
        }
        imImageView.setVisibility(8);
        C0MZ8 c0mz8 = new C0MZ8();
        View[] viewArr = new View[1];
        ImImageView imImageView3 = this.i;
        if (imImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            imImageView2 = imImageView3;
        }
        viewArr[0] = imImageView2;
        c0mz8.LJIIJ(viewArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.08Vq] */
    public ReadSendStatusUI(C08VK sendStatusInitializer, C2171008Vt context) {
        super(sendStatusInitializer, context);
        Intrinsics.checkNotNullParameter(sendStatusInitializer, "sendStatusInitializer");
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new Runnable() { // from class: X.08Vq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ReadSendStatusUI readSendStatusUI = this.a;
                ThreadUtils.LIZ(readSendStatusUI.j);
                readSendStatusUI.LIZIZ(new ALambdaS835S0100000_4(readSendStatusUI, 323));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI
    public final void LIZLLL(Message msg, InterfaceC2170908Vs controller) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(controller, "controller");
        super.LIZLLL(msg, controller);
        View view = this.d;
        if (view != null) {
            C1707880uR5.LJFF(view);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI
    public final void LIZJ(Message msg, C1717290ugG statusUIState) {
        long jCurrentTimeMillis;
        List<Integer> listLIZIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(statusUIState, "statusUIState");
        String msg2 = String.valueOf(statusUIState.LIZ);
        IMLog iMLog = IMLog.LIZ;
        Intrinsics.checkNotNullParameter(msg2, "msg");
        int i = C08W8.LIZ[statusUIState.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                ThreadUtils.LIZ(this.j);
                if (this.e) {
                    ImImageView imImageView = this.i;
                    ImImageView imImageView2 = null;
                    if (imImageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusView");
                        imImageView = null;
                    }
                    imImageView.setVisibility(8);
                    Collection<View> collection = C08IT.LIZ;
                    ImImageView imImageView3 = this.i;
                    if (imImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    } else {
                        imImageView2 = imImageView3;
                    }
                    C08IT.LIZ(imImageView2);
                    return;
                }
                return;
            }
            ThreadUtils.LIZ(this.j);
            LIZIZ(new ALambdaS835S0100000_4(this, 325));
            return;
        }
        if (NetworkStateManager.getInstance().LIZ()) {
            C2171008Vt c2171008Vt = this.b;
            c2171008Vt.getClass();
            Long l = (Long) ((LinkedHashMap) c2171008Vt.LIZ).get(msg.getUuid());
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 < 0) {
                C2171008Vt c2171008Vt2 = this.b;
                c2171008Vt2.getClass();
                if (!c2171008Vt2.LIZ.containsKey(msg.getUuid())) {
                    c2171008Vt2.LIZ.put(msg.getUuid(), Long.valueOf(System.currentTimeMillis()));
                }
                jCurrentTimeMillis2 = 0;
            }
            C01N3 c01n3 = ImAbReadSendStatusOptExperiment.LIZ;
            if (jCurrentTimeMillis2 < ImAbReadSendStatusOptExperiment.LIZ(msg.getMsgType()) && ((listLIZIZ = ((C01N3) ImAbReadSendStatusOptExperiment.LIZIZ.getValue()).LIZIZ()) == null || !listLIZIZ.contains(Integer.valueOf(msg.getMsgType())))) {
                ThreadUtils.LIZ(this.j);
                ThreadUtils.LIZJ(ImAbReadSendStatusOptExperiment.LIZ(msg.getMsgType()) - jCurrentTimeMillis2, this.j);
                LIZIZ(new ALambdaS835S0100000_4(this, 324));
                return;
            }
        }
        ThreadUtils.LIZ(this.j);
        LIZIZ(new ALambdaS835S0100000_4(this, 323));
    }
}
