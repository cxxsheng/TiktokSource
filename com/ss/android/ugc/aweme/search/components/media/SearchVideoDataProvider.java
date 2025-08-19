package com.ss.android.ugc.aweme.search.components.media;

import X.C0Y11;
import X.C0Y1C;
import X.C0Y3A;
import X.C0Y3F;
import X.C0Y4L;
import X.C0YD0;
import X.C0YWY;
import X.C3270018n;
import X.C870990XzS;
import X.C876030YIc;
import X.InterfaceC871950Y2k;
import X.InterfaceC872040Y2t;
import X.InterfaceC872100Y2z;
import X.InterfaceC872110Y3a;
import X.InterfaceC872300Y3t;
import X.InterfaceC873370Y7w;
import X.InterfaceC873680Y9b;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoDataProvider implements InterfaceC872300Y3t, InterfaceC873370Y7w {
    public int A;
    public Integer B;
    public Function0<Unit> C;
    public long D;
    public int E;
    public InterfaceC873680Y9b F;
    public C870990XzS G;
    public C0Y4L H;
    public final InterfaceC872040Y2t a;
    public View b;
    public boolean c;
    public Aweme d;
    public Long e;
    public boolean f;
    public C0YWY g;
    public final Lazy h;
    public boolean i;
    public boolean j;
    public C0Y11 k;
    public InterfaceC872300Y3t l;

    /* renamed from: m, reason: collision with root package name */
    public a0 f12094m;
    public ScrollStateObserver n;
    public InterfaceC872110Y3a o;
    public InterfaceC871950Y2k p;
    public boolean q;
    public IPlayerManager r;
    public InterfaceC872100Y2z s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12095t;
    public Map<String, ? extends Object> u;
    public String v;
    public String w;
    public ItemMobParam x;
    public String y;
    public String z;

    @Override // X.InterfaceC872300Y3t
    public final Object getAdapter() {
        return null;
    }

    @Override // X.InterfaceC872300Y3t
    public final Fragment getContainerFragment() {
        return null;
    }

    @Override // X.InterfaceC873370Y7w
    public final Aweme getAweme() {
        return this.d;
    }

    @Override // X.InterfaceC872300Y3t
    public final boolean M() {
        InterfaceC872300Y3t interfaceC872300Y3t = this.l;
        if (interfaceC872300Y3t == null || !interfaceC872300Y3t.M()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC872300Y3t
    public final Context getContext() {
        InterfaceC872300Y3t interfaceC872300Y3t = this.l;
        if (interfaceC872300Y3t != null) {
            return interfaceC872300Y3t.getContext();
        }
        return null;
    }

    @Override // X.InterfaceC872300Y3t
    public final String getIdentifier() {
        String identifier;
        InterfaceC872300Y3t interfaceC872300Y3t = this.l;
        if (interfaceC872300Y3t == null || (identifier = interfaceC872300Y3t.getIdentifier()) == null) {
            return "";
        }
        return identifier;
    }

    public final String LIZIZ() {
        String identifier;
        InterfaceC872300Y3t interfaceC872300Y3t = this.l;
        String aid = null;
        if (interfaceC872300Y3t != null) {
            identifier = interfaceC872300Y3t.getIdentifier();
        } else {
            identifier = null;
        }
        Aweme aweme = this.d;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        String strLIZ = p.LIZ(identifier, aid);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "buildShareId(...)");
        return strLIZ;
    }

    @Override // X.InterfaceC872300Y3t
    public final boolean isActive() {
        InterfaceC872300Y3t interfaceC872300Y3t;
        if (!this.c || (interfaceC872300Y3t = this.l) == null || !interfaceC872300Y3t.isActive()) {
            return false;
        }
        return true;
    }

    public final p LIZJ() {
        p pVarLIZJ;
        if (this.d == null || (pVarLIZJ = q.a.LIZ.LIZJ(LIZIZ())) == null) {
            Aweme aweme = this.d;
            if (aweme == null) {
                return null;
            }
            String strLIZIZ = LIZIZ();
            p pVar = new p(aweme, new C0Y1C(1), strLIZIZ);
            q.a.LIZ.LIZLLL(pVar, strLIZIZ);
            pVar.LIZIZ = ((PlayStatusHelper) this.h.getValue()).LIZ;
            return pVar;
        }
        return pVarLIZJ;
    }

    public final void LJIIIIZZ(IPlayerManager iPlayerManager) {
        this.r = null;
    }

    public final void LJII(boolean z) {
        this.j = z;
        this.a.muteVideo(z);
    }

    public final void LJFF(View view) {
        this.b = view;
        C0Y4L c0y4l = this.H;
        if (c0y4l != null) {
            c0y4l.LIZ = view;
        }
    }

    public final void LJ(InterfaceC872300Y3t interfaceC872300Y3t) {
        Fragment containerFragment;
        this.l = interfaceC872300Y3t;
        C0Y4L c0y4l = this.H;
        if (c0y4l != null) {
            if (interfaceC872300Y3t != null) {
                containerFragment = interfaceC872300Y3t.getContainerFragment();
            } else {
                containerFragment = null;
            }
            c0y4l.LIZIZ = containerFragment;
        }
    }

    public final void LJI(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.z = value;
        ItemMobParam itemMobParam = this.x;
        if (itemMobParam != null) {
            itemMobParam.LJJIFFI = new ALambdaS905S0100000_21(this, 177);
        }
    }

    public final void LJIIIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.y = value;
        ItemMobParam itemMobParam = this.x;
        if (itemMobParam != null) {
            itemMobParam.LJIL = new ALambdaS905S0100000_21(this, 178);
        }
    }

    public final void LJIIJJI(int i) {
        p pVarLIZJ = LIZJ();
        if (pVarLIZJ != null) {
            pVarLIZJ.LIZIZ = i;
        }
        ((PlayStatusHelper) this.h.getValue()).LIZ = i;
    }

    public final void LJIIJ(int i) {
        Integer num;
        C0YD0 c0yd0LIZIZ;
        WeakReference<InterfaceC873680Y9b> weakReference;
        InterfaceC873680Y9b interfaceC873680Y9b;
        this.E = i;
        C876030YIc c876030YIc = C876030YIc.LIZ;
        C0YD0 c0yd0LIZIZ2 = c876030YIc.LIZIZ(i);
        if (c0yd0LIZIZ2 != null && (num = c0yd0LIZIZ2.LJII) != null && (c0yd0LIZIZ = c876030YIc.LIZIZ(num.intValue())) != null && (weakReference = c0yd0LIZIZ.LJIILIIL) != null && (interfaceC873680Y9b = weakReference.get()) != null) {
            this.F = interfaceC873680Y9b;
        }
    }

    public SearchVideoDataProvider(SearchPlayerCore core) {
        Intrinsics.checkNotNullParameter(core, "core");
        this.a = core;
        this.e = 0L;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(491));
        this.i = true;
        this.q = true;
        this.f12095t = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 908));
        this.u = MapsKt__MapsKt.emptyMap();
        this.v = "";
        this.w = "";
        this.y = "";
        this.z = "";
        this.A = -1;
        this.B = 0;
        this.D = -1L;
        this.E = -1;
    }

    public final void LIZLLL(C0Y3F listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SearchVideoListenerDelegate searchVideoListenerDelegate = (SearchVideoListenerDelegate) this.f12095t.getValue();
        searchVideoListenerDelegate.getClass();
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            if (searchVideoListenerDelegate.f) {
                ((Set) searchVideoListenerDelegate.e.getValue()).add(listener);
            } else {
                searchVideoListenerDelegate.LIZIZ().remove(listener);
            }
        } else {
            ThreadUtils.runOnUiThread(new C0Y3A(searchVideoListenerDelegate, listener));
        }
        if (listener instanceof InterfaceC872100Y2z) {
            this.s = null;
        }
    }

    public final void LIZ(C0Y3F... listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        for (final C0Y3F listener2 : listener) {
            if (listener2 instanceof InterfaceC872100Y2z) {
                InterfaceC872100Y2z interfaceC872100Y2z = this.s;
                if (interfaceC872100Y2z != null) {
                    SearchVideoListenerDelegate searchVideoListenerDelegate = (SearchVideoListenerDelegate) this.f12095t.getValue();
                    searchVideoListenerDelegate.getClass();
                    if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        if (searchVideoListenerDelegate.f) {
                            ((Set) searchVideoListenerDelegate.e.getValue()).add(interfaceC872100Y2z);
                        } else {
                            searchVideoListenerDelegate.LIZIZ().remove(interfaceC872100Y2z);
                        }
                    } else {
                        ThreadUtils.runOnUiThread(new C0Y3A(searchVideoListenerDelegate, interfaceC872100Y2z));
                    }
                }
                this.s = (InterfaceC872100Y2z) listener2;
            }
            final SearchVideoListenerDelegate searchVideoListenerDelegate2 = (SearchVideoListenerDelegate) this.f12095t.getValue();
            searchVideoListenerDelegate2.getClass();
            Intrinsics.checkNotNullParameter(listener2, "listener");
            if (C3270018n.LIZ) {
                searchVideoListenerDelegate2.LIZ(listener2);
            } else if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                searchVideoListenerDelegate2.LIZ(listener2);
            } else {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Y3B
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        searchVideoListenerDelegate2.LIZ(listener2);
                    }
                });
            }
        }
    }
}
