package com.lynx.jsbridge;

import android.util.Pair;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.service.ILynxImageService;
import com.lynx.tasm.service.LynxServiceCenter;

/* loaded from: classes26.dex */
public class LynxResourceModule extends LynxContextModule {
    public ILynxImageService mImagePrefetchHelper;

    private void onErrorOccurred(LynxError lynxError) {
        this.mLynxContext.handleLynxError(lynxError);
    }

    public LynxResourceModule(LynxContext lynxContext) {
        super(lynxContext);
        ILynxImageService iLynxImageService = (ILynxImageService) LynxServiceCenter.inst().getService(ILynxImageService.class);
        this.mImagePrefetchHelper = iLynxImageService;
        if (iLynxImageService == null) {
            onErrorOccurred(new LynxError(32102, "An exception occurred when try to get image prefetch helper.", "An error occurred while attempting to create a Java object ImagePrefetchHelper through reflection. This may be due to a change in the constructor interface of ImagePrefetchHelper, or because ImagePrefetchHelper is located in a plugin that is not ready. If you are unable to resolve this issue, you can seek help from the client RD.", "error"));
        }
    }

    @LynxMethod
    public void cancelResourcePrefetch(ReadableMap readableMap, Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxResourceModule", "cancelResourcePrefetch", "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, readableMap, callback)) {
            return;
        }
        TraceEvent.beginSection("cancelResourcePrefetch");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Pair<Integer, String> pairResourcePrefetch = resourcePrefetch(readableMap, true, javaOnlyMap);
        Integer num = (Integer) pairResourcePrefetch.first;
        String str = (String) pairResourcePrefetch.second;
        TraceEvent.endSection("cancelResourcePrefetch");
        javaOnlyMap.putInt("code", num.intValue());
        javaOnlyMap.putString("msg", str);
        if (callback != null) {
            callback.invoke(javaOnlyMap);
        }
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public void requestResourcePrefetch(ReadableMap readableMap, Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxResourceModule", "requestResourcePrefetch", "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, readableMap, callback)) {
            return;
        }
        TraceEvent.beginSection("requestResourcePrefetch");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Pair<Integer, String> pairResourcePrefetch = resourcePrefetch(readableMap, false, javaOnlyMap);
        Integer num = (Integer) pairResourcePrefetch.first;
        String str = (String) pairResourcePrefetch.second;
        TraceEvent.endSection("requestResourcePrefetch");
        javaOnlyMap.putInt("code", num.intValue());
        javaOnlyMap.putString("msg", str);
        if (callback != null) {
            callback.invoke(javaOnlyMap);
        }
        lynxBridgeHook.hookReturn(null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.util.Pair<java.lang.Integer, java.lang.String> cancelResourcePrefetchInternal(java.lang.String r9, java.lang.String r10, com.lynx.react.bridge.ReadableMap r11) {
        /*
            r8 = this;
            r1 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r10.getClass()
            int r0 = r10.hashCode()
            switch(r0) {
                case 93166550: goto La8;
                case 100313435: goto L9d;
                case 112202875: goto L92;
                default: goto Lf;
            }
        Lf:
            r1 = -1
        L10:
            r7 = 32101(0x7d65, float:4.4983E-41)
            java.lang.String r6 = ""
            switch(r1) {
                case 0: goto L59;
                case 1: goto L4c;
                case 2: goto L59;
                default: goto L17;
            }
        L17:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Parameters error! Unknown type :"
            r1.append(r0)
            r1.append(r10)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L2b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "requestResourcePrefetch uri: "
            r1.<init>(r0)
            r1.append(r9)
            java.lang.String r0 = " type: "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "LynxResourceModule"
            com.lynx.tasm.base.LLog.i(r0, r1)
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r3, r6)
            return r0
        L4c:
            com.lynx.tasm.service.ILynxImageService r0 = r8.mImagePrefetchHelper
            if (r0 != 0) goto L2b
            r0 = 32102(0x7d66, float:4.4984E-41)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.String r6 = "Image prefetch helper do not exist!"
            goto L2b
        L59:
            java.lang.String r5 = "missing preloadKey!"
            if (r11 != 0) goto L63
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
        L61:
            r6 = r5
            goto L2b
        L63:
            java.lang.String r0 = "preloadKey"
            r1 = 0
            java.lang.String r4 = r11.getString(r0, r1)
            java.lang.String r0 = "videoID"
            java.lang.String r2 = r11.getString(r0, r1)
            com.lynx.tasm.service.LynxServiceCenter r1 = com.lynx.tasm.service.LynxServiceCenter.inst()
            java.lang.Class<com.lynx.tasm.service.ILynxResourceService> r0 = com.lynx.tasm.service.ILynxResourceService.class
            com.lynx.tasm.service.IServiceProvider r0 = r1.getService(r0)
            com.lynx.tasm.service.ILynxResourceService r0 = (com.lynx.tasm.service.ILynxResourceService) r0
            if (r0 != 0) goto L87
            r0 = 32103(0x7d67, float:4.4986E-41)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.String r6 = "Resource service do not exist!"
            goto L2b
        L87:
            if (r4 != 0) goto L8e
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            goto L61
        L8e:
            r0.cancelPreloadMedia(r4, r2)
            goto L2b
        L92:
            java.lang.String r0 = "video"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto Lf
            r1 = 2
            goto L10
        L9d:
            java.lang.String r0 = "image"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto Lf
            r1 = 1
            goto L10
        La8:
            java.lang.String r0 = "audio"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L10
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.jsbridge.LynxResourceModule.cancelResourcePrefetchInternal(java.lang.String, java.lang.String, com.lynx.react.bridge.ReadableMap):android.util.Pair");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.util.Pair<java.lang.Integer, java.lang.String> requestResourcePrefetchInternal(java.lang.String r16, java.lang.String r17, com.lynx.react.bridge.ReadableMap r18) {
        /*
            r15 = this;
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r3 = r17
            r3.getClass()
            int r0 = r3.hashCode()
            switch(r0) {
                case 93166550: goto Lc1;
                case 100313435: goto Lb6;
                case 112202875: goto Lab;
                default: goto L11;
            }
        L11:
            r1 = -1
        L12:
            r8 = 32101(0x7d65, float:4.4983E-41)
            java.lang.String r4 = ""
            r6 = r18
            r10 = r16
            switch(r1) {
                case 0: goto L69;
                case 1: goto L52;
                case 2: goto L69;
                default: goto L1d;
            }
        L1d:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Parameters error! Unknown type :"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L31:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "requestResourcePrefetch uri: "
            r1.<init>(r0)
            r1.append(r10)
            java.lang.String r0 = " type: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "LynxResourceModule"
            com.lynx.tasm.base.LLog.i(r0, r1)
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r2, r4)
            return r0
        L52:
            com.lynx.tasm.service.ILynxImageService r1 = r15.mImagePrefetchHelper
            if (r1 != 0) goto L5f
            r0 = 32102(0x7d66, float:4.4984E-41)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.String r4 = "Image prefetch helper do not exist!"
            goto L31
        L5f:
            com.lynx.tasm.behavior.LynxContext r0 = r15.mLynxContext
            java.lang.Object r0 = r0.getFrescoCallerContext()
            r1.prefetchImage(r10, r0, r6)
            goto L31
        L69:
            java.lang.String r7 = "missing preloadKey!"
            if (r6 != 0) goto L73
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
        L71:
            r4 = r7
            goto L31
        L73:
            java.lang.String r0 = "preloadKey"
            r1 = 0
            java.lang.String r11 = r6.getString(r0, r1)
            java.lang.String r0 = "videoID"
            java.lang.String r12 = r6.getString(r0, r1)
            java.lang.String r5 = "size"
            r0 = 512000(0x7d000, double:2.529616E-318)
            long r13 = r6.getLong(r5, r0)
            com.lynx.tasm.service.LynxServiceCenter r1 = com.lynx.tasm.service.LynxServiceCenter.inst()
            java.lang.Class<com.lynx.tasm.service.ILynxResourceService> r0 = com.lynx.tasm.service.ILynxResourceService.class
            com.lynx.tasm.service.IServiceProvider r9 = r1.getService(r0)
            com.lynx.tasm.service.ILynxResourceService r9 = (com.lynx.tasm.service.ILynxResourceService) r9
            if (r9 != 0) goto La0
            r0 = 32103(0x7d67, float:4.4986E-41)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.String r4 = "Resource service do not exist!"
            goto L31
        La0:
            if (r11 != 0) goto La7
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            goto L71
        La7:
            r9.preloadMedia(r10, r11, r12, r13)
            goto L31
        Lab:
            java.lang.String r0 = "video"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L11
            r1 = 2
            goto L12
        Lb6:
            java.lang.String r0 = "image"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L11
            r1 = 1
            goto L12
        Lc1:
            java.lang.String r0 = "audio"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L12
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.jsbridge.LynxResourceModule.requestResourcePrefetchInternal(java.lang.String, java.lang.String, com.lynx.react.bridge.ReadableMap):android.util.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.util.Pair<java.lang.Integer, java.lang.String> resourcePrefetch(com.lynx.react.bridge.ReadableMap r19, boolean r20, com.lynx.react.bridge.JavaOnlyMap r21) {
        /*
            r18 = this;
            r13 = 0
            java.lang.Integer r17 = java.lang.Integer.valueOf(r13)
            java.lang.String r0 = "data"
            r12 = 0
            r1 = r19
            com.lynx.react.bridge.ReadableArray r11 = r1.getArray(r0, r12)
            java.lang.String r15 = "cancel"
            java.lang.String r16 = "request"
            java.lang.String r10 = "actionType"
            java.lang.String r9 = "error"
            r0 = 32101(0x7d65, float:4.4983E-41)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            r14 = r18
            if (r11 != 0) goto L3d
            com.lynx.tasm.LynxError r2 = new com.lynx.tasm.LynxError
            int r1 = r8.intValue()
            java.lang.String r0 = "Please check the parameters passed to Lynx resource prefetch module."
            java.lang.String r6 = "Parameters error in Lynx resource prefetch module! Value of 'data' should be an array."
            r2.<init>(r1, r6, r0, r9)
            if (r20 != 0) goto L31
            r15 = r16
        L31:
            r2.addCustomInfo(r10, r15)
            r14.onErrorOccurred(r2)
        L37:
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r8, r6)
            return r0
        L3d:
            com.lynx.react.bridge.JavaOnlyArray r7 = new com.lynx.react.bridge.JavaOnlyArray
            r7.<init>()
        L42:
            int r0 = r11.size()
            java.lang.String r6 = ""
            if (r13 >= r0) goto Lc7
            com.lynx.react.bridge.JavaOnlyMap r5 = new com.lynx.react.bridge.JavaOnlyMap
            r5.<init>()
            com.lynx.react.bridge.ReadableType r1 = r11.getType(r13)
            com.lynx.react.bridge.ReadableType r0 = com.lynx.react.bridge.ReadableType.Map
            if (r1 == r0) goto L90
            java.lang.String r0 = "Parameters error in Lynx resource prefetch module! The prefetch data should be a map."
        L59:
            r1 = r8
        L5a:
            int r2 = r1.intValue()
            if (r2 == 0) goto L79
            com.lynx.tasm.LynxError r4 = new com.lynx.tasm.LynxError
            int r3 = r1.intValue()
            java.lang.String r2 = "If it is a parameter error, please check the parameters passed in. If the Resource service does not exist, it may be due to an error that occurred while creating the resource service through reflection. Please contact the client RD for help."
            r4.<init>(r3, r0, r2, r9)
            java.lang.String r2 = "resourceUri"
            r4.addCustomInfo(r2, r6)
            if (r20 == 0) goto L8d
            r2 = r15
        L73:
            r4.addCustomInfo(r10, r2)
            r14.onErrorOccurred(r4)
        L79:
            java.lang.String r2 = "code"
            int r1 = r1.intValue()
            r5.putInt(r2, r1)
            java.lang.String r1 = "msg"
            r5.putString(r1, r0)
            r7.pushMap(r5)
            int r13 = r13 + 1
            goto L42
        L8d:
            r2 = r16
            goto L73
        L90:
            com.lynx.react.bridge.ReadableMap r1 = r11.getMap(r13)
            java.lang.String r4 = "uri"
            java.lang.String r6 = r1.getString(r4, r12)
            java.lang.String r3 = "type"
            java.lang.String r2 = r1.getString(r3, r12)
            java.lang.String r0 = "params"
            com.lynx.react.bridge.ReadableMap r0 = r1.getMap(r0, r12)
            if (r6 == 0) goto Lc4
            if (r2 == 0) goto Lc4
            if (r20 == 0) goto Lbf
            android.util.Pair r0 = r14.cancelResourcePrefetchInternal(r6, r2, r0)
        Lb0:
            java.lang.Object r1 = r0.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r0 = r0.second
            java.lang.String r0 = (java.lang.String) r0
            r5.putString(r4, r6)
            r5.putString(r3, r2)
            goto L5a
        Lbf:
            android.util.Pair r0 = r14.requestResourcePrefetchInternal(r6, r2, r0)
            goto Lb0
        Lc4:
            java.lang.String r0 = "Parameters error in Lynx resource prefetch module! 'uri' or 'type' is null."
            goto L59
        Lc7:
            java.lang.String r0 = "details"
            r1 = r21
            r1.putArray(r0, r7)
            r8 = r17
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.jsbridge.LynxResourceModule.resourcePrefetch(com.lynx.react.bridge.ReadableMap, boolean, com.lynx.react.bridge.JavaOnlyMap):android.util.Pair");
    }
}
