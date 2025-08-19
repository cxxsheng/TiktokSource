package com.tt.miniapp.jsbridge;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.unicorn.BufferPool;
import java.nio.ByteBuffer;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class DataBufferUtils {
    public static final DataBufferUtils INSTANCE = new DataBufferUtils();

    @JvmStatic
    public static final DataBuffer eventAndParamToByteArray(String event, JSONObject param) throws JSONException {
        ByteBuffer byteBufferAlloc;
        ByteBuffer byteBufferAllocateDirect;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(param, "param");
        try {
            byteBufferAlloc = BufferPool.alloc();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.j.dat32", "eandpartbytar", "java/lang/Throwable", ProfileManager.VERSION);
            byteBufferAlloc = null;
        }
        if (byteBufferAlloc != null) {
            byteBufferAllocateDirect = byteBufferAlloc;
        } else {
            try {
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(2048);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.j.dat32", "eandpartbytar", "org/json/JSONException", ProfileManager.VERSION);
                if (byteBufferAlloc != null) {
                    BufferPool.release(byteBufferAlloc);
                }
                BdpLogger.printStacktrace(e);
                throw e;
            }
        }
        ByteBuffer serializedData = V8Serializer.serialize(byteBufferAllocateDirect, param);
        Intrinsics.checkNotNullExpressionValue(serializedData, "serializedData");
        return new DataBuffer(event, param, serializedData, byteBufferAlloc);
    }
}
