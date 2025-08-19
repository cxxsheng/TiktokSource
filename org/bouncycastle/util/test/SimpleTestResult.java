package org.bouncycastle.util.test;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.util.Strings;

/* loaded from: classes41.dex */
public class SimpleTestResult implements TestResult {
    public static final String SEPARATOR = Strings.lineSeparator();
    public Throwable exception;
    public String message;
    public boolean success;

    public SimpleTestResult(boolean z, String str) {
        this.success = z;
        this.message = str;
    }

    public SimpleTestResult(boolean z, String str, Throwable th) {
        this.success = z;
        this.message = str;
        this.exception = th;
    }

    public static TestResult failed(Test test, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(test.getName());
        sb.append(": ");
        sb.append(str);
        return new SimpleTestResult(false, StringBuilderCache.release(sb));
    }

    public static TestResult failed(Test test, String str, Object obj, Object obj2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        String str2 = SEPARATOR;
        sb.append(str2);
        sb.append("Expected: ");
        sb.append(obj);
        sb.append(str2);
        sb.append("Found   : ");
        sb.append(obj2);
        return failed(test, StringBuilderCache.release(sb));
    }

    public static TestResult failed(Test test, String str, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(test.getName());
        sb.append(": ");
        sb.append(str);
        return new SimpleTestResult(false, StringBuilderCache.release(sb), th);
    }

    public static String failedMessage(String str, String str2, String str3, String str4) {
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(" failing ");
        stringBuffer.append(str2);
        String str5 = SEPARATOR;
        stringBuffer.append(str5);
        stringBuffer.append("    expected: ");
        stringBuffer.append(str3);
        stringBuffer.append(str5);
        stringBuffer.append("    got     : ");
        stringBuffer.append(str4);
        return stringBuffer.toString();
    }

    public static TestResult successful(Test test, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(test.getName());
        sb.append(": ");
        sb.append(str);
        return new SimpleTestResult(true, StringBuilderCache.release(sb));
    }

    @Override // org.bouncycastle.util.test.TestResult
    public Throwable getException() {
        return this.exception;
    }

    @Override // org.bouncycastle.util.test.TestResult
    public boolean isSuccessful() {
        return this.success;
    }

    @Override // org.bouncycastle.util.test.TestResult
    public String toString() {
        return this.message;
    }
}
