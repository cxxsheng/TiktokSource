package com.lynx.tasm;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.common.LepusBuffer;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.service.security.ILynxSecurityService;
import com.lynx.tasm.service.security.SecurityResult;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes26.dex */
public final class TemplateBundle {
    public String errorMsg;
    public Map<String, Object> extraInfo;
    public long nativePtr;
    public final PageConfig pageConfig;
    public final int templateSize;
    public final String url;

    public static native boolean nativeConstructContext(long j, int i);

    public static native boolean nativeGetContainsElementTree(long j);

    public static native Object nativeGetExtraInfo(long j);

    public static native void nativeInitWithOption(long j, int i, boolean z);

    public static native long nativeParseTemplate(byte[] bArr, Object[] objArr);

    public static native void nativePostJsCacheGenerationTask(long j, String str, boolean z);

    public static native void nativeReleaseBundle(long j);

    public void finalize() {
        release();
    }

    public String getErrorMessage() {
        return this.errorMsg;
    }

    public long getNativePtr() {
        return this.nativePtr;
    }

    public PageConfig getPageConfig() {
        return this.pageConfig;
    }

    public int getTemplateSize() {
        return this.templateSize;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean constructContext() {
        return constructContext(1);
    }

    public static boolean checkIfEnvPrepared() {
        return LynxEnv.inst().isNativeLibraryLoaded();
    }

    public boolean isValid() {
        if (this.nativePtr != 0) {
            return true;
        }
        return false;
    }

    public boolean isElementBundleValid() {
        if (checkIfEnvPrepared() && isValid()) {
            return nativeGetContainsElementTree(this.nativePtr);
        }
        return false;
    }

    public void release() {
        if (checkIfEnvPrepared()) {
            long j = this.nativePtr;
            if (j != 0) {
                nativeReleaseBundle(j);
                this.nativePtr = 0L;
            }
        }
    }

    public Map<String, Object> getExtraInfo() {
        if (this.extraInfo == null && checkIfEnvPrepared() && isValid()) {
            this.extraInfo = new HashMap();
            Object objNativeGetExtraInfo = nativeGetExtraInfo(this.nativePtr);
            if (objNativeGetExtraInfo instanceof Map) {
                this.extraInfo.putAll((Map) objNativeGetExtraInfo);
            }
        }
        return this.extraInfo;
    }

    public static TemplateBundle fromTemplate(byte[] bArr) {
        return internalBuildTemplate(bArr, null);
    }

    public static Object decodeByteBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            return LepusBuffer.INSTANCE.decodeMessage(byteBuffer);
        }
        return null;
    }

    private void initWithOption(TemplateBundleOption templateBundleOption) {
        if (isValid() && templateBundleOption != null) {
            nativeInitWithOption(this.nativePtr, templateBundleOption.getContextPoolSize(), templateBundleOption.getEnableContextAutoRefill());
        }
    }

    public boolean constructContext(int i) {
        if (checkIfEnvPrepared() && isValid() && nativeConstructContext(this.nativePtr, i)) {
            return true;
        }
        return false;
    }

    public static TemplateBundle fromTemplate(byte[] bArr, TemplateBundleOption templateBundleOption) {
        TemplateBundle templateBundleInternalBuildTemplate = internalBuildTemplate(bArr, templateBundleOption.getUrl());
        templateBundleInternalBuildTemplate.initWithOption(templateBundleOption);
        return templateBundleInternalBuildTemplate;
    }

    public static TemplateBundle fromNative(long j, ReadableMap readableMap) {
        String str;
        if (j == 0) {
            str = "native TemplateBundle doesn't exist";
        } else {
            str = null;
        }
        return new TemplateBundle(j, 0, null, str, readableMap);
    }

    public void postJsCacheGenerationTask(String str, boolean z) {
        if (isValid() && !TextUtils.isEmpty(str)) {
            nativePostJsCacheGenerationTask(getNativePtr(), str, z);
        }
    }

    public static TemplateBundle internalBuildTemplate(byte[] bArr, String str) {
        TemplateBundle templateBundle = null;
        if (bArr != null) {
            TraceEvent.beginSection("TemplateBundle.fromTemplate");
            if (checkIfEnvPrepared()) {
                ILynxSecurityService iLynxSecurityService = (ILynxSecurityService) LynxServiceCenter.inst().getService(ILynxSecurityService.class);
                if (iLynxSecurityService != null) {
                    SecurityResult securityResultVerifyTASM = iLynxSecurityService.verifyTASM(null, bArr, str, ILynxSecurityService.LynxTasmType.TYPE_TEMPLATE);
                    if (!securityResultVerifyTASM.isVerified()) {
                        int length = bArr.length;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("template verify failed, error message: ");
                        sb.append(securityResultVerifyTASM.getErrorMsg());
                        return new TemplateBundle(0L, length, str, StringBuilderCache.release(sb), null);
                    }
                }
                Object[] objArr = new Object[2];
                templateBundle = new TemplateBundle(nativeParseTemplate(bArr, objArr), bArr.length, str, (String) objArr[0], (ReadableMap) objArr[1]);
            } else {
                templateBundle = new TemplateBundle(0L, bArr.length, str, "Lynx Env is not prepared", null);
            }
            TraceEvent.endSection("TemplateBundle.fromTemplate");
        }
        return templateBundle;
    }

    public TemplateBundle(long j, int i, String str, String str2, ReadableMap readableMap) {
        this.nativePtr = j;
        this.templateSize = i;
        this.url = str;
        this.errorMsg = str2;
        this.pageConfig = new PageConfig(readableMap);
    }
}
