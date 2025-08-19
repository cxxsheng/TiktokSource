package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.components;

import X.C975920bOV;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC988370bia;
import com.bytedance.locallife.aweme.groupon.container.impl.components.ComponentPriority;
import com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2DiamondListComponentFactory implements INearbyC2ComponentFactory {
    public static NearbyC2DiamondListComponentFactory LIZJ() {
        return new NearbyC2DiamondListComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.bizmodule.diamond.c2.components.NearbyC2DiamondListComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final int priority() {
        return ComponentPriority.PriorityDiamond.getPriority();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final boolean LIZIZ(InterfaceC973680bKt nearbyC2Context) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        return C975920bOV.LIZ(nearbyC2Context.getPageType());
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final InterfaceC988370bia LIZ(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        return new NearbyC2DiamondListComponent(nearbyC2Context, pageAbility);
    }
}
