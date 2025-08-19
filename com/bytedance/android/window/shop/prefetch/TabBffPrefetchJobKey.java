package com.bytedance.android.window.shop.prefetch;

import com.bytedance.android.ec.window.base.shop.WindowPrefetchJobKey;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;

/* loaded from: classes7.dex */
public final class TabBffPrefetchJobKey extends WindowPrefetchJobKey<WindowHybridTabDataListResponseDTO> {
    public TabBffPrefetchJobKey() {
        super(WindowHybridTabDataListResponseDTO.class, String.valueOf(System.nanoTime()), "");
    }
}
