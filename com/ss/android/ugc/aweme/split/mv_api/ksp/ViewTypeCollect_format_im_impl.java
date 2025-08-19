package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.AbstractC578430Mfe;
import X.C578950MgU;
import com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes12.dex */
public final class ViewTypeCollect_format_im_impl implements IViewTypeCollect {
    public static volatile ViewTypeCollect_format_im_impl LIZ;

    public static ViewTypeCollect_format_im_impl LIZLLL() {
        if (LIZ == null) {
            synchronized (ViewTypeCollect_format_im_impl.class) {
                if (LIZ == null) {
                    LIZ = new ViewTypeCollect_format_im_impl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Class<?>, Pair<Integer, Integer>> LIZ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C578950MgU.LIZ;
        return C578950MgU.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Integer, String> LIZIZ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C578950MgU.LIZ;
        return C578950MgU.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Integer, AbstractC578430Mfe<?>> LIZJ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C578950MgU.LIZ;
        return C578950MgU.LIZJ;
    }
}
