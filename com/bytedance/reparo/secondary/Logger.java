package com.bytedance.reparo.secondary;

import X.C2272181Dpt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes46.dex */
public final class Logger {
    public static final C2272181Dpt LIZ = new C2272181Dpt();
    public static final HashSet<String> LIZIZ = new HashSet<>();

    public static void LIZJ() {
        LIZ.getClass();
    }

    public static class CollideMethodException extends RuntimeException {
        public String mCollideMethod;

        public CollideMethodException refillStack() {
            try {
                int iIndexOf = this.mCollideMethod.indexOf(40);
                String str = this.mCollideMethod;
                String strSubstring = str.substring(str.indexOf(32) + 1, this.mCollideMethod.lastIndexOf(".", iIndexOf));
                String str2 = this.mCollideMethod;
                setStackTrace(new StackTraceElement[]{new StackTraceElement(strSubstring, str2.substring(str2.lastIndexOf(".", iIndexOf) + 1, iIndexOf), "SourceFile", 1)});
                return this;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.reparo.secondary.Logger$CollideMethodException", "refillStack", "java/lang/Throwable", ProfileManager.VERSION);
                return this;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public CollideMethodException(String str, String str2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on ");
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            super(StringBuilderCache.release(sb));
            this.mCollideMethod = str2;
        }
    }

    /* loaded from: classes3.dex */
    public static class SymbolNotFoundException extends RuntimeException {
        /* JADX WARN: Illegal instructions before constructor call */
        public SymbolNotFoundException(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NotFoundSymbol ");
            sb.append(str);
            super(StringBuilderCache.release(sb));
            setStackTrace(new StackTraceElement[]{new StackTraceElement("SymbolNotFoundException", str, "SourceFile", 1)});
        }
    }

    public static void LIZLLL(Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        int i = 0;
        int i2 = 0;
        while (true) {
            HashSet<String> hashSet = LIZIZ;
            if (i >= hashSet.size() || i >= stackTrace.length) {
                break;
            }
            if (!hashSet.contains(stackTrace[i].getClassName())) {
                i2 = i;
            }
            i++;
        }
        th.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i2, stackTrace.length));
    }

    public static void LIZ(String str, String str2) {
        try {
            LIZ.e(str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.reparo.secondary.Logger", "e", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(String str, String str2, Throwable th) {
        try {
            LIZ.e(str2, th);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.reparo.secondary.Logger", "e", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
