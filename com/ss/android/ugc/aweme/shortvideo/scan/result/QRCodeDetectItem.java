package com.ss.android.ugc.aweme.shortvideo.scan.result;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "自动变焦一期代码，未推全，可删")
/* loaded from: classes9.dex */
public final class QRCodeDetectItem implements ScanResult, Serializable {
    public final String id;
    public int retCode;
    public float zoomFactor;

    public final QRCodeDetectItem copy(String id, int i, float f) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new QRCodeDetectItem(id, i, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResult
    public String getId() {
        return this.id;
    }

    public final int getRetCode() {
        return this.retCode;
    }

    public final float getZoomFactor() {
        return this.zoomFactor;
    }

    public int hashCode() {
        return (((getId().hashCode() * 31) + this.retCode) * 31) + Float.floatToIntBits(this.zoomFactor);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id: ");
        sb.append(getId());
        sb.append(", zoomFactor: ");
        sb.append(this.zoomFactor);
        sb.append(", retCode: ");
        sb.append(this.retCode);
        return StringBuilderCache.release(sb);
    }

    public final void setRetCode(int i) {
        this.retCode = i;
    }

    public final void setZoomFactor(float f) {
        this.zoomFactor = f;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof QRCodeDetectItem)) {
            return false;
        }
        QRCodeDetectItem qRCodeDetectItem = (QRCodeDetectItem) obj;
        if (!Intrinsics.areEqual(getId(), qRCodeDetectItem.getId()) || this.zoomFactor != qRCodeDetectItem.zoomFactor || this.retCode != qRCodeDetectItem.retCode) {
            return false;
        }
        return true;
    }

    public QRCodeDetectItem(String id, int i, float f) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.retCode = i;
        this.zoomFactor = f;
    }
}
