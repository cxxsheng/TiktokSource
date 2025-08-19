package com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CommonBridgeShareContext extends BaseBridgeShareContext<JSONObject> {
    public final AbsBridgeShareCallback<JSONObject> callback;
    public final String event;
    public final JSONObject params;
    public final BridgeType type;

    public final CommonBridgeShareContext copy(BridgeType type, String event, JSONObject params, AbsBridgeShareCallback<JSONObject> absBridgeShareCallback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        return new CommonBridgeShareContext(type, event, params, absBridgeShareCallback);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonBridgeShareContext)) {
            return false;
        }
        CommonBridgeShareContext commonBridgeShareContext = (CommonBridgeShareContext) obj;
        return this.type == commonBridgeShareContext.type && Intrinsics.areEqual(this.event, commonBridgeShareContext.event) && Intrinsics.areEqual(this.params, commonBridgeShareContext.params) && Intrinsics.areEqual(this.callback, commonBridgeShareContext.callback);
    }

    public int hashCode() {
        int iHashCode = ((((this.type.hashCode() * 31) + this.event.hashCode()) * 31) + this.params.hashCode()) * 31;
        AbsBridgeShareCallback<JSONObject> absBridgeShareCallback = this.callback;
        return iHashCode + (absBridgeShareCallback == null ? 0 : absBridgeShareCallback.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonBridgeShareContext(type=");
        sb.append(this.type);
        sb.append(", event=");
        sb.append(this.event);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(", callback=");
        sb.append(this.callback);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BaseBridgeShareContext
    public AbsBridgeShareCallback<JSONObject> getCallback() {
        return this.callback;
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BaseBridgeShareContext
    public String getEvent() {
        return this.event;
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BaseBridgeShareContext
    public JSONObject getParams() {
        return this.params;
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BaseBridgeShareContext
    public BridgeType getType() {
        return this.type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonBridgeShareContext(BridgeType type, String event, JSONObject params, AbsBridgeShareCallback<JSONObject> absBridgeShareCallback) {
        super(type, event, params, absBridgeShareCallback);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        this.type = type;
        this.event = event;
        this.params = params;
        this.callback = absBridgeShareCallback;
    }
}
