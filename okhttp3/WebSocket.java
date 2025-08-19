package okhttp3;

import okio.ByteString;

/* loaded from: classes43.dex */
public interface WebSocket {

    /* loaded from: classes41.dex */
    public interface Factory {
        WebSocket newWebSocket(Request request, WebSocketListener webSocketListener);
    }

    void cancel();

    boolean close(int i, String str);

    long queueSize();

    Request request();

    boolean send(String str);

    boolean send(ByteString byteString);
}
