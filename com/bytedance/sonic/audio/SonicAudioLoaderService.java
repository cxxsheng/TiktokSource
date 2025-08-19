package com.bytedance.sonic.audio;

import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.SonicService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public interface SonicAudioLoaderService extends SonicService {

    public static final class DefaultImpls {
        public static void onDestroy(SonicAudioLoaderService sonicAudioLoaderService) {
            SonicService.DefaultImpls.onDestroy(sonicAudioLoaderService);
        }

        public static void onInit(SonicAudioLoaderService sonicAudioLoaderService, SonicApp sonicApp) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
            SonicService.DefaultImpls.onInit(sonicAudioLoaderService, sonicApp);
        }

        public static void onPause(SonicAudioLoaderService sonicAudioLoaderService) {
            SonicService.DefaultImpls.onPause(sonicAudioLoaderService);
        }

        public static void onResume(SonicAudioLoaderService sonicAudioLoaderService) {
            SonicService.DefaultImpls.onResume(sonicAudioLoaderService);
        }
    }

    public interface ISonicAudioLoaderListener {
        void onData(byte[] bArr, int i);

        void onEnd();

        void onError(Error error);

        void onResponse(int i);
    }

    void load(String str, ISonicAudioLoaderListener iSonicAudioLoaderListener);
}
