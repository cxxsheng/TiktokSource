package kotlin.jvm.internal;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Arrays;
import kotlin.KotlinNullPointerException;
import kotlin.UninitializedPropertyAccessException;

/* loaded from: classes39.dex */
public class Intrinsics {

    /* loaded from: classes34.dex */
    public static class Kotlin {
    }

    public static int compare(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static int compare(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static void needClassReification() {
        throwUndefinedForReified();
    }

    public static void throwAssert() {
        AssertionError assertionError = new AssertionError();
        sanitizeStackTrace(assertionError);
        throw assertionError;
    }

    public static void throwIllegalArgument() {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
        sanitizeStackTrace(illegalArgumentException);
        throw illegalArgumentException;
    }

    public static void throwIllegalState() {
        IllegalStateException illegalStateException = new IllegalStateException();
        sanitizeStackTrace(illegalStateException);
        throw illegalStateException;
    }

    public static void throwJavaNpe() {
        NullPointerException nullPointerException = new NullPointerException();
        sanitizeStackTrace(nullPointerException);
        throw nullPointerException;
    }

    public static void throwNpe() {
        KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException();
        sanitizeStackTrace(kotlinNullPointerException);
        throw kotlinNullPointerException;
    }

    public static void throwUndefinedForReified() {
        throwUndefinedForReified("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static void needClassReification(String str) {
        throwUndefinedForReified(str);
    }

    public static void throwUndefinedForReified(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void checkNotNull(Object obj) {
        if (obj == null) {
            throwJavaNpe();
        }
    }

    public static <T extends Throwable> T sanitizeStackTrace(T t2) {
        sanitizeStackTrace(t2, Intrinsics.class.getName());
        return t2;
    }

    public static void throwParameterIsNullIAE(String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(createParameterIsNullExceptionMessage(str));
        sanitizeStackTrace(illegalArgumentException);
        throw illegalArgumentException;
    }

    public static void throwParameterIsNullNPE(String str) {
        NullPointerException nullPointerException = new NullPointerException(createParameterIsNullExceptionMessage(str));
        sanitizeStackTrace(nullPointerException);
        throw nullPointerException;
    }

    public static void throwUninitializedProperty(String str) {
        UninitializedPropertyAccessException uninitializedPropertyAccessException = new UninitializedPropertyAccessException(str);
        sanitizeStackTrace(uninitializedPropertyAccessException);
        throw uninitializedPropertyAccessException;
    }

    public static void throwAssert(String str) {
        AssertionError assertionError = new AssertionError(str);
        sanitizeStackTrace(assertionError);
        throw assertionError;
    }

    public static void throwIllegalArgument(String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        sanitizeStackTrace(illegalArgumentException);
        throw illegalArgumentException;
    }

    public static void throwIllegalState(String str) {
        IllegalStateException illegalStateException = new IllegalStateException(str);
        sanitizeStackTrace(illegalStateException);
        throw illegalStateException;
    }

    public static void throwJavaNpe(String str) {
        NullPointerException nullPointerException = new NullPointerException(str);
        sanitizeStackTrace(nullPointerException);
        throw nullPointerException;
    }

    public static void throwNpe(String str) {
        KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(str);
        sanitizeStackTrace(kotlinNullPointerException);
        throw kotlinNullPointerException;
    }

    public static void throwUninitializedPropertyAccessException(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lateinit property ");
        sb.append(str);
        sb.append(" has not been initialized");
        throwUninitializedProperty(StringBuilderCache.release(sb));
    }

    public static void checkHasClass(String str) throws ClassNotFoundException {
        String strReplace = str.replace('/', '.');
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strReplace);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Class ");
            sb.append(strReplace);
            sb.append(" is not found. Please update the Kotlin runtime to the latest version");
            ClassNotFoundException classNotFoundException = new ClassNotFoundException(StringBuilderCache.release(sb), e);
            sanitizeStackTrace(classNotFoundException);
            throw classNotFoundException;
        }
    }

    public static String createParameterIsNullExceptionMessage(String str) {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        String name = Intrinsics.class.getName();
        int i = 0;
        while (!stackTrace[i].getClassName().equals(name)) {
            i++;
        }
        while (stackTrace[i].getClassName().equals(name)) {
            i++;
        }
        StackTraceElement stackTraceElement = stackTrace[i];
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Parameter specified as non-null is null: method ");
        sb.append(className);
        sb.append(".");
        sb.append(methodName);
        sb.append(", parameter ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void checkNotNull(Object obj, String str) {
        if (obj == null) {
            throwJavaNpe(str);
        }
    }

    public static void checkNotNullParameter(Object obj, String str) {
        if (obj == null) {
            throwParameterIsNullNPE(str);
        }
    }

    public static void checkParameterIsNotNull(Object obj, String str) {
        if (obj == null) {
            throwParameterIsNullIAE(str);
        }
    }

    public static void reifiedOperationMarker(int i, String str) {
        throwUndefinedForReified();
    }

    public static boolean areEqual(Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 == null) {
                return true;
            }
            return false;
        }
        return obj.equals(obj2);
    }

    public static void checkFieldIsNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException(str);
        sanitizeStackTrace(illegalStateException);
        throw illegalStateException;
    }

    public static void checkReturnedValueIsNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException(str);
        sanitizeStackTrace(illegalStateException);
        throw illegalStateException;
    }

    public static String stringPlus(String str, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(obj);
        return StringBuilderCache.release(sb);
    }

    public static boolean areEqual(Double d, double d2) {
        if (d != null && d.doubleValue() == d2) {
            return true;
        }
        return false;
    }

    public static void checkExpressionValueIsNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" must not be null");
        IllegalStateException illegalStateException = new IllegalStateException(StringBuilderCache.release(sb));
        sanitizeStackTrace(illegalStateException);
        throw illegalStateException;
    }

    public static void checkNotNullExpressionValue(Object obj, String str) {
        if (obj != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" must not be null");
        NullPointerException nullPointerException = new NullPointerException(StringBuilderCache.release(sb));
        sanitizeStackTrace(nullPointerException);
        throw nullPointerException;
    }

    public static boolean areEqual(double d, Double d2) {
        if (d2 != null && d == d2.doubleValue()) {
            return true;
        }
        return false;
    }

    public static void checkHasClass(String str, String str2) throws ClassNotFoundException {
        String strReplace = str.replace('/', '.');
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strReplace);
        } catch (ClassNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Class ");
            sb.append(strReplace);
            sb.append(" is not found: this code requires the Kotlin runtime of version at least ");
            sb.append(str2);
            ClassNotFoundException classNotFoundException = new ClassNotFoundException(StringBuilderCache.release(sb), e);
            sanitizeStackTrace(classNotFoundException);
            throw classNotFoundException;
        }
    }

    public static <T extends Throwable> T sanitizeStackTrace(T t2, String str) {
        StackTraceElement[] stackTrace = t2.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        t2.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
        return t2;
    }

    public static boolean areEqual(Float f, float f2) {
        if (f != null && f.floatValue() == f2) {
            return true;
        }
        return false;
    }

    public static boolean areEqual(float f, Float f2) {
        if (f2 != null && f == f2.floatValue()) {
            return true;
        }
        return false;
    }

    public static boolean areEqual(Float f, Float f2) {
        if (f == null) {
            if (f2 == null) {
                return true;
            }
            return false;
        }
        if (f2 != null && f.floatValue() == f2.floatValue()) {
            return true;
        }
        return false;
    }

    public static boolean areEqual(Double d, Double d2) {
        if (d == null) {
            if (d2 == null) {
                return true;
            }
            return false;
        }
        if (d2 != null && d.doubleValue() == d2.doubleValue()) {
            return true;
        }
        return false;
    }

    public static void reifiedOperationMarker(int i, String str, String str2) {
        throwUndefinedForReified(str2);
    }

    public static void checkFieldIsNotNull(Object obj, String str, String str2) {
        if (obj != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Field specified as non-null is null: ");
        sb.append(str);
        sb.append(".");
        sb.append(str2);
        IllegalStateException illegalStateException = new IllegalStateException(StringBuilderCache.release(sb));
        sanitizeStackTrace(illegalStateException);
        throw illegalStateException;
    }

    public static void checkReturnedValueIsNotNull(Object obj, String str, String str2) {
        if (obj != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Method specified as non-null returned null: ");
        sb.append(str);
        sb.append(".");
        sb.append(str2);
        IllegalStateException illegalStateException = new IllegalStateException(StringBuilderCache.release(sb));
        sanitizeStackTrace(illegalStateException);
        throw illegalStateException;
    }
}
