package com.tt.miniapp.debug.devtool.handler;

import O.O;
import android.util.Base64;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.debug.devtool.BdpDebugHttpReader;
import com.tt.miniapp.debug.devtool.BdpDebugHttpRequest;
import com.tt.miniapp.debug.devtool.BdpDebugHttpResponse;
import com.tt.miniapp.debug.devtool.BdpDebugHttpWriter;
import com.tt.miniapp.debug.devtool.BdpDebugRequestHandler;
import com.tt.miniapp.debug.devtool.TechType;
import com.tt.miniapp.debug.devtool.WebSocketSession;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class DevToolWebSocketHandler extends BdpDebugRequestHandler implements WebSocketSession.Callback {
    public static final Companion Companion = new Companion();
    public final ArrayList<WebSocketSession> mSessionList;
    public final Map<String, TechType> techTypes;

    public static final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DevToolWebSocketHandler(Map<String, ? extends TechType> techTypes) {
        Intrinsics.checkNotNullParameter(techTypes, "techTypes");
        this.techTypes = techTypes;
        this.mSessionList = new ArrayList<>();
    }

    @Override // com.tt.miniapp.debug.devtool.BdpDebugRequestHandler
    public boolean accept(BdpDebugHttpRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String path = request.getUri().getPath();
        if (path == null || !StringsKt__StringsJVMKt.startsWith$default(path, "/devtools/", false, 2, null)) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.debug.devtool.WebSocketSession.Callback
    public void onOpen(WebSocketSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        BdpLogger.i("DevToolWebSocketHandler", "onOpen", session);
    }

    private final String generateServerKey(String str) throws NoSuchAlgorithmException {
        try {
            new StringBuilder();
            String strC = O.C(str, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            byte[] bytes = strC.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            messageDigest.update(bytes);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "{\n            val server…Base64.NO_WRAP)\n        }");
            return strEncodeToString;
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.dev3.ha.dev35", "geser1k", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            BdpLogger.e("DevToolWebSocketHandler", "generateServerKey error", e);
            return "";
        }
    }

    private final boolean isSupportableUpgradeRequest(BdpDebugHttpRequest bdpDebugHttpRequest) {
        String strFirstHeader = bdpDebugHttpRequest.firstHeader("Upgrade");
        String strFirstHeader2 = bdpDebugHttpRequest.firstHeader("Connection");
        String strFirstHeader3 = bdpDebugHttpRequest.firstHeader("Sec-WebSocket-Version");
        if (StringsKt__StringsJVMKt.equals("websocket", strFirstHeader, true) && StringsKt__StringsJVMKt.equals("13", strFirstHeader3, true) && strFirstHeader2 != null) {
            String lowerCase = strFirstHeader2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = "Upgrade".toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void disconnect(final TechType techType, final String str) {
        BdpLogger.i("DevToolWebSocketHandler", "onMessage", str);
        BdpPool.postLogic(new Runnable() { // from class: com.tt.miniapp.debug.devtool.handler.DevToolWebSocketHandler.disconnect.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String[] strArr = {"Runtime", "Debugger", "Profiler"};
                TechType techType2 = techType;
                String str2 = str;
                int i = 0;
                int i2 = 0;
                do {
                    String str3 = strArr[i];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("{\"id\":");
                    sb.append(i2);
                    sb.append(",\"method\":\"");
                    sb.append(str3);
                    sb.append(".disable\"}");
                    techType2.sendToV8DebuggerMessage(str2, StringBuilderCache.release(sb));
                    i++;
                    i2++;
                } while (i < 3);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.util.ArrayList] */
    private final void sendMessageToDevTool(String str, final String str2) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.mSessionList) {
            ArrayList<WebSocketSession> arrayList = this.mSessionList;
            ?? arrayList2 = new ArrayList();
            Iterator<WebSocketSession> it = arrayList.iterator();
            while (it.hasNext()) {
                WebSocketSession next = it.next();
                if (Intrinsics.areEqual(next.uniqueId, str)) {
                    arrayList2.add(next);
                }
            }
            objectRef.element = arrayList2;
        }
        BdpPool.postLogic(new Runnable() { // from class: com.tt.miniapp.debug.devtool.handler.DevToolWebSocketHandler.sendMessageToDevTool.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                List<WebSocketSession> list = objectRef.element;
                String str3 = str2;
                for (WebSocketSession webSocketSession : list) {
                    BdpLogger.i("DevToolWebSocketHandler", "sendToRemoteInspect", webSocketSession, str3);
                    webSocketSession.sendText(str3);
                }
            }
        });
    }

    @Override // com.tt.miniapp.debug.devtool.WebSocketSession.Callback
    public void onError(WebSocketSession session, Throwable t2) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(t2, "t");
        BdpLogger.i("DevToolWebSocketHandler", "onError", session, t2);
        disconnect(session.techType, session.uniqueId);
        synchronized (this.mSessionList) {
            this.mSessionList.remove(session);
        }
    }

    @Override // com.tt.miniapp.debug.devtool.WebSocketSession.Callback
    public void onMessage(final WebSocketSession session, final String message) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(message, "message");
        BdpLogger.i("DevToolWebSocketHandler", "onMessage", message);
        BdpPool.postLogic(new Runnable() { // from class: com.tt.miniapp.debug.devtool.handler.DevToolWebSocketHandler.onMessage.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WebSocketSession webSocketSession = session;
                webSocketSession.techType.sendToV8DebuggerMessage(webSocketSession.uniqueId, message);
            }
        });
    }

    @Override // com.tt.miniapp.debug.devtool.WebSocketSession.Callback
    public void onClose(WebSocketSession session, int i, String closeReasonPhrase) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(closeReasonPhrase, "closeReasonPhrase");
        BdpLogger.i("DevToolWebSocketHandler", "onClose", Integer.valueOf(i), closeReasonPhrase);
        disconnect(session.techType, session.uniqueId);
        synchronized (this.mSessionList) {
            this.mSessionList.remove(session);
        }
    }

    public final void sendToRemoteDevTool(String uniqueId, String str, String str2) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        if (str2 != null && str2.length() != 0) {
            String content = IOUtils.readString(str2, "utf-8");
            IOUtils.delete(new File(str2));
            Intrinsics.checkNotNullExpressionValue(content, "content");
            sendMessageToDevTool(uniqueId, content);
            return;
        }
        if (str == null || str.length() <= 0) {
            return;
        }
        sendMessageToDevTool(uniqueId, str);
    }

    @Override // com.tt.miniapp.debug.devtool.WebSocketSession.Callback
    public void onMessage(WebSocketSession session, byte[] message, int i) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(message, "message");
        BdpLogger.i("DevToolWebSocketHandler", "onMessageBytes", message.toString(), Integer.valueOf(i));
    }

    @Override // com.tt.miniapp.debug.devtool.BdpDebugRequestHandler
    public boolean handle(BdpDebugHttpRequest request, BdpDebugHttpReader reader, BdpDebugHttpWriter writer) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (!isSupportableUpgradeRequest(request)) {
            writer.write(new BdpDebugHttpResponse(BdpDebugHttpRequest.Companion.getHTTP_NOT_IMPLEMENTED(), "Not Implemented", new HashMap(), "Not a supported WebSocket upgrade request\n", "text/plain"));
            BdpLogger.i("DevToolWebSocketHandler", "it is not supportable upgrade");
            return false;
        }
        List<String> pathSegments = request.getUri().getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "request.uri.pathSegments");
        String[] strArr = (String[]) pathSegments.toArray(new String[0]);
        if (strArr.length == 3 && Intrinsics.areEqual(strArr[0], "devtools")) {
            TechType techType = this.techTypes.get(strArr[1]);
            str = strArr[2];
            if (str != null && techType != null) {
                List<LaunchBindInfo> usingLaunchBindInfoList = techType.getUsingLaunchBindInfoList();
                if (!(usingLaunchBindInfoList instanceof Collection) || !usingLaunchBindInfoList.isEmpty()) {
                    Iterator<T> it = usingLaunchBindInfoList.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((LaunchBindInfo) it.next()).uniqueId, str)) {
                            String strFirstHeader = request.firstHeader("Sec-WebSocket-Key");
                            HashMap map = new HashMap();
                            map.put("Upgrade", "websocket");
                            map.put("Connection", "Upgrade");
                            if (strFirstHeader != null) {
                                map.put("Sec-WebSocket-Accept", generateServerKey(strFirstHeader));
                            }
                            writer.write(new BdpDebugHttpResponse(BdpDebugHttpRequest.Companion.getHTTP_SWITCHING_PROTOCOLS(), "Switching Protocols", map, null, null));
                            WebSocketSession webSocketSession = new WebSocketSession(techType, str, reader.getBufferInput(), writer.getBufferOutput(), this);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("new websocket session: ");
                            sb.append(webSocketSession);
                            BdpLogger.i("DevToolWebSocketHandler", StringBuilderCache.release(sb));
                            synchronized (this.mSessionList) {
                                this.mSessionList.add(webSocketSession);
                            }
                            webSocketSession.handle();
                            return false;
                        }
                    }
                }
            }
        } else {
            BdpLogger.e("DevToolWebSocketHandler", "invalid path", request.getUri().getPath());
            str = null;
        }
        int http_not_found = BdpDebugHttpRequest.Companion.getHTTP_NOT_FOUND();
        HashMap map2 = new HashMap();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("process ");
        sb2.append(str);
        sb2.append(" not found\n");
        writer.write(new BdpDebugHttpResponse(http_not_found, "Not Found", map2, StringBuilderCache.release(sb2), "text/plain"));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("id ");
        sb3.append(str);
        sb3.append(" not found");
        BdpLogger.i("DevToolWebSocketHandler", StringBuilderCache.release(sb3));
        return false;
    }
}
