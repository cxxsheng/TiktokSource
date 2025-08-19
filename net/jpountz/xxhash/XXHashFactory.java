package net.jpountz.xxhash;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintStream;
import java.util.Random;
import net.jpountz.util.Native;
import net.jpountz.util.Utils;
import net.jpountz.xxhash.StreamingXXHash32;
import net.jpountz.xxhash.StreamingXXHash64;

/* loaded from: classes48.dex */
public final class XXHashFactory {
    public static XXHashFactory JAVA_SAFE_INSTANCE;
    public static XXHashFactory JAVA_UNSAFE_INSTANCE;
    public static XXHashFactory NATIVE_INSTANCE;
    public final XXHash32 hash32;
    public final XXHash64 hash64;
    public final String impl;
    public final StreamingXXHash32.Factory streamingHash32Factory;
    public final StreamingXXHash64.Factory streamingHash64Factory;

    public XXHash32 hash32() {
        return this.hash32;
    }

    public XXHash64 hash64() {
        return this.hash64;
    }

    public static XXHashFactory fastestJavaInstance() {
        if (Utils.isUnalignedAccessAllowed()) {
            try {
                return unsafeInstance();
            } catch (Throwable unused) {
                return safeInstance();
            }
        }
        return safeInstance();
    }

    public static synchronized XXHashFactory nativeInstance() {
        if (NATIVE_INSTANCE == null) {
            NATIVE_INSTANCE = instance("JNI");
        }
        return NATIVE_INSTANCE;
    }

    public static synchronized XXHashFactory safeInstance() {
        if (JAVA_SAFE_INSTANCE == null) {
            JAVA_SAFE_INSTANCE = instance("JavaSafe");
        }
        return JAVA_SAFE_INSTANCE;
    }

    public static synchronized XXHashFactory unsafeInstance() {
        if (JAVA_UNSAFE_INSTANCE == null) {
            JAVA_UNSAFE_INSTANCE = instance("JavaUnsafe");
        }
        return JAVA_UNSAFE_INSTANCE;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XXHashFactory");
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(this.impl);
        return StringBuilderCache.release(sb);
    }

    public static XXHashFactory fastestInstance() {
        if (!Native.isLoaded() && Native.class.getClassLoader() != ClassLoader.getSystemClassLoader()) {
            return fastestJavaInstance();
        }
        try {
            return nativeInstance();
        } catch (Throwable unused) {
            return fastestJavaInstance();
        }
    }

    public StreamingXXHash32 newStreamingHash32(int i) {
        return this.streamingHash32Factory.newStreamingHash(i);
    }

    public StreamingXXHash64 newStreamingHash64(long j) {
        return this.streamingHash64Factory.newStreamingHash(j);
    }

    public static XXHashFactory instance(String str) {
        try {
            return new XXHashFactory(str);
        } catch (Exception e) {
            throw new AssertionError(e);
        }
    }

    public static <T> T classInstance(String str) {
        ClassLoader classLoader = XXHashFactory.class.getClassLoader();
        if (classLoader == null) {
            classLoader = ClassLoader.getSystemClassLoader();
        }
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, str).getField("INSTANCE").get(null);
    }

    public static void main(String[] strArr) {
        PrintStream printStream = System.out;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fastest instance is ");
        sb.append(fastestInstance());
        printStream.println(StringBuilderCache.release(sb));
        PrintStream printStream2 = System.out;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Fastest Java instance is ");
        sb2.append(fastestJavaInstance());
        printStream2.println(StringBuilderCache.release(sb2));
    }

    public XXHashFactory(String str) {
        this.impl = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("net.jpountz.xxhash.XXHash32");
        sb.append(str);
        XXHash32 xXHash32 = (XXHash32) classInstance(StringBuilderCache.release(sb));
        this.hash32 = xXHash32;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("net.jpountz.xxhash.StreamingXXHash32");
        sb2.append(str);
        sb2.append("$Factory");
        this.streamingHash32Factory = (StreamingXXHash32.Factory) classInstance(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("net.jpountz.xxhash.XXHash64");
        sb3.append(str);
        XXHash64 xXHash64 = (XXHash64) classInstance(StringBuilderCache.release(sb3));
        this.hash64 = xXHash64;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("net.jpountz.xxhash.StreamingXXHash64");
        sb4.append(str);
        sb4.append("$Factory");
        this.streamingHash64Factory = (StreamingXXHash64.Factory) classInstance(StringBuilderCache.release(sb4));
        byte[] bArr = new byte[100];
        Random random = new Random();
        random.nextBytes(bArr);
        int iNextInt = random.nextInt();
        int iHash = xXHash32.hash(bArr, 0, 100, iNextInt);
        StreamingXXHash32 streamingXXHash32NewStreamingHash32 = newStreamingHash32(iNextInt);
        streamingXXHash32NewStreamingHash32.update(bArr, 0, 100);
        int value = streamingXXHash32NewStreamingHash32.getValue();
        long j = iNextInt;
        long jHash = xXHash64.hash(bArr, 0, 100, j);
        StreamingXXHash64 streamingXXHash64NewStreamingHash64 = newStreamingHash64(j);
        streamingXXHash64NewStreamingHash64.update(bArr, 0, 100);
        long value2 = streamingXXHash64NewStreamingHash64.getValue();
        if (iHash == value) {
            if (jHash == value2) {
                return;
            } else {
                throw new AssertionError();
            }
        }
        throw new AssertionError();
    }
}
