package com.bytedance.unisus.bridge;

import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public interface UniBridge {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final Lazy methods$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(315));

        public final Method[] getMethods() {
            return (Method[]) methods$delegate.getValue();
        }
    }

    boolean access(String str);

    byte[] loadFile(String str);

    void loadFileAsync(String str, long j);

    void onSample(ByteBuffer byteBuffer);

    void publish(int i, String str, String str2);

    byte[] readFile(String str);
}
