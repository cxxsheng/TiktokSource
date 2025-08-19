package com.bytedance.ies.security.lancet.lynx;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class BridgeInfo {
    public String id;
    public boolean isAsync;
    public String module;
    public String name;
    public String namespace;
    public JSONObject params;
    public JSONObject result;
    public Object returnValue;
    public String url;

    public final BridgeInfo copy(String id, String url, String str, String str2, JSONObject jSONObject, String namespace, JSONObject jSONObject2, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        return new BridgeInfo(id, url, str, str2, jSONObject, namespace, jSONObject2, obj, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BridgeInfo)) {
            return false;
        }
        BridgeInfo bridgeInfo = (BridgeInfo) obj;
        return Intrinsics.areEqual(this.id, bridgeInfo.id) && Intrinsics.areEqual(this.url, bridgeInfo.url) && Intrinsics.areEqual(this.name, bridgeInfo.name) && Intrinsics.areEqual(this.module, bridgeInfo.module) && Intrinsics.areEqual(this.params, bridgeInfo.params) && Intrinsics.areEqual(this.namespace, bridgeInfo.namespace) && Intrinsics.areEqual(this.result, bridgeInfo.result) && Intrinsics.areEqual(this.returnValue, bridgeInfo.returnValue) && this.isAsync == bridgeInfo.isAsync;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.url.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.module;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.params;
        int iHashCode4 = (((iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + this.namespace.hashCode()) * 31;
        JSONObject jSONObject2 = this.result;
        int iHashCode5 = (iHashCode4 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        Object obj = this.returnValue;
        return ((iHashCode5 + (obj != null ? obj.hashCode() : 0)) * 31) + (this.isAsync ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BridgeInfo(id=");
        sb.append(this.id);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", module=");
        sb.append(this.module);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(", namespace=");
        sb.append(this.namespace);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(", returnValue=");
        sb.append(this.returnValue);
        sb.append(", isAsync=");
        sb.append(this.isAsync);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getModule() {
        return this.module;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNamespace() {
        return this.namespace;
    }

    public final JSONObject getParams() {
        return this.params;
    }

    public final JSONObject getResult() {
        return this.result;
    }

    public final Object getReturnValue() {
        return this.returnValue;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean isAsync() {
        return this.isAsync;
    }

    public BridgeInfo() {
        this(UUID.randomUUID().toString(), "", null, null, null, "", null, null, true);
    }

    public final void setAsync(boolean z) {
        this.isAsync = z;
    }

    public final void setModule(String str) {
        this.module = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setParams(JSONObject jSONObject) {
        this.params = jSONObject;
    }

    public final void setResult(JSONObject jSONObject) {
        this.result = jSONObject;
    }

    public final void setReturnValue(Object obj) {
        this.returnValue = obj;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setNamespace(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.namespace = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public BridgeInfo(String id, String url, String str, String str2, JSONObject jSONObject, String namespace, JSONObject jSONObject2, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        this.id = id;
        this.url = url;
        this.name = str;
        this.module = str2;
        this.params = jSONObject;
        this.namespace = namespace;
        this.result = jSONObject2;
        this.returnValue = obj;
        this.isAsync = z;
    }
}
