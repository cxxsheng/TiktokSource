package com.ss.android.ugc.aweme.split.mv_api.ksp;

import X.AbstractC578430Mfe;
import X.C1703940uKj;
import com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes12.dex */
public final class ViewTypeCollect_aweme_fund_impl implements IViewTypeCollect {
    public static volatile ViewTypeCollect_aweme_fund_impl LIZ;

    public static ViewTypeCollect_aweme_fund_impl LIZLLL() {
        if (LIZ == null) {
            synchronized (ViewTypeCollect_aweme_fund_impl.class) {
                if (LIZ == null) {
                    LIZ = new ViewTypeCollect_aweme_fund_impl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Class<?>, Pair<Integer, Integer>> LIZ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C1703940uKj.LIZ;
        return C1703940uKj.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Integer, String> LIZIZ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C1703940uKj.LIZ;
        return C1703940uKj.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect
    public final Map<Integer, AbstractC578430Mfe<?>> LIZJ() {
        Map<Class<?>, Pair<Integer, Integer>> map = C1703940uKj.LIZ;
        return C1703940uKj.LIZJ;
    }
}
