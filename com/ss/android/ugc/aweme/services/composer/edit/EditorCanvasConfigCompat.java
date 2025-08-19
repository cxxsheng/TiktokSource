package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import com.ss.ugc.aweme.EditorCanvasConfig;
import com.ss.ugc.aweme.EditorCanvasType;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditorCanvasConfigCompat extends EditorCanvasConfig {
    public static final Parcelable.Creator<EditorCanvasConfigCompat> CREATOR = new Creator();
    public String apiDownloadUrl;
    public String backgroundFilePath;
    public CanvasNewStyleConfig canvasNewStyleConfig;
    public CanvasNewStyleInputParam canvasNewStyleInputParam;

    @SerializedName("canvas_size")
    public Pair<Integer, Integer> canvasSize;

    @SerializedName("duration")
    public Integer duration;

    @SerializedName("gesture_support")
    public GestureSupport gestureSupport;
    public boolean isDurationChangeWithMusic;
    public Pair<Float, Float> leftTopPoint;
    public List<String> remoteVideoResourceId;
    public String remoteVideoScene;
    public Pair<Float, Float> rightBottomPoint;

    public static final class Creator implements Parcelable.Creator<EditorCanvasConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorCanvasConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditorCanvasConfigCompat(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), (Pair) parcel.readSerializable(), (CanvasNewStyleConfig) parcel.readSerializable(), (CanvasNewStyleInputParam) parcel.readSerializable(), (Pair) parcel.readSerializable(), (Pair) parcel.readSerializable(), parcel.readInt() != 0, parcel.readString(), (GestureSupport) parcel.readParcelable(EditorCanvasConfigCompat.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorCanvasConfigCompat[] newArray(int i) {
            return new EditorCanvasConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.EditorCanvasConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.duration;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeSerializable(this.canvasSize);
        dest.writeSerializable(this.canvasNewStyleConfig);
        dest.writeSerializable(this.canvasNewStyleInputParam);
        dest.writeSerializable(this.leftTopPoint);
        dest.writeSerializable(this.rightBottomPoint);
        dest.writeInt(this.isDurationChangeWithMusic ? 1 : 0);
        dest.writeString(this.backgroundFilePath);
        dest.writeParcelable(this.gestureSupport, i);
        dest.writeString(this.remoteVideoScene);
        dest.writeString(this.apiDownloadUrl);
        dest.writeStringList(this.remoteVideoResourceId);
    }

    public final String getApiDownloadUrl() {
        return this.apiDownloadUrl;
    }

    public final String getBackgroundFilePath() {
        return this.backgroundFilePath;
    }

    public final CanvasNewStyleConfig getCanvasNewStyleConfig() {
        return this.canvasNewStyleConfig;
    }

    public final CanvasNewStyleInputParam getCanvasNewStyleInputParam() {
        return this.canvasNewStyleInputParam;
    }

    public final Pair<Integer, Integer> getCanvasSize() {
        return this.canvasSize;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final GestureSupport getGestureSupport() {
        return this.gestureSupport;
    }

    public final Pair<Float, Float> getLeftTopPoint() {
        return this.leftTopPoint;
    }

    public final List<String> getRemoteVideoResourceId() {
        return this.remoteVideoResourceId;
    }

    public final String getRemoteVideoScene() {
        return this.remoteVideoScene;
    }

    public final Pair<Float, Float> getRightBottomPoint() {
        return this.rightBottomPoint;
    }

    public final boolean isDurationChangeWithMusic() {
        return this.isDurationChangeWithMusic;
    }

    public EditorCanvasConfigCompat() {
        this(null, null, null, null, TuplesKt.to(Float.valueOf(-2.0f), Float.valueOf(-2.0f)), TuplesKt.to(Float.valueOf(-2.0f), Float.valueOf(-2.0f)), false, null, null, null, null, null);
    }

    public final void setApiDownloadUrl(String str) {
        this.apiDownloadUrl = str;
    }

    public final void setBackgroundFilePath(String str) {
        this.backgroundFilePath = str;
    }

    public final void setCanvasNewStyleConfig(CanvasNewStyleConfig canvasNewStyleConfig) {
        this.canvasNewStyleConfig = canvasNewStyleConfig;
    }

    public final void setCanvasNewStyleInputParam(CanvasNewStyleInputParam canvasNewStyleInputParam) {
        this.canvasNewStyleInputParam = canvasNewStyleInputParam;
    }

    public final void setCanvasSize(Pair<Integer, Integer> pair) {
        this.canvasSize = pair;
    }

    public final void setDuration(Integer num) {
        this.duration = num;
    }

    public final void setDurationChangeWithMusic(boolean z) {
        this.isDurationChangeWithMusic = z;
    }

    public final void setGestureSupport(GestureSupport gestureSupport) {
        this.gestureSupport = gestureSupport;
    }

    public final void setRemoteVideoResourceId(List<String> list) {
        this.remoteVideoResourceId = list;
    }

    public final void setRemoteVideoScene(String str) {
        this.remoteVideoScene = str;
    }

    public final void setLeftTopPoint(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.leftTopPoint = pair;
    }

    public final void setRightBottomPoint(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.rightBottomPoint = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorCanvasConfigCompat(Integer num, Pair<Integer, Integer> pair, CanvasNewStyleConfig canvasNewStyleConfig, CanvasNewStyleInputParam canvasNewStyleInputParam, Pair<Float, Float> leftTopPoint, Pair<Float, Float> rightBottomPoint, boolean z, String str, GestureSupport gestureSupport, String str2, String str3, List<String> list) {
        super(EditorCanvasType.EDITOR_CANVAS_TYPE_PURE_COLOR, null, null, null, null, null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(leftTopPoint, "leftTopPoint");
        Intrinsics.checkNotNullParameter(rightBottomPoint, "rightBottomPoint");
        this.duration = num;
        this.canvasSize = pair;
        this.canvasNewStyleConfig = canvasNewStyleConfig;
        this.canvasNewStyleInputParam = canvasNewStyleInputParam;
        this.leftTopPoint = leftTopPoint;
        this.rightBottomPoint = rightBottomPoint;
        this.isDurationChangeWithMusic = z;
        this.backgroundFilePath = str;
        this.gestureSupport = gestureSupport;
        this.remoteVideoScene = str2;
        this.apiDownloadUrl = str3;
        this.remoteVideoResourceId = list;
    }
}
