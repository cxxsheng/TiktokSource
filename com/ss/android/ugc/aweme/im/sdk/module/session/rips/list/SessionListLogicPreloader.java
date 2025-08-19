package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.AbstractC1864240yVH;
import X.C1852610yCW;
import X.C1857650yKe;
import X.C1857670yKg;
import X.C504990JkU;
import X.RunnableC788370UpU;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.abtest.IMTabPercentTailOptExp;
import com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SessionListLogicPreloader extends AbstractC1864240yVH {
    public static final SessionListLogicPreloader LJ = new SessionListLogicPreloader();
    public static final C1852610yCW<List<C1857650yKe>> LJFF = new C1852610yCW<>(new SessionListLogicPreloader$cacheRepository$1(SessionCacheManager.LIZ));
    public static final int LJI = 1;
    public static final int LJII = 2;
    public static final AtomicInteger LJIIIIZZ = new AtomicInteger(0);

    public SessionListLogicPreloader() {
        super("session_list_logic");
    }

    public static void LJI(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (((C1857670yKg) IMTabPercentTailOptExp.LIZIZ.getValue()).LIZJ()) {
            IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "SessionListLogicPreloader_preloadConvSnap", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from", from)));
            AtomicInteger atomicInteger = LJIIIIZZ;
            int i = LJI;
            if (atomicInteger.compareAndSet(0, i)) {
                LJFF.LIZ();
                atomicInteger.compareAndSet(i, LJII);
            }
        }
    }

    @Override // X.AbstractC1864240yVH
    public final void LIZJ(Context activity, RunnableC788370UpU taskCollector) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(taskCollector, "taskCollector");
        taskCollector.LIZ(AFLambdaS334S0000000_36.get$arr$(586));
        if (activity instanceof FragmentActivity) {
            BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
            SessionListUserActiveViewModel sessionListUserActiveViewModelLIZ = C504990JkU.LIZ((FragmentActivity) activity);
            companion.getClass();
            BaseSessionListLogic.userActiveVM = sessionListUserActiveViewModelLIZ;
        }
    }
}
