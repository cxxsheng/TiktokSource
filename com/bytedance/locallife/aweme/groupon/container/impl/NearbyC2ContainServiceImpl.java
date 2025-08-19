package com.bytedance.locallife.aweme.groupon.container.impl;

import X.C0GA6;
import X.InterfaceC1002600c5X;
import com.bytedance.locallife.aweme.groupon.container.api.INearbyC2ContainService;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.EnumMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2ContainServiceImpl implements INearbyC2ContainService {
    public static volatile NearbyC2ContainServiceImpl LIZIZ;
    public final Map<NearbyPageType, InterfaceC1002600c5X> LIZ = new EnumMap(NearbyPageType.class);

    public static NearbyC2ContainServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (NearbyC2ContainServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new NearbyC2ContainServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.api.INearbyC2ContainService
    public final InterfaceC1002600c5X LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        InterfaceC1002600c5X interfaceC1002600c5XLIZ = (InterfaceC1002600c5X) ((EnumMap) this.LIZ).get(pageType);
        if (interfaceC1002600c5XLIZ == null) {
            synchronized (NearbyC2ContainServiceImpl.class) {
                interfaceC1002600c5XLIZ = (InterfaceC1002600c5X) ((EnumMap) this.LIZ).get(pageType);
                if (interfaceC1002600c5XLIZ == null) {
                    interfaceC1002600c5XLIZ = C0GA6.LIZ(pageType);
                    ((EnumMap) this.LIZ).put((EnumMap) pageType, (NearbyPageType) interfaceC1002600c5XLIZ);
                }
            }
        }
        return interfaceC1002600c5XLIZ;
    }
}
