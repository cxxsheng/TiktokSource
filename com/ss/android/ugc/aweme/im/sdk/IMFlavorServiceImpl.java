package com.ss.android.ugc.aweme.im.sdk;

import X.C1864070yV0;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMUnsupportedEntrySetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImInfiniConfigExp;
import com.ss.android.ugc.aweme.im.service.IMFlavorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class IMFlavorServiceImpl implements IMFlavorService {
    public static volatile IMFlavorServiceImpl LIZJ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(410));

    public static IMFlavorServiceImpl LJ() {
        if (LIZJ == null) {
            synchronized (IMFlavorServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new IMFlavorServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IMFlavorService
    public final boolean LIZIZ() {
        return IMUnsupportedEntrySetting.LIZ("vip");
    }

    @Override // com.ss.android.ugc.aweme.im.service.IMFlavorService
    public final boolean isGameEnable() {
        return IMUnsupportedEntrySetting.LIZ("game");
    }

    @Override // com.ss.android.ugc.aweme.im.service.IMFlavorService
    public final boolean isLiveEnable() {
        return IMUnsupportedEntrySetting.LIZ("live");
    }

    @Override // com.ss.android.ugc.aweme.im.service.IMFlavorService
    public final boolean LIZ() {
        ((IIMFlavorService) this.LIZIZ.getValue()).LIZ();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IMFlavorService
    public final boolean LJFF() {
        ((IIMFlavorService) this.LIZIZ.getValue()).LJFF();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IMFlavorService
    public final boolean LJI() {
        return ((IIMFlavorService) this.LIZIZ.getValue()).LJI();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IMFlavorService
    public final boolean isCameraEffectEnable() {
        return ((C1864070yV0) ImInfiniConfigExp.LIZIZ.getValue()).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IMFlavorService
    public final boolean isCameraMusicEnable() {
        return ((C1864070yV0) ImInfiniConfigExp.LIZIZ.getValue()).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IMFlavorService
    public final boolean isCameraStickerEnable() {
        return ((C1864070yV0) ImInfiniConfigExp.LIZIZ.getValue()).LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IMFlavorService
    public final boolean isCameraTextReadEnable() {
        return ((C1864070yV0) ImInfiniConfigExp.LIZIZ.getValue()).LIZLLL();
    }

    public static IMFlavorService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IMFlavorService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IMFlavorService
    public final boolean LIZJ() {
        if (IMUnsupportedEntrySetting.LIZ("shop_notice") && !IMCSBBoxExp.isEnable()) {
            return true;
        }
        return false;
    }
}
