package com.ss.android.ugc.aweme.praise;

import X.C19911612oh;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes36.dex */
public final class PraiseDialogSpi implements IPraiseDialogHelper {
    public static volatile PraiseDialogSpi LIZ;

    public static PraiseDialogSpi LIZJ() {
        if (LIZ == null) {
            synchronized (PraiseDialogSpi.class) {
                if (LIZ == null) {
                    LIZ = new PraiseDialogSpi();
                }
            }
        }
        return LIZ;
    }

    public static IPraiseDialogHelper LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPraiseDialogHelper.class, false);
        if (serviceFromMap != null) {
            return (IPraiseDialogHelper) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogHelper
    public final void LIZ(Context context) {
        C19911612oh.LIZ().LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogHelper
    public final void enterLikeList(int i) {
        C19911612oh.LIZ().enterLikeList(i);
    }

    @Override // com.ss.android.ugc.aweme.praise.IPraiseDialogHelper
    public final void tryShowLikeDialog(Context context) {
        C19911612oh.LIZ().tryShowLikeDialog(context);
    }
}
