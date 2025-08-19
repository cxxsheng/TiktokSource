package com.bytedance.common.wschannel.channel.impl.ok.ws;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.WsChannelSettings;
import com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.ws.RealWebSocket;
import okio.BufferedSink;
import okio.ByteString;
import okio.Okio;

/* loaded from: classes47.dex */
public class CustomHeartBeatRealWebSocket implements CustomHeartBeatWebSocket, WebSocketReader.FrameCallback {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final List<Protocol> ONLY_HTTP1 = Collections.singletonList(Protocol.HTTP_1_1);
    public boolean awaitingPong;
    public Call call;
    public ScheduledFuture<?> cancelFuture;
    public boolean enqueuedClose;
    public ScheduledExecutorService executor;
    public boolean failed;
    public final long ioLimitLength;
    public final String key;
    public WebSocketListener listener;
    public final Request originalRequest;
    public long queueSize;
    public final Random random;
    public WebSocketReader reader;
    public String receivedCloseReason;
    public int receivedPingCount;
    public int receivedPongCount;
    public int sentPingCount;
    public RealWebSocket.Streams streams;
    public WebSocketWriter writer;
    public final Runnable writerRunnable;
    public final ArrayDeque<ByteString> pongQueue = new ArrayDeque<>();
    public final ArrayDeque<Object> messageAndCloseQueue = new ArrayDeque<>();
    public int receivedCloseCode = -1;

    @Override // okhttp3.WebSocket
    public Request request() {
        return this.originalRequest;
    }

    public final class CancelRunnable implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            CustomHeartBeatRealWebSocket.this.cancel();
        }

        public CancelRunnable() {
        }
    }

    public final class PingRunnable implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            CustomHeartBeatRealWebSocket.this.writePingFrame(ByteString.EMPTY);
        }

        public PingRunnable() {
        }
    }

    @Override // okhttp3.WebSocket
    public void cancel() {
        this.call.cancel();
    }

    @Override // okhttp3.WebSocket
    public synchronized long queueSize() {
        return this.queueSize;
    }

    public synchronized int receivedPingCount() {
        return this.receivedPingCount;
    }

    public synchronized int receivedPongCount() {
        return this.receivedPongCount;
    }

    public synchronized int sentPingCount() {
        return this.sentPingCount;
    }

    private void runWriter() {
        ScheduledExecutorService scheduledExecutorService = this.executor;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(this.writerRunnable);
        }
    }

    public void loopReader() throws IOException {
        while (this.receivedCloseCode == -1) {
            this.reader.processNextFrame();
        }
    }

    @Override // com.bytedance.common.wschannel.channel.impl.ok.ws.CustomHeartBeatWebSocket
    public void sendPing() {
        ScheduledExecutorService scheduledExecutorService = this.executor;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(new PingRunnable());
        }
    }

    public boolean processNextFrame() {
        try {
            this.reader.processNextFrame();
            if (this.receivedCloseCode != -1) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cha1.im.ok.ws.CustomHeartBeatRealWebSocket", "processNextFrame", "java/lang/Exception", ProfileManager.VERSION);
            failWebSocket(e, null);
            return false;
        }
    }

    public void tearDown() {
        ScheduledFuture<?> scheduledFuture = this.cancelFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.executor.shutdown();
        this.executor.awaitTermination(10L, TimeUnit.SECONDS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v4 */
    public boolean writeOneFrame() {
        String str;
        int i;
        RealWebSocket.Streams streams;
        WebSocketListener webSocketListener;
        synchronized (this) {
            if (this.failed) {
                return false;
            }
            WebSocketWriter webSocketWriter = this.writer;
            ByteString byteStringPoll = this.pongQueue.poll();
            Message message = 0;
            if (byteStringPoll == null) {
                Object objPoll = this.messageAndCloseQueue.poll();
                if (objPoll instanceof Close) {
                    i = this.receivedCloseCode;
                    str = this.receivedCloseReason;
                    if (i != -1) {
                        streams = this.streams;
                        this.streams = null;
                        this.executor.shutdown();
                    } else {
                        this.cancelFuture = this.executor.schedule(new CancelRunnable(), ((Close) objPoll).cancelAfterCloseMillis, TimeUnit.MILLISECONDS);
                        streams = null;
                    }
                } else {
                    if (objPoll == null) {
                        return false;
                    }
                    str = null;
                    i = -1;
                    streams = null;
                }
                message = objPoll;
            } else {
                str = null;
                i = -1;
                streams = null;
            }
            try {
                if (byteStringPoll != null) {
                    webSocketWriter.writePong(byteStringPoll);
                } else if (message instanceof Message) {
                    ByteString byteString = message.data;
                    BufferedSink bufferedSinkBuffer = Okio.buffer(webSocketWriter.newMessageSink(message.formatOpcode, byteString.size()));
                    bufferedSinkBuffer.write(byteString);
                    bufferedSinkBuffer.close();
                    synchronized (this) {
                        this.queueSize -= byteString.size();
                    }
                } else if (message instanceof Close) {
                    Close close = (Close) message;
                    webSocketWriter.writeClose(close.code, close.reason);
                    if (streams != null && (webSocketListener = this.listener) != null) {
                        webSocketListener.onClosed(this, i, str);
                    }
                } else {
                    throw new AssertionError();
                }
                Util.closeQuietly(streams);
                return true;
            } catch (Throwable th) {
                Util.closeQuietly(streams);
                throw th;
            }
        }
    }

    @Override // com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketReader.FrameCallback
    public void onReadMessage(String str) {
        WebSocketListener webSocketListener = this.listener;
        if (webSocketListener != null) {
            webSocketListener.onMessage(this, str);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketReader.FrameCallback
    public void onReadMessage(ByteString byteString) {
        WebSocketListener webSocketListener = this.listener;
        if (webSocketListener != null) {
            webSocketListener.onMessage(this, byteString);
        }
    }

    @Override // okhttp3.WebSocket
    public boolean send(ByteString byteString) {
        if (byteString != null) {
            return send(byteString, 2);
        }
        throw new NullPointerException("bytes == null");
    }

    @Override // com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketReader.FrameCallback
    public synchronized void onReadPong(ByteString byteString) {
        this.receivedPongCount++;
        this.awaitingPong = false;
        WebSocketListener webSocketListener = this.listener;
        if (webSocketListener != null) {
            webSocketListener.onPong(this, byteString);
        }
    }

    @Override // okhttp3.WebSocket
    public boolean send(String str) {
        if (str != null) {
            return send(ByteString.encodeUtf8(str), 1);
        }
        throw new NullPointerException("text == null");
    }

    public void connect(OkHttpClient okHttpClient) {
        Request.Builder builderNewBuilder = this.originalRequest.newBuilder();
        builderNewBuilder.header("Upgrade", "websocket");
        builderNewBuilder.header("Connection", "Upgrade");
        builderNewBuilder.header("Sec-WebSocket-Key", this.key);
        builderNewBuilder.header("Sec-WebSocket-Version", "13");
        final Request requestTryAddOkWsRequestOpaque = tryAddOkWsRequestOpaque(builderNewBuilder.build());
        Call callNewWebSocketCall = Internal.instance.newWebSocketCall(okHttpClient, requestTryAddOkWsRequestOpaque);
        this.call = callNewWebSocketCall;
        callNewWebSocketCall.enqueue(new Callback() { // from class: com.bytedance.common.wschannel.channel.impl.ok.ws.CustomHeartBeatRealWebSocket.2
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                CustomHeartBeatRealWebSocket.this.failWebSocket(iOException, null);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                try {
                    CustomHeartBeatRealWebSocket.this.checkResponse(response);
                    StreamAllocation streamAllocation = Internal.instance.streamAllocation(call);
                    streamAllocation.noNewStreams();
                    RealWebSocket.Streams streamsNewWebSocketStreams = streamAllocation.connection().newWebSocketStreams(streamAllocation);
                    try {
                        CustomHeartBeatRealWebSocket customHeartBeatRealWebSocket = CustomHeartBeatRealWebSocket.this;
                        WebSocketListener webSocketListener = customHeartBeatRealWebSocket.listener;
                        if (webSocketListener != null) {
                            webSocketListener.onOpen(customHeartBeatRealWebSocket, response);
                        }
                        CustomHeartBeatRealWebSocket.this.initReaderAndWriter(O.C("OkHttp WebSocket ", requestTryAddOkWsRequestOpaque.url().redact()), streamsNewWebSocketStreams);
                        streamAllocation.connection().socket().setSoTimeout(0);
                        CustomHeartBeatRealWebSocket.this.loopReader();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cha1.im.ok.ws.CustomHeartBeatRealWebSocket$2", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                        CustomHeartBeatRealWebSocket.this.failWebSocket(e, null);
                    }
                } catch (ProtocolException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.com.wsc4.cha1.im.ok.ws.CustomHeartBeatRealWebSocket$2", "ores1", "java/net/ProtocolException", ProfileManager.VERSION);
                    CustomHeartBeatRealWebSocket.this.failWebSocket(e2, response);
                    Util.closeQuietly(response);
                }
            }
        });
    }

    @Override // com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketReader.FrameCallback
    public synchronized void onReadPing(ByteString byteString) {
        if (!this.failed && (!this.enqueuedClose || !this.messageAndCloseQueue.isEmpty())) {
            this.pongQueue.add(byteString);
            runWriter();
            this.receivedPingCount++;
        }
    }

    private Request tryAddOkWsRequestOpaque(Request request) {
        WsChannelSettings.OkOpaqueCallback okOpaqueCallback = WsChannelSettings.getOkOpaqueCallback();
        if (okOpaqueCallback == null) {
            return request;
        }
        try {
            Map<String, String> mapOnCallToWsRequestOpaque = okOpaqueCallback.onCallToWsRequestOpaque(request.url().toString(), request.headers().toMultimap());
            if (mapOnCallToWsRequestOpaque == null) {
                return request;
            }
            Request.Builder builderNewBuilder = request.newBuilder();
            for (Map.Entry<String, String> entry : mapOnCallToWsRequestOpaque.entrySet()) {
                builderNewBuilder.addHeader(entry.getKey(), entry.getValue());
            }
            return builderNewBuilder.build();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cha1.im.ok.ws.CustomHeartBeatRealWebSocket", "tryAddOkWsRequestOpaque", "java/lang/Exception", ProfileManager.VERSION);
            return request;
        }
    }

    public void writePingFrame(ByteString byteString) {
        int i;
        synchronized (this) {
            if (this.failed) {
                return;
            }
            WebSocketWriter webSocketWriter = this.writer;
            if (this.awaitingPong) {
                i = this.sentPingCount;
            } else {
                i = -1;
            }
            this.sentPingCount++;
            this.awaitingPong = true;
            if (i != -1) {
                failWebSocket(new SocketTimeoutException("sent ping but didn't receive pong"), null);
                return;
            }
            if (webSocketWriter != null) {
                try {
                    webSocketWriter.writePing(byteString);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cha1.im.ok.ws.CustomHeartBeatRealWebSocket", "writePingFrame", "java/io/IOException", ProfileManager.VERSION);
                    failWebSocket(e, null);
                }
            }
        }
    }

    public void checkResponse(Response response) throws ProtocolException {
        if (response.code() == 101) {
            String strHeader = response.header("Connection");
            if ("Upgrade".equalsIgnoreCase(strHeader)) {
                String strHeader2 = response.header("Upgrade");
                if ("websocket".equalsIgnoreCase(strHeader2)) {
                    String strHeader3 = response.header("Sec-WebSocket-Accept");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.key);
                    sb.append("258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
                    String strBase64 = ByteString.encodeUtf8(StringBuilderCache.release(sb)).sha1().base64();
                    if (strBase64.equals(strHeader3)) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Expected 'Sec-WebSocket-Accept' header value '");
                    sb2.append(strBase64);
                    sb2.append("' but was '");
                    sb2.append(strHeader3);
                    sb2.append("'");
                    throw new ProtocolException(StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Expected 'Upgrade' header value 'websocket' but was '");
                sb3.append(strHeader2);
                sb3.append("'");
                throw new ProtocolException(StringBuilderCache.release(sb3));
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Expected 'Connection' header value 'Upgrade' but was '");
            sb4.append(strHeader);
            sb4.append("'");
            throw new ProtocolException(StringBuilderCache.release(sb4));
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Expected HTTP 101 response but was '");
        sb5.append(response.code());
        sb5.append(" ");
        sb5.append(response.message());
        sb5.append("'");
        throw new ProtocolException(StringBuilderCache.release(sb5));
    }

    public static final class Message {
        public final ByteString data;
        public final int formatOpcode;

        public Message(int i, ByteString byteString) {
            this.formatOpcode = i;
            this.data = byteString;
        }
    }

    public void awaitTermination(int i, TimeUnit timeUnit) {
        this.executor.awaitTermination(i, timeUnit);
    }

    @Override // okhttp3.WebSocket
    public boolean close(int i, String str) {
        return close(i, str, 60000L);
    }

    public void closeQuietly(int i, String str) {
        this.listener = null;
        try {
            close(i, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cha1.im.ok.ws.CustomHeartBeatRealWebSocket", "cloqui1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private synchronized boolean send(ByteString byteString, int i) {
        if (this.failed || this.enqueuedClose) {
            return false;
        }
        if (this.queueSize + byteString.size() > 16777216) {
            close(1001, null);
            return false;
        }
        this.queueSize += byteString.size();
        this.messageAndCloseQueue.add(new Message(i, byteString));
        runWriter();
        return true;
    }

    public void failWebSocket(Exception exc, Response response) {
        synchronized (this) {
            if (this.failed) {
                return;
            }
            this.failed = true;
            RealWebSocket.Streams streams = this.streams;
            this.streams = null;
            ScheduledFuture<?> scheduledFuture = this.cancelFuture;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ScheduledExecutorService scheduledExecutorService = this.executor;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
            try {
                WebSocketListener webSocketListener = this.listener;
                if (webSocketListener != null) {
                    webSocketListener.onFailure(this, exc, response);
                }
            } finally {
                Util.closeQuietly(streams);
            }
        }
    }

    public void initReaderAndWriter(String str, RealWebSocket.Streams streams) {
        synchronized (this) {
            this.streams = streams;
            this.writer = new WebSocketWriter(streams.client, streams.sink, this.random);
            this.executor = new TransmitScheduledThreadPoolExecutor(1, Util.threadFactory(str, false));
            if (!this.messageAndCloseQueue.isEmpty()) {
                runWriter();
            }
        }
        this.reader = new WebSocketReader(streams.client, streams.source, this, this.ioLimitLength);
    }

    @Override // com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketReader.FrameCallback
    public void onReadClose(int i, String str) {
        RealWebSocket.Streams streams;
        if (i != -1) {
            synchronized (this) {
                if (this.receivedCloseCode == -1) {
                    this.receivedCloseCode = i;
                    this.receivedCloseReason = str;
                    streams = null;
                    if (this.enqueuedClose && this.messageAndCloseQueue.isEmpty()) {
                        RealWebSocket.Streams streams2 = this.streams;
                        this.streams = null;
                        ScheduledFuture<?> scheduledFuture = this.cancelFuture;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        this.executor.shutdown();
                        streams = streams2;
                    }
                } else {
                    throw new IllegalStateException("already closed");
                }
            }
            try {
                WebSocketListener webSocketListener = this.listener;
                if (webSocketListener != null) {
                    webSocketListener.onClosing(this, i, str);
                    if (streams != null) {
                        this.listener.onClosed(this, i, str);
                    }
                }
                return;
            } finally {
                Util.closeQuietly(streams);
            }
        }
        throw new IllegalArgumentException();
    }

    public static final class Close {
        public final long cancelAfterCloseMillis;
        public final int code;
        public final ByteString reason;

        public Close(int i, ByteString byteString, long j) {
            this.code = i;
            this.reason = byteString;
            this.cancelAfterCloseMillis = j;
        }
    }

    public static CustomHeartBeatRealWebSocket create(Request request, long j, WebSocketListener webSocketListener) {
        return new CustomHeartBeatRealWebSocket(request, j, webSocketListener, new Random());
    }

    public synchronized boolean close(int i, String str, long j) {
        ByteString byteStringEncodeUtf8;
        WebSocketProtocol.validateCloseCode(i);
        if (str != null) {
            byteStringEncodeUtf8 = ByteString.encodeUtf8(str);
            if (byteStringEncodeUtf8.size() > 123) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reason.size() > 123: ");
                sb.append(str);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        } else {
            byteStringEncodeUtf8 = null;
        }
        if (!this.failed && !this.enqueuedClose) {
            this.enqueuedClose = true;
            this.messageAndCloseQueue.add(new Close(i, byteStringEncodeUtf8, j));
            runWriter();
            return true;
        }
        return false;
    }

    public CustomHeartBeatRealWebSocket(Request request, long j, WebSocketListener webSocketListener, Random random) {
        if ("GET".equals(request.method())) {
            this.originalRequest = request;
            this.listener = webSocketListener;
            this.random = random;
            this.ioLimitLength = j;
            byte[] bArr = new byte[16];
            random.nextBytes(bArr);
            this.key = ByteString.of(bArr).base64();
            this.writerRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.ws.CustomHeartBeatRealWebSocket.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    do {
                        try {
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cha1.im.ok.ws.CustomHeartBeatRealWebSocket$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                            CustomHeartBeatRealWebSocket.this.failWebSocket(e, null);
                            return;
                        }
                    } while (CustomHeartBeatRealWebSocket.this.writeOneFrame());
                }
            };
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Request must be GET: ");
        sb.append(request.method());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
