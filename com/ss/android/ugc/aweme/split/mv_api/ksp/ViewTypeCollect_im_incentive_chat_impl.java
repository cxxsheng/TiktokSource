package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.AbstractC578430Mfe;
import X.C799802xd;
import com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes12.dex */
public final class ViewTypeCollect_im_incentive_chat_impl implements IViewTypeCollect {
    public static volatile ViewTypeCollect_im_incentive_chat_impl LIZ;

    public static ViewTypeCollect_im_incentive_chat_impl LIZLLL() {
        if (LIZ == null) {
            synchronized (ViewTypeCollect_im_incentive_chat_impl.class) {
                if (LIZ == null) {
                    LIZ = new ViewTypeCollect_im_incentive_chat_impl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Class<?>, Pair<Integer, Integer>> LIZ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C799802xd.LIZ;
        return C799802xd.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Integer, String> LIZIZ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C799802xd.LIZ;
        return C799802xd.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Integer, AbstractC578430Mfe<?>> LIZJ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C799802xd.LIZ;
        return C799802xd.LIZJ;
    }
}
