package com.bytedance.locallife.dito.common.request;

import X.C1293570jeq;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.InputStream;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public interface ChunkHandler {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ChunkHandler> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(215));
    }

    C1293570jeq LIZ(TypedInput typedInput);

    DitoChunkData LIZIZ(int i, InputStream inputStream, String str, Map map);
}
