package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route;

import X.C0WV3;
import X.C841900Wtd;
import android.util.LruCache;
import android.view.View;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;

/* loaded from: classes28.dex */
public final class RouteInnerPresenter$tryScrollRV$1$1$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RouteInnerPresenter a;
    public final /* synthetic */ View b;
    public final /* synthetic */ View c;

    public RouteInnerPresenter$tryScrollRV$1$1$1(RouteInnerPresenter routeInnerPresenter, View view, View view2) {
        this.a = routeInnerPresenter;
        this.b = view;
        this.c = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String aid;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this.c, 657));
        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
        Aweme aweme = this.a.getAweme();
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.a.getAweme();
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        SlidesStaggerScaleAnimStore.LJII(aid, aid2, this.b, true, true, (C0WV3) lazy.getValue());
    }
}
