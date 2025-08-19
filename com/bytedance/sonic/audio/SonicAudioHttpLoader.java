package com.bytedance.sonic.audio;

import com.bytedance.sonic.audio.SonicAudioLoaderService;
import com.bytedance.sonic.base.SonicApp;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicAudioHttpLoader {
    public static final Companion Companion = new Companion();
    public final SonicAudioLoaderService mLoaderImpl;

    @JvmStatic
    public static final SonicAudioHttpLoader createAudioHttpLoader(SonicApp sonicApp, long j, String str) {
        return Companion.createAudioHttpLoader(sonicApp, j, str);
    }

    public final native void nativeOnData(long j, byte[] bArr, int i);

    public final native void nativeOnEnd(long j);

    public final native void nativeOnFailure(long j, String str);

    public final native void nativeOnResponse(long j, int i);

    public static final class Companion {
        @JvmStatic
        public final SonicAudioHttpLoader createAudioHttpLoader(SonicApp app2, long j, String url) {
            Intrinsics.checkNotNullParameter(app2, "app");
            Intrinsics.checkNotNullParameter(url, "url");
            return new SonicAudioHttpLoader(app2, j, url);
        }
    }

    public SonicAudioHttpLoader(SonicApp app2, final long j, String url) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(url, "url");
        SonicAudioLoaderService sonicAudioLoaderService = (SonicAudioLoaderService) app2.getService(SonicAudioLoaderService.class);
        this.mLoaderImpl = sonicAudioLoaderService;
        sonicAudioLoaderService.load(url, new SonicAudioLoaderService.ISonicAudioLoaderListener() { // from class: X.0wdT
            @Override // com.bytedance.sonic.audio.SonicAudioLoaderService.ISonicAudioLoaderListener
            public final void onEnd() {
                this.LIZ.nativeOnEnd(j);
            }

            @Override // com.bytedance.sonic.audio.SonicAudioLoaderService.ISonicAudioLoaderListener
            public final void onResponse(int i) {
                this.LIZ.nativeOnResponse(j, i);
            }

            @Override // com.bytedance.sonic.audio.SonicAudioLoaderService.ISonicAudioLoaderListener
            public final void onError(Error error) {
                Intrinsics.checkNotNullParameter(error, "error");
                String message = error.getMessage();
                if (message != null) {
                    this.LIZ.nativeOnFailure(j, message);
                }
            }

            @Override // com.bytedance.sonic.audio.SonicAudioLoaderService.ISonicAudioLoaderListener
            public final void onData(byte[] buf, int i) {
                Intrinsics.checkNotNullParameter(buf, "buf");
                this.LIZ.nativeOnData(j, buf, i);
            }
        });
    }
}
