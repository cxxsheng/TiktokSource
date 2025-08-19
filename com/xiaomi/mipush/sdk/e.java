package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.gj;
import com.xiaomi.push.service.ah;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class e implements AbstractPushManager {
    public static volatile e a;

    /* renamed from: a, reason: collision with other field name */
    public Context f152a;

    /* renamed from: a, reason: collision with other field name */
    public PushConfiguration f153a;

    /* renamed from: a, reason: collision with other field name */
    public Map<d, AbstractPushManager> f154a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    public boolean f155a;

    /* renamed from: com.xiaomi.mipush.sdk.e$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            a = iArr;
            try {
                iArr[d.ASSEMBLE_PUSH_HUAWEI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[d.ASSEMBLE_PUSH_FCM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[d.ASSEMBLE_PUSH_COS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[d.ASSEMBLE_PUSH_FTOS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void register() {
        com.xiaomi.channel.commonutils.logger.b.m1119a("ASSEMBLE_PUSH : assemble push register");
        if (this.f154a.size() <= 0) {
            a();
        }
        if (this.f154a.size() > 0) {
            for (AbstractPushManager abstractPushManager : this.f154a.values()) {
                if (abstractPushManager != null) {
                    abstractPushManager.register();
                }
            }
            f.m1167a(this.f152a);
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void unregister() {
        com.xiaomi.channel.commonutils.logger.b.m1119a("ASSEMBLE_PUSH : assemble push unregister");
        for (AbstractPushManager abstractPushManager : this.f154a.values()) {
            if (abstractPushManager != null) {
                abstractPushManager.unregister();
            }
        }
        this.f154a.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a() {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.mipush.sdk.e.a():void");
    }

    public e(Context context) {
        this.f152a = context.getApplicationContext();
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1164a(d dVar) {
        this.f154a.remove(dVar);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1165a(d dVar) {
        return this.f154a.containsKey(dVar);
    }

    public boolean b(d dVar) {
        int i = AnonymousClass2.a[dVar.ordinal()];
        boolean openCOSPush = false;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                    }
                } else {
                    PushConfiguration pushConfiguration = this.f153a;
                    if (pushConfiguration != null) {
                        openCOSPush = pushConfiguration.getOpenCOSPush();
                    }
                }
                PushConfiguration pushConfiguration2 = this.f153a;
                if (pushConfiguration2 != null) {
                    return pushConfiguration2.getOpenFTOSPush();
                }
            } else {
                PushConfiguration pushConfiguration3 = this.f153a;
                if (pushConfiguration3 != null) {
                    return pushConfiguration3.getOpenFCMPush();
                }
            }
        } else {
            PushConfiguration pushConfiguration4 = this.f153a;
            if (pushConfiguration4 != null) {
                return pushConfiguration4.getOpenHmsPush();
            }
        }
        return openCOSPush;
    }

    public AbstractPushManager a(d dVar) {
        return this.f154a.get(dVar);
    }

    public static e a(Context context) {
        if (a == null) {
            synchronized (e.class) {
                if (a == null) {
                    a = new e(context);
                }
            }
        }
        return a;
    }

    public void a(PushConfiguration pushConfiguration) {
        this.f153a = pushConfiguration;
        this.f155a = ah.a(this.f152a).a(gj.AggregatePushSwitch.a(), true);
        if (this.f153a.getOpenHmsPush() || this.f153a.getOpenFCMPush() || this.f153a.getOpenCOSPush() || this.f153a.getOpenFTOSPush()) {
            ah.a(this.f152a).a(new ah.a(101, "assemblePush") { // from class: com.xiaomi.mipush.sdk.e.1
                public CallbackRunnable _d_p;

                @Override // com.xiaomi.push.service.ah.a
                public void onCallback() {
                    boolean zA = ah.a(e.this.f152a).a(gj.AggregatePushSwitch.a(), true);
                    if (e.this.f155a == zA) {
                        return;
                    }
                    e.this.f155a = zA;
                    f.b(e.this.f152a);
                }
            });
        }
    }

    public void a(d dVar, AbstractPushManager abstractPushManager) {
        if (abstractPushManager != null) {
            if (this.f154a.containsKey(dVar)) {
                this.f154a.remove(dVar);
            }
            this.f154a.put(dVar, abstractPushManager);
        }
    }
}
