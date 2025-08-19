package com.bytedance.android.window.shop.prefetch;

import com.bytedance.android.ec.window.base.shop.WindowPrefetchJobKey;
import com.bytedance.android.window.shop.repository.dto.WindowHeaderResponseDTO;

/* loaded from: classes7.dex */
public final class HeaderPrefetchJobKey extends WindowPrefetchJobKey<WindowHeaderResponseDTO> {
    public HeaderPrefetchJobKey() {
        super(WindowHeaderResponseDTO.class, String.valueOf(System.nanoTime()), "");
    }
}
