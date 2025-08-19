package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1705250uMq;
import X.C1705260uMr;
import X.C1705300uMv;
import X.C1705410uN6;
import X.C558860LpB;
import X.InterfaceC1728110uxi;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ImAddCardShowAndClickMobSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ExposeMobServiceLogic extends RipsServiceLogic {
    public static boolean e;
    public final SessionInfo c;
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        if (C1705410uN6.LIZIZ) {
            TransmitHandler transmitHandler = C1705410uN6.LIZ;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
            C1705410uN6.LJ.run();
        }
        C1705410uN6.LIZIZ = false;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onStop() {
        super.onStop();
        String conversationId = this.c.getConversationId();
        Map<String, C1705260uMr> map = C1705250uMq.LIZ;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1705260uMr c1705260uMrLIZ = C1705250uMq.LIZIZ;
        if (c1705260uMrLIZ == null) {
            c1705260uMrLIZ = C1705250uMq.LIZ(conversationId);
        }
        c1705260uMrLIZ.LIZLLL = false;
        Handler handler = c1705260uMrLIZ.LJ;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
        }
        c1705260uMrLIZ.LJIILIIL.run();
        if (ImAddCardShowAndClickMobSettings.LIZ()) {
            ((C1705300uMv) this.d.getValue()).LIZLLL(this.c.getConversationId(), "ExposeMobServiceLogic");
        }
        if (!PlatformAbility.LIZIZ.getApplication().isAppBackground()) {
            if (C1705410uN6.LIZIZ) {
                TransmitHandler transmitHandler = C1705410uN6.LIZ;
                if (transmitHandler != null) {
                    QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                }
                C1705410uN6.LJ.run();
            }
            C1705410uN6.LIZIZ = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        TransmitHandler transmitHandler;
        Handler handler;
        super.onResume();
        if (ImAddCardShowAndClickMobSettings.LIZ()) {
            ((C1705300uMv) this.d.getValue()).LJ(this.c.getConversationId(), "ExposeMobServiceLogic");
        }
        String conversationId = this.c.getConversationId();
        Map<String, C1705260uMr> map = C1705250uMq.LIZ;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1705250uMq.LIZIZ = C1705250uMq.LIZ.remove(conversationId);
        C1705260uMr c1705260uMrLIZ = C1705250uMq.LIZ(conversationId);
        c1705260uMrLIZ.LIZLLL = true;
        c1705260uMrLIZ.LJFF.clear();
        c1705260uMrLIZ.LIZJ.clear();
        c1705260uMrLIZ.LJIIIIZZ.clear();
        c1705260uMrLIZ.LJIIIZ.clear();
        c1705260uMrLIZ.LJIIJ.clear();
        c1705260uMrLIZ.LJIIJJI.clear();
        if (c1705260uMrLIZ.LJ == null) {
            TransmitHandler transmitHandler2 = new TransmitHandler(C558860LpB.LIZ());
            QmiHandler.setName2(transmitHandler2, "IMChatManager_initMobMessageShow");
            c1705260uMrLIZ.LJ = transmitHandler2;
        }
        Handler handler2 = c1705260uMrLIZ.LJ;
        if (handler2 != null) {
            QmiHandler.removeCallbacksAndMessages2(handler2, null);
        }
        if (c1705260uMrLIZ.LIZLLL && (handler = c1705260uMrLIZ.LJ) != null) {
            handler.postDelayed(c1705260uMrLIZ.LJIILIIL, 500L);
        }
        if (!C1705410uN6.LIZIZ) {
            C1705410uN6.LIZIZ = true;
            C1705410uN6.LIZJ.clear();
            C1705410uN6.LIZLLL.clear();
            if (C1705410uN6.LIZ == null) {
                Looper looper = NoticeSessionUtilsKt.LIZIZ.getLooper();
                Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
                TransmitHandler transmitHandler3 = new TransmitHandler(looper);
                QmiHandler.setName2(transmitHandler3, "IMMessageExposureHelper_startMobMessageExposure_mobHandler");
                C1705410uN6.LIZ = transmitHandler3;
            }
            TransmitHandler transmitHandler4 = C1705410uN6.LIZ;
            if (transmitHandler4 != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler4, null);
            }
            if (C1705410uN6.LIZIZ && (transmitHandler = C1705410uN6.LIZ) != null) {
                transmitHandler.postDelayed(C1705410uN6.LJ, 500L);
            }
        }
        e = this.c.getFromHalfScreen();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposeMobServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 677));
    }
}
