package com.ss.android.ugc.aweme.message.aigc;

import X.C1G59;
import X.C620802Nn;
import X.InterfaceC418360GLv;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class UnifyAIGCEffectProcessorImpl implements InterfaceC418360GLv {
    public final Function1<JSONObject, Unit> LIZ;
    public final Function2<Integer, JSONObject, Unit> LIZIZ;
    public final Function1<JSONObject, Unit> LIZJ;
    public final Function1<JSONObject, Unit> LIZLLL;
    public final Function1<JSONObject, Unit> LJ;
    public final Function1<JSONObject, Unit> LJFF;
    public final Function1<Effect, Unit> LJI;
    public final Function0<Unit> LJII;

    @Override // X.InterfaceC418360GLv
    public final void LIZ() {
        Function0<Unit> function0 = this.LJII;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC418360GLv
    public final void LIZJ(Effect effect) {
        Function1<Effect, Unit> function1 = this.LJI;
        if (function1 != null) {
            function1.invoke(effect);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // X.InterfaceC418360GLv
    public final void LIZIZ(Integer num, String arg3) {
        String strOptString;
        Intrinsics.checkNotNullParameter(arg3, "arg3");
        try {
            JSONObject jSONObject = new JSONObject(arg3);
            if (!TextUtils.equals(jSONObject.optString("interface"), "messageExchange") && !TextUtils.equals(jSONObject.optString("stickerName"), "AIGCCreation")) {
            }
            ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UnifyAIGCEffectProcessorImpl onMessageReceived::interfaceName=");
            sb.append(jSONObject.optString("interface"));
            sb.append(", json=");
            sb.append(arg3);
            C1G59.LIZLLL(aIGCSyncEffect, "aigc_unify", StringBuilderCache.release(sb));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("status")) != null) {
                switch (strOptString.hashCode()) {
                    case -2021020555:
                        if (strOptString.equals("AIGCRecord")) {
                            C620802Nn.LIZ(new ALambdaS537S0200000_12(jSONObjectOptJSONObject, this, 63));
                            break;
                        }
                        break;
                    case -284239049:
                        if (strOptString.equals("AIGCEnd")) {
                            C620802Nn.LIZ(new ALambdaS537S0200000_12(jSONObjectOptJSONObject, this, 65));
                            break;
                        }
                        break;
                    case -239820792:
                        if (strOptString.equals("AIGCPostProcessResult")) {
                            C620802Nn.LIZ(new ALambdaS537S0200000_12(jSONObjectOptJSONObject, this, 62));
                            break;
                        }
                        break;
                    case 809993389:
                        if (strOptString.equals("AIGCPreProcessResult")) {
                            C620802Nn.LIZ(new ALambdaS286S0300000_12(jSONObjectOptJSONObject, this, num, 21));
                            break;
                        }
                        break;
                    case 1026925976:
                        if (strOptString.equals("AIGCLoading")) {
                            C620802Nn.LIZ(new ALambdaS537S0200000_12(jSONObjectOptJSONObject, this, 64));
                            break;
                        }
                        break;
                    case 1737289662:
                        if (strOptString.equals("AIGCStart")) {
                            C620802Nn.LIZ(new ALambdaS537S0200000_12(jSONObjectOptJSONObject, this, 61));
                            break;
                        }
                        break;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes.aig.uni30", "hgeme", "org/json/JSONException", ProfileManager.VERSION);
            ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect2 = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("UnifyAIGCEffectProcessorImpl onMessageReceived parse error: ");
            sb2.append(e.getMessage());
            C1G59.LJII(aIGCSyncEffect2, "aigc_unify", StringBuilderCache.release(sb2));
        }
    }

    public /* synthetic */ UnifyAIGCEffectProcessorImpl(Function1 function1, Function2 function2, Function1 function12, int i) {
        this((i & 1) != 0 ? null : function1, (i & 2) != 0 ? null : function2, (i & 4) != 0 ? null : function12, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UnifyAIGCEffectProcessorImpl(Function1<? super JSONObject, Unit> function1, Function2<? super Integer, ? super JSONObject, Unit> function2, Function1<? super JSONObject, Unit> function12, Function1<? super JSONObject, Unit> function13, Function1<? super JSONObject, Unit> function14, Function1<? super JSONObject, Unit> function15, Function1<? super Effect, Unit> function16, Function0<Unit> function0) {
        this.LIZ = function1;
        this.LIZIZ = function2;
        this.LIZJ = function12;
        this.LIZLLL = function13;
        this.LJ = function14;
        this.LJFF = function15;
        this.LJI = function16;
        this.LJII = function0;
    }
}
