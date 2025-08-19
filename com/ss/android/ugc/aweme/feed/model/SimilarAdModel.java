package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SimilarAdModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<SimilarAdModel> CREATOR = new C445510HSg(SimilarAdModel.class);

    @SerializedName("code")
    public final Integer code;

    @SerializedName("data")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String data;

    @SerializedName("msg")
    public final String message;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.data);
        if (this.code == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.code.intValue());
        }
        parcel.writeString(this.message);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public SimilarAdModel() {
        this(null, null, null);
    }

    public String toString() {
        String str = this.data;
        if (str == null) {
            return "empty data";
        }
        return str;
    }

    public final int getSimilarAdCount() {
        JSONArray jSONArrayOptJSONArray = getMaterials().optJSONArray("Materials");
        if (jSONArrayOptJSONArray != null) {
            return jSONArrayOptJSONArray.length();
        }
        return 0;
    }

    public final JSONObject getMaterials() {
        Object objCreateFailure;
        try {
            String str = this.data;
            if (str == null) {
                str = "{}";
            }
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.sim19", "gmat5", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    public SimilarAdModel(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null);
        this.data = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.code = numValueOf;
        this.message = parcel.readString();
    }

    public final boolean isValid(int i) {
        int length;
        String str = this.data;
        if (str == null || Intrinsics.areEqual(str, "{}")) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray = getMaterials().optJSONArray("Materials");
        if (jSONArrayOptJSONArray != null) {
            length = jSONArrayOptJSONArray.length();
        } else {
            length = 0;
        }
        if (length < i) {
            return false;
        }
        return true;
    }

    public final List<Pair<String, String>> getPreloadInfo(int i) {
        Object objCreateFailure;
        Object objCreateFailure2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        String string;
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject3;
        JSONArray jSONArrayOptJSONArray2 = getMaterials().optJSONArray("Materials");
        if (jSONArrayOptJSONArray2 == null) {
            return null;
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i + 1, jSONArrayOptJSONArray2.length());
        ArrayList arrayList = new ArrayList();
        for (int i2 = 1; i2 < iCoerceAtMost; i2++) {
            try {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i2);
                if (jSONObjectOptJSONObject4 == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject4.optJSONObject("Material")) == null || (strOptString2 = jSONObjectOptJSONObject3.optString("Data")) == null) {
                    strOptString2 = "";
                }
                objCreateFailure = new JSONObject(strOptString2).optString("mario_info");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.sim19", "gprei", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null) {
                try {
                    objCreateFailure2 = new JSONObject(str);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.mo.sim19", "gprei", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                JSONObject jSONObject = (JSONObject) objCreateFailure2;
                if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(UGCMonitor.TYPE_VIDEO)) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("play_addr")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("url_list")) != null && (string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, 0)) != null && (strOptString = jSONObjectOptJSONObject2.optString("url_key")) != null) {
                    arrayList.add(new Pair(strOptString, string));
                }
            }
        }
        return arrayList;
    }

    public SimilarAdModel(String str, Integer num, String str2) {
        this.data = str;
        this.code = num;
        this.message = str2;
    }
}
