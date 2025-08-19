package com.tt.miniapp.debug.devtool;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BdpDebugHttpWriter {
    public final BufferedOutputStream bufferOutput;

    public final BufferedOutputStream getBufferOutput() {
        return this.bufferOutput;
    }

    public final void flush() throws IOException {
        this.bufferOutput.flush();
    }

    public final void writeLine() throws IOException {
        this.bufferOutput.write(13);
        this.bufferOutput.write(10);
    }

    public BdpDebugHttpWriter(OutputStream rawOutput) {
        Intrinsics.checkNotNullParameter(rawOutput, "rawOutput");
        this.bufferOutput = new BufferedOutputStream(rawOutput);
    }

    public final void write(byte[] byteArray) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        this.bufferOutput.write(byteArray);
    }

    public final void writeLine(String line) throws IOException {
        Intrinsics.checkNotNullParameter(line, "line");
        for (int i = 0; i < line.length(); i++) {
            this.bufferOutput.write(line.charAt(i));
        }
        writeLine();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void write(com.tt.miniapp.debug.devtool.BdpDebugHttpResponse r5) throws java.io.IOException {
        /*
            r4 = this;
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "HTTP/1.1 "
            r1.append(r0)
            int r0 = r5.getCode()
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = r5.getReason()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.writeLine(r0)
            java.util.Map r0 = r5.getHeaders()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L34:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.Object r0 = r2.getKey()
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = ": "
            r1.append(r0)
            java.lang.Object r0 = r2.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.writeLine(r0)
            goto L34
        L63:
            java.lang.String r1 = r5.getBody()
            if (r1 == 0) goto Lab
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8
            byte[] r3 = r1.getBytes(r0)
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.String r2 = r5.getContentType()
            if (r2 == 0) goto L8d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Content-Type: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.writeLine(r0)
        L8d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Content-Length: "
            r1.append(r0)
            int r0 = r3.length
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.writeLine(r0)
            r4.writeLine()
            r4.write(r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto Lae
        Lab:
            r4.writeLine()
        Lae:
            r4.flush()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.debug.devtool.BdpDebugHttpWriter.write(com.tt.miniapp.debug.devtool.BdpDebugHttpResponse):void");
    }
}
