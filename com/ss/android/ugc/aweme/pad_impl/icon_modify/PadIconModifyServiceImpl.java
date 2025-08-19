package com.ss.android.ugc.aweme.pad_impl.icon_modify;

import X.C1DEE;
import X.C1DEF;
import X.C1DEH;
import com.lynx.tasm.behavior.KeyboardMonitor;
import com.ss.android.ugc.aweme.pad_api.icon_modify.IPadIconModifyService;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PadIconModifyServiceImpl implements IPadIconModifyService {
    public static volatile PadIconModifyServiceImpl LIZ;

    public static PadIconModifyServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (PadIconModifyServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadIconModifyServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.icon_modify.IPadIconModifyService
    public final boolean enable() {
        return PadIconModifyExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.icon_modify.IPadIconModifyService
    public final boolean LIZ() {
        C1DEH.a.getClass();
        return C1DEH.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.icon_modify.IPadIconModifyService
    public final void LIZIZ(C1DEE dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        CopyOnWriteArrayList<WeakReference<C1DEE>> copyOnWriteArrayList = C1DEF.LIZIZ;
        CopyOnWriteArrayList<WeakReference<C1DEE>> copyOnWriteArrayList2 = C1DEF.LIZIZ;
        if (copyOnWriteArrayList2.size() > PadIconModifyExperiment.LIZLLL().LIZJ()) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) copyOnWriteArrayList2, (Function1) AFLambdaS407S0000000_48.get$arr$(110));
        }
        Object objZa = dialog.za();
        if (!Intrinsics.areEqual(objZa.getClass(), KeyboardMonitor.class) && !PadIconModifyExperiment.LIZLLL().LJIIIZ().contains(objZa.getClass().getName())) {
            copyOnWriteArrayList2.add(new WeakReference<>(dialog));
        }
    }
}
