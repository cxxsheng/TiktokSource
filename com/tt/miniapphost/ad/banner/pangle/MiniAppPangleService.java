package com.tt.miniapphost.ad.banner.pangle;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.permission.contextservice.storage.MiniAppAuthStorage;
import com.tt.miniapphost.ad.banner.pangle.PangleRitIdRequester;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppPangleService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public SharedPreferences sp;

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppPangleService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        String appId = context.getAppInfo().getAppId();
        if (appId != null) {
            this.sp = BdpAppKVUtil.getInstance().getSharedPreferences(context.getApplicationContext(), MiniAppAuthStorage.Companion.getSpName(appId));
        }
    }

    public final void updateRitIdCache(String unitId, PangleRitIdRequester.PangleRitIdCallback.PangleAdData data) throws JSONException {
        Intrinsics.checkNotNullParameter(unitId, "unitId");
        Intrinsics.checkNotNullParameter(data, "data");
        SharedPreferences sharedPreferences = this.sp;
        if (sharedPreferences == null) {
            BdpLogger.e("MiniAppPangleService", "updateRitIdCache failed, sp is null");
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pangle_unit_id_");
        sb.append(unitId);
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rit_id", data.getRitId());
        jSONObject.put("width", data.getWidth());
        jSONObject.put("height", data.getHeight());
        jSONObject.put("create_time", System.currentTimeMillis());
        editorEdit.putString(strRelease, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
    }

    public final PangleRitIdRequester.PangleRitIdCallback.PangleAdData getRitIdCache(String unitId, Long l) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(unitId, "unitId");
        SharedPreferences sharedPreferences = this.sp;
        if (sharedPreferences == null) {
            BdpLogger.e("MiniAppPangleService", "getRitIdCache failed, sp is null");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pangle_unit_id_");
        sb.append(unitId);
        String string = sharedPreferences.getString(StringBuilderCache.release(sb), null);
        if (string == null) {
            BdpLogger.i("MiniAppPangleService", "getRitIdCache failed, no target cache");
            return null;
        }
        JSONObject jSONObject = new JSONObject(string);
        long jCurrentTimeMillis = System.currentTimeMillis() - jSONObject.optLong("create_time");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 6220800000L;
        }
        if (jCurrentTimeMillis < jLongValue) {
            String strOptString = jSONObject.optString("rit_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(RIT_ID_KEY)");
            return new PangleRitIdRequester.PangleRitIdCallback.PangleAdData(strOptString, jSONObject.optInt("width"), jSONObject.optInt("height"));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getRitIdCache failed, cache rit id is out of valid period(");
        sb2.append(l);
        sb2.append(')');
        BdpLogger.i("MiniAppPangleService", StringBuilderCache.release(sb2));
        return null;
    }
}
