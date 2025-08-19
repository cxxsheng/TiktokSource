package com.bytedance.android.shopping.api.mall.feed;

import X.InterfaceC587300Mtx;
import androidx.lifecycle.LifecycleOwner;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public interface IECMallFeedContainerAbility {
    boolean By();

    Map Ft(int i, String str);

    Map Xq(int i, String str);

    Map<String, Object> getGlobalProps();

    boolean isDarkMode();

    LifecycleOwner lifecycleOwner();

    InterfaceC587300Mtx mB();

    void updateGlobalProps(Map<String, ? extends Object> map, Set<String> set);
}
