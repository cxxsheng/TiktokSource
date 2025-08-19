package com.ss.android.ugc.aweme.im.shareflip;

import X.C03QN;
import X.C098S;
import X.InterfaceC2247911Crq;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class IMShareIconFlipManager {
    public static boolean LIZJ;
    public static final String LIZ = String.valueOf(AppContextManager.INSTANCE.getAppId());
    public static final List<WeakReference<InterfaceC2247911Crq>> LIZIZ = new ArrayList();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(347));

    public static void LIZIZ(InterfaceC2247911Crq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C03QN.LIZ(LIZIZ, new ALambdaS907S0100000_23(listener, 424));
    }

    public static InterfaceC2247911Crq LIZ(String str, String str2) {
        Object next;
        Boolean boolValueOf;
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                InterfaceC2247911Crq interfaceC2247911Crq = (InterfaceC2247911Crq) ((Reference) next).get();
                if (interfaceC2247911Crq != null) {
                    boolValueOf = Boolean.valueOf(interfaceC2247911Crq.LJIL(str, str2));
                } else {
                    boolValueOf = null;
                }
                if (C098S.LIZIZ(boolValueOf)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Reference reference = (Reference) next;
        if (reference == null) {
            return null;
        }
        return (InterfaceC2247911Crq) reference.get();
    }
}
