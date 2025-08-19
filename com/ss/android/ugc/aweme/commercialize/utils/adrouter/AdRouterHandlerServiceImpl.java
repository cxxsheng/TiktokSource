package com.ss.android.ugc.aweme.commercialize.utils.adrouter;

import X.C1556620qV7;
import X.C1556640qV9;
import X.C1557610qWi;
import X.C1557640qWl;
import X.C1564720qiB;
import X.C1566380qkr;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.IAdRouterHandlerService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdRouterHandlerServiceImpl implements IAdRouterHandlerService {
    public static volatile AdRouterHandlerServiceImpl LIZ;

    public static AdRouterHandlerServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (AdRouterHandlerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdRouterHandlerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qV7] */
    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.IAdRouterHandlerService
    public final C1556620qV7 LIZ() {
        return new C1556640qV9() { // from class: X.0qV7
            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                if (this.LIZIZ.LJI.LIZ.length() <= 0 || this.LIZIZ.LJI.LIZIZ || !Intrinsics.areEqual(this.LIZIZ.LIZ.LJ, "form")) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.IAdRouterHandlerService
    public final C1566380qkr LIZIZ() {
        return new C1566380qkr();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.IAdRouterHandlerService
    public final C1557610qWi LIZJ() {
        return new C1557610qWi();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.IAdRouterHandlerService
    public final C1557640qWl LIZLLL() {
        return new C1557640qWl();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.IAdRouterHandlerService
    public final C1564720qiB LJ() {
        return new C1564720qiB();
    }

    public static IAdRouterHandlerService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdRouterHandlerService.class, false);
        if (serviceFromMap != null) {
            return (IAdRouterHandlerService) serviceFromMap;
        }
        return LJI();
    }
}
