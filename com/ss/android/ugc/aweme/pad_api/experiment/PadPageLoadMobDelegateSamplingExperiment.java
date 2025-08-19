package com.ss.android.ugc.aweme.pad_api.experiment;

import X.C2126208En;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@ABKey("pad_page_load_mob_delegate_sampling")
/* loaded from: classes45.dex */
public final class PadPageLoadMobDelegateSamplingExperiment {

    @Group(isDefault = true)
    public static final C2126208En LIZ = new C2126208En(0, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(786));

    @JvmStatic
    public static final boolean LIZ(String name) {
        Object next;
        Intrinsics.checkNotNullParameter(name, "name");
        if ((!IPadCommonServiceDelegate.INSTANCE.isPad() || (((C2126208En) LIZIZ.getValue()).LIZIZ() & 1) != 1) && (!IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() || (((C2126208En) LIZIZ.getValue()).LIZIZ() & 2) != 2)) {
            return false;
        }
        Lazy lazy = LIZIZ;
        if (((C2126208En) lazy.getValue()).LIZ().contains(name)) {
            return false;
        }
        Iterator<T> it = ((C2126208En) lazy.getValue()).LIZLLL().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Pair) next).getFirst(), name)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (((Pair) next) != null && System.currentTimeMillis() % (((Number) r1.getSecond()).intValue() - 1) != 0) {
            return false;
        }
        return true;
    }
}
