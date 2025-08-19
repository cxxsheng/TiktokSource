package com.bytedance.bdp.app.miniapp.se.game;

import X.C0IVW;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.MiniAppContext;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MGDataManager extends ContextService<MiniAppContext> {
    public final C0IVW a;

    public final JSONObject getReadContent() {
        return this.a.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MGDataManager(MiniAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new C0IVW();
    }

    public final JSONObject getLaunchOption(String str) {
        JSONObject jSONObject = (JSONObject) ((ConcurrentHashMap) this.a.LIZ).get(str);
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    public final void initReadContent(JSONObject jSONObject) {
        C0IVW c0ivw = this.a;
        if (jSONObject == null) {
            c0ivw.getClass();
            return;
        }
        c0ivw.LIZJ = jSONObject;
        JSONArray jSONArrayOptJSONArray = c0ivw.LIZJ.optJSONArray("targetList");
        if (jSONArrayOptJSONArray == null) {
            BdpLogger.w("_MG_Data.options", "initLaunchOptions null appLaunchOptions. ");
            return;
        }
        if (String.valueOf(jSONArrayOptJSONArray).equals(String.valueOf(c0ivw.LIZIZ))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initLaunchOptions needn't update: ");
            sb.append(jSONArrayOptJSONArray);
            BdpLogger.i("_MG_Data.options", StringBuilderCache.release(sb));
            return;
        }
        c0ivw.LIZIZ = jSONArrayOptJSONArray;
        ((ConcurrentHashMap) c0ivw.LIZ).clear();
        if (jSONArrayOptJSONArray.length() == 0) {
            BdpLogger.i("_MG_Data.options", "initLaunchOptions clear appLaunchOptions. ");
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("appId"))) {
                ((ConcurrentHashMap) c0ivw.LIZ).put(jSONObjectOptJSONObject.optString("appId"), jSONObjectOptJSONObject);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initLaunchOptions updated appLaunchOptions: ");
        sb2.append(c0ivw.LIZIZ);
        BdpLogger.i("_MG_Data.options", StringBuilderCache.release(sb2));
    }
}
