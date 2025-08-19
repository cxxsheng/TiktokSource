package com.ss.android.ugc.aweme.pinch.independency.quick;

import X.C791750Uuw;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister;
import com.ss.android.ugc.aweme.flux.component.SceneType;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedPinchDependentModeComponentSceneRegister implements IFluxComponentSceneRegister {
    public static volatile FeedPinchDependentModeComponentSceneRegister LIZ;

    public static FeedPinchDependentModeComponentSceneRegister LJFF() {
        if (LIZ == null) {
            synchronized (FeedPinchDependentModeComponentSceneRegister.class) {
                if (LIZ == null) {
                    LIZ = new FeedPinchDependentModeComponentSceneRegister();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister
    public final Set<IFluxComponentRegister> LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister
    public final Set<FluxComponentId> LJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister
    public final SceneType LIZIZ() {
        return SceneType.FORCE;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister
    public final Set<FluxComponentId> LIZ() {
        Collection<Object> collectionValues = FeedPinchService.INSTANCE.getPinchModeWhiteListModule().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof FluxComponentId) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentSceneRegister
    public final boolean LIZLLL(C791750Uuw params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FeedRootModuleConfig feedRootModuleConfig = params.LJII;
        if (feedRootModuleConfig.LJIILJJIL && !feedRootModuleConfig.LJI) {
            return true;
        }
        return false;
    }
}
