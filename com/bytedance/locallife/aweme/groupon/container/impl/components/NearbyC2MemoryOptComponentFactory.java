package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.C781130Udo;
import X.C981240bX5;
import X.ComponentCallbacksC981340bXF;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC988370bia;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryDetailUploadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryUploadExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2MemoryOptComponentFactory implements INearbyC2ComponentFactory {
    public static NearbyC2MemoryOptComponentFactory LIZJ() {
        return new NearbyC2MemoryOptComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.container.c2.c2_impl.components.NearbyC2MemoryUploadComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final int priority() {
        return C981240bX5.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final boolean LIZIZ(InterfaceC973680bKt nearbyC2Context) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
        NearbyPageType pageType = nearbyC2Context.getPageType();
        nearbyExtensionUtils.getClass();
        if (NearbyExtensionUtils.LJIILJJIL(pageType)) {
            Lazy lazy = NearbyC2FeedMemoryUploadExp.LIZ;
            if (!NearbyC2FeedMemoryUploadExp.LIZ(nearbyC2Context.getPageType())) {
                C781130Udo c781130Udo = NearbyC2FeedMemoryDetailUploadExp.LIZ;
                if (NearbyC2FeedMemoryDetailUploadExp.LIZ(nearbyC2Context.getPageType())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final InterfaceC988370bia LIZ(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        return new ComponentCallbacksC981340bXF(nearbyC2Context, pageAbility);
    }
}
