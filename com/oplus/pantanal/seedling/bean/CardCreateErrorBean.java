package com.oplus.pantanal.seedling.bean;

import android.util.ArrayMap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CardCreateErrorBean {
    public final String entranceName;
    public final int entranceType;
    public final int errorCode;
    public final String errorMsg;
    public final ArrayMap<String, Object> extras;
    public final String serviceId;
    public final long timestamp;

    public CardCreateErrorBean(long j, String str, int i, String str2, int i2, String str3, ArrayMap<String, Object> arrayMap) {
        this.timestamp = j;
        this.serviceId = str;
        this.entranceType = i;
        this.entranceName = str2;
        this.errorCode = i2;
        this.errorMsg = str3;
        this.extras = arrayMap;
    }

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.timestamp), this.serviceId, Integer.valueOf(this.entranceType), this.entranceName, Integer.valueOf(this.errorCode), this.errorMsg, this.extras};
    }

    public final CardCreateErrorBean copy(long j, String str, int i, String str2, int i2, String str3, ArrayMap<String, Object> arrayMap) {
        return new CardCreateErrorBean(j, str, i, str2, i2, str3, arrayMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CardCreateErrorBean) {
            return CheckNpe.checkEqual(((CardCreateErrorBean) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final String getEntranceName() {
        return this.entranceName;
    }

    public final int getEntranceType() {
        return this.entranceType;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final ArrayMap<String, Object> getExtras() {
        return this.extras;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CardCreateErrorBean:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }
}
