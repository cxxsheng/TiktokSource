package com.vivo.push.g;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.vivo.push.g.u;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;

/* loaded from: classes43.dex */
public final class w implements u.a {
    public final /* synthetic */ v a;

    @Override // com.vivo.push.g.u.a
    public final void b() {
        HashMap map = new HashMap();
        map.put("messageID", String.valueOf(this.a.b.g()));
        String strA = com.vivo.push.restructure.a.a().e().a();
        if (!TextUtils.isEmpty(strA)) {
            map.put("remoteAppId", strA);
        }
        com.vivo.push.util.f.a(2122L, (HashMap<String, String>) map);
    }

    @Override // com.vivo.push.g.u.a
    public final void a() {
        long jK = com.vivo.push.m.a().k();
        if (jK < 1400 && jK != 1340) {
            com.vivo.push.util.t.b("OnNotificationArrivedTask", "引擎版本太低，不支持正向展示功能，pushEngineSDKVersion：".concat(String.valueOf(jK)));
            return;
        }
        HashMap map = new HashMap();
        map.put("srt", ProfileManager.VERSION);
        map.put("message_id", String.valueOf(this.a.b.g()));
        String strA = com.vivo.push.restructure.a.a().e().a();
        if (!TextUtils.isEmpty(strA)) {
            map.put(Constants.APP_ID, strA);
        }
        map.put("type", ProfileManager.VERSION);
        map.put("dtp", ProfileManager.VERSION);
        com.vivo.push.util.f.a(6L, (HashMap<String, String>) map);
    }

    public w(v vVar) {
        this.a = vVar;
    }
}
