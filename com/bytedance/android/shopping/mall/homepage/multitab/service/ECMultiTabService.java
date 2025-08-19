package com.bytedance.android.shopping.mall.homepage.multitab.service;

import X.C283520Ax9;
import X.InterfaceC283550AxC;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.api.mall.multitab.IECMultiTabService;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ECMultiTabService implements IECMultiTabService {
    public static ECMultiTabService LIZIZ() {
        return new ECMultiTabService();
    }

    public static IECMultiTabService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMultiTabService.class, false);
        if (serviceFromMap != null) {
            return (IECMultiTabService) serviceFromMap;
        }
        return new ECMultiTabService();
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabService
    public final <T extends InterfaceC283550AxC> T get(Class<T> clazz, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return (T) C283520Ax9.LIZ.get(clazz, lifecycleOwner);
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.IECMultiTabService
    public final <T extends InterfaceC283550AxC> void bind(Class<T> clazz, T ability, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C283520Ax9.LIZ.bind(clazz, ability, lifecycleOwner);
    }
}
