package com.ss.android.ugc.aweme.feed.popwindow;

import X.AbstractC1014050cO0;
import X.C1854040yEp;
import X.InterfaceC1854150yF0;
import X.InterfaceC1854170yF2;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.FeedShareIconView;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.service.SceneType;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class FeedShareController {
    public static final Lazy<InterfaceC1854150yF0> LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(256));
    public final FeedShareIconView LIZ;
    public final View LIZIZ;
    public final int LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public InterfaceC1854170yF2 LJFF;
    public Aweme LJI;
    public String LJII;
    public final boolean LJIIIIZZ;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ() {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.popwindow.FeedShareController.LIZJ():boolean");
    }

    public final boolean LIZIZ(Long l) {
        InterfaceC1854170yF2 interfaceC1854170yF2 = this.LJFF;
        if (interfaceC1854170yF2 != null && interfaceC1854170yF2.LJI(l)) {
            return true;
        }
        InterfaceC1854170yF2 interfaceC1854170yF22 = this.LJFF;
        if (interfaceC1854170yF22 != null && interfaceC1854170yF22.LIZ(l)) {
            return true;
        }
        return false;
    }

    public final void LIZ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LJI = aweme;
        this.LJII = enterFrom;
        InterfaceC1854150yF0 value = LJIIIZ.getValue();
        C1854040yEp c1854040yEp = new C1854040yEp();
        SceneType sceneType = (SceneType) this.LJ.getValue();
        Intrinsics.checkNotNullParameter(sceneType, "<set-?>");
        c1854040yEp.LIZ = sceneType;
        c1854040yEp.LIZIZ = aweme.getAuthor();
        AbstractC1014050cO0 abstractC1014050cO0LJFF = value.LJFF(c1854040yEp);
        this.LJFF = abstractC1014050cO0LJFF;
        if (abstractC1014050cO0LJFF != null) {
            FeedShareIconView feedShareIconView = this.LIZ;
            feedShareIconView.n = abstractC1014050cO0LJFF;
            if (!enterFrom.isEmpty()) {
                feedShareIconView.g = enterFrom;
            }
            if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                TimonTransmit.android_view_View_removeCallbacks(feedShareIconView, feedShareIconView.l);
                TimonTransmit.android_view_View_post(feedShareIconView, feedShareIconView.l);
            } else {
                feedShareIconView.LIZLLL(false);
                feedShareIconView.d = feedShareIconView.e;
            }
        }
    }

    public FeedShareController(FeedShareIconView shareIcon, SmartAvatarBorderView avatarView, int i) {
        Intrinsics.checkNotNullParameter(shareIcon, "shareIcon");
        Intrinsics.checkNotNullParameter(avatarView, "avatarView");
        this.LIZ = shareIcon;
        this.LIZIZ = avatarView;
        this.LIZJ = i;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 242));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 241));
        this.LJIIIIZZ = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJLZ();
    }
}
