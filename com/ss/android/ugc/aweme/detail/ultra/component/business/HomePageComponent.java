package com.ss.android.ugc.aweme.detail.ultra.component.business;

import X.C03LB;
import X.C0LOB;
import X.C1351600lAR;
import X.C1351660lAX;
import X.C1404830mYI;
import X.C1968607gf;
import X.C21626919dg;
import X.C549580LaD;
import android.os.SystemClock;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes24.dex */
public final class HomePageComponent extends C0LOB {
    public final Lazy b = IMExtKt.LJIIIZ(new ALambdaS860S0100000_29(this, 241));

    @Override // X.C0LOB
    public final boolean LJIILJJIL() {
        return true;
    }

    public final C21626919dg LJIJJ() {
        return (C21626919dg) this.b.getValue();
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        LJIJJ().Zk1(C549580LaD.LIZ(LJIILL()));
        LJIJJ().g.observe(LJIILL().getActivity(), new C03LB(new ALambdaS913S0100000_29(this, 294)));
    }

    @Subscribe
    public final void onMobEnterFromEvent(C1351600lAR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJJ().Zk1(event.LIZ);
    }

    @Subscribe
    public final void onMobRequestIdEvent(C1968607gf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJJ().h = event.LIZ;
    }

    @Subscribe
    public final void onScrollToDetailEvent(C1404830mYI event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJJ().Zk1(event.LIZ);
    }

    @Override // X.C0LOB
    public final void LJIJI(String pageName) {
        String aid;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (Intrinsics.areEqual("page_profile", pageName)) {
            String str = LJIJJ().d;
            Aweme aweme = LJIJJ().e;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            C1351660lAX.LIZIZ = str;
            C1351660lAX.LIZJ = aid;
            C1351660lAX.LIZ = SystemClock.uptimeMillis();
        }
    }
}
