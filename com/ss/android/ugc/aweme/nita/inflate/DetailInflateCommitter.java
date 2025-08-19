package com.ss.android.ugc.aweme.nita.inflate;

import X.C2207281BKh;
import android.app.Activity;
import com.bytedance.nita.Nita;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.NPreCreateV2AB;
import com.ss.android.ugc.aweme.experiment.VideoDetailNitaPreloadV4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DetailInflateCommitter implements IDetailInflaterCommitter {
    public static volatile DetailInflateCommitter LIZ;

    public static DetailInflateCommitter LIZIZ() {
        if (LIZ == null) {
            synchronized (DetailInflateCommitter.class) {
                if (LIZ == null) {
                    LIZ = new DetailInflateCommitter();
                }
            }
        }
        return LIZ;
    }

    public static IDetailInflaterCommitter LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDetailInflaterCommitter.class, false);
        if (serviceFromMap != null) {
            return (IDetailInflaterCommitter) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.nita.inflate.IDetailInflaterCommitter
    public final int[] getDetailV3LayoutArray(boolean z) {
        if (z) {
            return new int[]{R.layout.__res_0x7f0d0b51, R.layout.__res_0x7f0d0b25, R.layout.__res_0x7f0d0b53, R.layout.__res_0x7f0d0b52};
        }
        return new int[]{R.layout.__res_0x7f0d0b17, R.layout.__res_0x7f0d0b26, R.layout.__res_0x7f0d0b27};
    }

    @Override // com.ss.android.ugc.aweme.nita.inflate.IDetailInflaterCommitter
    public final void preloadOtherView(Activity activity, int[] layoutArray) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(layoutArray, "layoutArray");
        Nita nita = Nita.INSTANCE;
        if (nita.hasNitaView("DetailActOtherNitaView")) {
            Nita.LJIIZILJ("DetailActOtherNitaView");
        }
        nita.addNitaView(new C2207281BKh("DetailActOtherNitaView", layoutArray));
        nita.preCreateView("DetailActOtherNitaView", 1, activity);
    }

    @Override // com.ss.android.ugc.aweme.nita.inflate.IDetailInflaterCommitter
    public final boolean preLoadView(Activity activity, int i, int i2) {
        if (!NPreCreateV2AB.LIZJ()) {
            return false;
        }
        Nita nita = Nita.INSTANCE;
        if (!nita.hasNitaView("DetailActNitaView") || Nita.LJIIJJI(R.layout.__res_0x7f0d0b17, activity, "DetailActNitaView") || VideoDetailNitaPreloadV4.LIZ()) {
            return false;
        }
        nita.preCreateView("DetailActNitaView", 1, null);
        return true;
    }
}
