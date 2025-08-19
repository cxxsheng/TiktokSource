package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EntranceInformation implements Serializable {

    @SerializedName("entrance_icon")
    public final ECUrlModel entranceIcon;

    @SerializedName("entrance_url")
    public final String entranceUrl;

    public final EntranceInformation copy(ECUrlModel eCUrlModel, String str) {
        return new EntranceInformation(eCUrlModel, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntranceInformation)) {
            return false;
        }
        EntranceInformation entranceInformation = (EntranceInformation) obj;
        return Intrinsics.areEqual(this.entranceIcon, entranceInformation.entranceIcon) && Intrinsics.areEqual(this.entranceUrl, entranceInformation.entranceUrl);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.entranceIcon;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.entranceUrl;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntranceInformation(entranceIcon=");
        sb.append(this.entranceIcon);
        sb.append(", entranceUrl=");
        sb.append(this.entranceUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getEntranceIcon() {
        return this.entranceIcon;
    }

    public final String getEntranceUrl() {
        return this.entranceUrl;
    }

    public EntranceInformation() {
        this(null, null);
    }

    public EntranceInformation(ECUrlModel eCUrlModel, String str) {
        this.entranceIcon = eCUrlModel;
        this.entranceUrl = str;
    }
}
