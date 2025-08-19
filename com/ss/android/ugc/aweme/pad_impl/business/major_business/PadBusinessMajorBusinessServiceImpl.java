package com.ss.android.ugc.aweme.pad_impl.business.major_business;

import X.C0IIG;
import X.C109X;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.pad_api.business.major_business.IPadBusinessMajorBusinessService;

/* loaded from: classes22.dex */
public final class PadBusinessMajorBusinessServiceImpl implements IPadBusinessMajorBusinessService {
    public static volatile PadBusinessMajorBusinessServiceImpl LIZ;

    public static PadBusinessMajorBusinessServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (PadBusinessMajorBusinessServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadBusinessMajorBusinessServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.major_business.IPadBusinessMajorBusinessService
    public final void LIZ(boolean z, boolean z2, BottomSheetBehavior<View> bottomSheetBehavior) {
        if (C0IIG.LIZ() && z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("in pad mode,setHalfExpandInLandscape : isLandscape = ");
            sb.append(z);
            C109X.LIZ("PadBusinessMajorBusinessService", StringBuilderCache.release(sb));
            if (z) {
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.setState(6);
                }
            } else {
                if (bottomSheetBehavior == null) {
                    return;
                }
                bottomSheetBehavior.setState(3);
            }
        }
    }
}
