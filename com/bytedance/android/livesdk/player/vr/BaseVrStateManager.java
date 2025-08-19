package com.bytedance.android.livesdk.player.vr;

import X.C0ZZ2;
import android.text.TextUtils;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class BaseVrStateManager {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(22));
    public final Boolean LIZIZ;

    public BaseVrStateManager() {
        Boolean bool;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null) {
            bool = (Boolean) iLivePlayerHostServiceHostService.getSettingsValueForKey("live_player_sei_json_optimize", Boolean.FALSE);
        } else {
            bool = null;
        }
        this.LIZIZ = bool;
    }

    public static boolean LIZ(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has("app_data")) {
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "app_data");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    JSONObject jSONObject2 = new JSONObject(new Regex("\\\\").replace(string, ""));
                    int iOptInt = jSONObject2.optInt(MicroConstants.Key.VERSION);
                    if (!jSONObject2.has(MicroConstants.Key.VERSION) || (iOptInt != 2 && iOptInt != 6)) {
                        return true;
                    }
                    return false;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.vr.BaseVrStateManager", "checkSeiVrModeNotPkOrMultiLink", "org/json/JSONException", ProfileManager.VERSION);
                StackTraceElement[] stackTrace = e.getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                C0ZZ2.LIZIZ(ArraysKt___ArraysKt.joinToString$default(stackTrace, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
            }
        }
        return true;
    }

    public final JSONObject LIZIZ(String seiString) throws JSONException {
        JSONObject jSONObject;
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        Intrinsics.checkNotNullParameter(seiString, "seiString");
        if (!TextUtils.isEmpty(seiString)) {
            try {
                if (!Intrinsics.areEqual(this.LIZIZ, Boolean.TRUE) || (iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService()) == null || (jSONObject = iLivePlayerHostServiceHostService.readSeiJsonCache(seiString)) == null) {
                    jSONObject = new JSONObject(seiString);
                }
                if (jSONObject.has("info") && jSONObject.has("source") && TextUtils.equals(jSONObject.optString("source"), "zego")) {
                    Object obj = jSONObject.get("info");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    return (JSONObject) obj;
                }
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.vr.BaseVrStateManager", "gjobbsei", "org/json/JSONException", ProfileManager.VERSION);
                StackTraceElement[] stackTrace = e.getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                C0ZZ2.LIZIZ(ArraysKt___ArraysKt.joinToString$default(stackTrace, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                return null;
            }
        }
        return null;
    }

    public boolean LIZJ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null)) {
            return true;
        }
        if (!((List) this.LIZ.getValue()).isEmpty()) {
            Iterator it = ((List) this.LIZ.getValue()).iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) it.next(), false, 2, (Object) null)) {
                    if (!StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "\\\"ver\\\":2", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "\\\"ver\\\":6", false, 2, (Object) null)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
