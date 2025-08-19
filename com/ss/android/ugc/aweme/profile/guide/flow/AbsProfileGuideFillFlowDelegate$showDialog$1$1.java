package com.ss.android.ugc.aweme.profile.guide.flow;

import X.InterfaceC1327290kXE;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public /* synthetic */ class AbsProfileGuideFillFlowDelegate$showDialog$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public AbsProfileGuideFillFlowDelegate$showDialog$1$1(Object obj) {
        super(1, obj, AbsProfileGuideFillFlowDelegate.class, "onDismiss", "onDismiss(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        AbsProfileGuideFillFlowDelegate absProfileGuideFillFlowDelegate = (AbsProfileGuideFillFlowDelegate) this.receiver;
        absProfileGuideFillFlowDelegate.getClass();
        switch (p0.hashCode()) {
            case -2004557874:
                if (p0.equals("click_previous")) {
                    InterfaceC1327290kXE interfaceC1327290kXE = absProfileGuideFillFlowDelegate.LIZIZ;
                    if (interfaceC1327290kXE != null) {
                        interfaceC1327290kXE.showDialog();
                        break;
                    } else {
                        Function1<? super Boolean, Unit> function1 = absProfileGuideFillFlowDelegate.LIZJ;
                        if (function1 != null) {
                            function1.invoke(Boolean.FALSE);
                        }
                        CrashlyticsWrapper.log("AbsProfileGuideFillFlowDelegate", "previous is null, but clicked");
                        break;
                    }
                }
                break;
            case -777079990:
                if (p0.equals("click_next")) {
                    if (absProfileGuideFillFlowDelegate.LIZ != null && !absProfileGuideFillFlowDelegate.LJI().needForceInterruptFlow()) {
                        InterfaceC1327290kXE interfaceC1327290kXE2 = absProfileGuideFillFlowDelegate.LIZ;
                        if (interfaceC1327290kXE2 != null) {
                            interfaceC1327290kXE2.showDialog();
                            break;
                        }
                    } else {
                        absProfileGuideFillFlowDelegate.LJIIIIZZ("end");
                        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116ecc);
                        Function1<? super Boolean, Unit> function12 = absProfileGuideFillFlowDelegate.LIZJ;
                        if (function12 != null) {
                            function12.invoke(Boolean.FALSE);
                            break;
                        }
                    }
                }
                break;
            case 1225693678:
                if (p0.equals("click_outside")) {
                    absProfileGuideFillFlowDelegate.LJIIIIZZ("click_blank");
                    Function1<? super Boolean, Unit> function13 = absProfileGuideFillFlowDelegate.LIZJ;
                    if (function13 != null) {
                        function13.invoke(Boolean.FALSE);
                        break;
                    }
                }
                break;
            case 1670365313:
                if (p0.equals("click_close")) {
                    absProfileGuideFillFlowDelegate.LJIIIIZZ("close");
                    Function1<? super Boolean, Unit> function14 = absProfileGuideFillFlowDelegate.LIZJ;
                    if (function14 != null) {
                        function14.invoke(Boolean.FALSE);
                        break;
                    }
                }
                break;
        }
    }
}
