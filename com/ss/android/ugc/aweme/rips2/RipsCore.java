package com.ss.android.ugc.aweme.rips2;

import X.C1737900vDV;
import X.C19527011Ld;
import X.C1E65;
import X.C2279821E5h;
import X.C2279881E5n;
import X.C2279971E5w;
import X.InterfaceC1867010yZk;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class RipsCore {
    public View LIZ;
    public FrameLayout LIZIZ;
    public final Map<Method, Function1<Object[], Object>> LIZJ;
    public final C2279821E5h LIZLLL;
    public C1E65 LJ;
    public InterfaceC1867010yZk LJFF;
    public final TransmitHandler LJI;
    public final List<Context> LJII;
    public final ConcurrentHashMap<Thread, Context> LJIIIIZZ;
    public int LJIIIZ;
    public TaskManager LJIIJ;
    public final List<C2279971E5w> LJIIJJI;
    public final Map<String, Object> LJIIL;
    public boolean LJIILIIL;
    public final C19527011Ld LJIILJJIL;

    public RipsCore() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZJ = linkedHashMap;
        this.LIZLLL = new C2279821E5h(linkedHashMap, new ALambdaS933S0100000_49(this, 225));
        this.LJ = new C1E65() { // from class: X.1E67
            @Override // X.C1E65
            public final void LIZ() {
            }

            @Override // X.C1E65
            public final void LIZIZ() {
            }
        };
        this.LJFF = new InterfaceC1867010yZk() { // from class: X.0WP8
            @Override // X.InterfaceC1867010yZk
            public final InterfaceC834820WiD LIZ() {
                return new InterfaceC834820WiD() { // from class: X.0WP7
                    @Override // X.InterfaceC834820WiD
                    public final View LIZ(Context context, int i, ViewGroup viewGroup, String scene) throws Throwable {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "LayoutInflater.from(cont…nflate(id, parent, false)");
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }
                };
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RipsCore_<init>_mainHandler");
        this.LJI = transmitHandler;
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ConcurrentHashMap<>();
        this.LJIIIZ = 100;
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new LinkedHashMap();
        this.LJIILJJIL = new C19527011Ld();
    }

    public final boolean LIZ(Class<? extends RipsUI<?, ?>> ui) {
        Object next;
        Intrinsics.checkNotNullParameter(ui, "ui");
        C1737900vDV.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipVM installRipsUI ");
        sb.append(this);
        sb.append(" with ");
        sb.append(ui);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        Iterator it = ((ArrayList) this.LJIIJJI).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C2279971E5w) next).LIZLLL.LIZ.getClass(), ui)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2279971E5w c2279971E5w = (C2279971E5w) next;
        if (c2279971E5w != null) {
            if (!c2279971E5w.LIZJ) {
                RipsUI<?, ?> ripsUI = c2279971E5w.LIZLLL.LIZ;
                if (!ripsUI.isDestroyed()) {
                    Class<? extends NestedRipsUI<?, ?>> parentClazz = ripsUI.getParentClazz();
                    if (parentClazz != null) {
                        c2279971E5w.LJ.LIZ(parentClazz);
                    }
                    FrameLayout frameLayout = c2279971E5w.LJ.LIZIZ;
                    if (frameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fakeParent");
                    }
                    c2279971E5w.LIZ = ripsUI.onCreateView(frameLayout);
                    c2279971E5w.LIZLLL.LIZLLL.LIZ(c2279971E5w.LIZIZ(), c2279971E5w.LIZLLL.LIZ);
                    c2279971E5w.LIZJ = true;
                    C2279881E5n c2279881E5n = c2279971E5w.LIZLLL;
                    c2279881E5n.LIZLLL.LIZIZ(c2279881E5n.LIZ);
                    ripsUI.callLazyResume$rips_release();
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}
