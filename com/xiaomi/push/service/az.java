package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.gh;
import com.xiaomi.push.gi;
import com.xiaomi.push.go;
import com.xiaomi.push.hd;
import com.xiaomi.push.ho;
import java.text.SimpleDateFormat;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
public class az {
    public static String a;

    /* renamed from: a, reason: collision with other field name */
    public static SimpleDateFormat f1062a;

    /* renamed from: a, reason: collision with other field name */
    public static AtomicLong f1063a = new AtomicLong(0);

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        f1062a = simpleDateFormat;
        a = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
    }

    public static synchronized String a() {
        StringBuilder sb;
        String str = f1062a.format(Long.valueOf(System.currentTimeMillis()));
        if (!TextUtils.equals(a, str)) {
            f1063a.set(0L);
            a = str;
        }
        sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(f1063a.incrementAndGet());
        return StringBuilderCache.release(sb);
    }

    public static boolean a(String str) {
        if (com.xiaomi.push.q.m1716b() && !Constants.HYBRID_PACKAGE_NAME.equals(str)) {
            return false;
        }
        return true;
    }

    public static boolean a(gi giVar, boolean z) {
        if (giVar == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("item is null, verfiy ClientUploadDataItem failed.");
            return true;
        }
        if (!z && TextUtils.isEmpty(giVar.f602a)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("item.channel is null or empty, verfiy ClientUploadDataItem failed.");
            return true;
        }
        if (TextUtils.isEmpty(giVar.f609d)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("item.category is null or empty, verfiy ClientUploadDataItem failed.");
            return true;
        }
        if (TextUtils.isEmpty(giVar.f608c)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("item.name is null or empty, verfiy ClientUploadDataItem failed.");
            return true;
        }
        if (!com.xiaomi.push.ba.m1251a(giVar.f609d)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("item.category can only contain ascii char, verfiy ClientUploadDataItem failed.");
            return true;
        }
        if (!com.xiaomi.push.ba.m1251a(giVar.f608c)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("item.name can only contain ascii char, verfiy ClientUploadDataItem failed.");
            return true;
        }
        String str = giVar.f607b;
        if (str != null && str.length() > 30720) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("item.data is too large(");
            sb.append(giVar.f607b.length());
            sb.append("), max size for data is ");
            sb.append(30720);
            sb.append(" , verfiy ClientUploadDataItem failed.");
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public static hd a(String str, String str2, gh ghVar) {
        hd hdVar = new hd(GeckoXAdapter.INVALID_BUCKET_ID, false);
        hdVar.d(str);
        hdVar.b(str2);
        hdVar.a(com.xiaomi.push.v.a(ho.a(ghVar)));
        hdVar.c(go.UploadTinyData.f630a);
        return hdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList<com.xiaomi.push.hd> a(java.util.List<com.xiaomi.push.gi> r10, java.lang.String r11, java.lang.String r12, int r13) throws java.lang.NumberFormatException {
        /*
            r5 = 0
            if (r10 != 0) goto La
            java.lang.String r0 = "requests can not be null in TinyDataHelper.transToThriftObj()."
            com.xiaomi.channel.commonutils.logger.b.d(r0)
            return r5
        La:
            int r0 = r10.size()
            if (r0 != 0) goto L17
            java.lang.String r0 = "requests.length is 0 in TinyDataHelper.transToThriftObj()."
            com.xiaomi.channel.commonutils.logger.b.d(r0)
            return r5
        L17:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.xiaomi.push.gh r4 = new com.xiaomi.push.gh
            r4.<init>()
            r2 = 0
            r9 = 0
        L23:
            int r0 = r10.size()
            if (r2 >= r0) goto La0
            java.lang.Object r6 = r10.get(r2)
            com.xiaomi.push.gi r6 = (com.xiaomi.push.gi) r6
            if (r6 == 0) goto L7f
            java.util.Map r0 = r6.m1539a()
            if (r0 == 0) goto L58
            java.util.Map r0 = r6.m1539a()
            java.lang.String r8 = "item_size"
            boolean r0 = r0.containsKey(r8)
            if (r0 == 0) goto L58
            java.util.Map r0 = r6.m1539a()
            java.lang.Object r1 = r0.get(r8)
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L5a
            int r7 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Exception -> L5a
            goto L5b
        L58:
            r7 = 0
            goto L69
        L5a:
            r7 = 0
        L5b:
            java.util.Map r0 = r6.m1539a()
            int r1 = r0.size()
            r0 = 1
            if (r1 != r0) goto L98
            r6.a(r5)
        L69:
            if (r7 > 0) goto L70
            byte[] r0 = com.xiaomi.push.ho.a(r6)
            int r7 = r0.length
        L70:
            if (r7 <= r13) goto L82
            java.lang.String r1 = "TinyData is too big, ignore upload request item:"
            java.lang.String r0 = r6.d()
            java.lang.String r0 = O.O.C(r1, r0)
            com.xiaomi.channel.commonutils.logger.b.d(r0)
        L7f:
            int r2 = r2 + 1
            goto L23
        L82:
            int r0 = r9 + r7
            if (r0 <= r13) goto L93
            com.xiaomi.push.hd r0 = a(r11, r12, r4)
            r3.add(r0)
            com.xiaomi.push.gh r4 = new com.xiaomi.push.gh
            r4.<init>()
            r9 = 0
        L93:
            r4.a(r6)
            int r9 = r9 + r7
            goto L7f
        L98:
            java.util.Map r0 = r6.m1539a()
            r0.remove(r8)
            goto L69
        La0:
            int r0 = r4.a()
            if (r0 == 0) goto Lad
            com.xiaomi.push.hd r0 = a(r11, r12, r4)
            r3.add(r0)
        Lad:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.az.a(java.util.List, java.lang.String, java.lang.String, int):java.util.ArrayList");
    }

    public static void a(Context context, String str, String str2, long j, String str3) {
        gi giVar = new gi();
        giVar.d(str);
        giVar.c(str2);
        giVar.a(j);
        giVar.b(str3);
        giVar.a("push_sdk_channel");
        giVar.g(context.getPackageName());
        giVar.e(context.getPackageName());
        giVar.a(true);
        giVar.b(System.currentTimeMillis());
        giVar.f(a());
        ba.a(context, giVar);
    }
}
