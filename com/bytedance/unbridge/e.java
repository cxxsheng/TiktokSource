package com.bytedance.unbridge;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.unbridge.utils.LogUtil;
import com.unity3d.player.UnityPlayer;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class e {
    public static void a(JSONObject jSONObject) {
        String str = null;
        try {
            if (TextUtils.isEmpty(null)) {
                str = "UNBridge";
            }
            UnityPlayer.UnitySendMessage(str, "HandleMsgFromNative", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Throwable th) {
            LogUtil.e("callUnityBridge", th);
        }
    }
}
