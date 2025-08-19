package com.bytedance.android.shopping.abscontainer.commonbiz.module;

import X.AbstractC356380DrN;
import X.AbstractC356710Dru;
import X.C355550Dq2;
import X.C355770DqO;
import X.C355810DqS;
import X.InterfaceC355000Dp9;
import Y.ACListenerS40S0100000_2;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.WidgetName;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class QuitPageModule<STATE extends InterfaceC355000Dp9, PROPS extends C355810DqS> extends AbstractC356710Dru<STATE, PROPS> {
    public final String LIZIZ;

    @Override // X.AbstractC356710Dru
    public final String LJII() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC356710Dru
    public final void LJIJ() {
        C355770DqO c355770DqO;
        AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.MASK_BACKGROUND.getValue());
        if ((abstractC356380DrN instanceof C355770DqO) && (c355770DqO = (C355770DqO) abstractC356380DrN) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c355770DqO.LIZIZ, new ACListenerS40S0100000_2(new ALambdaS838S0100000_7((QuitPageModule) this, 158), 4621));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008c  */
    @Override // X.AbstractC356710Dru
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C356950DsI LJIIIIZZ() {
        /*
            r10 = this;
            X.0Dq2<STATE extends X.0Dot, PROPS extends X.0DqS> r0 = r10.LIZ
            X.0Dq4 r0 = r0.LIZLLL
            X.0Dpk r0 = r0.LIZJ()
            boolean r0 = r0.LJIIIZ()
            r3 = 1
            if (r0 == 0) goto L15
            X.0DsI r0 = new X.0DsI
            r0.<init>(r3)
            return r0
        L15:
            X.0Dq2<STATE extends X.0Dot, PROPS extends X.0DqS> r0 = r10.LIZ
            X.0Dq4 r0 = r0.LIZLLL
            X.0Dpk r1 = r0.LIZJ()
            java.lang.String r0 = "side_slip"
            java.lang.Object r1 = r1.LIZIZ(r0)
            boolean r0 = r1 instanceof java.util.Map
            r7 = 0
            if (r0 == 0) goto L8e
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L8f
            java.lang.String r0 = "target_component_name"
            java.lang.Object r5 = r1.get(r0)
        L32:
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto L8c
            java.lang.String r5 = (java.lang.String) r5
        L38:
            if (r1 == 0) goto L8a
            java.lang.String r0 = "target_yata_key"
            java.lang.Object r4 = r1.get(r0)
        L40:
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L88
            java.lang.String r4 = (java.lang.String) r4
        L46:
            if (r1 == 0) goto L86
            java.lang.String r0 = "quit_event_name"
            java.lang.Object r1 = r1.get(r0)
        L4e:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L55
            r7 = r1
            java.lang.String r7 = (java.lang.String) r7
        L55:
            r2 = 0
            if (r5 == 0) goto L84
            if (r4 == 0) goto L84
            if (r7 == 0) goto L84
            X.0Dq2<STATE extends X.0Dot, PROPS extends X.0DqS> r0 = r10.LIZ
            X.0Dq4 r0 = r0.LIZLLL
            X.0Dpk r0 = r0.LIZJ()
            X.0DoV r1 = com.bytedance.android.shopping.abscontainer.commonbiz.utils.TargetViewFinder.LIZ(r0, r5, r4)
            if (r1 == 0) goto L7e
            X.0Dq2<STATE extends X.0Dot, PROPS extends X.0DqS> r0 = r10.LIZ
            X.0Dq4 r0 = r0.LIZLLL
            X.0Dpk r4 = r0.LIZJ()
            r5 = 0
            java.lang.String r6 = r1.LIZ()
            java.lang.String r9 = "onBackKeyPressed"
            r8 = r5
            r4.LJII(r5, r6, r7, r8, r9)
        L7d:
            r2 = r3
        L7e:
            X.0DsI r0 = new X.0DsI
            r0.<init>(r2)
            return r0
        L84:
            r3 = 0
            goto L7d
        L86:
            r1 = r7
            goto L4e
        L88:
            r4 = r7
            goto L46
        L8a:
            r4 = r7
            goto L40
        L8c:
            r5 = r7
            goto L38
        L8e:
            r1 = r7
        L8f:
            r5 = r7
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.abscontainer.commonbiz.module.QuitPageModule.LJIIIIZZ():X.0DsI");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuitPageModule(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZIZ = "QuitPageModule";
    }
}
