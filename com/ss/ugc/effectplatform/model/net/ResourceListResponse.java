package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.ResourceListModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ResourceListResponse extends AbstractC2317351FgY<ResourceListModel> implements Serializable {
    public ResourceListModel data;
    public String message;
    public int status_code;

    public final ResourceListResponse copy(ResourceListModel resourceListModel, String str, int i) {
        return new ResourceListResponse(resourceListModel, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceListResponse)) {
            return false;
        }
        ResourceListResponse resourceListResponse = (ResourceListResponse) obj;
        return Intrinsics.areEqual(this.data, resourceListResponse.data) && Intrinsics.areEqual(this.message, resourceListResponse.message) && this.status_code == resourceListResponse.status_code;
    }

    public int hashCode() {
        ResourceListModel resourceListModel = this.data;
        int iHashCode = (resourceListModel == null ? 0 : resourceListModel.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceListResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public ResourceListModel getResponseData() {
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

    public ResourceListResponse() {
        this(null, null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        ResourceListModel resourceListModel = this.data;
        if (resourceListModel == null || resourceListModel.getResource_list() == null) {
            return false;
        }
        return true;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public ResourceListResponse(ResourceListModel resourceListModel, String str, int i) {
        this.data = resourceListModel;
        this.message = str;
        this.status_code = i;
    }
}
