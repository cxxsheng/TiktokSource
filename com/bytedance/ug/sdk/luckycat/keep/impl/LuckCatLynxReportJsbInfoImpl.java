package com.bytedance.ug.sdk.luckycat.keep.impl;

import X.C1512090pLI;
import X.C1512100pLJ;
import android.text.TextUtils;
import com.bytedance.android.monitorV2.entity.JsbErrorData;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.bytedance.sdk.bridge.model.BridgeMonitorInfo;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.api.lynx.ILuckCatReportJSBInfoAPI;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes26.dex */
public final class LuckCatLynxReportJsbInfoImpl implements ILuckCatReportJSBInfoAPI {
    @Override // com.bytedance.ug.sdk.luckycat.api.lynx.ILuckCatReportJSBInfoAPI
    public void reportJSBError(BridgeMonitorInfo bridgeMonitorInfo) {
        LynxView lynxView;
        IBridgeContext iBridgeContext = bridgeMonitorInfo.iBridgeContext;
        if (iBridgeContext instanceof C1512090pLI) {
            IWebView iWebView = iBridgeContext.getIWebView();
            if (iWebView instanceof C1512100pLJ) {
                LynxContext lynxContext = ((C1512100pLJ) iWebView).d;
                Object tag = null;
                if (lynxContext != null) {
                    lynxView = lynxContext.getLynxView();
                } else {
                    lynxView = null;
                }
                JsbErrorData jsbErrorData = new JsbErrorData();
                jsbErrorData.setBridgeName(bridgeMonitorInfo.bridgeName);
                jsbErrorData.setErrorActivity(bridgeMonitorInfo.errorActivity);
                jsbErrorData.setErrorCode(bridgeMonitorInfo.errorCode);
                jsbErrorData.setErrorMessage(bridgeMonitorInfo.errorMessage);
                jsbErrorData.setSync(bridgeMonitorInfo.isSync);
                if (lynxView != null) {
                    tag = lynxView.getTag(R.id.p_o_res_0x7f0a6bd3);
                }
                if ((tag instanceof String) && TextUtils.equals("lynxview_tag", (CharSequence) tag)) {
                    LynxViewMonitor.Companion.getINSTANCE().reportJsbError(lynxView, jsbErrorData);
                }
            }
        }
    }
}
