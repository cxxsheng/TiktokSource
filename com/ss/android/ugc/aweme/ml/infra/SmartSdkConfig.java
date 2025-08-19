package com.ss.android.ugc.aweme.ml.infra;

import X.C19953412vR;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartSdkConfig implements Parcelable {
    public static final Parcelable.Creator<SmartSdkConfig> CREATOR = new C445510HSg(SmartSdkConfig.class);

    @SerializedName("empty_sdk")
    public Boolean emptySdk;

    @SerializedName("filter")
    public String filter;

    @SerializedName("mlsdk")
    public MlSdkConfig mlSdkConfig;

    @SerializedName("multiple")
    public JsonObject multiple;

    @SerializedName("pitaya")
    public PitayaConfig pitayaConfig;

    @SerializedName("pitaya_ml")
    public PitayaMlConfig pitayaMlConfig;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeParcelable(this.pitayaMlConfig, i);
        parcel.writeParcelable(this.pitayaConfig, i);
        parcel.writeParcelable(this.mlSdkConfig, i);
        if (this.emptySdk == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.emptySdk.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeString(this.filter);
        parcel.writeParcelable(this.multiple, i);
    }

    public SmartSdkConfig() {
    }

    public final Boolean getEmptySdk() {
        return this.emptySdk;
    }

    public final String getFilter() {
        return this.filter;
    }

    public final MlSdkConfig getMlSdkConfig() {
        return this.mlSdkConfig;
    }

    public final JsonObject getMultiple() {
        return this.multiple;
    }

    public final PitayaConfig getPitayaConfig() {
        return this.pitayaConfig;
    }

    public final PitayaMlConfig getPitayaMlConfig() {
        return this.pitayaMlConfig;
    }

    public String toString() {
        return super.toString();
    }

    public final ArrayList<Pair<String, SmartSdkConfig>> buildMultipleSmartSdkConfigs() {
        List<String> extraPackageUrlList;
        JsonElement jsonElement;
        Object objFromJson;
        List<String> extraPackageUrlList2;
        MlSdkConfig mlSdkConfig = this.mlSdkConfig;
        if (mlSdkConfig != null) {
            extraPackageUrlList = mlSdkConfig.getExtraPackageUrlList();
        } else {
            extraPackageUrlList = null;
        }
        if (extraPackageUrlList == null && this.multiple == null) {
            return null;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList<Pair<String, SmartSdkConfig>> arrayList2 = new ArrayList<>();
        MlSdkConfig mlSdkConfig2 = this.mlSdkConfig;
        if (mlSdkConfig2 != null && (extraPackageUrlList2 = mlSdkConfig2.getExtraPackageUrlList()) != null) {
            int size = extraPackageUrlList2.size();
            for (int i = 0; i < size; i++) {
                String str = extraPackageUrlList2.get(i);
                SmartSdkConfig smartSdkConfig = new SmartSdkConfig();
                MlSdkConfig mlSdkConfig3 = new MlSdkConfig();
                mlSdkConfig3.setPackageUrl(str);
                mlSdkConfig3.setOutType(mlSdkConfig2.getOutType());
                mlSdkConfig3.setWaitLoadModelMs(mlSdkConfig2.getWaitLoadModelMs());
                smartSdkConfig.mlSdkConfig = mlSdkConfig3;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ml_");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                map.put(strRelease, smartSdkConfig);
                arrayList.add(strRelease);
            }
        }
        JsonObject jsonObject = this.multiple;
        if (jsonObject != null) {
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    JsonElement value = entry.getValue();
                    if (value instanceof JsonObject) {
                        jsonElement = value;
                    } else {
                        jsonElement = null;
                    }
                    if (jsonElement != null) {
                        Gson gson = C19953412vR.LIZ;
                        Gson gson2 = C19953412vR.LIZ;
                        synchronized (gson2) {
                            objFromJson = gson2.fromJson(jsonElement, (Class<Object>) SmartSdkConfig.class);
                        }
                        if (objFromJson != null) {
                            map.put(key, objFromJson);
                            arrayList.add(key);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Object obj = map.get(next);
                if (obj != null) {
                    arrayList2.add(new Pair<>(next, obj));
                }
            }
        }
        return arrayList2;
    }

    public final void setEmptySdk(Boolean bool) {
        this.emptySdk = bool;
    }

    public final void setFilter(String str) {
        this.filter = str;
    }

    public final void setMlSdkConfig(MlSdkConfig mlSdkConfig) {
        this.mlSdkConfig = mlSdkConfig;
    }

    public final void setMultiple(JsonObject jsonObject) {
        this.multiple = jsonObject;
    }

    public final void setPitayaConfig(PitayaConfig pitayaConfig) {
        this.pitayaConfig = pitayaConfig;
    }

    public final void setPitayaMlConfig(PitayaMlConfig pitayaMlConfig) {
        this.pitayaMlConfig = pitayaMlConfig;
    }

    public SmartSdkConfig(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        this.pitayaMlConfig = (PitayaMlConfig) parcel.readParcelable(PitayaMlConfig.class.getClassLoader());
        this.pitayaConfig = (PitayaConfig) parcel.readParcelable(PitayaConfig.class.getClassLoader());
        this.mlSdkConfig = (MlSdkConfig) parcel.readParcelable(MlSdkConfig.class.getClassLoader());
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.emptySdk = boolValueOf;
        this.filter = parcel.readString();
        this.multiple = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
    }
}
