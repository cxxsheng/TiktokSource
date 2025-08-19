package com.bytedance.bdp.app.interactgame.inner;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.CoreEventService;
import com.bytedance.bdp.appbase.service.protocol.domains.DomainService;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.util.JsErrorEventSender;
import com.tt.miniapp.util.JsRuntimeErrorReporter;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractInnerService extends InnerService {
    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public boolean closeModalWebView(int i) {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void openModalWebView(String str, InnerService.ICallbackResult callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void operateModalWebViewShowState(Integer num, boolean z, InnerService.ICallbackResult callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void preloadMiniProgram(String str, InnerService.ICallbackResult callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void showErrorPage(String errorPageType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(errorPageType, "errorPageType");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public List<String> getCanJumpOtherMiniAppList() {
        Map<String, List<String>> domainMap = ((DomainService) getAppContext().getService(DomainService.class)).getDomainMap();
        if (domainMap != null) {
            return domainMap.get("appids");
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public JSONObject getNetCommonParams() {
        return ((CoreEventService) getAppContext().getService(CoreEventService.class)).getCommonParams(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractInnerService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void reportJsRuntimeError(InnerService.JsRuntimeError jsRuntimeError) {
        Intrinsics.checkNotNullParameter(jsRuntimeError, "jsRuntimeError");
        JsRuntimeErrorReporter.getInstance().report(getAppContext(), jsRuntimeError);
        JsErrorEventSender.sendJSErrorEvent(getAppContext(), jsRuntimeError.getMessage(), jsRuntimeError.getErrorType(), jsRuntimeError.getSource(), 1, null);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.inner.InnerService
    public void sendMsgToJsCore(String event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore(event, str);
    }
}
