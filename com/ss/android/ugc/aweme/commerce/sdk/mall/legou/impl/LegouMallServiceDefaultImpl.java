package com.ss.android.ugc.aweme.commerce.sdk.mall.legou.impl;

import com.bytedance.android.shopping.api.mall.ILegouMallService;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LegouMallServiceDefaultImpl implements ILegouMallService {
    public static volatile LegouMallServiceDefaultImpl LIZ;

    public static LegouMallServiceDefaultImpl LJIILLIIL() {
        if (LIZ == null) {
            synchronized (LegouMallServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new LegouMallServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LIZIZ(String sceneId) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LIZJ() {
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LIZLLL(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LJ() {
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LJFF() {
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LJI(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LJII() {
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LJIIIIZZ() {
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LJIIIZ() {
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LJIIJ() {
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LJIIL(String pageName, String schemaScene) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(schemaScene, "schemaScene");
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LJIILIIL() {
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LJIILJJIL() {
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final void LJIILL() {
    }

    public static ILegouMallService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILegouMallService.class, false);
        if (serviceFromMap != null) {
            return (ILegouMallService) serviceFromMap;
        }
        return LJIILLIIL();
    }

    @Override // com.bytedance.android.shopping.api.mall.ILegouMallService
    public final boolean LJIIJJI() {
        if (ABManager.getInstance().getBooleanValue(true, "ec_mall_popup_use_new_component", 31744, false)) {
            return true;
        }
        return false;
    }
}
