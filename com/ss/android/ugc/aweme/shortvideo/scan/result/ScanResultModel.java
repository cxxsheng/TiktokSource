package com.ss.android.ugc.aweme.shortvideo.scan.result;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanResultModel implements Serializable {
    public final ArrayList<CommonScanItem> commonScanItems;
    public final QRCodeAutoZoomItem qrCodeAutoZoomItem;
    public final QRCodeDetectItem qrcodeDetectItem;
    public ArrayList<QRCodeItem> qrcodeItems;
    public final long timeStamp;

    public final ScanResultModel copy(ArrayList<CommonScanItem> commonScanItems, ArrayList<QRCodeItem> qrcodeItems, QRCodeDetectItem qRCodeDetectItem, QRCodeAutoZoomItem qRCodeAutoZoomItem, long j) {
        Intrinsics.checkNotNullParameter(commonScanItems, "commonScanItems");
        Intrinsics.checkNotNullParameter(qrcodeItems, "qrcodeItems");
        return new ScanResultModel(commonScanItems, qrcodeItems, qRCodeDetectItem, qRCodeAutoZoomItem, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScanResultModel)) {
            return false;
        }
        ScanResultModel scanResultModel = (ScanResultModel) obj;
        return Intrinsics.areEqual(this.commonScanItems, scanResultModel.commonScanItems) && Intrinsics.areEqual(this.qrcodeItems, scanResultModel.qrcodeItems) && Intrinsics.areEqual(this.qrcodeDetectItem, scanResultModel.qrcodeDetectItem) && Intrinsics.areEqual(this.qrCodeAutoZoomItem, scanResultModel.qrCodeAutoZoomItem) && this.timeStamp == scanResultModel.timeStamp;
    }

    public int hashCode() {
        int iHashCode = ((this.commonScanItems.hashCode() * 31) + this.qrcodeItems.hashCode()) * 31;
        QRCodeDetectItem qRCodeDetectItem = this.qrcodeDetectItem;
        int iHashCode2 = (iHashCode + (qRCodeDetectItem == null ? 0 : qRCodeDetectItem.hashCode())) * 31;
        QRCodeAutoZoomItem qRCodeAutoZoomItem = this.qrCodeAutoZoomItem;
        int iHashCode3 = (iHashCode2 + (qRCodeAutoZoomItem != null ? qRCodeAutoZoomItem.hashCode() : 0)) * 31;
        long j = this.timeStamp;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanResultModel(commonScanItems=");
        sb.append(this.commonScanItems);
        sb.append(", qrcodeItems=");
        sb.append(this.qrcodeItems);
        sb.append(", qrcodeDetectItem=");
        sb.append(this.qrcodeDetectItem);
        sb.append(", qrCodeAutoZoomItem=");
        sb.append(this.qrCodeAutoZoomItem);
        sb.append(", timeStamp=");
        sb.append(this.timeStamp);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<CommonScanItem> getCommonScanItems() {
        return this.commonScanItems;
    }

    public final QRCodeAutoZoomItem getQrCodeAutoZoomItem() {
        return this.qrCodeAutoZoomItem;
    }

    public final QRCodeDetectItem getQrcodeDetectItem() {
        return this.qrcodeDetectItem;
    }

    public final ArrayList<QRCodeItem> getQrcodeItems() {
        return this.qrcodeItems;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final void setQrcodeItems(ArrayList<QRCodeItem> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.qrcodeItems = arrayList;
    }

    public ScanResultModel(ArrayList<CommonScanItem> commonScanItems, ArrayList<QRCodeItem> qrcodeItems, QRCodeDetectItem qRCodeDetectItem, QRCodeAutoZoomItem qRCodeAutoZoomItem, long j) {
        Intrinsics.checkNotNullParameter(commonScanItems, "commonScanItems");
        Intrinsics.checkNotNullParameter(qrcodeItems, "qrcodeItems");
        this.commonScanItems = commonScanItems;
        this.qrcodeItems = qrcodeItems;
        this.qrcodeDetectItem = qRCodeDetectItem;
        this.qrCodeAutoZoomItem = qRCodeAutoZoomItem;
        this.timeStamp = j;
    }
}
