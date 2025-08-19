package com.ss.android.ugc.aweme.shortvideo.infini.sticker;

import X.C423810Gcq;
import X.C731750SgM;
import X.C737430SpW;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "Infini二期后不在使用", replaceWith = @ReplaceWith(expression = "BaseSticker", imports = {}))
/* loaded from: classes10.dex */
public class InfiniBaseSticker implements Comparable<InfiniBaseSticker>, Parcelable {
    public static final C731750SgM CREATOR = new Parcelable.Creator<InfiniBaseSticker>() { // from class: X.0SgM
        @Override // android.os.Parcelable.Creator
        public final InfiniBaseSticker[] newArray(int i) {
            return new InfiniBaseSticker[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniBaseSticker createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfiniBaseSticker(parcel);
        }
    };

    @SuppressSaveToDraft
    public transient List<Object> bubbleItems;

    @SerializedName("config")
    public InfiniStickerUIConfig config;
    public final transient Matrix debugMatrix;
    public final transient Path debugPath;
    public final transient float[] dragPoint;

    @SerializedName("draw_height")
    public float drawHeight;

    @SerializedName("draw_width")
    public float drawWidth;

    @SuppressSaveToDraft
    public final transient boolean enablePin;

    @SuppressSaveToDraft
    public final transient boolean hasSafeArea;

    @SerializedName("layer")
    public int layer;

    @SerializedName("sticker_type")
    @Expose(deserialize = true, serialize = true)
    public int stickerType;

    @SerializedName("subLayer")
    public int subLayer;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getAnchorX() {
        return 0.5f;
    }

    public float getAnchorY() {
        return 0.5f;
    }

    public float getMaxScale() {
        return 11.0f;
    }

    public float getMinScale() {
        return 0.4f;
    }

    public float getRotation() {
        return 0.0f;
    }

    public float getScale() {
        return 1.0f;
    }

    public String getUuid() {
        return "";
    }

    public float getX() {
        return 0.5f;
    }

    public float getY() {
        return 0.5f;
    }

    public boolean isDynamicSticker() {
        return false;
    }

    public boolean renderByVe() {
        return false;
    }

    public void setIsDynamicSticker(boolean z) {
    }

    public void setRotation(float f) {
    }

    public void setScale(float f) {
    }

    public void setShouldShowBottomHint(boolean z) {
    }

    public boolean shouldShowBottomHint() {
        return false;
    }

    public boolean synthesizeIntoVe() {
        return true;
    }

    public final List<Object> getBubbleItems() {
        return this.bubbleItems;
    }

    public InfiniStickerUIConfig getConfig() {
        return this.config;
    }

    public final float getDrawHeight() {
        return this.drawHeight;
    }

    public final float getDrawWidth() {
        return this.drawWidth;
    }

    public boolean getEnablePin() {
        return this.enablePin;
    }

    public boolean getHasSafeArea() {
        return this.hasSafeArea;
    }

    public int getLayer() {
        return this.layer;
    }

    public final int getStickerType() {
        return this.stickerType;
    }

    public int getSubLayer() {
        return this.subLayer;
    }

    public int getType() {
        return this.stickerType;
    }

    public int getBubbleMargin() {
        return C423810Gcq.LIZ(8.0d);
    }

    public float getRotationInAndroidView() {
        return getRotation();
    }

    public final boolean getEnableRotate() {
        InfiniStickerUIConfig config = getConfig();
        if (config != null) {
            return config.LIZIZ();
        }
        return true;
    }

    public final boolean getEnabled() {
        InfiniStickerUIConfig config = getConfig();
        if (config != null) {
            return config.LIZJ();
        }
        return true;
    }

    public final int getRuntimeLayerWeight() {
        int layer = (getLayer() * 10000) + getSubLayer();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseSticker:getRuntimeLayerWeight] result: ");
        sb.append(layer);
        sb.append(", sticker: ");
        sb.append(this);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return layer;
    }

    public InfiniBaseSticker() {
        int iLIZLLL;
        this.config = new InfiniStickerUIConfig(0.0f, 0.0f, 1.0f, 0, 0, 0, true, true, true, true, true, true, true, true, null);
        InfiniStickerUIConfig config = getConfig();
        if (config != null) {
            iLIZLLL = config.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        this.layer = iLIZLLL;
        InfiniStickerUIConfig config2 = getConfig();
        this.subLayer = config2 != null ? config2.LJ() : 0;
        this.bubbleItems = CollectionsKt__CollectionsKt.emptyList();
        this.debugPath = new Path();
        this.debugMatrix = new Matrix();
        this.dragPoint = new float[10];
    }

    public void setConfig(InfiniStickerUIConfig infiniStickerUIConfig) {
        this.config = infiniStickerUIConfig;
    }

    public final void setDrawHeight(float f) {
        this.drawHeight = f;
    }

    public final void setDrawWidth(float f) {
        this.drawWidth = f;
    }

    public void setLayer(int i) {
        this.layer = i;
    }

    public final void setStickerType(int i) {
        this.stickerType = i;
    }

    public void setSubLayer(int i) {
        this.subLayer = i;
    }

    public final void setBubbleItems(List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bubbleItems = list;
    }

    public boolean isCanScale(float f) {
        float scale = getScale();
        float maxScale = getMaxScale();
        float minScale = getMinScale();
        if (f <= 1.0f) {
            if (scale <= minScale) {
                return false;
            }
            return true;
        }
        if (scale >= maxScale) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Comparable
    public int compareTo(InfiniBaseSticker other) {
        int layer;
        int layer2;
        Intrinsics.checkNotNullParameter(other, "other");
        if (getLayer() == other.getLayer()) {
            layer = getSubLayer();
            layer2 = other.getSubLayer();
        } else {
            layer = getLayer();
            layer2 = other.getLayer();
        }
        return layer - layer2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InfiniBaseSticker(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        InfiniStickerUIConfig infiniStickerUIConfig = (InfiniStickerUIConfig) parcel.readParcelable(InfiniStickerUIConfig.class.getClassLoader());
        setConfig(infiniStickerUIConfig == null ? new InfiniStickerUIConfig(0.0f, 0.0f, 1.0f, 0, 0, 0, true, true, true, true, true, true, true, true, null) : infiniStickerUIConfig);
        setLayer(parcel.readInt());
        setSubLayer(parcel.readInt());
        this.stickerType = parcel.readInt();
        this.drawWidth = parcel.readFloat();
        this.drawHeight = parcel.readFloat();
    }

    public Path getBoxPath(int i, int i2) {
        return new Path();
    }

    public RectF getCircumscribedRectF(int i, int i2) {
        return calculateCircumscribedRectF(this.drawWidth, this.drawHeight, i, i2, getRotationInAndroidView(), getX(), getY(), getAnchorX(), getAnchorY());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(getConfig(), i);
        parcel.writeInt(getLayer());
        parcel.writeInt(getSubLayer());
        parcel.writeInt(this.stickerType);
        parcel.writeFloat(this.drawWidth);
        parcel.writeFloat(this.drawHeight);
    }

    public Path getBoxPath(float[] widthHeight, int i, int i2) {
        Intrinsics.checkNotNullParameter(widthHeight, "widthHeight");
        return getBoxPath(i, i2);
    }

    public RectF getCircumscribedRectF(float[] boundingBox, int i, int i2) {
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        return getCircumscribedRectF(i, i2);
    }

    public Point getBubbleShowPoint(int i, int i2, int i3, int i4) {
        return new Point((int) (i + (getX() * i3)), (int) (i2 + (getY() * i4)));
    }

    public RectF calculateCircumscribedRectF(float f, float f2, int i, int i2, float f3, float f4, float f5, float f6, float f7) {
        System.currentTimeMillis();
        float[] fArr = this.dragPoint;
        float f8 = (-f) * f6;
        fArr[0] = f8;
        float f9 = (-f2) * f7;
        fArr[1] = f9;
        float f10 = 1;
        float f11 = f * (f10 - f6);
        fArr[2] = f11;
        fArr[3] = f9;
        fArr[4] = f8;
        float f12 = f2 * (f10 - f7);
        fArr[5] = f12;
        fArr[6] = f11;
        fArr[7] = f12;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        this.debugMatrix.reset();
        this.debugMatrix.postRotate(f3);
        this.debugMatrix.postTranslate(i * f4, i2 * f5);
        this.debugMatrix.mapPoints(this.dragPoint);
        RectF rectF = new RectF();
        float[] fArr2 = this.dragPoint;
        rectF.left = ComparisonsKt___ComparisonsJvmKt.minOf(fArr2[0], fArr2[2], fArr2[6], fArr2[4]);
        float[] fArr3 = this.dragPoint;
        rectF.right = ComparisonsKt___ComparisonsJvmKt.maxOf(fArr3[0], fArr3[2], fArr3[6], fArr3[4]);
        float[] fArr4 = this.dragPoint;
        rectF.top = ComparisonsKt___ComparisonsJvmKt.minOf(fArr4[1], fArr4[3], fArr4[7], fArr4[5]);
        float[] fArr5 = this.dragPoint;
        rectF.bottom = ComparisonsKt___ComparisonsJvmKt.maxOf(fArr5[1], fArr5[3], fArr5[7], fArr5[5]);
        System.currentTimeMillis();
        return rectF;
    }

    public Path calculateBoxPath(float f, float f2, int i, int i2, float f3, float f4, float f5, float f6, float f7, int i3) {
        System.currentTimeMillis();
        this.debugPath.reset();
        float[] fArr = this.dragPoint;
        float f8 = i3;
        float f9 = ((-f) * f6) - f8;
        fArr[0] = f9;
        float f10 = ((-f2) * f7) - f8;
        fArr[1] = f10;
        float f11 = 1;
        float f12 = (f * (f11 - f6)) + f8;
        fArr[2] = f12;
        fArr[3] = f10;
        fArr[4] = f9;
        float f13 = (f2 * (f11 - f7)) + f8;
        fArr[5] = f13;
        fArr[6] = f12;
        fArr[7] = f13;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        this.debugMatrix.reset();
        this.debugMatrix.postRotate(f3);
        this.debugMatrix.postTranslate(i * f4, i2 * f5);
        this.debugMatrix.mapPoints(this.dragPoint);
        this.debugPath.reset();
        Path path = this.debugPath;
        float[] fArr2 = this.dragPoint;
        path.moveTo(fArr2[0], fArr2[1]);
        Path path2 = this.debugPath;
        float[] fArr3 = this.dragPoint;
        path2.lineTo(fArr3[2], fArr3[3]);
        Path path3 = this.debugPath;
        float[] fArr4 = this.dragPoint;
        path3.lineTo(fArr4[6], fArr4[7]);
        Path path4 = this.debugPath;
        float[] fArr5 = this.dragPoint;
        path4.lineTo(fArr5[4], fArr5[5]);
        this.debugPath.close();
        System.currentTimeMillis();
        return new Path(this.debugPath);
    }

    public static /* synthetic */ RectF calculateCircumscribedRectF$default(InfiniBaseSticker infiniBaseSticker, float f, float f2, int i, int i2, float f3, float f4, float f5, float f6, float f7, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 128) != 0) {
                f6 = 0.5f;
            }
            if ((i3 & 256) != 0) {
                f7 = 0.5f;
            }
            return infiniBaseSticker.calculateCircumscribedRectF(f, f2, i, i2, f3, f4, f5, f6, f7);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: calculateCircumscribedRectF");
    }

    public static /* synthetic */ Path calculateBoxPath$default(InfiniBaseSticker infiniBaseSticker, float f, float f2, int i, int i2, float f3, float f4, float f5, float f6, float f7, int i3, int i4, Object obj) {
        if (obj == null) {
            if ((i4 & 128) != 0) {
                f6 = 0.5f;
            }
            if ((i4 & 256) != 0) {
                f7 = 0.5f;
            }
            if ((i4 & 512) != 0) {
                i3 = 0;
            }
            return infiniBaseSticker.calculateBoxPath(f, f2, i, i2, f3, f4, f5, f6, f7, i3);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: calculateBoxPath");
    }
}
