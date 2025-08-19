package com.ss.android.ugc.aweme.ml.infra;

import X.C19975512z0;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class BlockTimeConfigItem implements Parcelable {
    public static final Parcelable.Creator<BlockTimeConfigItem> CREATOR = new C445510HSg(BlockTimeConfigItem.class);
    public JSONObject _extConfigJson;

    @SerializedName("end")
    public String end;
    public int endHour;
    public int endMin;

    @SerializedName("ext_config")
    public JsonObject extConfig;
    public boolean hasInit;
    public boolean initSuccess;

    @SerializedName("label")
    public String label;

    @SerializedName("start")
    public String start;
    public int startHour;
    public int startMin;

    @SerializedName("threshold")
    public Float threshold;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [android.os.Parcelable, org.json.JSONObject] */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.start);
        parcel.writeString(this.end);
        parcel.writeString(this.label);
        if (this.threshold == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.threshold.floatValue());
        }
        parcel.writeParcelable(this.extConfig, i);
        parcel.writeByte(this.hasInit ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.initSuccess ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.startHour);
        parcel.writeInt(this.startMin);
        parcel.writeInt(this.endHour);
        parcel.writeInt(this.endMin);
        parcel.writeParcelable(this._extConfigJson, i);
    }

    public BlockTimeConfigItem() {
    }

    public final String getEnd() {
        return this.end;
    }

    public final JsonObject getExtConfig() {
        return this.extConfig;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getStart() {
        return this.start;
    }

    public final Float getThreshold() {
        return this.threshold;
    }

    public String toString() {
        return super.toString();
    }

    public final JSONObject extConfigJson() {
        JsonObject jsonObject;
        if (this._extConfigJson == null && (jsonObject = this.extConfig) != null) {
            this._extConfigJson = FormatExtensionKtKt.toJSONObject(jsonObject);
        }
        return this._extConfigJson;
    }

    public final void setEnd(String str) {
        this.end = str;
    }

    public final void setExtConfig(JsonObject jsonObject) {
        this.extConfig = jsonObject;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setStart(String str) {
        this.start = str;
    }

    public final void setThreshold(Float f) {
        this.threshold = f;
    }

    public BlockTimeConfigItem(Parcel parcel) {
        Float fValueOf;
        boolean z;
        this.start = parcel.readString();
        this.end = parcel.readString();
        this.label = parcel.readString();
        if (parcel.readByte() == 0) {
            fValueOf = null;
        } else {
            fValueOf = Float.valueOf(parcel.readFloat());
        }
        this.threshold = fValueOf;
        this.extConfig = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasInit = z;
        this.initSuccess = parcel.readByte() != 0;
        this.startHour = parcel.readInt();
        this.startMin = parcel.readInt();
        this.endHour = parcel.readInt();
        this.endMin = parcel.readInt();
        this._extConfigJson = (JSONObject) parcel.readParcelable(JSONObject.class.getClassLoader());
    }

    public final boolean hit(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        if (!this.hasInit) {
            this.hasInit = true;
            String str = this.start;
            if (str != null && this.end != null) {
                try {
                    Calendar calendar = C19975512z0.LIZ;
                    Calendar calendar2 = C19975512z0.LIZ;
                    SimpleDateFormat simpleDateFormat = C19975512z0.LIZIZ;
                    calendar2.setTime(simpleDateFormat.parse(str));
                    this.startHour = calendar2.get(11);
                    this.startMin = calendar2.get(12);
                    calendar2.setTime(simpleDateFormat.parse(this.end));
                    this.endHour = calendar2.get(11);
                    int i5 = calendar2.get(12);
                    this.endMin = i5;
                    if (this.startHour == this.endHour && this.startMin == i5) {
                        z = false;
                    } else {
                        z = true;
                    }
                    this.initSuccess = z;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.inf1.blo11", "hit", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        if (!this.initSuccess || ((i <= (i3 = this.startHour) && (i != i3 || i2 < this.startMin)) || (i >= (i4 = this.endHour) && (i != i4 || i2 > this.endMin)))) {
            return false;
        }
        return true;
    }
}
