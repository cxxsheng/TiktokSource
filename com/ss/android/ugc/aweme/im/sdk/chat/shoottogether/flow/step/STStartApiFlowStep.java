package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step;

import X.AbstractC570130MHo;
import X.C0MHB;
import X.C570030MHe;
import X.InterfaceC570150MHq;
import X.InterfaceC570160MHr;
import com.ss.android.ugc.aweme.im.STShootResult;
import com.ss.android.ugc.aweme.im.ShootTogetherResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.context.STAIModelResult;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes6.dex */
public final class STStartApiFlowStep extends AbstractC570130MHo {
    public final boolean LIZIZ;

    @Override // X.AbstractC570130MHo
    public final FlowModuleTag LIZ() {
        return FlowModuleTag.START_SHOOT_TOGETHER;
    }

    public STStartApiFlowStep(boolean z) {
        this.LIZIZ = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    @Override // X.AbstractC570130MHo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final X.C0MHC r30, java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STStartApiFlowStep.LIZIZ(X.0MHC, java.lang.Object):void");
    }

    public final void LJ(C0MHB c0mhb, ShootTogetherResponse shootTogetherResponse, String str) {
        HashMap<String, C570030MHe> map;
        C570030MHe c570030MHe;
        Function0<Unit> function0;
        InterfaceC570150MHq handler;
        Function0<Unit> handler2;
        AIGroupItem aIGroupItem;
        boolean z = false;
        if (c0mhb != null && (aIGroupItem = c0mhb.LJFF) != null && aIGroupItem.isLoraTemplate()) {
            z = true;
        }
        if (z) {
            if (c0mhb != null) {
                STAIModelResult sTAIModelResult = c0mhb.LJII;
                if (sTAIModelResult != null && (handler2 = sTAIModelResult.getHandler()) != null) {
                    handler2.invoke();
                }
                STAIModelResult sTAIModelResult2 = c0mhb.LJII;
                if (sTAIModelResult2 != null) {
                    sTAIModelResult2.setHandler(null);
                }
            }
        } else if (shootTogetherResponse != null) {
            if (c0mhb != null) {
                STShootResult sTShootResult = c0mhb.LJI;
                if (sTShootResult != null && (handler = sTShootResult.getHandler()) != null) {
                    handler.onNext(shootTogetherResponse);
                }
                STShootResult sTShootResult2 = c0mhb.LJI;
                if (sTShootResult2 != null) {
                    sTShootResult2.setHandler(null);
                }
                map = c0mhb.LJIIIZ;
                if (map != null && (c570030MHe = (C570030MHe) TypeIntrinsics.asMutableMap(map).remove(str)) != null && (function0 = c570030MHe.LIZIZ) != null) {
                    function0.invoke();
                }
            }
        } else if (c0mhb != null) {
            map = c0mhb.LJIIIZ;
            if (map != null) {
                function0.invoke();
            }
        }
        InterfaceC570160MHr interfaceC570160MHr = this.LIZ;
        if (interfaceC570160MHr != null) {
            interfaceC570160MHr.LIZ(this, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(C0MHB c0mhb, String str, String str2, Throwable th) {
        InterfaceC570150MHq handler;
        Throwable th2;
        Function0<Unit> handler2;
        if (c0mhb != null) {
            STAIModelResult sTAIModelResult = c0mhb.LJII;
            if (sTAIModelResult != null && (handler2 = sTAIModelResult.getHandler()) != null) {
                handler2.invoke();
            }
            STShootResult sTShootResult = c0mhb.LJI;
            if (sTShootResult != null && (handler = sTShootResult.getHandler()) != null) {
                if (th == 0) {
                    th2 = new Throwable(str);
                } else {
                    th2 = th;
                }
                handler.onApiError(th2);
            }
            HashMap<String, C570030MHe> map = c0mhb.LJIIIZ;
            if (map != null) {
                TypeIntrinsics.asMutableMap(map).remove(str2);
            }
        }
        InterfaceC570160MHr interfaceC570160MHr = this.LIZ;
        if (interfaceC570160MHr != null) {
            if (th != 0) {
                str = th;
            }
            interfaceC570160MHr.LIZIZ(this, str);
        }
    }
}
