package com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit;

import X.C1049530dJE;
import X.C1055690dTA;
import X.C1059240dYt;
import X.C1059410dZA;
import X.C1060190daQ;
import X.C1060220daT;
import X.C1063430dfe;
import X.C1063740dg9;
import X.InterfaceC1037470czm;
import X.InterfaceC1049540dJF;
import X.InterfaceC1058480dXf;
import X.InterfaceC1060210daS;
import X.InterfaceC1060550db0;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.experiment.CommentComponentCommunicateNewSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentPadInputLineFixSettings;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS38S0001000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class PortraitInputBarEditViewModel extends C1060220daT implements InterfaceC1060550db0 {
    public static final int o = DuxUnitExtensionKt.dp2px(10);

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final InterfaceC1037470czm hl1() {
        if (!CommentComponentCommunicateNewSettings.LIZ()) {
            return null;
        }
        return this;
    }

    @Override // X.C1060220daT, com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel
    public final void pl1() {
        InputFunctionConfig inputFunctionConfig;
        super.pl1();
        C1055690dTA c1055690dTA = this.g;
        if (c1055690dTA != null) {
            inputFunctionConfig = c1055690dTA.A;
        } else {
            inputFunctionConfig = null;
        }
        if (!C1059410dZA.LIZ(inputFunctionConfig)) {
            ll1(AFLambdaS382S0000000_24.get$arr$(41));
        } else {
            if (!C1059240dYt.LIZ() || !((Boolean) CommentPadInputLineFixSettings.LIZ.getValue()).booleanValue()) {
                return;
            }
            ll1(AFLambdaS382S0000000_24.get$arr$(42));
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel
    public final void ol1() {
        this.f8992m = true;
        if (this.g.f2865t) {
            C1063430dfe c1063430dfe = new C1063430dfe(false, true);
            if (!CommentComponentCommunicateNewSettings.LIZ()) {
                C1060190daQ c1060190daQ = InterfaceC1060210daS.d0;
                C1055690dTA c1055690dTA = this.g;
                c1060190daQ.getClass();
                InterfaceC1060210daS interfaceC1060210daSLIZ = C1060190daQ.LIZ(c1055690dTA);
                if (interfaceC1060210daSLIZ != null) {
                    interfaceC1060210daSLIZ.TJ(c1063430dfe);
                }
            } else {
                InterfaceC1060210daS interfaceC1060210daS = (InterfaceC1060210daS) al1(InterfaceC1060210daS.class);
                if (interfaceC1060210daS != null) {
                    interfaceC1060210daS.TJ(c1063430dfe);
                }
            }
            C1049530dJE c1049530dJE = InterfaceC1049540dJF.Y1;
            C1055690dTA c1055690dTA2 = this.g;
            c1049530dJE.getClass();
            InterfaceC1049540dJF interfaceC1049540dJFLIZ = C1049530dJE.LIZ(c1055690dTA2);
            if (interfaceC1049540dJFLIZ != null) {
                interfaceC1049540dJFLIZ.BD();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortraitInputBarEditViewModel(C1055690dTA inputContext, C1063740dg9 initialState) {
        Fragment fragment;
        super(inputContext, initialState);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        if (!CommentComponentCommunicateNewSettings.LIZ() && (fragment = inputContext.e) != null) {
            StateViewModel.jl1(InterfaceC1060550db0.class, this, fragment);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Integer] */
    @Override // X.InterfaceC1060550db0
    public final void r80(boolean z, boolean z2) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        if (!z) {
            int i = this.g.z;
            if (i > 0) {
                objectRef.element = Integer.valueOf(i);
                this.g.z = 0;
            }
            InterfaceC1058480dXf interfaceC1058480dXfNl1 = nl1();
            if (interfaceC1058480dXfNl1 == null || interfaceC1058480dXfNl1.Wm() != o) {
                objectRef2.element = Integer.valueOf(o);
            }
            if (z2) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.PortraitInputBarEditViewModel$adjustEditForWordCount$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.ll1(new ALambdaS497S0200000_24(objectRef2, objectRef, (Ref.ObjectRef<Integer>) 44));
                    }
                });
                return;
            } else {
                ll1(new ALambdaS497S0200000_24(objectRef2, (Ref.ObjectRef<Integer>) objectRef, (Ref.ObjectRef<Integer>) 45));
                return;
            }
        }
        final int iDp2px = UnitUtils.dp2px(56.0d);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "PortraitInputBarEditViewModel_adjustEditForWordCount");
        transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.PortraitInputBarEditViewModel$adjustEditForWordCount$3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iHU;
                InterfaceC1058480dXf interfaceC1058480dXfNl12 = this.a.nl1();
                int iHU2 = 0;
                if (interfaceC1058480dXfNl12 != null) {
                    iHU = interfaceC1058480dXfNl12.hU();
                } else {
                    iHU = 0;
                }
                if (iHU < iDp2px) {
                    InterfaceC1058480dXf interfaceC1058480dXfNl13 = this.a.nl1();
                    if (interfaceC1058480dXfNl13 == null || interfaceC1058480dXfNl13.Hu0() <= 2) {
                        PortraitInputBarEditViewModel portraitInputBarEditViewModel = this.a;
                        C1055690dTA c1055690dTA = portraitInputBarEditViewModel.g;
                        InterfaceC1058480dXf interfaceC1058480dXfNl14 = portraitInputBarEditViewModel.nl1();
                        if (interfaceC1058480dXfNl14 != null) {
                            iHU2 = interfaceC1058480dXfNl14.hU();
                        }
                        c1055690dTA.z = iHU2;
                        this.a.ll1(new ALambdaS38S0001000_24(iDp2px, 12));
                    }
                }
            }
        });
        InterfaceC1058480dXf interfaceC1058480dXfNl12 = nl1();
        if (interfaceC1058480dXfNl12 != null && interfaceC1058480dXfNl12.Wm() == 0) {
            return;
        }
        ll1(AFLambdaS382S0000000_24.get$arr$(40));
    }
}
