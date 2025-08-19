package com.ss.ugc.aweme.canvas;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.canvas.Canvas;
import com.ss.ugc.aweme.canvas.CanvasBackground;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.creation.base.Point;
import com.ss.ugc.aweme.creation.base.Segment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Canvas implements Parcelable, Serializable {
    public static final Parcelable.Creator<Canvas> CREATOR = new Parcelable.Creator<Canvas>() { // from class: X.0L7a
        @Override // android.os.Parcelable.Creator
        public final Canvas[] newArray(int i) {
            return new Canvas[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Canvas createFromParcel(Parcel parcel) {
            Float fValueOf;
            Float fValueOf2;
            Float fValueOf3;
            Float fValueOf4;
            Float fValueOf5;
            Float fValueOf6;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            boolean z = false;
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(Canvas.class.getClassLoader()));
            }
            CanvasBackground canvasBackground = (CanvasBackground) parcel.readParcelable(Canvas.class.getClassLoader());
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            GestureSupport gestureSupport = (GestureSupport) parcel.readParcelable(Canvas.class.getClassLoader());
            float f = parcel.readFloat();
            if (parcel.readInt() == 0) {
                fValueOf2 = null;
            } else {
                fValueOf2 = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() == 0) {
                fValueOf3 = null;
            } else {
                fValueOf3 = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() == 0) {
                fValueOf4 = null;
            } else {
                fValueOf4 = Float.valueOf(parcel.readFloat());
            }
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                fValueOf5 = null;
            } else {
                fValueOf5 = Float.valueOf(parcel.readFloat());
            }
            String string2 = parcel.readString();
            Point point = (Point) parcel.readParcelable(Canvas.class.getClassLoader());
            String string3 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                fValueOf6 = null;
            } else {
                fValueOf6 = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new Canvas(arrayList, canvasBackground, fValueOf, gestureSupport, f, fValueOf2, fValueOf3, fValueOf4, string, fValueOf5, string2, point, string3, arrayListCreateStringArrayList, fValueOf6, boolValueOf);
        }
    };

    @SerializedName("background")
    public CanvasBackground background;

    @SerializedName("border_color")
    public String borderColor;

    @SerializedName("border_size")
    public Float borderSize;

    @SerializedName("duration")
    public Float duration;

    @SerializedName("gesture_support")
    public GestureSupport gestureSupport;

    @SerializedName("group")
    public String group;

    @SerializedName("is_duration_change_with_music")
    public Boolean isDurationChangeWithMusic;

    @SerializedName("location")
    public Point location;

    @SerializedName("max_scale")
    public Float maxScale;

    @SerializedName("min_scale")
    public Float minScale;

    @SerializedName("remote_video_resource_id")
    public List<String> remoteVideoResourceId;

    @SerializedName("remote_video_scene")
    public String remoteVideoScene;

    @SerializedName("rotation")
    public float rotation;

    @SerializedName("scale")
    public Float scale;

    @SerializedName("segments")
    public List<Segment> segments;

    @SerializedName("subtitle_offset_y")
    public Float subtitleOffsetY;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<Segment> list = this.segments;
        dest.writeInt(list.size());
        Iterator<Segment> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeParcelable(this.background, i);
        Float f = this.duration;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        dest.writeParcelable(this.gestureSupport, i);
        dest.writeFloat(this.rotation);
        Float f2 = this.scale;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f2.floatValue());
        }
        Float f3 = this.minScale;
        if (f3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f3.floatValue());
        }
        Float f4 = this.maxScale;
        if (f4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f4.floatValue());
        }
        dest.writeString(this.borderColor);
        Float f5 = this.borderSize;
        if (f5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f5.floatValue());
        }
        dest.writeString(this.group);
        dest.writeParcelable(this.location, i);
        dest.writeString(this.remoteVideoScene);
        dest.writeStringList(this.remoteVideoResourceId);
        Float f6 = this.subtitleOffsetY;
        if (f6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f6.floatValue());
        }
        Boolean bool = this.isDurationChangeWithMusic;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final CanvasBackground getBackground() {
        return this.background;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final Float getBorderSize() {
        return this.borderSize;
    }

    public final Float getDuration() {
        return this.duration;
    }

    public final GestureSupport getGestureSupport() {
        return this.gestureSupport;
    }

    public final String getGroup() {
        return this.group;
    }

    public final Point getLocation() {
        return this.location;
    }

    public final Float getMaxScale() {
        return this.maxScale;
    }

    public final Float getMinScale() {
        return this.minScale;
    }

    public final List<String> getRemoteVideoResourceId() {
        return this.remoteVideoResourceId;
    }

    public final String getRemoteVideoScene() {
        return this.remoteVideoScene;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final Float getScale() {
        return this.scale;
    }

    public final List<Segment> getSegments() {
        return this.segments;
    }

    public final Float getSubtitleOffsetY() {
        return this.subtitleOffsetY;
    }

    public final Boolean isDurationChangeWithMusic() {
        return this.isDurationChangeWithMusic;
    }

    public Canvas() {
        this(new ArrayList(), null, null, null, 0.0f, null, null, null, null, null, "", null, null, new ArrayList(), null, null);
    }

    public final void setBackground(CanvasBackground canvasBackground) {
        this.background = canvasBackground;
    }

    public final void setBorderColor(String str) {
        this.borderColor = str;
    }

    public final void setBorderSize(Float f) {
        this.borderSize = f;
    }

    public final void setDuration(Float f) {
        this.duration = f;
    }

    public final void setDurationChangeWithMusic(Boolean bool) {
        this.isDurationChangeWithMusic = bool;
    }

    public final void setGestureSupport(GestureSupport gestureSupport) {
        this.gestureSupport = gestureSupport;
    }

    public final void setLocation(Point point) {
        this.location = point;
    }

    public final void setMaxScale(Float f) {
        this.maxScale = f;
    }

    public final void setMinScale(Float f) {
        this.minScale = f;
    }

    public final void setRemoteVideoScene(String str) {
        this.remoteVideoScene = str;
    }

    public final void setRotation(float f) {
        this.rotation = f;
    }

    public final void setScale(Float f) {
        this.scale = f;
    }

    public final void setSubtitleOffsetY(Float f) {
        this.subtitleOffsetY = f;
    }

    public final void setGroup(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.group = str;
    }

    public final void setRemoteVideoResourceId(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.remoteVideoResourceId = list;
    }

    public final void setSegments(List<Segment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.segments = list;
    }

    public Canvas(List<Segment> segments, CanvasBackground canvasBackground, Float f, GestureSupport gestureSupport, float f2, Float f3, Float f4, Float f5, String str, Float f6, String group, Point point, String str2, List<String> remoteVideoResourceId, Float f7, Boolean bool) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(remoteVideoResourceId, "remoteVideoResourceId");
        this.segments = segments;
        this.background = canvasBackground;
        this.duration = f;
        this.gestureSupport = gestureSupport;
        this.rotation = f2;
        this.scale = f3;
        this.minScale = f4;
        this.maxScale = f5;
        this.borderColor = str;
        this.borderSize = f6;
        this.group = group;
        this.location = point;
        this.remoteVideoScene = str2;
        this.remoteVideoResourceId = remoteVideoResourceId;
        this.subtitleOffsetY = f7;
        this.isDurationChangeWithMusic = bool;
    }
}
