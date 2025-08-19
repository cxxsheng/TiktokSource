package com.ss.android.ugc.aweme.commercialize.utils;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.commercialize.depend.ICommercializeAutoPlayDepend;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommercializeAutoPlayDepend implements ICommercializeAutoPlayDepend {
    public static volatile CommercializeAutoPlayDepend LIZ;

    public static CommercializeAutoPlayDepend LIZIZ() {
        if (LIZ == null) {
            synchronized (CommercializeAutoPlayDepend.class) {
                if (LIZ == null) {
                    LIZ = new CommercializeAutoPlayDepend();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeAutoPlayDepend
    public final boolean LIZ(FragmentActivity activity, String aid, String enterFrom) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return CommonFeedServiceImpl.LJJJ().LJJIIJ(activity, aid, enterFrom);
    }
}
