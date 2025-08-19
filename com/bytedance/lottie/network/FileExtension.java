package com.bytedance.lottie.network;

import X.C1900160zRD;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public enum FileExtension {
    Json(".json"),
    Zip(".zip");

    public final String extension;

    @Override // java.lang.Enum
    public String toString() {
        return this.extension;
    }

    public String tempExtension() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(".temp");
        sb.append(this.extension);
        return StringBuilderCache.release(sb);
    }

    public static FileExtension forFile(String str) {
        for (FileExtension fileExtension : values()) {
            if (str.endsWith(fileExtension.extension)) {
                return fileExtension;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unable to find correct extension for ");
        sb.append(str);
        C1900160zRD.LIZIZ(StringBuilderCache.release(sb));
        return Json;
    }

    FileExtension(String str) {
        this.extension = str;
    }
}
