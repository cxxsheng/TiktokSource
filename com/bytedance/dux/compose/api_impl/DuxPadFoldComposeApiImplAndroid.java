package com.bytedance.dux.compose.api_impl;

import com.bytedance.dux.compose.api_service.IDuxPadFoldComposeApi;

/* loaded from: classes12.dex */
public final class DuxPadFoldComposeApiImplAndroid implements IDuxPadFoldComposeApi {
    public static volatile DuxPadFoldComposeApiImplAndroid LIZ;

    public static DuxPadFoldComposeApiImplAndroid LJJLIIJ() {
        if (LIZ == null) {
            synchronized (DuxPadFoldComposeApiImplAndroid.class) {
                if (LIZ == null) {
                    LIZ = new DuxPadFoldComposeApiImplAndroid();
                }
            }
        }
        return LIZ;
    }
}
