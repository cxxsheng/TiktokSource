package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class FeaturePitayaTypeConfig extends FeatureTypeConfig {
    public static final Parcelable.Creator<FeaturePitayaTypeConfig> CREATOR = new C445510HSg(FeaturePitayaTypeConfig.class);
    public JSONObject _cloudConfig;
    public JSONObject _kvStoreConfig;
    public JSONObject _otherConfig;
    public JSONObject _schemaConfig;

    @SerializedName("cloud")
    public JsonObject cloud;

    @SerializedName("kv_store")
    public JsonObject kvStore;

    @SerializedName("other")
    public JsonObject other;

    @SerializedName("schema")
    public JsonObject schema;

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.Parcelable, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.os.Parcelable, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.Parcelable, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.os.Parcelable, org.json.JSONObject] */
    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.schema, i);
        parcel.writeParcelable(this.kvStore, i);
        parcel.writeParcelable(this.cloud, i);
        parcel.writeParcelable(this.other, i);
        parcel.writeParcelable(this._otherConfig, i);
        parcel.writeParcelable(this._schemaConfig, i);
        parcel.writeParcelable(this._kvStoreConfig, i);
        parcel.writeParcelable(this._cloudConfig, i);
    }

    public FeaturePitayaTypeConfig() {
    }

    public final JsonObject getCloud() {
        return this.cloud;
    }

    public final JsonObject getKvStore() {
        return this.kvStore;
    }

    public final JsonObject getOther() {
        return this.other;
    }

    public final JsonObject getSchema() {
        return this.schema;
    }

    public final JSONObject cloudConfig() {
        JsonObject jsonObject;
        if (this._cloudConfig == null && (jsonObject = this.cloud) != null) {
            this._cloudConfig = FormatExtensionKtKt.toJSONObject(jsonObject);
        }
        return this._cloudConfig;
    }

    public final JSONObject kvStoreConfig() {
        JsonObject jsonObject;
        if (this._kvStoreConfig == null && (jsonObject = this.kvStore) != null) {
            this._kvStoreConfig = FormatExtensionKtKt.toJSONObject(jsonObject);
        }
        return this._kvStoreConfig;
    }

    public final JSONObject otherConfig() {
        JsonObject jsonObject;
        if (this._otherConfig == null && (jsonObject = this.other) != null) {
            this._otherConfig = FormatExtensionKtKt.toJSONObject(jsonObject);
        }
        return this._otherConfig;
    }

    public final JSONObject schemaConfig() {
        JsonObject jsonObject;
        if (this._schemaConfig == null && (jsonObject = this.schema) != null) {
            this._schemaConfig = FormatExtensionKtKt.toJSONObject(jsonObject);
        }
        return this._schemaConfig;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaType{super=");
        sb.append(super.toString());
        sb.append(", other=");
        sb.append(this.other);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", kvStore=");
        sb.append(this.kvStore);
        sb.append(", cloud=");
        sb.append(this.cloud);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setCloud(JsonObject jsonObject) {
        this.cloud = jsonObject;
    }

    public final void setKvStore(JsonObject jsonObject) {
        this.kvStore = jsonObject;
    }

    public final void setOther(JsonObject jsonObject) {
        this.other = jsonObject;
    }

    public final void setSchema(JsonObject jsonObject) {
        this.schema = jsonObject;
    }

    public FeaturePitayaTypeConfig(Parcel parcel) {
        super(parcel);
        this.schema = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
        this.kvStore = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
        this.cloud = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
        this.other = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
        this._otherConfig = (JSONObject) parcel.readParcelable(JSONObject.class.getClassLoader());
        this._schemaConfig = (JSONObject) parcel.readParcelable(JSONObject.class.getClassLoader());
        this._kvStoreConfig = (JSONObject) parcel.readParcelable(JSONObject.class.getClassLoader());
        this._cloudConfig = (JSONObject) parcel.readParcelable(JSONObject.class.getClassLoader());
    }
}
