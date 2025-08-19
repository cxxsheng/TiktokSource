package com.ss.android.ugc.aweme.services.external.plugin;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface IToolsSearchAsrCoreImpl {
    int createHandle(boolean z);

    void destroyHandle(boolean z);

    void safeProcess(byte[] bArr);

    /* loaded from: classes27.dex */
    public static final class SearchAsrCoreParams {
        public final int audioCacheSize;
        public final int channel;
        public final int connectTimeout;
        public final String format;
        public final int sampleRate;
        public final String url;

        public final int getAudioCacheSize() {
            return this.audioCacheSize;
        }

        public final int getChannel() {
            return this.channel;
        }

        public final int getConnectTimeout() {
            return this.connectTimeout;
        }

        public final String getFormat() {
            return this.format;
        }

        public final int getSampleRate() {
            return this.sampleRate;
        }

        public final String getUrl() {
            return this.url;
        }

        public SearchAsrCoreParams(String url, String format, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(format, "format");
            this.url = url;
            this.format = format;
            this.sampleRate = i;
            this.channel = i2;
            this.audioCacheSize = i3;
            this.connectTimeout = i4;
        }
    }
}
