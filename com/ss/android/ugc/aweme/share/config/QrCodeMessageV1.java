package com.ss.android.ugc.aweme.share.config;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class QrCodeMessageV1 extends QrCodeMessage {
    public final String editionId;

    public final String getEditionId() {
        return this.editionId;
    }

    public QrCodeMessageV1() {
        this(-1, "", "");
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(getSchemaType()), getObjectId(), this.editionId});
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(QrCodeMessageV1.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.config.QrCodeMessageV1");
        QrCodeMessageV1 qrCodeMessageV1 = (QrCodeMessageV1) obj;
        if (getSchemaType() == qrCodeMessageV1.getSchemaType() && Intrinsics.areEqual(getObjectId(), qrCodeMessageV1.getObjectId()) && Intrinsics.areEqual(this.editionId, qrCodeMessageV1.editionId)) {
            return true;
        }
        return false;
    }

    public QrCodeMessageV1(int i, String str, String str2) {
        super(i, str);
        this.editionId = str2;
    }
}
