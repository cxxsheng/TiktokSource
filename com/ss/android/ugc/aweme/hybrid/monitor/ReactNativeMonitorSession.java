package com.ss.android.ugc.aweme.hybrid.monitor;

import X.AbstractC20310814Sp;
import X.C0WC6;
import X.C1546360qEZ;
import X.C19907012nx;
import X.C19907312o0;
import X.C1GZ9;
import X.C1GZI;
import X.C1GZN;
import X.InterfaceC1409250mfQ;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hybrid.monitor.utils.FetcherType;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ReactNativeMonitorSession extends UnitAbstractSession implements InterfaceC1409250mfQ {
    public final Lazy LJIIIIZZ;

    @Override // X.AbstractC1551070qMA, X.InterfaceC1555080qSd
    public final void LJIIJJI(String id, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        super.LJIIJJI(id, z);
        System.currentTimeMillis();
        C1GZN c1gznLJIIZILJ = LJIIZILJ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", "load_url");
        LJJI(c1gznLJIIZILJ, "hybrid_app_monitor_load_url_event", jSONObject, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactNativeMonitorSession(Uri uri, C1546360qEZ providerFactory, Map<String, String> customCategories) {
        super(uri, providerFactory, customCategories);
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(customCategories, "customCategories");
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS882S0100000_51(this, 242));
    }

    @Override // X.InterfaceC1409250mfQ
    public void onTimingEvent(String event, long j, Map<String, Long> eventsMap) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventsMap, "eventsMap");
        C1GZN c1gznLJIIZILJ = LJIIZILJ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", event);
        List<C19907012nx> list = C19907312o0.LIZ;
        LJJI(c1gznLJIIZILJ, "hybrid_app_monitor_rn_timeline_event", jSONObject, C19907312o0.LIZIZ(event, new JSONObject(eventsMap), FetcherType.RN_TIMING), null);
    }

    @Override // X.InterfaceC1546450qEi
    public final void LJIILJJIL(String serviceName, String triggerFrom, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        C1GZN c1gznLJIIZILJ = LJIIZILJ();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("trigger", triggerFrom);
        if (jSONObject != null) {
            C0WC6.LIZ(jSONObject4, jSONObject);
        }
        LJJI(c1gznLJIIZILJ, serviceName, jSONObject4, jSONObject2, jSONObject3);
    }

    @Override // com.ss.android.ugc.aweme.hybrid.monitor.UnitAbstractSession
    public final void LJJI(AbstractC20310814Sp identifier, String eventName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        try {
            LJJIII(identifier, eventName, jSONObject, jSONObject2, jSONObject3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hy.mon.rea30", "r", "java/lang/Exception", ProfileManager.VERSION);
            LJJII(identifier.getUrl(), "rn", e);
        }
    }

    public final void LJJIII(AbstractC20310814Sp abstractC20310814Sp, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        String str2;
        Object value = this.LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C1GZ9 c1gz9 = (C1GZ9) value;
        String url = abstractC20310814Sp.getUrl();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("type", "rn");
        if (this.LJ.LIZ(C1GZI.class) == null) {
            str2 = "origin";
        } else {
            str2 = "fallback";
        }
        jSONObject.put("is_fallback", str2);
        C0WC6.LIZ(jSONObject, abstractC20310814Sp.getFormatData());
        C1GZI c1gzi = (C1GZI) this.LJ.LIZ(C1GZI.class);
        if (c1gzi != null) {
            C0WC6.LIZ(jSONObject, new C1GZN(c1gzi.LJIIZILJ().b, "original_", null, 4).getFormatData());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        JSONObject jSONObject4 = new JSONObject();
        if (jSONObject2 != null) {
            C0WC6.LIZ(jSONObject4, jSONObject2);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        if (jSONObject3 != null) {
            C0WC6.LIZ(jSONObject5, jSONObject3);
        }
        c1gz9.LJ(null, url, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
        Object value2 = this.LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((ITTLiveWebViewMonitorHelper) value2).LIZJ(null);
    }
}
