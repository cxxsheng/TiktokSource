package com.lynx.tasm;

import com.lynx.tasm.common.LepusBuffer;
import java.nio.ByteBuffer;

/* loaded from: classes26.dex */
public abstract class PlatformCallBack {
    public abstract void onSuccess(Object obj);

    private void onDataBack(ByteBuffer byteBuffer) {
        onSuccess(LepusBuffer.INSTANCE.decodeMessage(byteBuffer));
    }
}
