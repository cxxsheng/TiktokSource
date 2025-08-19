package com.ss.android.ugc.aweme.shortvideo.scan.result;

import X.C675900QWj;
import X.C675910QWk;
import android.graphics.Bitmap;
import android.graphics.PointF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class QRCodeItem implements ScanResult {
    public Pair<Float, Float> centerLocationPercent;
    public final int codeType;
    public final String content;
    public List<? extends PointF> coordinates;
    public Bitmap currentPreViewFrame;
    public Integer frameHeight;
    public Integer frameWidth;
    public final String id;
    public C675900QWj veInfoForCamera;
    public C675910QWk veInfoForPicture;

    public final QRCodeItem copy(String id, int i, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new QRCodeItem(id, i, str);
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.codeType) * 31;
        String str = this.content;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QRCodeItem(id=");
        sb.append(this.id);
        sb.append(", codeType=");
        sb.append(this.codeType);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Pair<Float, Float> getCenterLocationPercent() {
        return this.centerLocationPercent;
    }

    public final int getCodeType() {
        return this.codeType;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<PointF> getCoordinates() {
        return this.coordinates;
    }

    public final Bitmap getCurrentPreViewFrame() {
        return this.currentPreViewFrame;
    }

    public final Integer getFrameHeight() {
        return this.frameHeight;
    }

    public final Integer getFrameWidth() {
        return this.frameWidth;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResult
    public String getId() {
        return this.id;
    }

    public final C675900QWj getVeInfoForCamera() {
        return this.veInfoForCamera;
    }

    public final C675910QWk getVeInfoForPicture() {
        return this.veInfoForPicture;
    }

    public final QRCodeItem clone() {
        QRCodeItem qRCodeItemCopy = copy(this.id, this.codeType, this.content);
        qRCodeItemCopy.currentPreViewFrame = this.currentPreViewFrame;
        qRCodeItemCopy.coordinates = this.coordinates;
        qRCodeItemCopy.centerLocationPercent = this.centerLocationPercent;
        qRCodeItemCopy.frameHeight = this.frameHeight;
        qRCodeItemCopy.frameWidth = this.frameWidth;
        return qRCodeItemCopy;
    }

    public final void setCenterLocationPercent(Pair<Float, Float> pair) {
        this.centerLocationPercent = pair;
    }

    public final void setCoordinates(List<? extends PointF> list) {
        this.coordinates = list;
    }

    public final void setCurrentPreViewFrame(Bitmap bitmap) {
        this.currentPreViewFrame = bitmap;
    }

    public final void setFrameHeight(Integer num) {
        this.frameHeight = num;
    }

    public final void setFrameWidth(Integer num) {
        this.frameWidth = num;
    }

    public final void setVeInfoForCamera(C675900QWj c675900QWj) {
        this.veInfoForCamera = c675900QWj;
    }

    public final void setVeInfoForPicture(C675910QWk c675910QWk) {
        this.veInfoForPicture = c675910QWk;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof QRCodeItem)) {
            return false;
        }
        QRCodeItem qRCodeItem = (QRCodeItem) obj;
        if (!Intrinsics.areEqual(getId(), qRCodeItem.getId()) || this.codeType != qRCodeItem.codeType || !Intrinsics.areEqual(this.content, qRCodeItem.content)) {
            return false;
        }
        return true;
    }

    public QRCodeItem(String id, int i, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.codeType = i;
        this.content = str;
        this.frameHeight = -1;
        this.frameWidth = -1;
    }
}
