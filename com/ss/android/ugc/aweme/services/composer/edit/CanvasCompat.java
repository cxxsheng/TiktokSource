package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import com.ss.ugc.aweme.canvas.Canvas;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class CanvasCompat extends Canvas {
    public static final Parcelable.Creator<CanvasCompat> CREATOR = new Creator();
    public InteractInfo interactInfo;
    public Pair<Float, Float> leftTopPoint;
    public CanvasNewStyleConfig newStyleConfig;
    public CanvasNewStyleInputParam newStyleInputParam;
    public Pair<Float, Float> rightBottomPoint;
    public Pair<Integer, Integer> size;
    public int type;

    public static final class Creator implements Parcelable.Creator<CanvasCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CanvasCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CanvasCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CanvasCompat[] newArray(int i) {
            return new CanvasCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.canvas.Canvas, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final InteractInfo getInteractInfo() {
        return this.interactInfo;
    }

    public final Pair<Float, Float> getLeftTopPoint() {
        return this.leftTopPoint;
    }

    public final CanvasNewStyleConfig getNewStyleConfig() {
        return this.newStyleConfig;
    }

    public final CanvasNewStyleInputParam getNewStyleInputParam() {
        return this.newStyleInputParam;
    }

    public final Pair<Float, Float> getRightBottomPoint() {
        return this.rightBottomPoint;
    }

    public final Pair<Integer, Integer> getSize() {
        return this.size;
    }

    public final int getType() {
        return this.type;
    }

    public CanvasCompat() {
        super(new ArrayList(), null, null, null, 0.0f, null, null, null, null, null, "", null, null, new ArrayList(), null, null);
        this.size = TuplesKt.to(-2, -2);
        Float fValueOf = Float.valueOf(-2.0f);
        this.leftTopPoint = TuplesKt.to(fValueOf, fValueOf);
        this.rightBottomPoint = TuplesKt.to(fValueOf, fValueOf);
    }

    public final void setInteractInfo(InteractInfo interactInfo) {
        this.interactInfo = interactInfo;
    }

    public final void setNewStyleConfig(CanvasNewStyleConfig canvasNewStyleConfig) {
        this.newStyleConfig = canvasNewStyleConfig;
    }

    public final void setNewStyleInputParam(CanvasNewStyleInputParam canvasNewStyleInputParam) {
        this.newStyleInputParam = canvasNewStyleInputParam;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setLeftTopPoint(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.leftTopPoint = pair;
    }

    public final void setRightBottomPoint(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.rightBottomPoint = pair;
    }

    public final void setSize(Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.size = pair;
    }
}
