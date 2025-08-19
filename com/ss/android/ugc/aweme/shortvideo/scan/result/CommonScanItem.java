package com.ss.android.ugc.aweme.shortvideo.scan.result;

import X.C698610RLs;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VERectF;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CommonScanItem implements ScanResult {
    public RectF box;
    public PointF center;
    public final String id;
    public String label;
    public String labelId;
    public float prob;
    public String species;
    public final int track_id;
    public String wikiId;

    public final CommonScanItem copy(String id, int i, RectF box, PointF pointF, float f, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(box, "box");
        return new CommonScanItem(id, i, box, pointF, f, str, str2, str3, str4);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.track_id) * 31) + this.box.hashCode()) * 31;
        PointF pointF = this.center;
        int iHashCode2 = (((iHashCode + (pointF == null ? 0 : pointF.hashCode())) * 31) + Float.floatToIntBits(this.prob)) * 31;
        String str = this.label;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.species;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.labelId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.wikiId;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonScanItem(id=");
        sb.append(this.id);
        sb.append(", track_id=");
        sb.append(this.track_id);
        sb.append(", box=");
        sb.append(this.box);
        sb.append(", center=");
        sb.append(this.center);
        sb.append(", prob=");
        sb.append(this.prob);
        sb.append(", label=");
        sb.append(this.label);
        sb.append(", species=");
        sb.append(this.species);
        sb.append(", labelId=");
        sb.append(this.labelId);
        sb.append(", wikiId=");
        sb.append(this.wikiId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RectF getBox() {
        return this.box;
    }

    public final PointF getCenter() {
        return this.center;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResult
    public String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLabelId() {
        return this.labelId;
    }

    public final float getProb() {
        return this.prob;
    }

    public final String getSpecies() {
        return this.species;
    }

    public final int getTrack_id() {
        return this.track_id;
    }

    public final String getWikiId() {
        return this.wikiId;
    }

    public final void setCenter(PointF pointF) {
        this.center = pointF;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setLabelId(String str) {
        this.labelId = str;
    }

    public final void setProb(float f) {
        this.prob = f;
    }

    public final void setSpecies(String str) {
        this.species = str;
    }

    public final void setWikiId(String str) {
        this.wikiId = str;
    }

    public final void setBox(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.box = rectF;
    }

    public final void dump(C698610RLs other) {
        float f;
        Intrinsics.checkNotNullParameter(other, "other");
        RectF rectF = this.box;
        VERectF vERectF = other.LJI;
        rectF.left = vERectF.fX;
        float f2 = 1;
        float f3 = vERectF.fY;
        rectF.top = f2 - (vERectF.fHeight + f3);
        rectF.bottom = f2 - f3;
        float f4 = 0.0f;
        if (this.center != null) {
            this.center = new PointF(0.0f, 0.0f);
        }
        PointF pointF = this.center;
        if (pointF != null) {
            PointF pointF2 = other.LJII;
            if (pointF2 != null) {
                f = pointF2.x;
            } else {
                f = 0.0f;
            }
            pointF.x = f;
            if (pointF2 != null) {
                f4 = pointF2.y;
            }
            pointF.y = f4;
        }
        this.prob = other.LJFF;
        this.label = other.LJ;
        this.species = other.LIZIZ;
        this.labelId = other.LIZJ;
        this.wikiId = other.LIZLLL;
    }

    public boolean equals(Object obj) {
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        if (!(obj instanceof CommonScanItem)) {
            return false;
        }
        CommonScanItem commonScanItem = (CommonScanItem) obj;
        if (!Intrinsics.areEqual(getId(), commonScanItem.getId()) || this.track_id != commonScanItem.track_id) {
            return false;
        }
        RectF rectF = this.box;
        float f = rectF.left;
        RectF rectF2 = commonScanItem.box;
        if (f != rectF2.left || rectF.right != rectF2.right || rectF.top != rectF2.top || rectF.bottom != rectF2.bottom) {
            return false;
        }
        PointF pointF = this.center;
        Float fValueOf4 = null;
        if (pointF != null) {
            fValueOf = Float.valueOf(pointF.x);
        } else {
            fValueOf = null;
        }
        PointF pointF2 = commonScanItem.center;
        if (pointF2 != null) {
            fValueOf2 = Float.valueOf(pointF2.x);
        } else {
            fValueOf2 = null;
        }
        if (!Intrinsics.areEqual(fValueOf, fValueOf2)) {
            return false;
        }
        PointF pointF3 = this.center;
        if (pointF3 != null) {
            fValueOf3 = Float.valueOf(pointF3.y);
        } else {
            fValueOf3 = null;
        }
        PointF pointF4 = commonScanItem.center;
        if (pointF4 != null) {
            fValueOf4 = Float.valueOf(pointF4.y);
        }
        if (!Intrinsics.areEqual(fValueOf3, fValueOf4)) {
            return false;
        }
        float f2 = this.prob;
        if (f2 != f2) {
            return false;
        }
        String str = this.label;
        if (!Intrinsics.areEqual(str, str)) {
            return false;
        }
        return true;
    }

    public CommonScanItem(String id, int i, RectF box, PointF pointF, float f, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(box, "box");
        this.id = id;
        this.track_id = i;
        this.box = box;
        this.center = pointF;
        this.prob = f;
        this.label = str;
        this.species = str2;
        this.labelId = str3;
        this.wikiId = str4;
    }
}
