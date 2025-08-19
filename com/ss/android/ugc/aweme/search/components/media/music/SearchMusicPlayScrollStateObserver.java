package com.ss.android.ugc.aweme.search.components.media.music;

import X.C0Y9X;
import X.InterfaceC872110Y3a;
import X.InterfaceC873680Y9b;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes42.dex */
public final class SearchMusicPlayScrollStateObserver extends C0Y9X {
    public Function0<? extends InterfaceC873680Y9b> k;
    public Function0<? extends InterfaceC872110Y3a> l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Integer> f12099m;
    public Function0<MDMediaStruct> n;
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(546));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(547));

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        Function0<Integer> function0 = this.f12099m;
        if (function0 != null) {
            return function0.invoke().intValue();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        MDMediaStruct mDMediaStructInvoke;
        MDMusic music;
        String musicName;
        Function0<MDMediaStruct> function0 = this.n;
        if (function0 == null || (mDMediaStructInvoke = function0.invoke()) == null || (music = mDMediaStructInvoke.getMusic()) == null || (musicName = music.getMusicName()) == null) {
            return "music_aladdin";
        }
        return musicName;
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJLIIIJLLLLLLLZ, (int[]) this.o.getValue());
            ((Rect) this.p.getValue()).set(((int[]) this.o.getValue())[0], ((int[]) this.o.getValue())[1], ((int[]) this.o.getValue())[0] + viewLJJLIIIJLLLLLLLZ.getWidth(), ((int[]) this.o.getValue())[1] + viewLJJLIIIJLLLLLLLZ.getHeight());
        } else {
            ((Rect) this.p.getValue()).set(0, 0, 0, 0);
        }
        return (Rect) this.p.getValue();
    }

    @Override // X.C0Y9X, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
        InterfaceC872110Y3a interfaceC872110Y3aInvoke;
        super.LJIJJLI(i);
        Function0<? extends InterfaceC872110Y3a> function0 = this.l;
        if (function0 != null && (interfaceC872110Y3aInvoke = function0.invoke()) != null) {
            interfaceC872110Y3aInvoke.LJLJLLL(50L);
        }
    }
}
