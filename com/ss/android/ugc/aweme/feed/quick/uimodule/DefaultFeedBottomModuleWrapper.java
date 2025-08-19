package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C0LMC;
import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultFeedBottomModuleWrapper implements IFeedBottomModuleWrapper {
    public static volatile DefaultFeedBottomModuleWrapper LIZ;

    public static DefaultFeedBottomModuleWrapper LJIIIZ() {
        if (LIZ == null) {
            synchronized (DefaultFeedBottomModuleWrapper.class) {
                if (LIZ == null) {
                    LIZ = new DefaultFeedBottomModuleWrapper();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedBottomModuleWrapper
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedBottomModuleWrapper
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedBottomModuleWrapper
    public final void LJ(C0LMC panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedBottomModuleWrapper
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedBottomModuleWrapper
    public final DefaultFeedBottomModuleWrapper$getEmptyQUIModule$1 LJFF() {
        return new DefaultFeedBottomModuleWrapper$getEmptyQUIModule$1();
    }

    public static IFeedBottomModuleWrapper LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedBottomModuleWrapper.class, false);
        if (serviceFromMap != null) {
            return (IFeedBottomModuleWrapper) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedBottomModuleWrapper
    public final DefaultFeedBottomModuleWrapper$getEmptyQUIModule$1 LIZIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return new DefaultFeedBottomModuleWrapper$getEmptyQUIModule$1();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedBottomModuleWrapper
    public final DefaultFeedBottomModuleWrapper$getEmptyQUIModule$1 LIZLLL(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return new DefaultFeedBottomModuleWrapper$getEmptyQUIModule$1();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.IFeedBottomModuleWrapper
    public final DefaultFeedBottomModuleWrapper$getEmptyQUIModule$1 LJI(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return new DefaultFeedBottomModuleWrapper$getEmptyQUIModule$1();
    }
}
