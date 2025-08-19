package com.ss.android.ugc.aweme.homepage.tab.slomonitor;

import com.bytedance.android.ug.Log;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class HomePageSLOMonitor {
    public final String LIZ;
    public final Lazy LIZIZ;

    public HomePageSLOMonitor(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS300S0000000_4.get$arr$(489));
    }

    public final void LIZIZ(int i, String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(event, i, jSONObject, null);
    }

    public final void LIZ(String event, int i, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Object obj;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        String str = ProfileManager.VERSION;
        if (!zIsLogin) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject.put("is_login", obj);
        if (!((Boolean) this.LIZIZ.getValue()).booleanValue()) {
            str = "0";
        }
        jSONObject.put("is_pad", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("home_");
        sb.append(this.LIZ);
        sb.append('_');
        sb.append(event);
        ApmAgent.monitorStatusAndEvent(StringBuilderCache.release(sb), i, jSONObject, jSONObject2, null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("home_");
        sb2.append(this.LIZ);
        sb2.append('_');
        sb2.append(event);
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("status: ");
        sb3.append(i);
        sb3.append(", category: ");
        sb3.append(jSONObject);
        sb3.append(", metric: ");
        sb3.append(jSONObject2);
        sb3.append(", extraLog: ");
        sb3.append((Object) null);
        Log.i(strRelease, StringBuilderCache.release(sb3));
    }
}
