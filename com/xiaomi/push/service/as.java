package com.xiaomi.push.service;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.push.en;
import com.xiaomi.push.service.XMPushService.e;

/* loaded from: classes3.dex */
public class as {
    public static int d = 300000;
    public int a = LivePhotoEditExperiments.DEFAULT;

    /* renamed from: a, reason: collision with other field name */
    public long f1047a;

    /* renamed from: a, reason: collision with other field name */
    public XMPushService f1048a;
    public int b;
    public int c;

    /* renamed from: a, reason: collision with other method in class */
    public void m1782a() {
        this.f1047a = System.currentTimeMillis();
        this.f1048a.a(1);
        this.b = 0;
    }

    private int a() {
        double d2;
        if (this.b > 8) {
            return 300000;
        }
        double dRandom = (Math.random() * 2.0d) + 1.0d;
        int i = this.b;
        if (i > 4) {
            d2 = 60000.0d;
        } else if (i > 1) {
            d2 = 10000.0d;
        } else {
            if (this.f1047a == 0) {
                return 0;
            }
            if (System.currentTimeMillis() - this.f1047a < 310000) {
                int i2 = this.a;
                int i3 = d;
                if (i2 >= i3) {
                    return i2;
                }
                int i4 = this.c + 1;
                this.c = i4;
                if (i4 >= 4) {
                    return i3;
                }
                this.a = (int) (i2 * 1.5d);
                return i2;
            }
            this.a = 1000;
            this.c = 0;
            return 0;
        }
        return (int) (dRandom * d2);
    }

    public as(XMPushService xMPushService) {
        this.f1048a = xMPushService;
    }

    public void a(boolean z) {
        if (this.f1048a.m1742a()) {
            if (z) {
                if (!this.f1048a.m1743a(1)) {
                    this.b++;
                }
                this.f1048a.a(1);
                com.xiaomi.channel.commonutils.logger.b.m1120a("ReconnectionManager", "-->tryReconnect(): exec ConnectJob");
                XMPushService xMPushService = this.f1048a;
                xMPushService.getClass();
                xMPushService.a(xMPushService.new e());
                return;
            }
            if (this.f1048a.m1743a(1)) {
                return;
            }
            int iA = a();
            this.b++;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("schedule reconnect in ");
            sb.append(iA);
            sb.append("ms");
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            XMPushService xMPushService2 = this.f1048a;
            xMPushService2.getClass();
            xMPushService2.a(xMPushService2.new e(), iA);
            if (this.b == 2 && en.m1456a().m1461a()) {
                z.b();
            }
            if (this.b != 3) {
                return;
            }
            z.a();
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.c("should not reconnect as no client or network.");
    }
}
