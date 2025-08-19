package com.ss.android.ugc.aweme.homepage.operation.business.lottie.sidebar;

import X.C2003207mF;
import X.C2003307mG;
import X.C2003407mH;
import X.C20224513y4;
import X.C2308408uN;
import X.C561660Lth;
import X.InterfaceC2308308uM;
import X.InterfaceC561550LtW;
import com.ss.android.ugc.aweme.homepage.operation.business.ISideBarOfflineService;
import com.ss.android.ugc.aweme.homepage.operation.business.SideBarOfflineBizType;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class HomeSideBarOfflineServiceImpl implements ISideBarOfflineService {
    public static volatile HomeSideBarOfflineServiceImpl LJ;
    public volatile C2003407mH LIZ;
    public final CopyOnWriteArrayList<InterfaceC2308308uM> LIZIZ;
    public final CopyOnWriteArrayList<InterfaceC2308308uM> LIZJ;
    public final Lazy LIZLLL;

    public static HomeSideBarOfflineServiceImpl LIZLLL() {
        if (LJ == null) {
            synchronized (HomeSideBarOfflineServiceImpl.class) {
                if (LJ == null) {
                    LJ = new HomeSideBarOfflineServiceImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.ISideBarOfflineService
    public final boolean isEnable() {
        Lazy lazy = HomeSideBarOfflineConfigMigrateExp.LIZ;
        return ((Boolean) HomeSideBarOfflineConfigMigrateExp.LIZ.getValue()).booleanValue();
    }

    public HomeSideBarOfflineServiceImpl() {
        C561660Lth c561660Lth = C561660Lth.LIZIZ;
        this.LIZ = (C2003407mH) c561660Lth.LIZLLL("side_bar");
        this.LIZIZ = new CopyOnWriteArrayList<>();
        this.LIZJ = new CopyOnWriteArrayList<>();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 316));
        this.LIZLLL = lazy;
        c561660Lth.LIZIZ((InterfaceC561550LtW) lazy.getValue());
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.ISideBarOfflineService
    public final void LIZ(InterfaceC2308308uM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        int i = C2308408uN.LIZ[listener.getBizType().ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.LIZIZ.remove(listener);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        this.LIZJ.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.ISideBarOfflineService
    public final void LIZIZ(InterfaceC2308308uM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        int i = C2308408uN.LIZ[listener.getBizType().ordinal()];
        if (i != 1) {
            if (i == 2) {
                C20224513y4.LIZ(listener, this.LIZIZ);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        C20224513y4.LIZ(listener, this.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.ISideBarOfflineService
    public final boolean LIZJ(String bizId, SideBarOfflineBizType bizType) {
        C2003207mF c2003207mFLIZ;
        List<String> listLIZ;
        C2003307mG c2003307mGLIZIZ;
        List<String> listLIZ2;
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        int i = C2308408uN.LIZ[bizType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C2003407mH c2003407mH = this.LIZ;
                if (c2003407mH != null && (c2003307mGLIZIZ = c2003407mH.LIZIZ()) != null && (listLIZ2 = c2003307mGLIZIZ.LIZ()) != null) {
                    return listLIZ2.contains(bizId);
                }
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        C2003407mH c2003407mH2 = this.LIZ;
        if (c2003407mH2 != null && (c2003207mFLIZ = c2003407mH2.LIZ()) != null && (listLIZ = c2003207mFLIZ.LIZ()) != null) {
            return listLIZ.contains(bizId);
        }
        return false;
    }
}
