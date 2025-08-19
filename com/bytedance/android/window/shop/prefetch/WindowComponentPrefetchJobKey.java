package com.bytedance.android.window.shop.prefetch;

import com.bytedance.android.ec.window.base.shop.WindowPrefetchJobKey;
import com.bytedance.android.window.shop.repository.dto.WindowComponentResponseDTO;

/* loaded from: classes7.dex */
public final class WindowComponentPrefetchJobKey extends WindowPrefetchJobKey<WindowComponentResponseDTO> {
    public WindowComponentPrefetchJobKey() {
        super(WindowComponentResponseDTO.class, String.valueOf(System.nanoTime()), "");
    }
}
