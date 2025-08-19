package com.ss.android.ugc.aweme.o.collect.util;

import X.InterfaceC1319840kLD;
import X.InterfaceC1341570kuG;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.collect.core.CollectAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS302S0300000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class CollectEventDispatcher implements InterfaceC1341570kuG {
    public final List<InterfaceC1341570kuG> LIZ = new ArrayList();

    @Override // X.InterfaceC1341570kuG
    public final void LIZ(CollectAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1341570kuG interfaceC1341570kuG = (InterfaceC1341570kuG) it.next();
            LJII("onUserAction", interfaceC1341570kuG, new ALambdaS553S0200000_28(interfaceC1341570kuG, action, 61));
        }
    }

    @Override // X.InterfaceC1341570kuG
    public final void LIZJ(CollectAction action) throws JSONException {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1341570kuG interfaceC1341570kuG = (InterfaceC1341570kuG) it.next();
            LJII("onCollectSuccess", interfaceC1341570kuG, new ALambdaS553S0200000_28(interfaceC1341570kuG, action, 59));
        }
    }

    @Override // X.InterfaceC1341570kuG
    public final void LIZLLL(CollectAction action) throws JSONException {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1341570kuG interfaceC1341570kuG = (InterfaceC1341570kuG) it.next();
            LJII("onCollectError", interfaceC1341570kuG, new ALambdaS553S0200000_28(interfaceC1341570kuG, action, 57));
        }
    }

    @Override // X.InterfaceC1341570kuG
    public final void LJ(Map<String, String> mobExtra) {
        Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1341570kuG interfaceC1341570kuG = (InterfaceC1341570kuG) it.next();
            LJII("onConfigCollectResponseComponent", interfaceC1341570kuG, new ALambdaS553S0200000_28(interfaceC1341570kuG, (InterfaceC1341570kuG) mobExtra, (Map<String, String>) 60));
        }
    }

    @Override // X.InterfaceC1341570kuG
    public final void LJFF(CollectAction action) throws JSONException {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1341570kuG interfaceC1341570kuG = (InterfaceC1341570kuG) it.next();
            LJII("onCollectFakeStateChange", interfaceC1341570kuG, new ALambdaS553S0200000_28(interfaceC1341570kuG, action, 58));
        }
    }

    @Override // X.InterfaceC1341570kuG
    public final void LIZIZ(Aweme aweme, CollectAction action) throws JSONException {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1341570kuG interfaceC1341570kuG = (InterfaceC1341570kuG) it.next();
            LJII("onSendRequest", interfaceC1341570kuG, new ALambdaS302S0300000_28(interfaceC1341570kuG, aweme, action, 8));
        }
    }

    public static void LJII(String callbackName, InterfaceC1341570kuG obj, Function0 function0) throws JSONException {
        try {
            function0.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.col.uti.col50", "rusaf1", "java/lang/Throwable", ProfileManager.VERSION);
            Intrinsics.checkNotNullParameter(callbackName, "callbackName");
            Intrinsics.checkNotNullParameter(obj, "obj");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", callbackName);
            jSONObject.put("listener", obj.getClass().getCanonicalName());
            jSONObject.put("message", th.getMessage());
            jSONObject.put("trace", ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            ApmAgent.monitorEvent("component_collect_callback_error", jSONObject, null, null);
        }
    }

    @Override // X.InterfaceC1341570kuG
    public final void LJI(final CollectAction action, final Aweme aweme, final InterfaceC1319840kLD params, final EventMapBuilder builder) throws JSONException {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            final InterfaceC1341570kuG interfaceC1341570kuG = (InterfaceC1341570kuG) it.next();
            LJII("onMobCollectAction", interfaceC1341570kuG, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.o.collect.util.CollectEventDispatcher$onMobCollectAction$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    interfaceC1341570kuG.LJI(action, aweme, params, builder);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
