package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.C978410bSW;
import X.C981240bX5;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC988370bia;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponNoActionInnerPushExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2EnterNoActionComponentFactory implements INearbyC2ComponentFactory {
    public static NearbyC2EnterNoActionComponentFactory LIZJ() {
        return new NearbyC2EnterNoActionComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.container.c2.c2_impl.components.NearbyC2EnterNoActionComponent";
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
        if (!NearbyExtensionUtils.LJIILJJIL(pageType)) {
            return false;
        }
        Lazy lazy = GrouponNoActionInnerPushExp.LIZ;
        if (nearbyC2Context.getPageType() != NearbyPageType.TAB_GROUP_BUY || ((Number) GrouponNoActionInnerPushExp.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final InterfaceC988370bia LIZ(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        return new C978410bSW(nearbyC2Context, pageAbility);
    }
}
