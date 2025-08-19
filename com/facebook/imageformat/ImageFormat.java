package com.facebook.imageformat;

/* loaded from: classes32.dex */
public class ImageFormat {
    public static final ImageFormat UNKNOWN = new ImageFormat("UNKNOWN", null);
    public final String mFileExtension;
    public final String mName;

    public interface FormatChecker {
        ImageFormat determineFormat(byte[] bArr, int i);

        int getHeaderSize();
    }

    public String getFileExtension() {
        return this.mFileExtension;
    }

    public String getName() {
        return this.mName;
    }

    public String toString() {
        return getName();
    }

    public ImageFormat(String str, String str2) {
        this.mName = str;
        this.mFileExtension = str2;
    }
}
