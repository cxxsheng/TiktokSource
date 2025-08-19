package com.ss.android.ugc.aweme.decoupling.service;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad.PadBaseAbilityService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PadBaseAbilityServiceImpl implements PadBaseAbilityService {
    public static volatile PadBaseAbilityServiceImpl LIZ;

    public static PadBaseAbilityServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (PadBaseAbilityServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadBaseAbilityServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad.PadBaseAbilityService
    public final boolean isFold() {
        return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
    }

    @Override // com.ss.android.ugc.aweme.pad.PadBaseAbilityService
    public final boolean isInPadLandscapeMode() {
        return IPadCommonServiceDelegate.INSTANCE.isInPadLandscapeMode();
    }

    @Override // com.ss.android.ugc.aweme.pad.PadBaseAbilityService
    public final boolean isPad() {
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    public static PadBaseAbilityService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(PadBaseAbilityService.class, false);
        if (serviceFromMap != null) {
            return (PadBaseAbilityService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad.PadBaseAbilityService
    public final boolean LIZ() {
        if (isFold()) {
            IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
            if (iFoldCommonServiceDelegate.getFoldStatusV2() == 3 || iFoldCommonServiceDelegate.getFoldStatusV2() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad.PadBaseAbilityService
    public final void executeOperationInPadMode(Function0<Unit> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(operation);
    }
}
