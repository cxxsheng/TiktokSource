package com.bytedance.minigame.merge.appbase.cpapi.impl.intercept;

import X.C0JRO;
import X.C484670Iso;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BaseBridgeShareContext;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareContextService;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareResult;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeType;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BufferArrayBridgeShareContext;
import com.tt.miniapp.jsbridge.V8Serializer;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BufferArrayBridgeShareRuntimeProvider extends BaseBridgeShareRuntimeProvider<ByteBuffer, BufferArrayBridgeShareContext> {
    public final BufferArrayBridgeShareRuntimeProvider$bufferRuntime$1 bufferRuntime;

    public static final class ByteBufferParam implements Callable<JSONObject> {
        public ByteBuffer buffer;

        public final ByteBuffer getBuffer() {
            return this.buffer;
        }

        @Override // java.util.concurrent.Callable
        public synchronized JSONObject call() {
            Object objDeserialize;
            ByteBuffer byteBuffer = this.buffer;
            this.buffer = null;
            objDeserialize = V8Serializer.deserialize(byteBuffer);
            Intrinsics.checkNotNull(objDeserialize, "null cannot be cast to non-null type org.json.JSONObject");
            return (JSONObject) objDeserialize;
        }

        public final synchronized void copyBuffer() {
            ByteBuffer byteBuffer = this.buffer;
            if (byteBuffer == null) {
                return;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.capacity());
            byteBufferAllocate.put(byteBuffer);
            this.buffer = byteBufferAllocate;
        }

        public final void setBuffer(ByteBuffer byteBuffer) {
            this.buffer = byteBuffer;
        }

        public ByteBufferParam(ByteBuffer byteBuffer) {
            this.buffer = byteBuffer;
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.IBridgeShareRuntimeProvider
    public BaseBridgeShareRuntime<ByteBuffer, BufferArrayBridgeShareContext> createBridgeShareRuntime() {
        return this.bufferRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.BufferArrayBridgeShareRuntimeProvider$bufferRuntime$1] */
    public BufferArrayBridgeShareRuntimeProvider(final C484670Iso appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.bufferRuntime = new BaseBridgeShareRuntime<ByteBuffer, BufferArrayBridgeShareContext>(this) { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.BufferArrayBridgeShareRuntimeProvider$bufferRuntime$1
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
            public String getType() {
                return "CP_API";
            }

            @Override // com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.BaseBridgeShareRuntime
            public void handle(ApiInvokeInfo apiInvokeInfo) {
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                ((BridgeShareContextService) this.$appContext.getService(BridgeShareContextService.class)).nativeCallJs(BridgeType.API_BUFFER_ARRAY, apiInvokeInfo.getApiName(), apiInvokeInfo.getJsonParams().toJson());
            }

            {
                super(this.$appContext, this);
            }
        };
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.IBridgeShareRuntimeProvider
    public /* bridge */ /* synthetic */ ApiInvokeInfo createBridgeInvokeInfo(BaseBridgeShareContext baseBridgeShareContext, BridgeShareResult bridgeShareResult) {
        return createBridgeInvokeInfo((BufferArrayBridgeShareContext) baseBridgeShareContext, (BridgeShareResult<ByteBuffer>) bridgeShareResult);
    }

    public ApiInvokeInfo createBridgeInvokeInfo(BufferArrayBridgeShareContext context, BridgeShareResult<ByteBuffer> bridgeShareResult) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        C0JRO c0jro = new C0JRO(new ByteBufferParam(context.getParams()));
        c0jro.LIZIZ("__bridge_type__", context.getType());
        ApiInvokeInfo.Builder builderCreate = ApiInvokeInfo.Builder.Companion.create(this.bufferRuntime, context.getEvent(), c0jro);
        builderCreate.asyncApiConfig(getAsyncApiHandleExecutor(), createAsyncApiCallbackExecutor(bridgeShareResult));
        return builderCreate.build();
    }
}
