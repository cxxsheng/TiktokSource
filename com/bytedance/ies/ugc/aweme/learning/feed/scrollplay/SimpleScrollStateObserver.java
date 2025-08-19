package com.bytedance.ies.ugc.aweme.learning.feed.scrollplay;

import X.C105Y;
import X.C1AIS;
import X.InterfaceC20184713re;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes42.dex */
public class SimpleScrollStateObserver extends ScrollStateObserver {
    public Function0<? extends InterfaceC20184713re> j = AFLambdaS344S0000000_46.get$arr$(33);
    public Function0<? extends C1AIS> k = AFLambdaS344S0000000_46.get$arr$(31);
    public Function0<? extends Aweme> l = AFLambdaS344S0000000_46.get$arr$(29);

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7733m;
    public final Lazy n;

    public final int[] LJJIIZ() {
        return (int[]) this.f7733m.getValue();
    }

    public final Rect LJJIIZI() {
        return (Rect) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRollToHalfShow: {");
        sb.append(LJIIL());
        sb.append('}');
        C105Y.LIZ(this, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        User author;
        String nickname;
        Aweme awemeInvoke = this.l.invoke();
        if (awemeInvoke == null || (author = awemeInvoke.getAuthor()) == null || (nickname = author.getNickname()) == null) {
            return "";
        }
        return nickname;
    }

    public SimpleScrollStateObserver() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f7733m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(30));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(32));
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public void LJIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRollOutPlayRegion: {");
        sb.append(LJIIL());
        sb.append('}');
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        C1AIS c1aisInvoke = this.k.invoke();
        if (c1aisInvoke != null) {
            c1aisInvoke.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public Rect getLocation() {
        View viewLJJLIIIJLLLLLLLZ;
        InterfaceC20184713re interfaceC20184713reInvoke = this.j.invoke();
        if (interfaceC20184713reInvoke != null) {
            viewLJJLIIIJLLLLLLLZ = interfaceC20184713reInvoke.LJJLIIIJLLLLLLLZ();
        } else {
            viewLJJLIIIJLLLLLLLZ = null;
        }
        if (viewLJJLIIIJLLLLLLLZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJLIIIJLLLLLLLZ, LJJIIZ());
            LJJIIZI().set(LJJIIZ()[0], LJJIIZ()[1], LJJIIZ()[0] + viewLJJLIIIJLLLLLLLZ.getWidth(), LJJIIZ()[1] + viewLJJLIIIJLLLLLLLZ.getHeight());
        } else {
            LJJIIZI().set(0, 0, 0, 0);
        }
        return LJJIIZI();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public void LJIJJLI(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRollToPlayRegion: {");
        sb.append(LJIIL());
        sb.append('}');
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        C1AIS c1aisInvoke = this.k.invoke();
        if (c1aisInvoke != null) {
            c1aisInvoke.LJLJLLL(50L);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJI(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceAvailable: {");
        sb.append(LJIIL());
        sb.append('}');
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        C1AIS c1aisInvoke = this.k.invoke();
        if (c1aisInvoke != null) {
            c1aisInvoke.LJLJLLL(0L);
        }
    }
}
