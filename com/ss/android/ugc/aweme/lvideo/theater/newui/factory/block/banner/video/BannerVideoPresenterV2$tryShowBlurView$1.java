package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video;

import X.C1684710tpi;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS82S0201000_33;

/* loaded from: classes28.dex */
public final class BannerVideoPresenterV2$tryShowBlurView$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BannerVideoPresenterV2 a;
    public final /* synthetic */ C1684710tpi b;
    public final /* synthetic */ int c;

    public BannerVideoPresenterV2$tryShowBlurView$1(BannerVideoPresenterV2 bannerVideoPresenterV2, C1684710tpi c1684710tpi, int i) {
        this.a = bannerVideoPresenterV2;
        this.b = c1684710tpi;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        InterfaceC1684230tow interfaceC1684230tow = this.a.a;
        if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LIZLLL(new ALambdaS82S0201000_33(this.a, this.b, this.c, 8));
        }
    }
}
