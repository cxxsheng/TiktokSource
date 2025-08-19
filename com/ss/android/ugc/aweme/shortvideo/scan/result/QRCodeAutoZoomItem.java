package com.ss.android.ugc.aweme.shortvideo.scan.result;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class QRCodeAutoZoomItem implements ScanResult, Serializable {
    public final String id;
    public final float zoomRefactor;

    public final QRCodeAutoZoomItem copy(String id, float f) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new QRCodeAutoZoomItem(id, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResult
    public String getId() {
        return this.id;
    }

    public final float getZoomRefactor() {
        return this.zoomRefactor;
    }

    public int hashCode() {
        return (getId().hashCode() * 31) + Float.floatToIntBits(this.zoomRefactor);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id: ");
        sb.append(getId());
        sb.append(", zoomFactor: ");
        sb.append(this.zoomRefactor);
        sb.append(',');
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof QRCodeAutoZoomItem)) {
            return false;
        }
        QRCodeAutoZoomItem qRCodeAutoZoomItem = (QRCodeAutoZoomItem) obj;
        if (!Intrinsics.areEqual(getId(), qRCodeAutoZoomItem.getId()) || this.zoomRefactor != qRCodeAutoZoomItem.zoomRefactor) {
            return false;
        }
        return true;
    }

    public QRCodeAutoZoomItem(String id, float f) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.zoomRefactor = f;
    }
}
