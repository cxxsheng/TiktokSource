package com.bytedance.android.window.shop.prefetch;

import com.bytedance.android.ec.window.base.shop.WindowPrefetchJobKey;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;

/* loaded from: classes7.dex */
public final class TabPrefetchJobKey extends WindowPrefetchJobKey<WindowTabDataListResponseDTODeprecated> {
    public TabPrefetchJobKey() {
        super(WindowTabDataListResponseDTODeprecated.class, String.valueOf(System.nanoTime()), "");
    }
}
