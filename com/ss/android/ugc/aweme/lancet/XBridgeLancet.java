package com.ss.android.ugc.aweme.lancet;

import X.C1518930pWK;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.IUITrackerUserService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes26.dex */
public class XBridgeLancet {
    public void report(C1518930pWK c1518930pWK) {
        Origin.callVoid();
        ServiceManager.get().getService(IUITrackerUserService.class);
    }

    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        boolean zBooleanValue;
        String url = webView.getUrl();
        String name = This.get().getClass().getName();
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!TextUtils.isEmpty(url)) {
            iUITrackerServiceLIZ.collectJSBInfo(url, "webview", "inputTypeFile", name);
        }
        try {
            try {
                zBooleanValue = ((Boolean) Origin.call()).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.xbr7", "osficho1", "java/lang/Exception", ProfileManager.VERSION);
                zBooleanValue = false;
                if (!TextUtils.isEmpty(url)) {
                }
            }
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            return zBooleanValue;
        } catch (Throwable th) {
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0089 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, java.util.Map<java.lang.String, java.lang.Object> r12, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r13) {
        /*
            r10 = this;
            java.lang.String r8 = ""
            com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
            java.lang.String r9 = r0.getMethodName()
            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r2 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
            com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
            java.lang.String r1 = r0.LIZLLL()
            r0 = 0
            r2.setCurrentJsbUrl(r9, r1, r0)
            com.bytedance.timon.douyin.IUITrackerService r6 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
            boolean r0 = r6.enableJsbHook()
            if (r0 != 0) goto L28
            me.ele.lancet.base.Origin.callVoid()
            return
        L28:
            java.lang.Object r0 = me.ele.lancet.base.This.get()
            java.lang.Class r0 = r0.getClass()
            java.lang.String r7 = r0.getName()
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L66
            boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L66
            if (r0 == 0) goto L4c
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L66
            android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L66
            java.lang.String r5 = r0.getUrl()     // Catch: java.lang.Exception -> L66
            if (r5 != 0) goto L49
            r5 = r8
        L49:
            java.lang.String r8 = "webview"
            goto L75
        L4c:
            com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L66
            com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L66
            if (r1 != r0) goto L64
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L66
            com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L66
            java.lang.String r5 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L66
            if (r5 != 0) goto L61
            r5 = r8
        L61:
            java.lang.String r8 = "lynx"
            goto L75
        L64:
            r1 = r8
            goto L77
        L66:
            r4 = move-exception
            r5 = r8
            goto L6a
        L69:
            r4 = move-exception
        L6a:
            java.lang.String r3 = "c.s.a.u.aw.la.xbr7"
            java.lang.String r2 = "rea1h"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L75:
            r1 = r8
            r8 = r5
        L77:
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L80
            r6.collectJSBInfo(r8, r1, r9, r7)
        L80:
            me.ele.lancet.base.Origin.callVoid()     // Catch: java.lang.Throwable -> L8d
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L8c
            r6.removeJSBInfo()
        L8c:
            return
        L8d:
            r1 = move-exception
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L97
            r6.removeJSBInfo()
        L97:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lancet.XBridgeLancet.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
    }
}
