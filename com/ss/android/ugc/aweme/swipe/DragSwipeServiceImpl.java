package com.ss.android.ugc.aweme.swipe;

import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DragSwipeServiceImpl implements IDragSwipeService {
    public static volatile DragSwipeServiceImpl LIZ;

    public static DragSwipeServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DragSwipeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DragSwipeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.swipe.IDragSwipeService
    public final boolean isSupport() {
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.swipe.IDragSwipeService
    public final DragSwipeManager LIZ(FragmentActivity activity, DragSwipeType dragSwipeType, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dragSwipeType, "dragSwipeType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new DragSwipeManager(activity, dragSwipeType, enterFrom);
    }
}
