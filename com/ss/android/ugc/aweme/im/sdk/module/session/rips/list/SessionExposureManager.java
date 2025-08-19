package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.InterfaceC1844990y0E;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SessionExposureManager implements ActivityStack.OnAppBackGroundListener {
    public static long c;
    public static boolean d;
    public static final SessionExposureManager a = new SessionExposureManager();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(603));
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(584));

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        LIZIZ(false);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        LIZIZ(true);
    }

    public static boolean LIZ() {
        if (System.currentTimeMillis() - c >= ((Number) b.getValue()).intValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(SessionInteract interact) {
        InterfaceC1844990y0E interfaceC1844990y0E;
        Intrinsics.checkNotNullParameter(interact, "interact");
        if (interact instanceof InterfaceC1844990y0E) {
            interfaceC1844990y0E = (InterfaceC1844990y0E) interact;
        } else {
            interfaceC1844990y0E = null;
        }
        if (interfaceC1844990y0E != null && interfaceC1844990y0E.LJI()) {
            Lazy lazy = e;
            if (!((HashMap) lazy.getValue()).containsKey(interact.a) && LIZ()) {
                ((InterfaceC1844990y0E) interact).LIZ();
            }
            if (LIZ()) {
                c = System.currentTimeMillis();
            }
            ((HashMap) lazy.getValue()).put(interact.a, new WeakReference(interact));
        }
        if (!d) {
            d = true;
            ActivityStack.addAppBackGroundListener(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(boolean z) {
        InterfaceC1844990y0E interfaceC1844990y0E;
        InterfaceC1844990y0E interfaceC1844990y0E2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSessionListVisibleChange : ");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        if (z) {
            if (!LIZ()) {
                return;
            }
            c = System.currentTimeMillis();
            Collection collectionValues = ((HashMap) e.getValue()).values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                SessionInteract sessionInteract = (SessionInteract) ((Reference) it.next()).get();
                if (sessionInteract != 0 && sessionInteract.f && (sessionInteract instanceof InterfaceC1844990y0E) && (interfaceC1844990y0E2 = (InterfaceC1844990y0E) sessionInteract) != null) {
                    interfaceC1844990y0E2.LIZ();
                }
            }
            return;
        }
        Collection collectionValues2 = ((HashMap) e.getValue()).values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        Iterator it2 = collectionValues2.iterator();
        while (it2.hasNext()) {
            Object obj = (SessionInteract) ((Reference) it2.next()).get();
            if (obj != null && (obj instanceof InterfaceC1844990y0E) && (interfaceC1844990y0E = (InterfaceC1844990y0E) obj) != null) {
                interfaceC1844990y0E.LIZIZ();
            }
        }
    }
}
