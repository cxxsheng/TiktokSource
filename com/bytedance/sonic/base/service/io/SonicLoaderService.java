package com.bytedance.sonic.base.service.io;

import android.net.Uri;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.SonicService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public interface SonicLoaderService extends SonicService {

    public static final class DefaultImpls {
        public static void onDestroy(SonicLoaderService sonicLoaderService) {
            SonicService.DefaultImpls.onDestroy(sonicLoaderService);
        }

        public static void onInit(SonicLoaderService sonicLoaderService, SonicApp sonicApp) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
            SonicService.DefaultImpls.onInit(sonicLoaderService, sonicApp);
        }

        public static void onPause(SonicLoaderService sonicLoaderService) {
            SonicService.DefaultImpls.onPause(sonicLoaderService);
        }

        public static void onResume(SonicLoaderService sonicLoaderService) {
            SonicService.DefaultImpls.onResume(sonicLoaderService);
        }
    }

    void load(String str, ISonicResolver iSonicResolver);

    Uri loadMedia(String str);

    byte[] loadSync(String str);

    void loadUrl(String str, ISonicResolver iSonicResolver);
}
