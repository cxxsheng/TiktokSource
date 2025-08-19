package com.ss.android.ugc.aweme.im.service.openpush;

import X.C1747110vSM;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DefaultIMOpenPushService implements IIMOpenPushService {
    public static volatile DefaultIMOpenPushService LIZ;

    public static DefaultIMOpenPushService LJIILJJIL() {
        if (LIZ == null) {
            synchronized (DefaultIMOpenPushService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultIMOpenPushService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService
    public final void LJII() {
    }

    public static IIMOpenPushService LJIILIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMOpenPushService.class, false);
        if (serviceFromMap != null) {
            return (IIMOpenPushService) serviceFromMap;
        }
        return LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService
    public final void LIZIZ(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService
    public final void LJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService
    public final void LJFF(String resourceName) {
        Intrinsics.checkNotNullParameter(resourceName, "resourceName");
    }

    @Override // com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService
    public final void LJI(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
    }

    @Override // com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService
    public final void LJIIL(String previousScene) {
        Intrinsics.checkNotNullParameter(previousScene, "previousScene");
    }

    @Override // com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService
    public final void LJIIIIZZ(C1747110vSM openPushPipelineParameters) {
        Intrinsics.checkNotNullParameter(openPushPipelineParameters, "openPushPipelineParameters");
        Function0<Unit> function0 = openPushPipelineParameters.LIZ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService
    public final void LJIIJ(String actionType, String scene) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }
}
