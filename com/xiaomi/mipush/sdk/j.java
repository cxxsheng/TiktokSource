package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.ge;
import com.xiaomi.push.go;
import com.xiaomi.push.ha;
import com.xiaomi.push.hd;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class j {
    public static volatile j a;

    /* renamed from: a, reason: collision with other field name */
    public final Context f158a;

    public j(Context context) {
        this.f158a = context.getApplicationContext();
    }

    public static j a(Context context) {
        if (a == null) {
            synchronized (j.class) {
                if (a == null) {
                    a = new j(context);
                }
            }
        }
        return a;
    }

    public static void a(Context context, ha haVar) {
        a(context).a(haVar, 0, true);
    }

    public static void b(Context context, ha haVar, boolean z) {
        a(context).a(haVar, 2, z);
    }

    public static void c(Context context, ha haVar, boolean z) {
        a(context).a(haVar, 3, z);
    }

    public static void d(Context context, ha haVar, boolean z) {
        a(context).a(haVar, 4, z);
    }

    public static void a(Context context, ha haVar, boolean z) {
        a(context).a(haVar, 1, z);
    }

    public static void e(Context context, ha haVar, boolean z) {
        b bVarM1147a = b.m1147a(context);
        if (!TextUtils.isEmpty(bVarM1147a.m1155c()) && !TextUtils.isEmpty(bVarM1147a.d())) {
            if (bVarM1147a.m1159f()) {
                a(context).a(haVar, 7, z);
                return;
            } else {
                a(context).a(haVar, 5, z);
                return;
            }
        }
        a(context).a(haVar, 6, z);
    }

    private void a(ha haVar, int i, boolean z) {
        if (!com.xiaomi.push.j.m1703a(this.f158a) && com.xiaomi.push.j.m1702a() && haVar != null && haVar.f750a == ge.SendMessage && haVar.m1604a() != null && z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click to start activity result:");
            sb.append(String.valueOf(i));
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            hd hdVar = new hd(haVar.m1604a().m1570a(), false);
            hdVar.c(go.SDK_START_ACTIVITY.f630a);
            hdVar.b(haVar.m1605a());
            hdVar.d(haVar.f757b);
            HashMap map = new HashMap();
            hdVar.f769a = map;
            map.put("result", String.valueOf(i));
            u.a(this.f158a).a(hdVar, ge.Notification, false, false, null, true, haVar.f757b, haVar.f753a, true, false);
        }
    }
}
