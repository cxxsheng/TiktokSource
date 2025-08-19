package com.bytedance.android.xr.business.helper.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FileUploadResponse {
    public final String file_key;

    private Object[] getObjects() {
        return new Object[]{this.file_key};
    }

    public final FileUploadResponse copy(String file_key) {
        Intrinsics.checkNotNullParameter(file_key, "file_key");
        return new FileUploadResponse(file_key);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FileUploadResponse) {
            return CheckNpe.checkEqual(((FileUploadResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FileUploadResponse:%s", getObjects());
    }

    public final String getFile_key() {
        return this.file_key;
    }

    public FileUploadResponse(String file_key) {
        Intrinsics.checkNotNullParameter(file_key, "file_key");
        this.file_key = file_key;
    }
}
