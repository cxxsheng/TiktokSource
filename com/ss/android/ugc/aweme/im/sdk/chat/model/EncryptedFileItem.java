package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EncryptedFileItem {
    public final String secretKey;
    public final String tosUri;
    public final long uploadTime;

    private Object[] getObjects() {
        return new Object[]{this.secretKey, this.tosUri, Long.valueOf(this.uploadTime)};
    }

    public final EncryptedFileItem copy(String secretKey, String tosUri, long j) {
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(tosUri, "tosUri");
        return new EncryptedFileItem(secretKey, tosUri, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EncryptedFileItem) {
            return CheckNpe.checkEqual(((EncryptedFileItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EncryptedFileItem:%s,%s,%s", getObjects());
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public final String getTosUri() {
        return this.tosUri;
    }

    public final long getUploadTime() {
        return this.uploadTime;
    }

    public EncryptedFileItem(String secretKey, String tosUri, long j) {
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(tosUri, "tosUri");
        this.secretKey = secretKey;
        this.tosUri = tosUri;
        this.uploadTime = j;
    }
}
