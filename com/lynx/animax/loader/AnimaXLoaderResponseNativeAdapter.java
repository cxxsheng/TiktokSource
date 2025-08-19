package com.lynx.animax.loader;

import X.InterfaceC2348991GqU;
import com.lynx.animax.loader.AnimaXLoaderResponse;

/* loaded from: classes48.dex */
public final class AnimaXLoaderResponseNativeAdapter {
    public final AnimaXLoaderResponse<?> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public byte[] getData() {
        return (byte[]) this.LIZ.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getFilePath() {
        return (String) this.LIZ.LIZIZ;
    }

    public AnimaXCloseableBitmapReferenceNativeAdapter getBitmap() {
        return new AnimaXCloseableBitmapReferenceNativeAdapter((InterfaceC2348991GqU) this.LIZ.LIZIZ);
    }

    public int getType() {
        return this.LIZ.LIZ.ordinal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getErrorMessage() {
        Throwable th;
        AnimaXLoaderResponse<?> animaXLoaderResponse = this.LIZ;
        if (animaXLoaderResponse.LIZ == AnimaXLoaderResponse.Type.ERROR && (th = (Throwable) animaXLoaderResponse.LIZIZ) != null) {
            return th.getMessage();
        }
        return "";
    }

    public AnimaXLoaderResponseNativeAdapter(AnimaXLoaderResponse<?> animaXLoaderResponse) {
        this.LIZ = animaXLoaderResponse;
    }
}
