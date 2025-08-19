package com.bytedance.ies.web.jsbridge2;

import O.O;
import X.AbstractC1520060pY9;
import X.C01ZE;
import X.C0IS0;
import X.C1429420nBx;
import X.C1429430nBy;
import X.C1519850pXo;
import X.C1520020pY5;
import X.C1520070pYA;
import X.C1520190pYM;
import X.C1520320pYZ;
import X.InterfaceC1520030pY6;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.processor.DouyinProvider;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.JsBridgeException;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class AbstractBridge {
    public static final Pattern LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[0-9a-zA-Z.]+$");
    public Context LIZ;
    public Set<IMethodInvocationListener> LIZIZ;
    public C1429430nBy LIZJ;
    public final TransmitHandler LIZLLL;
    public String LJ;
    public AbstractC1520060pY9 LJFF;
    public String LJI;
    public C1520190pYM LJII;
    public C0IS0 LJIIIIZZ;
    public final Map<String, C1520190pYM> LJIIIZ;
    public List<TimeLineEvent> LJIIJ;
    public final C1520070pYA LJIIJJI;
    public volatile boolean released;

    public abstract Context LJFF(Environment environment);

    public abstract String LJI();

    public abstract void LJIIIZ(Environment environment);

    public abstract void LJIIJ(String str);

    public View getHybridView() {
        return this.LJFF.LIZ();
    }

    public String getBizKey() {
        String str = this.LJI;
        if (str != null && !str.isEmpty()) {
            return this.LJI;
        }
        return "host";
    }

    public AbstractBridge() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbstractBridge_<init>_mainHandler");
        this.LIZLLL = transmitHandler;
        this.released = false;
        this.LJIIIZ = new HashMap();
        this.LJIIJJI = new C1520070pYA(this);
    }

    public void LJIILLIIL() {
        this.LJII.LJII();
        Iterator it = ((HashMap) this.LJIIIZ).values().iterator();
        while (it.hasNext()) {
            ((C1520190pYM) it.next()).LJII();
        }
        QmiHandler.removeCallbacksAndMessages2(this.LIZLLL, null);
        this.released = true;
    }

    public void LJIIJJI(JSONObject jSONObject) {
        LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public final void LJII(Js2JavaCall js2JavaCall) {
        DouyinProvider.LIZIZ().LIZ().LJ(this, js2JavaCall);
        LJIIIIZZ(js2JavaCall, true);
        UITrackerServiceImpl.LIZ().removeJSBInfo();
    }

    public void LJIILJJIL(final Js2JavaCall js2JavaCall) {
        if (this.released) {
            return;
        }
        C1519850pXo c1519850pXo = new C1519850pXo();
        c1519850pXo.LIZLLL();
        c1519850pXo.LIZ = TimeLineEvent.Constants.LABEL_PRE_CALL_ORIGIN_URL;
        final TimeLineEvent timeLineEventLIZIZ = c1519850pXo.LIZIZ();
        this.LIZLLL.post(new Runnable() { // from class: X.0pXy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.c.released) {
                    return;
                }
                Js2JavaCall js2JavaCall2 = js2JavaCall;
                if (js2JavaCall2 != null) {
                    ((CopyOnWriteArrayList) js2JavaCall2.LIZLLL).add(timeLineEventLIZIZ);
                }
                if (Js2JavaCall.LIZ(js2JavaCall)) {
                    if (js2JavaCall != null) {
                        C1519850pXo c1519850pXo2 = new C1519850pXo();
                        c1519850pXo2.LIZJ("call_invalid_2", MiPushCommandMessage.KEY_REASON);
                        c1519850pXo2.LIZ("label_abstract_bridge_reject", js2JavaCall.LIZLLL);
                        AbstractBridge abstractBridge = this.c;
                        String strLJI = abstractBridge.LJI();
                        Js2JavaCall js2JavaCall3 = js2JavaCall;
                        abstractBridge.LIZ(3, strLJI, js2JavaCall3.methodName, "call_invalid_2", js2JavaCall3.LIZLLL);
                        this.c.LIZLLL(C1429420nBx.LIZ(new JsBridgeException(js2JavaCall.LIZ, "Failed to parse invocation.")), js2JavaCall);
                        return;
                    }
                    return;
                }
                this.c.LJIILL(js2JavaCall);
            }
        });
    }

    public final void LIZIZ(Js2JavaCall js2JavaCall) {
        Iterator<IMethodInvocationListener> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onRejected(js2JavaCall, 2, (Object) null);
            } catch (AbstractMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.AbstractBridge", "callbackRejected", "java/lang/AbstractMethodError", ProfileManager.VERSION);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.web.jsb2.AbstractBridge", "callbackRejected", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void LJIILL(Js2JavaCall js2JavaCall) {
        C0IS0 c0is0;
        InterfaceC1520030pY6 interfaceC1520030pY6LIZ = JsBridge2.LJIIIIZZ.LIZ();
        if (interfaceC1520030pY6LIZ != null && interfaceC1520030pY6LIZ.LIZIZ(this.LJFF.LIZ(), LJI(), js2JavaCall)) {
            interfaceC1520030pY6LIZ.LIZ(this.LJFF.LIZ(), LJI(), js2JavaCall, this.LJIIJJI);
        } else {
            LJII(js2JavaCall);
        }
        if (js2JavaCall != null && !TextUtils.isEmpty(js2JavaCall.namespace) && (c0is0 = this.LJIIIIZZ) != null) {
            c0is0.LIZ(js2JavaCall.namespace, js2JavaCall.methodName);
        }
    }

    public final Js2JavaCall LIZJ(JSONObject jSONObject) {
        if (this.released) {
            return null;
        }
        String strOptString = jSONObject.optString("__callback_id");
        String strOptString2 = jSONObject.optString("func");
        String strLJI = LJI();
        if (strLJI == null) {
            LIZ(3, null, null, "url_empty", null);
            return null;
        }
        try {
            String string = JSONObjectProtectorUtils.getString(jSONObject, "__msg_type");
            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "params");
            String string3 = JSONObjectProtectorUtils.getString(jSONObject, "JSSDK");
            String strOptString3 = jSONObject.optString("namespace");
            String strOptString4 = jSONObject.optString("__iframe_url");
            Boolean boolValueOf = Boolean.valueOf(jSONObject.optBoolean("shouldHook", false));
            Js2JavaCall.Builder builder = Js2JavaCall.builder();
            builder.setVersion(string3);
            builder.setType(string);
            builder.setMethodName(strOptString2);
            builder.setParams(string2);
            builder.setCallbackId(strOptString);
            builder.setNamespace(strOptString3);
            builder.setIFrameUrl(strOptString4);
            builder.shouldHook(boolValueOf);
            return builder.build();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.AbstractBridge", "ccal", "org/json/JSONException", ProfileManager.VERSION);
            LIZ(3, strLJI, strOptString2, "params_invalid", null);
            return new Js2JavaCall(strOptString);
        }
    }

    public void LJIIL(String str, Js2JavaCall js2JavaCall) {
        LJIIJ(str);
    }

    public void LJIILIIL(JSONObject jSONObject, Js2JavaCall js2JavaCall) {
        LJIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), js2JavaCall);
    }

    public final void LJ(JSONObject jSONObject, Js2JavaCall js2JavaCall) throws JSONException {
        if (this.released || TextUtils.isEmpty(js2JavaCall.callbackId)) {
            return;
        }
        Boolean bool = js2JavaCall.LIZJ;
        if (bool != null && bool.booleanValue()) {
            return;
        }
        new C1519850pXo().LIZ("label_pre_callback_origin_url", js2JavaCall.LIZLLL);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", js2JavaCall.callbackId);
            jSONObject2.put("__params", jSONObject);
            LJIILIIL(jSONObject2, js2JavaCall);
            new C1519850pXo().LIZ("label_post_callback_origin_url", js2JavaCall.LIZLLL);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.AbstractBridge", "finishCall", "org/json/JSONException", ProfileManager.VERSION);
            LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), js2JavaCall);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r6, com.bytedance.ies.web.jsbridge2.Js2JavaCall r7) {
        /*
            r5 = this;
            boolean r0 = r5.released
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.String r0 = r7.callbackId
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Le
            return
        Le:
            java.lang.Boolean r0 = r7.LIZJ
            if (r0 == 0) goto L19
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L19
            return
        L19:
            X.0pXo r2 = new X.0pXo
            r2.<init>()
            java.util.List<com.bytedance.ies.web.jsbridge2.TimeLineEvent> r1 = r7.LIZLLL
            java.lang.String r0 = "label_pre_callback_origin_url"
            r2.LIZ(r0, r1)
            java.lang.String r0 = "{"
            boolean r0 = r6.startsWith(r0)
            java.lang.String r3 = "}"
            if (r0 == 0) goto L35
            boolean r0 = r6.endsWith(r3)
            if (r0 != 0) goto L45
        L35:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Illegal callback data: "
            java.lang.String r0 = r0.concat(r6)
            r1.<init>(r0)
            boolean r0 = X.C1429440nBz.LIZ
            if (r0 == 0) goto L45
            throw r1
        L45:
            java.util.regex.Pattern r1 = com.bytedance.ies.web.jsbridge2.AbstractBridge.LJIIL
            java.lang.String r0 = r7.callbackId
            java.util.regex.Matcher r0 = r1.matcher(r0)
            boolean r0 = r0.matches()
            if (r0 == 0) goto L75
            X.0pYZ r1 = com.bytedance.ies.web.jsbridge2.JsBridge2.LJIIJ
            java.lang.Object r0 = r1.LIZ()
            if (r0 == 0) goto L6a
            java.lang.Object r1 = r1.LIZ()
            X.0pY8 r1 = (X.InterfaceC1520050pY8) r1
            com.bytedance.ies.web.jsbridge2.SwitchConfigEnum r0 = com.bytedance.ies.web.jsbridge2.SwitchConfigEnum.XSS_CALLBACK_ID_SWITCH
            boolean r0 = r1.LIZ(r0)
            if (r0 == 0) goto L6a
            goto L75
        L6a:
            java.lang.String r2 = "{\"__msg_type\":\"callback\",\"__callback_id\":\""
            java.lang.String r1 = r7.callbackId
            java.lang.String r0 = "\",\"__params\":"
            java.lang.String r0 = O.O.C(r2, r1, r0, r6, r3)
            goto La8
        L75:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L7b
            r3.<init>(r6)     // Catch: java.lang.Exception -> L7b
            goto L8c
        L7b:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.web.jsb2.AbstractBridge"
            java.lang.String r2 = "finishCall"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
        L8c:
            X.01ZE r2 = new X.01ZE
            r2.<init>()
            java.lang.String r1 = "__msg_type"
            java.lang.String r0 = "callback"
            r2.LIZ(r0, r1)
            java.lang.String r1 = "__callback_id"
            java.lang.String r0 = r7.callbackId
            r2.LIZ(r0, r1)
            java.lang.String r0 = "__params"
            r2.LIZ(r3, r0)
            java.lang.String r0 = r2.LIZIZ()
        La8:
            r5.LJIIL(r0, r7)
            X.0pXo r2 = new X.0pXo
            r2.<init>()
            java.util.List<com.bytedance.ies.web.jsbridge2.TimeLineEvent> r1 = r7.LIZLLL
            java.lang.String r0 = "label_post_callback_origin_url"
            r2.LIZ(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.web.jsbridge2.AbstractBridge.LIZLLL(java.lang.String, com.bytedance.ies.web.jsbridge2.Js2JavaCall):void");
    }

    public final <T> void LJIIZILJ(String str, T t2) {
        String strC;
        JSONObject jSONObject;
        if (this.released) {
            return;
        }
        if ((t2 instanceof JSONObject) || (t2 instanceof JSONArray)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("__msg_type", "event");
                jSONObject2.put("__event_id", str);
                jSONObject2.put("__params", t2);
                LJIIJJI(jSONObject2);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.AbstractBridge", "senjse", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        String strLIZIZ = this.LIZJ.LIZIZ(t2);
        C1520320pYZ c1520320pYZ = JsBridge2.LJIIJ;
        if (c1520320pYZ.LIZ() != null && c1520320pYZ.LIZ().LIZ(SwitchConfigEnum.XSS_CALLBACK_ID_SWITCH)) {
            try {
                jSONObject = new JSONObject(strLIZIZ);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.web.jsb2.AbstractBridge", "senjse", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            C01ZE c01ze = new C01ZE();
            c01ze.LIZ("event", "__msg_type");
            c01ze.LIZ(str, "__event_id");
            c01ze.LIZ(jSONObject, "__params");
            strC = c01ze.LIZIZ();
        } else {
            strC = O.C("{\"__msg_type\":\"event\",\"__event_id\":\"", str, "\",\"__params\":", strLIZIZ, "}");
        }
        LJIIJ(strC);
    }

    public final void LJIIIIZZ(Js2JavaCall js2JavaCall, boolean z) {
        String strLJI;
        String str;
        C1520190pYM c1520190pYM;
        String strRelease;
        if (this.released) {
            return;
        }
        String str2 = js2JavaCall.LIZIZ;
        if (str2 != null && !str2.isEmpty()) {
            strLJI = js2JavaCall.LIZIZ;
        } else {
            strLJI = LJI();
        }
        C1519850pXo c1519850pXo = new C1519850pXo();
        if (strLJI == null) {
            str = "null";
        } else {
            str = strLJI;
        }
        c1519850pXo.LIZJ(str, "url");
        c1519850pXo.LIZ(TimeLineEvent.Constants.LABEL_CALL_ORIGIN_URL, js2JavaCall.LIZLLL);
        if (strLJI == null) {
            return;
        }
        String str3 = js2JavaCall.namespace;
        if (!TextUtils.equals(str3, this.LJ) && !TextUtils.isEmpty(str3)) {
            c1520190pYM = (C1520190pYM) ((HashMap) this.LJIIIZ).get(str3);
        } else {
            c1520190pYM = this.LJII;
        }
        if (c1520190pYM == null) {
            C1519850pXo c1519850pXo2 = new C1519850pXo();
            c1519850pXo2.LIZJ("unknown_namespace", MiPushCommandMessage.KEY_REASON);
            c1519850pXo2.LIZ("label_abstract_bridge_reject", js2JavaCall.LIZLLL);
            LIZ(2, LJI(), js2JavaCall.methodName, "unknown_namespace", js2JavaCall.LIZLLL);
            LIZIZ(js2JavaCall);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Namespace ");
            sb.append(js2JavaCall.namespace);
            sb.append(" unknown.");
            LIZLLL(C1429420nBx.LIZ(new JsBridgeException(-4, StringBuilderCache.release(sb))), js2JavaCall);
            return;
        }
        CallContext callContext = new CallContext();
        callContext.url = strLJI;
        callContext.context = this.LIZ;
        callContext.callHandler = c1520190pYM;
        callContext.hybridView = this.LJFF.LIZ();
        callContext.needCheckPermission = z;
        callContext.bizKey = this.LJI;
        try {
            C1520020pY5 c1520020pY5LJFF = c1520190pYM.LJFF(js2JavaCall, callContext);
            if (c1520020pY5LJFF == null) {
                C1519850pXo c1519850pXo3 = new C1519850pXo();
                String strRelease2 = "not_registered_1";
                if (!this.released) {
                    strRelease = "not_registered_1";
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("not_registered_1");
                    sb2.append("_release");
                    strRelease = StringBuilderCache.release(sb2);
                }
                c1519850pXo3.LIZJ(strRelease, MiPushCommandMessage.KEY_REASON);
                c1519850pXo3.LIZ("label_abstract_bridge_reject", js2JavaCall.LIZLLL);
                String strLJI2 = LJI();
                String str4 = js2JavaCall.methodName;
                if (this.released) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("not_registered_1");
                    sb3.append("_release");
                    strRelease2 = StringBuilderCache.release(sb3);
                }
                LIZ(2, strLJI2, str4, strRelease2, js2JavaCall.LIZLLL);
                LIZIZ(js2JavaCall);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Function ");
                sb4.append(js2JavaCall.methodName);
                sb4.append(" is not registered.");
                LIZLLL(C1429420nBx.LIZ(new JsBridgeException(-2, StringBuilderCache.release(sb4))), js2JavaCall);
                return;
            }
            if (c1520020pY5LJFF.LIZ) {
                JSONObject jSONObject = c1520020pY5LJFF.LIZJ;
                if (jSONObject != null) {
                    LJ(jSONObject, js2JavaCall);
                } else {
                    LIZLLL(c1520020pY5LJFF.LIZIZ, js2JavaCall);
                }
            }
            String strLJI3 = LJI();
            String str5 = js2JavaCall.methodName;
            List<TimeLineEvent> list = js2JavaCall.LIZLLL;
            Iterator<IMethodInvocationListener> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().onInvoked(strLJI3, str5, new TimeLineEventSummary(JsBridge2.LJIIIZ, this.LJIIJ, list));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.AbstractBridge", "hcal", "java/lang/Exception", ProfileManager.VERSION);
            LIZLLL(C1429420nBx.LIZ(e), js2JavaCall);
        }
    }

    public final void LIZ(int i, String str, String str2, String str3, List list) {
        Iterator<IMethodInvocationListener> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onRejected(str, str2, i, str3, new TimeLineEventSummary(JsBridge2.LJIIIZ, this.LJIIJ, list));
        }
    }
}
