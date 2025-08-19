package com.xiaomi.push.service;

import com.xiaomi.push.hd;

/* loaded from: classes3.dex */
public class g {
    public static a a;

    /* renamed from: a, reason: collision with other field name */
    public static b f1079a;

    public interface a {
        boolean a(hd hdVar);
    }

    public interface b {
    }

    public static void a(b bVar) {
        f1079a = bVar;
    }

    public static boolean a(hd hdVar) {
        if (a != null && hdVar != null) {
            if (!com.xiaomi.push.j.m1703a(com.xiaomi.push.q.m1712a())) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("rc app not permission to cpra");
                return false;
            }
            return a.a(hdVar);
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("rc params is null, not cpra");
        return false;
    }
}
