package com.ss.android.ugc.aweme.o.share.util;

import X.InterfaceC1345130l00;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.ClickMoreButtonEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS23S2300000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class ShareEventDispatcher implements InterfaceC1345130l00 {
    public final List<InterfaceC1345130l00> LIZ = new ArrayList();

    @Override // X.InterfaceC1345130l00
    public final void LIZ() {
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1345130l00 interfaceC1345130l00 = (InterfaceC1345130l00) it.next();
            LIZJ("onUserAction", interfaceC1345130l00, new ALambdaS859S0100000_28(interfaceC1345130l00, 480));
        }
    }

    public static void LIZJ(String callbackName, InterfaceC1345130l00 obj, Function0 function0) throws JSONException {
        try {
            function0.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.sha.uti.sha125", "rusaf1", "java/lang/Throwable", ProfileManager.VERSION);
            Intrinsics.checkNotNullParameter(callbackName, "callbackName");
            Intrinsics.checkNotNullParameter(obj, "obj");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", callbackName);
            jSONObject.put("listener", obj.getClass().getCanonicalName());
            jSONObject.put("message", th.getMessage());
            jSONObject.put("trace", ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            ApmAgent.monitorEvent("component_share_callback_error", jSONObject, null, null);
        }
    }

    @Override // X.InterfaceC1345130l00
    public final void LIZIZ(Aweme aweme, ClickMoreButtonEvent event, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1345130l00 interfaceC1345130l00 = (InterfaceC1345130l00) it.next();
            LIZJ("onMobShareAction", interfaceC1345130l00, new ALambdaS23S2300000_28(interfaceC1345130l00, aweme, event, enterFrom, enterMethod, 1));
        }
    }
}
