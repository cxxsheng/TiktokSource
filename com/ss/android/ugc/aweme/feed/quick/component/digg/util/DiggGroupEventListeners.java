package com.ss.android.ugc.aweme.feed.quick.component.digg.util;

import X.InterfaceC20267514By;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS159S0400000_40;
import kotlin.jvm.internal.ALambdaS16S2400000_40;
import kotlin.jvm.internal.ALambdaS314S0300000_40;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class DiggGroupEventListeners implements InterfaceC20267514By {
    public final List<InterfaceC20267514By> LIZ = new ArrayList();

    @Override // X.InterfaceC20267514By
    public final void LIZIZ(DiggAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC20267514By interfaceC20267514By = (InterfaceC20267514By) it.next();
            LJIIIZ("onUnloginDigg", interfaceC20267514By, new ALambdaS565S0200000_40(interfaceC20267514By, action, 16));
        }
    }

    @Override // X.InterfaceC20267514By
    public final void LJII(DiggAction action) throws JSONException {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC20267514By interfaceC20267514By = (InterfaceC20267514By) it.next();
            LJIIIZ("onUserAction", interfaceC20267514By, new ALambdaS565S0200000_40(interfaceC20267514By, action, 17));
        }
    }

    @Override // X.InterfaceC20267514By
    public final void LIZLLL(Aweme aweme, DiggAction action) throws JSONException {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC20267514By interfaceC20267514By = (InterfaceC20267514By) it.next();
            LJIIIZ("onSendRequest", interfaceC20267514By, new ALambdaS314S0300000_40(interfaceC20267514By, aweme, action, 5));
        }
    }

    @Override // X.InterfaceC20267514By
    public final void LJFF(Aweme aweme, DiggAction action) throws JSONException {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC20267514By interfaceC20267514By = (InterfaceC20267514By) it.next();
            LJIIIZ("onRequestSuccess", interfaceC20267514By, new ALambdaS314S0300000_40(interfaceC20267514By, aweme, action, 4));
        }
    }

    @Override // X.InterfaceC20267514By
    public final void LJIIIIZZ(Aweme aweme, DiggAction action) throws JSONException {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC20267514By interfaceC20267514By = (InterfaceC20267514By) it.next();
            LJIIIZ("onActionSuccess", interfaceC20267514By, new ALambdaS314S0300000_40(interfaceC20267514By, aweme, action, 3));
        }
    }

    @Override // X.InterfaceC20267514By
    public final void LIZ(Aweme aweme, DiggAction action, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC20267514By interfaceC20267514By = (InterfaceC20267514By) it.next();
            LJIIIZ("onRequestFailed", interfaceC20267514By, new ALambdaS159S0400000_40(interfaceC20267514By, aweme, action, th, 4));
        }
    }

    @Override // X.InterfaceC20267514By
    public final void LJ(Aweme aweme, DiggAction action, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC20267514By interfaceC20267514By = (InterfaceC20267514By) it.next();
            LJIIIZ("onActionFailed", interfaceC20267514By, new ALambdaS159S0400000_40(interfaceC20267514By, aweme, action, th, 3));
        }
    }

    public static void LJIIIZ(String callbackName, InterfaceC20267514By obj, Function0 function0) throws JSONException {
        try {
            function0.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.com3.dig1.uti.dig15", "rusaf1", "java/lang/Throwable", ProfileManager.VERSION);
            Intrinsics.checkNotNullParameter(callbackName, "callbackName");
            Intrinsics.checkNotNullParameter(obj, "obj");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", callbackName);
            jSONObject.put("listener", obj.getClass().getCanonicalName());
            jSONObject.put("message", th.getMessage());
            jSONObject.put("trace", ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            ApmAgent.monitorEvent("component_digg_callback_error", jSONObject, null, null);
        }
    }

    @Override // X.InterfaceC20267514By
    public final void LIZJ(Aweme aweme, DiggAction action, EventJsonBuilder jsonBuilder, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(jsonBuilder, "jsonBuilder");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC20267514By interfaceC20267514By = (InterfaceC20267514By) it.next();
            LJIIIZ("onMobDiggActionLegacy", interfaceC20267514By, new ALambdaS16S2400000_40(interfaceC20267514By, aweme, action, jsonBuilder, enterFrom, enterMethod, 1));
        }
    }

    @Override // X.InterfaceC20267514By
    public final void LJI(Aweme aweme, DiggAction action, LikeVideoEvent event, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC20267514By interfaceC20267514By = (InterfaceC20267514By) it.next();
            LJIIIZ("onMobDiggAction", interfaceC20267514By, new ALambdaS16S2400000_40(interfaceC20267514By, aweme, action, event, enterFrom, enterMethod, 0));
        }
    }
}
