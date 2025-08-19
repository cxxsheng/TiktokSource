package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.AbstractC578430Mfe;
import X.C795102ws;
import com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes12.dex */
public final class ViewTypeCollect_im_group_impl implements IViewTypeCollect {
    public static volatile ViewTypeCollect_im_group_impl LIZ;

    public static ViewTypeCollect_im_group_impl LIZLLL() {
        if (LIZ == null) {
            synchronized (ViewTypeCollect_im_group_impl.class) {
                if (LIZ == null) {
                    LIZ = new ViewTypeCollect_im_group_impl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Class<?>, Pair<Integer, Integer>> LIZ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C795102ws.LIZ;
        return C795102ws.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Integer, String> LIZIZ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C795102ws.LIZ;
        return C795102ws.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Integer, AbstractC578430Mfe<?>> LIZJ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C795102ws.LIZ;
        return C795102ws.LIZJ;
    }
}
