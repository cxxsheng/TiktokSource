package com.bytedance.unisus.uniservice.env;

import com.bytedance.unisus.proto.Serializer;
import com.bytedance.unisus.proto.env.EnvParams;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public abstract class UnisusEnvService {
    private final native void nativeInitEnvService();

    public abstract String getBdpDeviceID();

    public abstract EnvParams loadEnvParams();

    public UnisusEnvService() {
        nativeInitEnvService();
    }

    public final ByteBuffer initEnvParams(ByteBuffer byteBuffer) {
        EnvParams envParamsLoadEnvParams = loadEnvParams();
        Serializer serializer = new Serializer(byteBuffer);
        envParamsLoadEnvParams._serialize(serializer);
        return serializer.crop();
    }
}
