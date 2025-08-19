package com.bytedance.vmsdk.inspector_new.server.http;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.inspector_new.server.LeakyBufferedInputStream;
import com.bytedance.vmsdk.inspector_new.server.SocketLike;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;

/* loaded from: classes40.dex */
public class LightHttpServer {
    public final HandlerRegistry mHandlerRegistry;

    public static class HttpMessageReader {
        public final BufferedInputStream mIn;
        public final StringBuilder mBuffer = new StringBuilder();
        public final NewLineDetector mNewLineDetector = new NewLineDetector();

        public static class NewLineDetector {
            public int state;

            public int state() {
                return this.state;
            }

            public NewLineDetector() {
                this.state = 1;
            }

            public void accept(char c) {
                int i = this.state;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            if (c == '\r') {
                                this.state = 2;
                                return;
                            } else {
                                this.state = 1;
                                return;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unknown state: ");
                        sb.append(this.state);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                    if (c == '\n') {
                        this.state = 3;
                        return;
                    } else {
                        this.state = 1;
                        return;
                    }
                }
                if (c != '\r') {
                    return;
                }
                this.state = 2;
            }
        }

        public String readLine() throws IOException {
            while (true) {
                int i = this.mIn.read();
                if (i < 0) {
                    return null;
                }
                char c = (char) i;
                this.mNewLineDetector.accept(c);
                int iState = this.mNewLineDetector.state();
                if (iState != 1) {
                    if (iState == 3) {
                        String string = this.mBuffer.toString();
                        this.mBuffer.setLength(0);
                        return string;
                    }
                } else {
                    this.mBuffer.append(c);
                }
            }
        }

        public HttpMessageReader(BufferedInputStream bufferedInputStream) {
            this.mIn = bufferedInputStream;
        }
    }

    public static class HttpMessageWriter {
        public static final byte[] CRLF = "\r\n".getBytes();
        public final BufferedOutputStream mOut;

        public void flush() throws IOException {
            this.mOut.flush();
        }

        public void writeLine() {
            this.mOut.write(CRLF);
        }

        public HttpMessageWriter(BufferedOutputStream bufferedOutputStream) {
            this.mOut = bufferedOutputStream;
        }

        public void writeLine(String str) throws IOException {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                this.mOut.write(str.charAt(i));
            }
            this.mOut.write(CRLF);
        }
    }

    public LightHttpServer(HandlerRegistry handlerRegistry) {
        this.mHandlerRegistry = handlerRegistry;
    }

    public void serve(SocketLike socketLike) throws IOException {
        LeakyBufferedInputStream leakyBufferedInputStream = new LeakyBufferedInputStream(socketLike.getInput(), 1024);
        OutputStream output = socketLike.getOutput();
        HttpMessageReader httpMessageReader = new HttpMessageReader(leakyBufferedInputStream);
        HttpMessageWriter httpMessageWriter = new HttpMessageWriter(new BufferedOutputStream(output));
        SocketLike socketLike2 = new SocketLike(socketLike, leakyBufferedInputStream);
        LightHttpRequest lightHttpRequest = new LightHttpRequest();
        LightHttpResponse lightHttpResponse = new LightHttpResponse();
        while (true) {
            LightHttpRequest requestMessage = readRequestMessage(lightHttpRequest, httpMessageReader);
            if (requestMessage != null) {
                lightHttpResponse.reset();
                if (dispatchToHandler(socketLike2, requestMessage, lightHttpResponse)) {
                    writeFullResponse(lightHttpResponse, httpMessageWriter, output);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public static void readHeaders(LightHttpMessage lightHttpMessage, HttpMessageReader httpMessageReader) throws IOException {
        while (true) {
            String line = httpMessageReader.readLine();
            if (line != null) {
                if ("".equals(line)) {
                    return;
                }
                String[] strArrSplit = line.split(": ", 2);
                if (strArrSplit.length == 2) {
                    String str = strArrSplit[0];
                    String str2 = strArrSplit[1];
                    lightHttpMessage.headerNames.add(str);
                    lightHttpMessage.headerValues.add(str2);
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

    public static LightHttpRequest readRequestMessage(LightHttpRequest lightHttpRequest, HttpMessageReader httpMessageReader) throws IOException {
        lightHttpRequest.reset();
        String line = httpMessageReader.readLine();
        if (line == null) {
            return null;
        }
        String[] strArrSplit = line.split(" ", 3);
        if (strArrSplit.length == 3) {
            lightHttpRequest.method = strArrSplit[0];
            lightHttpRequest.uri = Uri.parse(strArrSplit[1]);
            lightHttpRequest.protocol = strArrSplit[2];
            readHeaders(lightHttpRequest, httpMessageReader);
            return lightHttpRequest;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid request line: ");
        sb.append(line);
        throw new IOException(StringBuilderCache.release(sb));
    }

    public static void writeResponseMessage(LightHttpResponse lightHttpResponse, HttpMessageWriter httpMessageWriter) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HTTP/1.1 ");
        sb.append(lightHttpResponse.code);
        sb.append(" ");
        sb.append(lightHttpResponse.reasonPhrase);
        httpMessageWriter.writeLine(StringBuilderCache.release(sb));
        int size = lightHttpResponse.headerNames.size();
        for (int i = 0; i < size; i++) {
            String str = lightHttpResponse.headerNames.get(i);
            String str2 = lightHttpResponse.headerValues.get(i);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(": ");
            sb2.append(str2);
            httpMessageWriter.writeLine(StringBuilderCache.release(sb2));
        }
        httpMessageWriter.writeLine();
        httpMessageWriter.flush();
    }

    public static void writeFullResponse(LightHttpResponse lightHttpResponse, HttpMessageWriter httpMessageWriter, OutputStream outputStream) throws IOException {
        lightHttpResponse.prepare();
        writeResponseMessage(lightHttpResponse, httpMessageWriter);
        LightHttpBody lightHttpBody = lightHttpResponse.body;
        if (lightHttpBody != null) {
            lightHttpBody.writeTo(outputStream);
        }
    }

    private boolean dispatchToHandler(SocketLike socketLike, LightHttpRequest lightHttpRequest, LightHttpResponse lightHttpResponse) {
        HttpHandler httpHandlerLookup = this.mHandlerRegistry.lookup(lightHttpRequest.uri.getPath());
        if (httpHandlerLookup == null) {
            lightHttpResponse.code = 404;
            lightHttpResponse.reasonPhrase = "Not found";
            lightHttpResponse.body = LightHttpBody.create("No handler found\n", "text/plain");
            return true;
        }
        try {
            return httpHandlerLookup.handleRequest(socketLike, lightHttpRequest, lightHttpResponse);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.ins15.ser4.ht.LightHttpServer", "dispatchToHandler", "java/lang/RuntimeException", ProfileManager.VERSION);
            lightHttpResponse.code = LivePhotoEditExperiments.DEFAULT;
            lightHttpResponse.reasonPhrase = "Internal Server Error";
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            try {
                e.printStackTrace(printWriter);
                printWriter.close();
                lightHttpResponse.body = LightHttpBody.create(stringWriter.toString(), "text/plain");
                return true;
            } catch (Throwable th) {
                printWriter.close();
                throw th;
            }
        }
    }
}
