package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.ha;
import com.xiaomi.push.hd;
import java.util.Map;

/* loaded from: classes3.dex */
public class v {
    public static a a;

    /* renamed from: a, reason: collision with other field name */
    public static b f1121a;

    public interface a {
        Map<String, String> a(Context context, ha haVar);

        /* renamed from: a, reason: collision with other method in class */
        void m1829a(Context context, ha haVar);

        void a(Context context, ha haVar, hd hdVar);

        boolean a(Context context, ha haVar, boolean z);
    }

    public interface b {
        void a(ha haVar);

        void a(String str);

        /* renamed from: a, reason: collision with other method in class */
        boolean m1830a(ha haVar);
    }

    public static void a(String str) {
        b bVar = f1121a;
        if (bVar != null && str != null) {
            bVar.a(str);
        } else {
            com.xiaomi.channel.commonutils.logger.b.m1119a("pepa clearMessage is null");
        }
    }

    public static void a(ha haVar) {
        b bVar = f1121a;
        if (bVar != null && haVar != null) {
            bVar.a(haVar);
        } else {
            com.xiaomi.channel.commonutils.logger.b.m1119a("pepa clearMessage is null");
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1828a(ha haVar) {
        b bVar = f1121a;
        if (bVar != null && haVar != null) {
            return bVar.m1830a(haVar);
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("pepa handleReceiveMessage is null");
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1827a(Context context, ha haVar) {
        a aVar = a;
        if (aVar != null && haVar != null) {
            aVar.m1829a(context, haVar);
        } else {
            com.xiaomi.channel.commonutils.logger.b.m1119a("handle msg wrong");
        }
    }

    public static Map<String, String> a(Context context, ha haVar) {
        a aVar = a;
        if (aVar != null && haVar != null) {
            return aVar.a(context, haVar);
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("pepa listener or container is null");
        return null;
    }

    public static boolean a(Context context, ha haVar, boolean z) {
        a aVar = a;
        if (aVar != null && haVar != null) {
            return aVar.a(context, haVar, z);
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("pepa judement listener or container is null");
        return false;
    }

    public static void a(Context context, ha haVar, hd hdVar) {
        a aVar = a;
        if (aVar == null) {
            com.xiaomi.channel.commonutils.logger.b.d("The Listener of EventProcessor must be set. Please check extension plugin initialization.");
        } else {
            aVar.a(context, haVar, hdVar);
        }
    }
}
