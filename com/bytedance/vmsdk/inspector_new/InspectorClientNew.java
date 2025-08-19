package com.bytedance.vmsdk.inspector_new;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vmsdk.inspector_new.server.LocalSocketServer;
import com.bytedance.vmsdk.inspector_new.server.http.ExactPathMatcher;
import com.bytedance.vmsdk.inspector_new.server.websocket.SimpleSession;
import com.bytedance.vmsdk.inspector_new.server.websocket.WebSocketHandler;
import com.bytedance.vmsdk.worker.JsWorker;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes40.dex */
public class InspectorClientNew implements IInspectorSession {
    public static volatile LocalSocketServer sSocketServer;
    public String mDisplayName;
    public final ExactPathMatcher mExactPathMatcher;
    public final String mInspectorPath;
    public JsWorker mJSWorker;
    public volatile SimpleSession mSession;
    public final List<IInspectorSession> mSessions;
    public final WebSocketHandler mWebSocketHandler;

    public String getDisplayName() {
        return this.mDisplayName;
    }

    public ExactPathMatcher getExactPathMatcher() {
        return this.mExactPathMatcher;
    }

    public String getInspectorPath() {
        return this.mInspectorPath;
    }

    public WebSocketHandler getWebSocketHandler() {
        return this.mWebSocketHandler;
    }

    public void release() {
        sSocketServer.removeInspect(this);
    }

    public int hashCode() {
        return Objects.hash(this.mDisplayName, this.mInspectorPath);
    }

    public void setShellHolder(JsWorker jsWorker) {
        this.mJSWorker = jsWorker;
    }

    public void updateDisplayName(String str) {
        this.mDisplayName = str;
    }

    public void addSession(IInspectorSession iInspectorSession) {
        this.mSessions.add(iInspectorSession);
    }

    public void sendResponse(String str) {
        if (this.mSession == null) {
            return;
        }
        this.mSession.sendText(str);
    }

    @Override // com.bytedance.vmsdk.inspector_new.IInspectorSession
    public void onClose(SimpleSession simpleSession) {
        this.mSession = null;
        this.mJSWorker.onCloseInspectorSession();
        Iterator<IInspectorSession> it = this.mSessions.iterator();
        while (it.hasNext()) {
            it.next().onClose(simpleSession);
        }
    }

    @Override // com.bytedance.vmsdk.inspector_new.IInspectorSession
    public void onOpen(SimpleSession simpleSession) {
        this.mSession = simpleSession;
        Iterator<IInspectorSession> it = this.mSessions.iterator();
        while (it.hasNext()) {
            it.next().onOpen(simpleSession);
        }
        this.mJSWorker.onOpenInspectorSession();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InspectorClientNew inspectorClientNew = (InspectorClientNew) obj;
        if (Objects.equals(this.mDisplayName, inspectorClientNew.mDisplayName) && Objects.equals(this.mInspectorPath, inspectorClientNew.mInspectorPath)) {
            return true;
        }
        return false;
    }

    public InspectorClientNew(JsWorker jsWorker) {
        String str;
        if (sSocketServer == null) {
            sSocketServer = new LocalSocketServer();
            sSocketServer.start();
        }
        this.mSessions = new LinkedList();
        if (jsWorker.EngineType() == JsWorker.EngineType.V8) {
            str = "V8";
        } else {
            str = "QuickJS";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VMSDK_JSWorker_");
        sb.append(str);
        this.mDisplayName = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("/inspector/");
        sb2.append(jsWorker.getNativePtr());
        String strRelease = StringBuilderCache.release(sb2);
        this.mInspectorPath = strRelease;
        this.mJSWorker = jsWorker;
        this.mExactPathMatcher = new ExactPathMatcher(strRelease);
        this.mWebSocketHandler = new WebSocketHandler(new ChromeDevtoolsServer(this));
        sSocketServer.addInspectorClient(this);
    }

    @Override // com.bytedance.vmsdk.inspector_new.IInspectorSession
    public boolean onProtocolMessage(SimpleSession simpleSession, String str) {
        Iterator<IInspectorSession> it = this.mSessions.iterator();
        while (it.hasNext()) {
            if (it.next().onProtocolMessage(simpleSession, str)) {
                return true;
            }
        }
        this.mJSWorker.onInspectorMessage(str);
        return false;
    }
}
