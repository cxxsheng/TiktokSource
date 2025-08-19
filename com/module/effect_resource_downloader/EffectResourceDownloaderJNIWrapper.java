package com.module.effect_resource_downloader;

import X.InterfaceC2318191Fhu;

/* loaded from: classes47.dex */
public class EffectResourceDownloaderJNIWrapper {
    public static EffectResourceDownloaderJNIWrapper INST;

    public native void onFailDirectNative(long j, int i, String str);

    public native void onProgressDirectNative(long j, float f);

    public native void onSuccessDirectNative(long j, String str);

    private EffectResourceDownloader getDownloader() {
        EffectResourceDownloader effectResourceDownloader = EffectResourceDownloader.getInstance();
        if (effectResourceDownloader != null) {
            return effectResourceDownloader;
        }
        throw new RuntimeException("use EffectResourceDownloader before its initialized");
    }

    public String cacheDirectory() {
        return getDownloader().cacheDirectory();
    }

    public long createResourceFinder() {
        return getDownloader().createNativeResourceFinder();
    }

    public static EffectResourceDownloaderJNIWrapper getInstance() {
        synchronized (EffectResourceDownloaderJNIWrapper.class) {
            if (INST == null) {
                INST = new EffectResourceDownloaderJNIWrapper();
            }
        }
        return INST;
    }

    public void downloadStickerDirectly(String str, final long j) {
        getDownloader().downloadSticker(str, new DownloadCallback(new InterfaceC2318191Fhu() { // from class: X.1Fht
            @Override // X.InterfaceC2318191Fhu
            public final void onProgress(float f) {
                this.LIZIZ.onProgressDirectNative(j, f);
            }

            @Override // X.InterfaceC2318191Fhu
            public final void onSuccess(String str2) {
                this.LIZIZ.onSuccessDirectNative(j, str2);
            }

            @Override // X.InterfaceC2318191Fhu
            public final void onFail(int i, String str2) {
                this.LIZIZ.onFailDirectNative(j, i, str2);
            }
        }));
    }

    public void downloadModelDirectly(String[] strArr, String str, final long j) {
        getDownloader().downloadModel(strArr, str, new DownloadCallback(new InterfaceC2318191Fhu() { // from class: X.1Fhs
            @Override // X.InterfaceC2318191Fhu
            public final void onProgress(float f) {
                this.LIZIZ.onProgressDirectNative(j, f);
            }

            @Override // X.InterfaceC2318191Fhu
            public final void onSuccess(String str2) {
                this.LIZIZ.onSuccessDirectNative(j, str2);
            }

            @Override // X.InterfaceC2318191Fhu
            public final void onFail(int i, String str2) {
                this.LIZIZ.onFailDirectNative(j, i, str2);
            }
        }));
    }

    public void downloadSticker(String str, long j, long j2, long j3) {
        getDownloader().downloadSticker(str, new DownloadCallback(j3, j2, j));
    }

    public void downloadModel(String[] strArr, String str, long j, long j2, long j3) {
        getDownloader().downloadModel(strArr, str, new DownloadCallback(j3, j2, j));
    }
}
