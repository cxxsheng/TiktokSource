package com.vivo.push.d;

import com.bytedance.memoryx.StringBuilderCache;
import com.vivo.push.restructure.request.IPushRequestCallback;
import com.vivo.push.util.t;

/* loaded from: classes43.dex */
public final class j implements com.vivo.push.restructure.request.c<com.vivo.push.d.a.b> {
    public final /* synthetic */ IPushRequestCallback a;
    public final /* synthetic */ int b;
    public final /* synthetic */ d c;

    @Override // com.vivo.push.restructure.request.c
    public final /* synthetic */ void a(com.vivo.push.restructure.request.a.a.b bVar) {
        if (this.a != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" sync success");
            t.b(StringBuilderCache.release(sb));
            this.a.onSuccess(0);
        }
    }

    @Override // com.vivo.push.restructure.request.c
    public final void a(int i) {
        if (this.a != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" sync err : ");
            sb.append(i);
            t.b(StringBuilderCache.release(sb));
            this.a.onError(i);
        }
    }

    public j(d dVar, IPushRequestCallback iPushRequestCallback, int i) {
        this.c = dVar;
        this.a = iPushRequestCallback;
        this.b = i;
    }
}
