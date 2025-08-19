package com.ss.android.ugc.aweme.share.config;

import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class QrCodeMessageV2 extends QrCodeMessage {
    public final HashMap<String, String> activityInfo;
    public final HashMap<String, String> metaParams;
    public final int qrCodeType;
    public final String shareScene;

    public final HashMap<String, String> getActivityInfo() {
        return this.activityInfo;
    }

    public final HashMap<String, String> getMetaParams() {
        return this.metaParams;
    }

    public final int getQrCodeType() {
        return this.qrCodeType;
    }

    public final String getShareScene() {
        return this.shareScene;
    }

    public QrCodeMessageV2() {
        this(-1, "", 0, new HashMap(), new HashMap(), null);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(getSchemaType()), getObjectId(), Integer.valueOf(this.qrCodeType), this.metaParams, this.activityInfo, this.shareScene});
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
        if (!Intrinsics.areEqual(QrCodeMessageV2.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.config.QrCodeMessageV2");
        QrCodeMessageV2 qrCodeMessageV2 = (QrCodeMessageV2) obj;
        if (getSchemaType() == qrCodeMessageV2.getSchemaType() && Intrinsics.areEqual(getObjectId(), qrCodeMessageV2.getObjectId()) && this.qrCodeType == qrCodeMessageV2.qrCodeType && Intrinsics.areEqual(this.metaParams, qrCodeMessageV2.metaParams) && Intrinsics.areEqual(this.activityInfo, qrCodeMessageV2.activityInfo) && Intrinsics.areEqual(this.shareScene, qrCodeMessageV2.shareScene)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrCodeMessageV2(int i, String str, int i2, HashMap<String, String> metaParams, HashMap<String, String> activityInfo, String str2) {
        super(i, str);
        Intrinsics.checkNotNullParameter(metaParams, "metaParams");
        Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
        this.qrCodeType = i2;
        this.metaParams = metaParams;
        this.activityInfo = activityInfo;
        this.shareScene = str2;
    }
}
