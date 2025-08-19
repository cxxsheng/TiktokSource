package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.ability.defaultimpl;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.ability.IBottomMallRefreshAbility;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BottomMallRefreshAbilityDefaultImpl implements IBottomMallRefreshAbility {
    public static volatile BottomMallRefreshAbilityDefaultImpl LIZ;

    public static BottomMallRefreshAbilityDefaultImpl LJFF() {
        if (LIZ == null) {
            synchronized (BottomMallRefreshAbilityDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new BottomMallRefreshAbilityDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    public static IBottomMallRefreshAbility LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBottomMallRefreshAbility.class, false);
        if (serviceFromMap != null) {
            return (IBottomMallRefreshAbility) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.ability.IBottomMallRefreshAbility
    public final void LIZ(Function0<Unit> invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        invokeDefault.invoke();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.ability.IBottomMallRefreshAbility
    public final void LIZIZ(Function0<Unit> invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        invokeDefault.invoke();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.ability.IBottomMallRefreshAbility
    public final void LIZJ(Function0<Unit> invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        invokeDefault.invoke();
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.ability.IBottomMallRefreshAbility
    public final void LIZLLL(Function0 invokeDefault) {
        Intrinsics.checkNotNullParameter(invokeDefault, "invokeDefault");
        invokeDefault.invoke();
    }
}
