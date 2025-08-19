package com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BufferArrayBridgeShareContext extends BaseBridgeShareContext<ByteBuffer> {
    public final AbsBridgeShareCallback<ByteBuffer> callback;
    public final String event;
    public final ByteBuffer params;
    public final BridgeType type;

    public final BufferArrayBridgeShareContext copy(BridgeType type, String event, ByteBuffer params, AbsBridgeShareCallback<ByteBuffer> absBridgeShareCallback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        return new BufferArrayBridgeShareContext(type, event, params, absBridgeShareCallback);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BufferArrayBridgeShareContext)) {
            return false;
        }
        BufferArrayBridgeShareContext bufferArrayBridgeShareContext = (BufferArrayBridgeShareContext) obj;
        return this.type == bufferArrayBridgeShareContext.type && Intrinsics.areEqual(this.event, bufferArrayBridgeShareContext.event) && Intrinsics.areEqual(this.params, bufferArrayBridgeShareContext.params) && Intrinsics.areEqual(this.callback, bufferArrayBridgeShareContext.callback);
    }

    public int hashCode() {
        int iHashCode = ((((this.type.hashCode() * 31) + this.event.hashCode()) * 31) + this.params.hashCode()) * 31;
        AbsBridgeShareCallback<ByteBuffer> absBridgeShareCallback = this.callback;
        return iHashCode + (absBridgeShareCallback == null ? 0 : absBridgeShareCallback.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BufferArrayBridgeShareContext(type=");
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
    public AbsBridgeShareCallback<ByteBuffer> getCallback() {
        return this.callback;
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BaseBridgeShareContext
    public String getEvent() {
        return this.event;
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BaseBridgeShareContext
    public ByteBuffer getParams() {
        return this.params;
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BaseBridgeShareContext
    public BridgeType getType() {
        return this.type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BufferArrayBridgeShareContext(BridgeType type, String event, ByteBuffer params, AbsBridgeShareCallback<ByteBuffer> absBridgeShareCallback) {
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
