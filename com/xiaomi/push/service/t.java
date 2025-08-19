package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.fh;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class t {

    /* renamed from: a, reason: collision with other field name */
    public static final Map<String, byte[]> f1110a = new HashMap();
    public static ArrayList<Pair<String, byte[]>> a = new ArrayList<>();

    public static void a(XMPushService xMPushService) throws InterruptedException {
        ArrayList<Pair<String, byte[]>> arrayList;
        try {
            synchronized (a) {
                arrayList = a;
                a = new ArrayList<>();
            }
            boolean zA = com.xiaomi.push.r.a();
            Iterator<Pair<String, byte[]>> it = arrayList.iterator();
            while (it.hasNext()) {
                Pair<String, byte[]> next = it.next();
                w.a(xMPushService, (String) next.first, (byte[]) next.second);
                if (!zA) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        } catch (fh e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("meet error when process pending message. ");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
            xMPushService.a(10, e);
        }
    }

    public static void a(String str, byte[] bArr) {
        Map<String, byte[]> map = f1110a;
        synchronized (map) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pending registration request. ");
            sb.append(str);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            map.put(str, bArr);
        }
    }

    public static void b(String str, byte[] bArr) {
        synchronized (a) {
            a.add(new Pair<>(str, bArr));
            if (a.size() > 50) {
                a.remove(0);
            }
        }
    }

    public static void a(XMPushService xMPushService, boolean z) {
        try {
            Map<String, byte[]> map = f1110a;
            synchronized (map) {
                for (String str : map.keySet()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("processing pending registration request. ");
                    sb.append(str);
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                    w.a(xMPushService, str, f1110a.get(str));
                    if (z && !com.xiaomi.push.r.a()) {
                        try {
                            Thread.sleep(200L);
                        } catch (Exception unused) {
                        }
                    }
                }
                f1110a.clear();
            }
        } catch (fh e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fail to deal with pending register request. ");
            sb2.append(e);
            com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb2));
            xMPushService.a(10, e);
        }
    }

    public static void a(Context context, int i, String str) {
        Map<String, byte[]> map = f1110a;
        synchronized (map) {
            for (String str2 : map.keySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notify registration error. ");
                sb.append(str2);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                a(context, str2, f1110a.get(str2), i, str);
            }
            f1110a.clear();
        }
    }

    public static void a(Context context, String str, byte[] bArr, int i, String str2) {
        Intent intent = new Intent("com.xiaomi.mipush.ERROR");
        intent.setPackage(str);
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mipush_error_code", i);
        intent.putExtra("mipush_error_msg", str2);
        context.sendBroadcast(intent, w.a(str));
    }
}
