package com.bytedance.sonic.base.service;

import com.bytedance.sonic.base.SonicApp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public interface SonicService {

    public static final class DefaultImpls {
        public static void onDestroy(SonicService sonicService) {
        }

        public static void onInit(SonicService sonicService, SonicApp sonicApp) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
        }

        public static void onPause(SonicService sonicService) {
        }

        public static void onResume(SonicService sonicService) {
        }
    }

    void onDestroy();

    void onInit(SonicApp sonicApp);

    void onPause();

    void onResume();
}
