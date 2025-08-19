package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.more;

import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi;
import java.util.concurrent.Callable;

/* loaded from: classes36.dex */
public final class n<V> implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c = 40;
    public final /* synthetic */ int d;
    public final /* synthetic */ m e;

    public n(int i, int i2, int i3, m mVar) {
        this.a = i;
        this.b = i2;
        this.d = i3;
        this.e = mVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return MicroAppApi.getLandingPageMiniAppList(this.a, this.b, this.c, this.d, this.e.b, 2);
    }
}
