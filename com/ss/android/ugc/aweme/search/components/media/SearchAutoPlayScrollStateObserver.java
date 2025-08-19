package com.ss.android.ugc.aweme.search.components.media;

import X.C0Y9X;
import X.C0YN2;
import X.C1181120gjT;
import X.InterfaceC872110Y3a;
import X.InterfaceC873680Y9b;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchAutoPlayScrollStateObserver extends C0Y9X {
    public Function0<? extends InterfaceC873680Y9b> k;
    public Function0<? extends InterfaceC872110Y3a> l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Integer> f12091m;
    public Function0<Unit> n;
    public Function0<Boolean> o;
    public Function0<? extends Aweme> p;
    public boolean q;
    public boolean r;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(485));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12092t = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(486));

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
        ScrollStateObserver scrollStateObserver = this.d;
        if (scrollStateObserver != null) {
            scrollStateObserver.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJIII() {
        Function0<Unit> function0 = this.n;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final boolean LJIIJ() {
        Function0<Boolean> function0 = this.o;
        if (function0 != null) {
            return function0.invoke().booleanValue();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        Function0<Integer> function0 = this.f12091m;
        if (function0 != null) {
            return function0.invoke().intValue();
        }
        return 0;
    }

    @Override // X.C0Y9X, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJ() {
        InterfaceC872110Y3a interfaceC872110Y3aInvoke;
        super.LJIJ();
        Function0<? extends InterfaceC872110Y3a> function0 = this.l;
        if (function0 != null && (interfaceC872110Y3aInvoke = function0.invoke()) != null) {
            interfaceC872110Y3aInvoke.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        Aweme awemeInvoke;
        Function0<? extends Aweme> function0 = this.p;
        if (function0 != null && (awemeInvoke = function0.invoke()) != null && awemeInvoke.getAuthor() != null) {
            Function0<? extends Aweme> function02 = this.p;
            Intrinsics.checkNotNull(function02);
            Aweme awemeInvoke2 = function02.invoke();
            Intrinsics.checkNotNull(awemeInvoke2);
            User author = awemeInvoke2.getAuthor();
            Intrinsics.checkNotNull(author);
            return UserNameUtils.LIZIZ(author, "");
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final View LJIILIIL() {
        InterfaceC873680Y9b interfaceC873680Y9bInvoke;
        Object obj;
        View viewLJJLIIIJLLLLLLLZ;
        View view;
        Function0<? extends InterfaceC873680Y9b> function0 = this.k;
        if (function0 != null) {
            interfaceC873680Y9bInvoke = function0.invoke();
        } else {
            interfaceC873680Y9bInvoke = null;
        }
        if (interfaceC873680Y9bInvoke instanceof SearchPlayer) {
            obj = (SearchPlayer) interfaceC873680Y9bInvoke;
        } else {
            obj = null;
        }
        if ((obj instanceof View) && (view = (View) obj) != null) {
            return view;
        }
        if (interfaceC873680Y9bInvoke == null || (viewLJJLIIIJLLLLLLLZ = interfaceC873680Y9bInvoke.LJJLIIIJLLLLLLLZ()) == null) {
            return null;
        }
        return C0YN2.LIZ(viewLJJLIIIJLLLLLLLZ);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final Rect getLocation() {
        View viewLJJLIIIJLLLLLLLZ;
        InterfaceC873680Y9b interfaceC873680Y9bInvoke;
        Function0<? extends InterfaceC873680Y9b> function0 = this.k;
        if (function0 != null && (interfaceC873680Y9bInvoke = function0.invoke()) != null) {
            viewLJJLIIIJLLLLLLLZ = interfaceC873680Y9bInvoke.LJJLIIIJLLLLLLLZ();
        } else {
            viewLJJLIIIJLLLLLLLZ = null;
        }
        if (viewLJJLIIIJLLLLLLLZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJLIIIJLLLLLLLZ, (int[]) this.s.getValue());
            ((Rect) this.f12092t.getValue()).set(((int[]) this.s.getValue())[0], ((int[]) this.s.getValue())[1], ((int[]) this.s.getValue())[0] + viewLJJLIIIJLLLLLLLZ.getWidth(), ((int[]) this.s.getValue())[1] + viewLJJLIIIJLLLLLLLZ.getHeight());
        } else {
            ((Rect) this.f12092t.getValue()).set(0, 0, 0, 0);
        }
        return (Rect) this.f12092t.getValue();
    }

    @Override // X.C0Y9X, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
        Function0<? extends InterfaceC872110Y3a> function0;
        InterfaceC872110Y3a interfaceC872110Y3aInvoke;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAutoPlayScrollStateObserver - onRollToPlayRegion disableAutoPlayStart:");
        sb.append(this.q);
        sb.append(' ');
        sb.append(LJIIL());
        C1181120gjT.LIZ("yvette", StringBuilderCache.release(sb));
        super.LJIJJLI(i);
        if (!this.q && (function0 = this.l) != null && (interfaceC872110Y3aInvoke = function0.invoke()) != null) {
            interfaceC872110Y3aInvoke.LJLJLLL(50L);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIL(int i) {
        Function0<? extends InterfaceC872110Y3a> function0;
        InterfaceC872110Y3a interfaceC872110Y3aInvoke;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAutoPlayScrollStateObserver - onRollToPlayRegion disableAutoPlayStart:");
        sb.append(this.q);
        sb.append(' ');
        sb.append(LJIIL());
        C1181120gjT.LIZ("yvette", StringBuilderCache.release(sb));
        super.LJIJJLI(i);
        if (!this.q && (function0 = this.l) != null && (interfaceC872110Y3aInvoke = function0.invoke()) != null) {
            interfaceC872110Y3aInvoke.LJLJLLL(0L);
        }
    }

    @Override // X.C0Y9X, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJI(int i) {
        Function0<? extends InterfaceC872110Y3a> function0;
        InterfaceC872110Y3a interfaceC872110Y3aInvoke;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAutoPlayScrollStateObserver - onSurfaceAvailable disableAutoPlayStart:");
        sb.append(this.q);
        sb.append(' ');
        sb.append(LJIIL());
        C1181120gjT.LIZ("yvette", StringBuilderCache.release(sb));
        super.LJJI(i);
        if (!this.q && (function0 = this.l) != null && (interfaceC872110Y3aInvoke = function0.invoke()) != null) {
            interfaceC872110Y3aInvoke.LJLJLLL(0L);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJIFFI(int i, long j) {
        Function0<? extends InterfaceC872110Y3a> function0;
        InterfaceC872110Y3a interfaceC872110Y3aInvoke;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAutoPlayScrollStateObserver - onSurfaceAvailableWithDelayTime disableAutoPlayStart:");
        sb.append(this.q);
        sb.append(' ');
        sb.append(LJIIL());
        C1181120gjT.LIZ("yvette", StringBuilderCache.release(sb));
        super.LJJI(i);
        if (!this.q && (function0 = this.l) != null && (interfaceC872110Y3aInvoke = function0.invoke()) != null) {
            interfaceC872110Y3aInvoke.LJLJLLL(j);
        }
    }

    public final void LJJIIZ(int i, long j) {
        Function0<? extends InterfaceC872110Y3a> function0;
        InterfaceC872110Y3a interfaceC872110Y3aInvoke;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAutoPlayScrollStateObserver - onRollToPlayRegionWithDelayTime disableAutoPlayStart:");
        sb.append(this.q);
        sb.append(' ');
        sb.append(LJIIL());
        C1181120gjT.LIZ("yvette", StringBuilderCache.release(sb));
        super.LJIJJLI(i);
        if (!this.q && (function0 = this.l) != null && (interfaceC872110Y3aInvoke = function0.invoke()) != null) {
            interfaceC872110Y3aInvoke.LJLJLLL(j);
        }
    }
}
