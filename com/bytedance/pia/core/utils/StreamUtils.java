package com.bytedance.pia.core.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;

/* loaded from: classes6.dex */
public final class StreamUtils {
    public static final StreamUtils LIZ = new StreamUtils();

    @JvmStatic
    public static final String readAndClose(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        return readAndClose(inputStream, "");
    }

    public final Charset safeToCharset(String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = Charset.forName(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.ut.StreamUtils", "safeToCharset", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Charset charsetDefaultCharset = Charset.defaultCharset();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = charsetDefaultCharset;
        }
        Intrinsics.checkNotNullExpressionValue(objCreateFailure, "runCatching { Charset.fo…Charset.defaultCharset())");
        return (Charset) objCreateFailure;
    }

    @JvmStatic
    public static final String readAndClose(InputStream inputStream, String str) throws Throwable {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        try {
            String text = TextStreamsKt.readText(new InputStreamReader(inputStream, LIZ.safeToCharset(str)));
            CloseableKt.closeFinally(inputStream, null);
            return text;
        } catch (Throwable th) {
            th = th;
            try {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.ut.StreamUtils", "readAndClose", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                    CloseableKt.closeFinally(inputStream, th);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                th = null;
            }
        }
    }

    @JvmStatic
    public static final Sequence asSequence(InputStream inputStream, int i, String str) throws Throwable {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Throwable th = null;
        try {
            Sequence sequence = SequencesKt__SequenceBuilderKt.sequence(new StreamUtils$asSequence$1$1(i, new InputStreamReader(inputStream, LIZ.safeToCharset(str)), null));
            CloseableKt.closeFinally(inputStream, null);
            return sequence;
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.pi.co.ut.StreamUtils", "asSequence", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th2;
                } catch (Throwable th3) {
                    th = th3;
                    th = th2;
                    CloseableKt.closeFinally(inputStream, th);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }
}
