package com.ss.android.ugc.aweme.miniapp.bdp.service.share;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpplatform.helper.BdpLogHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class MiniAppShareResultHandler {
    public final String LIZ;
    public final AsyncIpcHandler LIZIZ;

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public final void LIZ(MiniAppShareResult shareResult) throws JSONException {
        Intrinsics.checkNotNullParameter(shareResult, "shareResult");
        if (!TextUtils.equals(this.LIZ, shareResult.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shareId not equal,cur = ");
            sb.append(shareResult.LIZ);
            sb.append(", origin = ");
            sb.append(this.LIZ);
            BdpLogHelper.e("MiniAppShareResultHandler", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handle share result = ");
        sb2.append(shareResult);
        BdpLogger.i("MiniAppShareResultHandler", StringBuilderCache.release(sb2));
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_cancel", shareResult.LIZJ);
        if (!shareResult.LIZJ) {
            bundle.putBoolean("proxy_result", shareResult.LIZIZ);
        }
        JSONObject jSONObject = new JSONObject();
        MiniAppShareResultExtra miniAppShareResultExtra = shareResult.LIZLLL;
        if (miniAppShareResultExtra != null) {
            jSONObject.putOpt("shareWithStickId", Boolean.valueOf(!TextUtils.isEmpty(miniAppShareResultExtra.LIZ.optString("sticker_id"))));
            if (!TextUtils.isEmpty(miniAppShareResultExtra.LIZ.optString("bgm_id"))) {
                jSONObject.put("shareWithBgmId", miniAppShareResultExtra.LIZ.optString("bgm_id"));
            }
            jSONObject.put("shareWithShareBgmStatusCode", miniAppShareResultExtra.LIZ.optInt("bdm_status_code"));
            jSONObject.put("anchorAttach", miniAppShareResultExtra.LIZ.optBoolean("anchorAttach", true));
            Boolean boolValueOf = null;
            jSONObject.put("anchorAppId", miniAppShareResultExtra.LIZ.optString("anchorAppId", null));
            jSONObject.put("reportGroupId", miniAppShareResultExtra.LIZ.optString("reportGroupId", null));
            jSONObject.put("contentStyle", miniAppShareResultExtra.LIZ.optString("contentStyle"));
            if (miniAppShareResultExtra.LIZ.has("isFromShortCutPublish")) {
                boolValueOf = Boolean.valueOf(miniAppShareResultExtra.LIZ.optBoolean("isFromShortCutPublish"));
            }
            jSONObject.put("isFromShortCutPublish", boolValueOf);
        }
        bundle.putString("extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        this.LIZIZ.callback(bundle);
    }

    public MiniAppShareResultHandler(String shareId, AsyncIpcHandler asyncIpcHandler) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        Intrinsics.checkNotNullParameter(asyncIpcHandler, "asyncIpcHandler");
        this.LIZ = shareId;
        this.LIZIZ = asyncIpcHandler;
    }
}
