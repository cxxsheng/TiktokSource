package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.AbstractC578430Mfe;
import X.C796502x6;
import com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes12.dex */
public final class ViewTypeCollect_streak implements IViewTypeCollect {
    public static volatile ViewTypeCollect_streak LIZ;

    public static ViewTypeCollect_streak LIZLLL() {
        if (LIZ == null) {
            synchronized (ViewTypeCollect_streak.class) {
                if (LIZ == null) {
                    LIZ = new ViewTypeCollect_streak();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Class<?>, Pair<Integer, Integer>> LIZ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C796502x6.LIZ;
        return C796502x6.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Integer, String> LIZIZ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C796502x6.LIZ;
        return C796502x6.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Integer, AbstractC578430Mfe<?>> LIZJ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C796502x6.LIZ;
        return C796502x6.LIZJ;
    }
}
