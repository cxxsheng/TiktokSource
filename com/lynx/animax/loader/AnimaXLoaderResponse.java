package com.lynx.animax.loader;

/* loaded from: classes48.dex */
public final class AnimaXLoaderResponse<T> {
    public final Type LIZ;
    public final T LIZIZ;

    public enum Type {
        STRING_FILE_PATH,
        BYTE_ARRAY,
        BITMAP,
        ERROR
    }

    public static AnimaXLoaderResponse<Throwable> LIZ(Throwable th) {
        return new AnimaXLoaderResponse<>(Type.ERROR, th);
    }

    public AnimaXLoaderResponse(Type type, T t2) {
        this.LIZ = type;
        this.LIZIZ = t2;
    }
}
