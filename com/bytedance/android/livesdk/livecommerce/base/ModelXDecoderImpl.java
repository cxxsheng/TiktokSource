package com.bytedance.android.livesdk.livecommerce.base;

import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ModelXDecoderImpl<T> implements IProtoDecoder<T> {
    public final Constructor<T> constructor;

    public ModelXDecoderImpl(Constructor<T> constructor) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        this.constructor = constructor;
    }

    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public T decode(ProtoReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        return this.constructor.newInstance(reader);
    }
}
