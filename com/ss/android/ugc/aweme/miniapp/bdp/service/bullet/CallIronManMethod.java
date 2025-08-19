package com.ss.android.ugc.aweme.miniapp.bdp.service.bullet;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.miniapp.bdp.service.bullet.AbsCallIronManMethodMethodIDL;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CallIronManMethod extends AbsCallIronManMethodMethodIDL {
    public final CallIronManMethod$mAsyncApiHandleExecutor$1 d = new IAsyncApiHandleScheduler() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.bullet.CallIronManMethod$mAsyncApiHandleExecutor$1
        public final GroupConfig LIZ = BdpTask.Companion.produceGroup(1);

        /* JADX WARN: Removed duplicated region for block: B:19:0x0055 A[ADDED_TO_REGION, REMOVE] */
        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void scheduleHandle(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity r5, java.lang.Runnable r6) {
            /*
                r4 = this;
                java.lang.String r0 = "apiInfoEntity"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.lang.String r0 = "asyncApiHandleRunnable"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                com.bytedance.bdp.appbase.base.bdptask.BdpTask$Builder r3 = new com.bytedance.bdp.appbase.base.bdptask.BdpTask$Builder
                r3.<init>()
                java.lang.String r2 = r5.getScheduler()
                int r1 = r2.hashCode()
                r0 = -902265784(0xffffffffca388448, float:-3023122.0)
                if (r1 == r0) goto L47
                r0 = 3343801(0x3305b9, float:4.685663E-39)
                if (r1 == r0) goto L3b
                r0 = 3446812(0x34981c, float:4.830012E-39)
                if (r1 != r0) goto L55
                java.lang.String r0 = "pool"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L55
                r3.onOWN()
            L31:
                r3.runnable(r6)
                r3.nonCancel()
                r3.start()
                return
            L3b:
                java.lang.String r0 = "main"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L55
                r3.onMain()
                goto L31
            L47:
                java.lang.String r0 = "single"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L55
                com.bytedance.bdp.appbase.base.bdptask.GroupConfig r0 = r4.LIZ
                r3.group(r0)
                goto L31
            L55:
                r3.onOWN()
                goto L31
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.bdp.service.bullet.CallIronManMethod$mAsyncApiHandleExecutor$1.scheduleHandle(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity, java.lang.Runnable):void");
        }
    };
    public final CallIronManMethod$mSendDataToOtherRuntime$1 e = new IApiRuntimeBase() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.bullet.CallIronManMethod$mSendDataToOtherRuntime$1
        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
        public final int getRuntimeId() {
            return 0;
        }

        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
        public final String getType() {
            return "WEB_BRIDGE";
        }

        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
        public final ApiInvokeResult handleApiInvoke(ApiInvokeInfo invokeApiInfo) {
            Intrinsics.checkNotNullParameter(invokeApiInfo, "invokeApiInfo");
            return ApiInvokeResult.ASYNC_HANDLE;
        }
    };

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public static void LIZJ(String result, CompletionBlock callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(result, "result");
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) AbsCallIronManMethodMethodIDL.CallIronManMethodResultModel.class);
        ((AbsCallIronManMethodMethodIDL.CallIronManMethodResultModel) xBaseModelCreateXModel).setResult(result);
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        BdpLogger.d("OneBullet_JSB_CallIronManMethod", result);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r22, com.bytedance.ies.xbridge.model.idl.CompletionBlock r23, com.bytedance.ies.xbridge.XBridgePlatformType r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.bdp.service.bullet.CallIronManMethod.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
