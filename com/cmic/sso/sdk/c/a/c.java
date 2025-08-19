package com.cmic.sso.sdk.c.a;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public class c implements b {
    public b a;
    public com.cmic.sso.sdk.c.d.c b;
    public final com.cmic.sso.sdk.c.b c = new com.cmic.sso.sdk.c.b();

    public void a(b bVar) {
        this.a = bVar;
    }

    @Override // com.cmic.sso.sdk.c.a.b
    public void a(com.cmic.sso.sdk.c.c.c cVar, com.cmic.sso.sdk.c.d.c cVar2, com.cmic.sso.sdk.a aVar) {
        b(cVar, cVar2, aVar);
    }

    public void b(final com.cmic.sso.sdk.c.c.c cVar, final com.cmic.sso.sdk.c.d.c cVar2, final com.cmic.sso.sdk.a aVar) {
        if (this.a != null) {
            this.b = new com.cmic.sso.sdk.c.d.c() { // from class: com.cmic.sso.sdk.c.a.c.1
                @Override // com.cmic.sso.sdk.c.d.c
                public void a(com.cmic.sso.sdk.c.d.a aVar2) {
                    if (cVar.j()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("retry: ");
                        sb.append(cVar.a());
                        com.cmic.sso.sdk.e.c.a("RetryAndRedirectInterceptor", StringBuilderCache.release(sb));
                        c.this.b(cVar, cVar2, aVar);
                        return;
                    }
                    cVar2.a(aVar2);
                }

                @Override // com.cmic.sso.sdk.c.d.c
                public void a(com.cmic.sso.sdk.c.d.b bVar) {
                    if (bVar.d()) {
                        c.this.b(c.this.c.a(cVar, bVar, aVar), cVar2, aVar);
                    } else if (!TextUtils.isEmpty(c.this.c.a())) {
                        c.this.b(c.this.c.b(cVar, bVar, aVar), cVar2, aVar);
                    } else {
                        cVar2.a(bVar);
                    }
                }
            };
            if (cVar.g()) {
                this.a.a(cVar, this.b, aVar);
            } else {
                cVar2.a(com.cmic.sso.sdk.c.d.a.a(200025));
            }
        }
    }
}
