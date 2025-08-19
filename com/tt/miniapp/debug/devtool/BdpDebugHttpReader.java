package com.tt.miniapp.debug.devtool;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class BdpDebugHttpReader {
    public static final Companion Companion = new Companion();
    public final BufferedInputStream bufferInput;
    public final StringBuilder mBuffer;
    public final NewLineDetector mNewLineDetector;

    public static final class Companion {
    }

    public static final class NewLineDetector {
        public int state = 1;

        public final int state() {
            return this.state;
        }

        public final void accept(char c) {
            int i = this.state;
            int i2 = 2;
            int i3 = 1;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (c != '\r') {
                            i2 = 1;
                        }
                        this.state = i2;
                        return;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unknown state: ");
                        sb.append(this.state);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
                if (c == '\n') {
                    i3 = 3;
                }
                this.state = i3;
                return;
            }
            if (c != '\r') {
                return;
            }
            this.state = 2;
        }
    }

    public final BufferedInputStream getBufferInput() {
        return this.bufferInput;
    }

    public final String readLine() throws IOException {
        while (true) {
            int i = this.bufferInput.read();
            if (i < 0) {
                return null;
            }
            char c = (char) i;
            this.mNewLineDetector.accept(c);
            int iState = this.mNewLineDetector.state();
            if (iState != 1) {
                if (iState != 2 && iState == 3) {
                    String string = this.mBuffer.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "mBuffer.toString()");
                    this.mBuffer.setLength(0);
                    return string;
                }
            } else {
                this.mBuffer.append(c);
            }
        }
    }

    private final Map<String, String> readHeaders() throws IOException {
        HashMap map = new HashMap();
        while (true) {
            String line = readLine();
            if (line != null) {
                if (Intrinsics.areEqual("", line)) {
                    return map;
                }
                String[] strArr = (String[]) new Regex(": ").split(line, 2).toArray(new String[0]);
                if (strArr.length == 2) {
                    map.put(strArr[0], strArr[1]);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Malformed header: ");
                    sb.append(line);
                    throw new IOException(StringBuilderCache.release(sb));
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public final BdpDebugHttpRequest readRequest() throws IOException {
        String line = readLine();
        if (line == null) {
            return null;
        }
        String[] strArr = (String[]) new Regex(" ").split(line, 3).toArray(new String[0]);
        if (strArr.length == 3) {
            String str = strArr[0];
            Uri uri = Uri.parse(strArr[1]);
            String str2 = strArr[2];
            Map<String, String> headers = readHeaders();
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            return new BdpDebugHttpRequest(uri, str, str2, headers);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid request line: ");
        sb.append(line);
        throw new IOException(StringBuilderCache.release(sb));
    }

    public BdpDebugHttpReader(InputStream rawInput) {
        Intrinsics.checkNotNullParameter(rawInput, "rawInput");
        this.bufferInput = new BufferedInputStream(rawInput);
        this.mBuffer = new StringBuilder();
        this.mNewLineDetector = new NewLineDetector();
    }

    public final JSONObject readJsonBody(long j) throws IOException {
        boolean z;
        byte[] requestBody = readRequestBody(j);
        if (requestBody.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            return new JSONObject(new String(requestBody, Charsets.UTF_8));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.dev3.bdp110", "reajbo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final byte[] readRequestBody(long j) throws IOException {
        int i = 0;
        if (j <= 0) {
            return new byte[0];
        }
        int i2 = (int) j;
        byte[] bArr = new byte[i2];
        while (i < j) {
            int i3 = this.bufferInput.read(bArr, i, i2 - i);
            if (i3 != -1) {
                i += i3;
            } else {
                throw new IOException();
            }
        }
        return bArr;
    }
}
