package com.lynx.tasm.core.resource;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxInfoReportHelper;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.service.security.ILynxSecurityService;

/* loaded from: classes26.dex */
public class TemplateResourceCallback extends GuardedResourceCallback {
    public final LynxInfoReportHelper mReportHelper;
    public final int mResourceType;
    public final long mResponseHandler;

    public TemplateResourceCallback(String str, long j, LynxInfoReportHelper lynxInfoReportHelper, int i) {
        super(str);
        this.mResponseHandler = j;
        this.mReportHelper = lynxInfoReportHelper;
        this.mResourceType = i;
    }

    public void onTemplateLoaded(boolean z, byte[] bArr, TemplateBundle templateBundle, String str) {
        boolean z2;
        long nativePtr;
        ILynxSecurityService iLynxSecurityService;
        ILynxSecurityService.LynxTasmType lynxTasmType;
        String strRelease = str;
        if (!EnsureInvokedOnce()) {
            return;
        }
        boolean z3 = true;
        int i = 0;
        if (bArr != null && bArr.length > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (templateBundle == null || !templateBundle.isValid()) {
            z3 = false;
        }
        if (z && (z2 || z3)) {
            LynxInfoReportHelper lynxInfoReportHelper = this.mReportHelper;
            if (lynxInfoReportHelper != null) {
                lynxInfoReportHelper.reportLynxCrashContext("last_lynx_async_component_url", this.mUrl);
            }
            if (!z3 && z2 && (iLynxSecurityService = (ILynxSecurityService) LynxServiceCenter.inst().getService(ILynxSecurityService.class)) != null) {
                if (this.mResourceType == 15) {
                    lynxTasmType = ILynxSecurityService.LynxTasmType.TYPE_TEMPLATE;
                } else {
                    lynxTasmType = ILynxSecurityService.LynxTasmType.TYPE_DYNAMIC_COMPONENT;
                }
                if (!iLynxSecurityService.verifyTASM(null, bArr, this.mUrl, lynxTasmType).isVerified()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tasm verify failed, url: ");
                    sb.append(this.mUrl);
                    strRelease = StringBuilderCache.release(sb);
                    z = false;
                }
            }
        }
        long j = this.mResponseHandler;
        if (z3) {
            nativePtr = templateBundle.getNativePtr();
        } else {
            nativePtr = 0;
        }
        if (!z) {
            i = -1;
        }
        LynxResourceLoader.nativeInvokeCallback(j, bArr, nativePtr, i, strRelease);
    }
}
