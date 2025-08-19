package com.ss.android.ugc.aweme.discover.commodity.holder.commercialize;

import X.C0YN2;
import X.InterfaceC872110Y3a;
import X.InterfaceC873680Y9b;
import X.InterfaceC875410YFs;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayer;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdCommodityLiveScrollStateObserver extends ScrollStateObserver implements InterfaceC875410YFs {
    public Function0<? extends InterfaceC873680Y9b> j;
    public Function0<? extends InterfaceC872110Y3a> k;
    public Function0<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<? extends Aweme> f9367m;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(192));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(193));

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJ() {
        InterfaceC872110Y3a interfaceC872110Y3aInvoke;
        Function0<? extends InterfaceC872110Y3a> function0 = this.k;
        if (function0 != null && (interfaceC872110Y3aInvoke = function0.invoke()) != null) {
            interfaceC872110Y3aInvoke.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        Function0<Integer> function0 = this.l;
        if (function0 != null) {
            return function0.invoke().intValue();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        Aweme awemeInvoke;
        Function0<? extends Aweme> function0 = this.f9367m;
        if (function0 != null && (awemeInvoke = function0.invoke()) != null && awemeInvoke.getAuthor() != null) {
            Function0<? extends Aweme> function02 = this.f9367m;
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
        Function0<? extends InterfaceC873680Y9b> function0 = this.j;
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
        Function0<? extends InterfaceC873680Y9b> function0 = this.j;
        if (function0 != null && (interfaceC873680Y9bInvoke = function0.invoke()) != null) {
            viewLJJLIIIJLLLLLLLZ = interfaceC873680Y9bInvoke.LJJLIIIJLLLLLLLZ();
        } else {
            viewLJJLIIIJLLLLLLLZ = null;
        }
        if (viewLJJLIIIJLLLLLLLZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJLIIIJLLLLLLLZ, (int[]) this.n.getValue());
            ((Rect) this.o.getValue()).set(((int[]) this.n.getValue())[0], ((int[]) this.n.getValue())[1], ((int[]) this.n.getValue())[0] + viewLJJLIIIJLLLLLLLZ.getWidth(), ((int[]) this.n.getValue())[1] + viewLJJLIIIJLLLLLLLZ.getHeight());
        } else {
            ((Rect) this.o.getValue()).set(0, 0, 0, 0);
        }
        return (Rect) this.o.getValue();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
        InterfaceC872110Y3a interfaceC872110Y3aInvoke;
        Function0<? extends InterfaceC872110Y3a> function0 = this.k;
        if (function0 != null && (interfaceC872110Y3aInvoke = function0.invoke()) != null) {
            interfaceC872110Y3aInvoke.LJLJLLL(50L);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJI(int i) {
        InterfaceC872110Y3a interfaceC872110Y3aInvoke;
        Function0<? extends InterfaceC872110Y3a> function0 = this.k;
        if (function0 != null && (interfaceC872110Y3aInvoke = function0.invoke()) != null) {
            interfaceC872110Y3aInvoke.LJLJLLL(0L);
        }
    }
}
