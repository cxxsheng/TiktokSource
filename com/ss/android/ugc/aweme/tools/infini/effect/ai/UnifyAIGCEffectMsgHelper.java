package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import O.O;
import X.C1022980ccP;
import X.C1776250wDM;
import X.C1G59;
import X.C417950GKg;
import X.C417970GKi;
import X.InterfaceC418140GKz;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.ToolsAigcEffectMessageMaxLength;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UnifyAIGCEffectMsgHelper {
    public final InterfaceC418140GKz LIZ;
    public final INLEMediaRuntime LIZIZ;
    public final Function0<Boolean> LIZJ;
    public long LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public C417950GKg LJIIIZ;

    public final void LIZ(C417970GKi result) {
        boolean z;
        Intrinsics.checkNotNullParameter(result, "result");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", "AIGCServerResult");
        List<AigcMedia> list = result.LIZ;
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            for (AigcMedia aigcMedia : list) {
                String type = aigcMedia.getType();
                if (Intrinsics.areEqual(type, "image")) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", "image");
                    jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, aigcMedia.getPath());
                    C1022980ccP.LIZ(MiPushMessage.KEY_EXTRA, aigcMedia.getExtra(), jSONObject2);
                    jSONArray.put(jSONObject2);
                } else if (Intrinsics.areEqual(type, UGCMonitor.TYPE_VIDEO)) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("type", UGCMonitor.TYPE_VIDEO);
                    jSONObject3.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, aigcMedia.getPath());
                    C1022980ccP.LIZ(MiPushMessage.KEY_EXTRA, aigcMedia.getExtra(), jSONObject3);
                    jSONArray.put(jSONObject3);
                }
            }
        }
        JSONObject jSONObject4 = result.LIZIZ;
        if (jSONObject4 != null) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("type", "json");
            jSONObject5.put("data", jSONObject4);
            jSONArray.put(jSONObject5);
        }
        jSONObject.put("resource", jSONArray);
        C1022980ccP.LIZ("output_extra", result.LIZLLL, jSONObject);
        C1022980ccP.LIZ("effect_extra", result.LIZJ, jSONObject);
        LIZJ(jSONObject);
    }

    public final void LIZJ(JSONObject serverResultJson) throws JSONException {
        Intrinsics.checkNotNullParameter(serverResultJson, "serverResultJson");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("interface", "messageExchange");
        jSONObject.put("stickerName", "AIGCCreation");
        jSONObject.put("data", serverResultJson);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() > ToolsAigcEffectMessageMaxLength.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AIGCServerResult");
            sb.append((String) this.LJ.getValue());
            String strRelease = StringBuilderCache.release(sb);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("resource", serverResultJson.optJSONObject("resource"));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            LIZLLL(strRelease, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, this.LIZJ.invoke().booleanValue());
            serverResultJson.remove("resource");
            serverResultJson.put("resource_key", strRelease);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
        C1G59.LJII(C1776250wDM.LIZIZ, "aigc_unify", "xhgg sendAIGCServerResultEffectMsg::msg=" + strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 + "  isGlobal=" + this.LIZJ.invoke().booleanValue());
        InterfaceC418140GKz interfaceC418140GKz = this.LIZ;
        if (interfaceC418140GKz != null) {
            long j = this.LIZLLL;
            this.LIZLLL = 1 + j;
            interfaceC418140GKz.LJJIIZI(69, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, 69L, j, this.LIZJ.invoke().booleanValue());
        }
    }

    public final void LIZIZ(List<AigcMedia> medias, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(medias, "medias");
        JSONArray jSONArray = new JSONArray();
        for (AigcMedia aigcMedia : medias) {
            String type = aigcMedia.getType();
            if (Intrinsics.areEqual(type, "image")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "image");
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, aigcMedia.getPath());
                C1022980ccP.LIZ(MiPushMessage.KEY_EXTRA, aigcMedia.getExtra(), jSONObject);
                jSONArray.put(jSONObject);
            } else if (Intrinsics.areEqual(type, UGCMonitor.TYPE_VIDEO)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", UGCMonitor.TYPE_VIDEO);
                jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, aigcMedia.getPath());
                C1022980ccP.LIZ(MiPushMessage.KEY_EXTRA, aigcMedia.getExtra(), jSONObject2);
                jSONArray.put(jSONObject2);
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("status", "AIGCResource");
        jSONObject3.put("resource", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("interface", "messageExchange");
        jSONObject4.put("stickerName", "AIGCCreation");
        jSONObject4.put("data", jSONObject3);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() > ToolsAigcEffectMessageMaxLength.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AIGCResources");
            sb.append((String) this.LJ.getValue());
            String strRelease = StringBuilderCache.release(sb);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("resource", jSONArray);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            LIZLLL(strRelease, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, z);
            jSONObject3.remove("resource");
            jSONObject3.put("resource_key", strRelease);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
        C1G59.LJII(C1776250wDM.LIZIZ, "aigc_unify", "sendResourceEffectMsg::msg=" + strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 + " isGlobal=" + z);
        InterfaceC418140GKz interfaceC418140GKz = this.LIZ;
        if (interfaceC418140GKz != null) {
            long j = this.LIZLLL;
            this.LIZLLL = 1 + j;
            interfaceC418140GKz.LJJIIZI(69, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, 69L, j, z);
        }
    }

    public UnifyAIGCEffectMsgHelper(InterfaceC418140GKz interfaceC418140GKz, INLEMediaRuntime iNLEMediaRuntime, Function0<Boolean> needFullCanvas) {
        Intrinsics.checkNotNullParameter(needFullCanvas, "needFullCanvas");
        this.LIZ = interfaceC418140GKz;
        this.LIZIZ = iNLEMediaRuntime;
        this.LIZJ = needFullCanvas;
        this.LIZLLL = 20001L;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(764));
        this.LJIIIIZZ = true;
    }

    public final void LIZLLL(String key, String text, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            INLEMediaRuntime iNLEMediaRuntime = this.LIZIZ;
            if (iNLEMediaRuntime != null) {
                iNLEMediaRuntime.LJLLI(key, text, z);
            }
            C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "aigc_unify", O.C("aigc_unify: setRenderCache key=", key, " text=", text, " isGlobal=", Boolean.valueOf(z)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.ai.uni21", "serenca", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "aigc_unify", O.C("aigc_unify: setRenderCache: error:", e.getMessage()));
        }
    }
}
