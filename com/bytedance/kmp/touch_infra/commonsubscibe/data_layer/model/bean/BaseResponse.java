package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import X.C0EQC;
import X.C0EQD;
import kotlin.jvm.JvmStatic;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public class BaseResponse {
    public static final Companion Companion = new Companion();
    public final int LIZ;
    public final String LIZIZ;
    public final ServerTimeExtra LIZJ;

    public static final class Companion {
        public final KSerializer<BaseResponse> serializer() {
            return C0EQD.LIZ;
        }
    }

    public BaseResponse() {
    }

    @JvmStatic
    public static final /* synthetic */ void LIZ(BaseResponse baseResponse, CompositeEncoder compositeEncoder, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || baseResponse.LIZ != 0) {
            compositeEncoder.encodeIntElement(pluginGeneratedSerialDescriptor, 0, baseResponse.LIZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || baseResponse.LIZIZ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, StringSerializer.INSTANCE, baseResponse.LIZIZ);
        }
        if (compositeEncoder.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || baseResponse.LIZJ != null) {
            compositeEncoder.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, C0EQC.LIZ, baseResponse.LIZJ);
        }
    }

    public BaseResponse(int i, int i2, String str, ServerTimeExtra serverTimeExtra) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQD.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0;
        } else {
            this.LIZ = i2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = serverTimeExtra;
        }
    }
}
