package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.ge;
import com.xiaomi.push.go;
import com.xiaomi.push.gr;
import com.xiaomi.push.hd;
import com.xiaomi.push.service.aj;

/* loaded from: classes3.dex */
public class MiPushClient4VR {
    public static void uploadData(Context context, String str) {
        hd hdVar = new hd();
        hdVar.c(go.VRUpload.f630a);
        hdVar.b(b.m1147a(context).m1148a());
        hdVar.d(context.getPackageName());
        hdVar.a("data", str);
        hdVar.a(aj.a());
        u.a(context).a((u) hdVar, ge.Notification, (gr) null);
    }
}
