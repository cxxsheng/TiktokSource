package com.ss.android.cert.manager.jsb;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.ss.android.cert.manager.BytedCertSdkInitParam;
import com.ss.android.cert.manager.jsb.idl.AbsCertOpenByteCertMethodIDL;

/* loaded from: classes40.dex */
public final class CertOpenByteCertMethod$handle$certLoadCallback$1 implements BytedCertSdkInitParam.PluginParams.PluginPreloadCallback {
    public final /* synthetic */ IBDXBridgeContext $bridgeContext;
    public final /* synthetic */ CompletionBlock $callback;
    public final /* synthetic */ AbsCertOpenByteCertMethodIDL.CertOpenByteCertParamModel $params;
    public final /* synthetic */ BytedCertSdkInitParam.PluginParams $pluginParams;
    public final /* synthetic */ CertOpenByteCertMethod this$0;

    public CertOpenByteCertMethod$handle$certLoadCallback$1(CertOpenByteCertMethod certOpenByteCertMethod, BytedCertSdkInitParam.PluginParams pluginParams, IBDXBridgeContext iBDXBridgeContext, AbsCertOpenByteCertMethodIDL.CertOpenByteCertParamModel certOpenByteCertParamModel, CompletionBlock completionBlock) {
        this.this$0 = certOpenByteCertMethod;
        this.$pluginParams = pluginParams;
        this.$bridgeContext = iBDXBridgeContext;
        this.$params = certOpenByteCertParamModel;
        this.$callback = completionBlock;
    }

    @Override // com.ss.android.cert.manager.BytedCertSdkInitParam.PluginParams.PluginPreloadCallback
    public final void onFinish(boolean z, boolean z2) {
        BytedCertSdkInitParam.PluginParams.PluginPreloadCallback pluginPreloadCallback = new BytedCertSdkInitParam.PluginParams.PluginPreloadCallback() { // from class: com.ss.android.cert.manager.jsb.CertOpenByteCertMethod$handle$certLoadCallback$1$aliyunLoadCallback$1
            @Override // com.ss.android.cert.manager.BytedCertSdkInitParam.PluginParams.PluginPreloadCallback
            public final void onFinish(boolean z3, boolean z4) {
                if (this.this$0.$pluginParams.isCertPluginLoaded() && this.this$0.$pluginParams.isAliyunPluginLoaded()) {
                    CertOpenByteCertMethod$handle$certLoadCallback$1 certOpenByteCertMethod$handle$certLoadCallback$1 = this.this$0;
                    certOpenByteCertMethod$handle$certLoadCallback$1.this$0.openByteCert(certOpenByteCertMethod$handle$certLoadCallback$1.$bridgeContext, certOpenByteCertMethod$handle$certLoadCallback$1.$params, certOpenByteCertMethod$handle$certLoadCallback$1.$callback);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(this.this$0.$callback, 0, "preload plugin fail", null, 4, null);
                }
            }
        };
        if (this.$pluginParams.isAliyunPluginLoaded()) {
            pluginPreloadCallback.onFinish(true, false);
        } else {
            this.$pluginParams.tryPreloadAliyunPlugin(pluginPreloadCallback);
        }
    }
}
