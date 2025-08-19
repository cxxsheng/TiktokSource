package com.bytedance.sdk.xbridge.cn.runtime.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class XChooseMediaResults {
    public List<FileInfo> tempFiles;

    public static final class FileInfo {
        public final String LIZ;
        public final long LIZIZ;
        public final String LIZJ;
        public String base64Data;

        public final String LIZ() {
            return this.base64Data;
        }

        public final void setBase64Data(String str) {
            this.base64Data = str;
        }

        public FileInfo(String tempFilePath, long j, String mediaType, byte[] bArr) {
            Intrinsics.checkNotNullParameter(tempFilePath, "tempFilePath");
            Intrinsics.checkNotNullParameter(mediaType, "mediaType");
            this.LIZ = tempFilePath;
            this.LIZIZ = j;
            this.LIZJ = mediaType;
        }
    }

    public final List<FileInfo> LIZ() {
        return this.tempFiles;
    }

    public final void setTempFiles(List<FileInfo> list) {
        this.tempFiles = list;
    }
}
