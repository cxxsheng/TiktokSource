package com.xiaomi.push;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public class co {
    public final String a = "disconnection_event";
    public final String b = "count";
    public final String c = "host";
    public final String d = "network_state";
    public final String e = MiPushCommandMessage.KEY_REASON;
    public final String f = "ping_interval";
    public final String g = "network_type";
    public final String h = "wifi_digest";
    public final String i = "duration";
    public final String j = "disconnect_time";
    public final String k = "connect_time";
    public final String l = "xmsf_vc";

    /* renamed from: m, reason: collision with root package name */
    public final String f14212m = "android_vc";
    public final String n = UserBox.TYPE;

    public void a(Context context, List<cn> list) {
        if (list != null && list.size() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload size = ");
            sb.append(list.size());
            cm.a(StringBuilderCache.release(sb));
            String strM1821a = com.xiaomi.push.service.q.m1821a(context);
            for (cn cnVar : list) {
                HashMap map = new HashMap();
                map.put("count", Integer.valueOf(cnVar.a()));
                map.put("host", cnVar.m1318a());
                map.put("network_state", Integer.valueOf(cnVar.b()));
                map.put(MiPushCommandMessage.KEY_REASON, Integer.valueOf(cnVar.c()));
                map.put("ping_interval", Long.valueOf(cnVar.m1317a()));
                map.put("network_type", Integer.valueOf(cnVar.d()));
                map.put("wifi_digest", cnVar.m1320b());
                map.put("connected_network_type", Integer.valueOf(cnVar.e()));
                map.put("duration", Long.valueOf(cnVar.m1319b()));
                map.put("disconnect_time", Long.valueOf(cnVar.m1321c()));
                map.put("connect_time", Long.valueOf(cnVar.m1322d()));
                map.put("xmsf_vc", Integer.valueOf(cnVar.f()));
                map.put("android_vc", Integer.valueOf(cnVar.g()));
                map.put(UserBox.TYPE, strM1821a);
                eg.a().a("disconnection_event", map);
            }
        }
    }
}
