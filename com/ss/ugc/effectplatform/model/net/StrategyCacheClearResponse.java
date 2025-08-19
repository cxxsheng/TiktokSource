package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StrategyCacheClearResponse extends AbstractC2317351FgY<StrategyCacheClearModel> implements Serializable {
    public StrategyCacheClearModel data;
    public String message;
    public int status_code;

    public final StrategyCacheClearResponse copy(StrategyCacheClearModel strategyCacheClearModel, String str, int i) {
        return new StrategyCacheClearResponse(strategyCacheClearModel, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrategyCacheClearResponse)) {
            return false;
        }
        StrategyCacheClearResponse strategyCacheClearResponse = (StrategyCacheClearResponse) obj;
        return Intrinsics.areEqual(this.data, strategyCacheClearResponse.data) && Intrinsics.areEqual(this.message, strategyCacheClearResponse.message) && this.status_code == strategyCacheClearResponse.status_code;
    }

    public int hashCode() {
        StrategyCacheClearModel strategyCacheClearModel = this.data;
        int iHashCode = (strategyCacheClearModel == null ? 0 : strategyCacheClearModel.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyCacheClearResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final StrategyCacheClearModel getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public StrategyCacheClearModel getResponseData() {
        return this.data;
    }

    @Override // X.AbstractC2317351FgY
    public String getResponseMessage() {
        return this.message;
    }

    @Override // X.AbstractC2317351FgY
    public int getStatusCode() {
        return this.status_code;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public StrategyCacheClearResponse() {
        this(null, null, 0);
    }

    public final void setData(StrategyCacheClearModel strategyCacheClearModel) {
        this.data = strategyCacheClearModel;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public StrategyCacheClearResponse(StrategyCacheClearModel strategyCacheClearModel, String str, int i) {
        this.data = strategyCacheClearModel;
        this.message = str;
        this.status_code = i;
    }
}
