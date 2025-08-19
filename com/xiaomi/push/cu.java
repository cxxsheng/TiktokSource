package com.xiaomi.push;

import android.content.Context;
import com.coremedia.iso.boxes.UserBox;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class cu {
    public final String a = "power_consumption_stats";
    public final String b = "off_up_ct";
    public final String c = "off_dn_ct";
    public final String d = "off_ping_ct";
    public final String e = "off_pong_ct";
    public final String f = "off_dur";
    public final String g = "on_up_ct";
    public final String h = "on_dn_ct";
    public final String i = "on_ping_ct";
    public final String j = "on_pong_ct";
    public final String k = "on_dur";
    public final String l = "start_time";

    /* renamed from: m, reason: collision with root package name */
    public final String f14213m = "end_time";
    public final String n = "xmsf_vc";
    public final String o = "android_vc";
    public final String p = UserBox.TYPE;

    public void a(Context context, ct ctVar) {
        if (ctVar == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("off_up_ct", Integer.valueOf(ctVar.a()));
        map.put("off_dn_ct", Integer.valueOf(ctVar.b()));
        map.put("off_ping_ct", Integer.valueOf(ctVar.c()));
        map.put("off_pong_ct", Integer.valueOf(ctVar.d()));
        map.put("off_dur", Long.valueOf(ctVar.m1328a()));
        map.put("on_up_ct", Integer.valueOf(ctVar.e()));
        map.put("on_dn_ct", Integer.valueOf(ctVar.f()));
        map.put("on_ping_ct", Integer.valueOf(ctVar.g()));
        map.put("on_pong_ct", Integer.valueOf(ctVar.h()));
        map.put("on_dur", Long.valueOf(ctVar.m1329b()));
        map.put("start_time", Long.valueOf(ctVar.m1330c()));
        map.put("end_time", Long.valueOf(ctVar.m1331d()));
        map.put("xmsf_vc", Integer.valueOf(ctVar.i()));
        map.put("android_vc", Integer.valueOf(ctVar.j()));
        map.put(UserBox.TYPE, com.xiaomi.push.service.q.m1821a(context));
        eg.a().a("power_consumption_stats", map);
    }
}
