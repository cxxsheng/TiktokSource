package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC988370bia;
import com.bytedance.locallife.aweme.groupon.experiment.ActivityResourceOptExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2BackgroundComponentFactory implements INearbyC2ComponentFactory {
    public static NearbyC2BackgroundComponentFactory LIZJ() {
        return new NearbyC2BackgroundComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.container.c2.c2_impl.components.NearbyC2BackgroundComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final int priority() {
        if (ActivityResourceOptExp.LIZ()) {
            return ComponentPriority.PriorityActivityBg.getPriority();
        }
        return ComponentPriority.PriorityNormal.getPriority();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final boolean LIZIZ(InterfaceC973680bKt nearbyC2Context) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        return true;
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final InterfaceC988370bia LIZ(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        return new NearbyC2BackgroundComponent(nearbyC2Context, pageAbility);
    }
}
