package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC1021500ca1;
import X.C1013470cN4;
import X.C1021510ca2;
import X.C1021560ca7;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.touch.task.MsgReachColdStartTask;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MsgReachServiceImpl implements IMsgReachService {
    public static volatile MsgReachServiceImpl b;
    public final /* synthetic */ MsgReachFetcher a = MsgReachFetcher.b;

    public static MsgReachServiceImpl LIZIZ() {
        if (b == null) {
            synchronized (MsgReachServiceImpl.class) {
                if (b == null) {
                    b = new MsgReachServiceImpl();
                }
            }
        }
        return b;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final void LJ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.a.LJ(message);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final List<C1021510ca2> LJFF() {
        return this.a.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final void LJII() {
        this.a.LJII();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final Set<String> LJIIIIZZ() {
        return this.a.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final void LJIIIZ() {
        this.a.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final void LJIIJ(AbstractC1021500ca1 trigger, C1013470cN4 c1013470cN4) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.a.LJIIJ(trigger, c1013470cN4);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final int LJIIJJI() {
        return this.a.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final Set<String> LJIIL() {
        return this.a.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final BaseComponentGroup<? extends ViewModel> LIZLLL() {
        this.a.getClass();
        return new C1021560ca7();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final LegoTask LJI() {
        this.a.getClass();
        return new MsgReachColdStartTask();
    }

    public static IMsgReachService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMsgReachService.class, false);
        if (serviceFromMap != null) {
            return (IMsgReachService) serviceFromMap;
        }
        return LIZIZ();
    }
}
