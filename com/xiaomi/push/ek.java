package com.xiaomi.push;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.el;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;

/* loaded from: classes3.dex */
public class ek implements am.b.a {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public ez f477a;

    /* renamed from: a, reason: collision with other field name */
    public XMPushService f478a;

    /* renamed from: a, reason: collision with other field name */
    public am.b f479a;

    /* renamed from: a, reason: collision with other field name */
    public am.c f480a = am.c.binding;

    /* renamed from: a, reason: collision with other field name */
    public boolean f481a;

    private void b() {
        this.f479a.b(this);
    }

    public void a() {
        this.f479a.a(this);
        this.f477a = this.f478a.m1739a();
    }

    /* renamed from: com.xiaomi.push.ek$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[am.c.values().length];
            a = iArr;
            try {
                iArr[am.c.unbind.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[am.c.binding.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[am.c.binded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        b();
        if (!this.f481a || this.a == 11) {
            return;
        }
        ei eiVarM1458a = en.m1456a().m1458a();
        int i = AnonymousClass2.a[this.f480a.ordinal()];
        if (i != 1) {
            if (i != 3) {
                if (eiVarM1458a == null) {
                    return;
                }
            } else {
                eiVarM1458a.f463a = eh.BIND_SUCCESS.a();
            }
        } else {
            int i2 = this.a;
            if (i2 == 17) {
                eiVarM1458a.f463a = eh.BIND_TCP_READ_TIMEOUT.a();
            } else if (i2 == 21) {
                eiVarM1458a.f463a = eh.BIND_TIMEOUT.a();
            } else {
                try {
                    el.a aVarC = el.c(en.a().a());
                    eiVarM1458a.f463a = aVarC.a.a();
                    eiVarM1458a.c(aVarC.f482a);
                } catch (NullPointerException unused) {
                    return;
                }
            }
        }
        eiVarM1458a.b(this.f477a.mo1488a());
        eiVarM1458a.d(this.f479a.f1037b);
        eiVarM1458a.f466b = 1;
        try {
            eiVarM1458a.a((byte) Integer.parseInt(this.f479a.g));
        } catch (NumberFormatException unused2) {
        }
        en.m1456a().a(eiVarM1458a);
    }

    public ek(XMPushService xMPushService, am.b bVar) {
        this.f478a = xMPushService;
        this.f479a = bVar;
    }

    @Override // com.xiaomi.push.service.am.b.a
    public void a(am.c cVar, am.c cVar2, int i) {
        if (!this.f481a && cVar == am.c.binding) {
            this.f480a = cVar2;
            this.a = i;
            this.f481a = true;
        }
        this.f478a.a(new XMPushService.j(4) { // from class: com.xiaomi.push.ek.1
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "Handling bind stats";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a, reason: collision with other method in class */
            public void mo1453a() {
                ek.this.c();
            }
        });
    }
}
