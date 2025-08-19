package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.network.mime.FileRequestBody;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.MimeTypeUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCloudUploadFileApiHandler;
import com.minigame.merge.interactgame.cloud.AwemeCloudConstant$Action;
import com.minigame.merge.interactgame.cloud.AwemeCloudRequester;
import java.io.File;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS184S0400000_47;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CloudUploadFileApiHandler extends AbsCloudUploadFileApiHandler {
    public final String TAG;
    public final Lazy uploadLimit$delegate;

    public final int getUploadLimit() {
        return ((Number) this.uploadLimit$delegate.getValue()).intValue();
    }

    public final BdpNetHeaders buildRequestHeaders() {
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
        String openId = ((SandboxAppService) getContext().getService(SandboxAppService.class)).getOpenId();
        if (openId != null) {
            builder.addHeader("x-tos-meta-openid", openId);
        }
        return builder.build();
    }

    public final BdpRequestBody buildRequestBody(File file) {
        String mimeType = MimeTypeUtil.getMimeType(file);
        Intrinsics.checkNotNullExpressionValue(mimeType, "getMimeType(uploadFile)");
        return new FileRequestBody(mimeType, file);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudUploadFileApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "CloudUploadFileApiHandler";
        this.uploadLimit$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 341));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003d  */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCloudUploadFileApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleApi(com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCloudUploadFileApiHandler.ParamParser r8, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r9) {
        /*
            r7 = this;
            java.lang.String r0 = "paramParser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "apiInvokeInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r3 = r7.TAG
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "envId: "
            r4.<init>(r0)
            java.lang.String r0 = r8.envID
            r4.append(r0)
            java.lang.String r6 = ", "
            r4.append(r6)
            java.lang.Integer r5 = r8.uploadTaskId
            if (r5 == 0) goto L3d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "downloadTaskId: "
            r1.append(r0)
            int r0 = r5.intValue()
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L3f
        L3d:
            java.lang.String r0 = ""
        L3f:
            r4.append(r0)
            java.lang.String r0 = "cloudPath: "
            r4.append(r0)
            java.lang.String r0 = r8.cloudPath
            r4.append(r0)
            java.lang.String r0 = ", filePath: "
            r4.append(r0)
            java.lang.String r0 = r8.filePath
            r4.append(r0)
            java.lang.String r0 = ", timeout: "
            r4.append(r0)
            java.lang.Long r0 = r8.timeout
            long r0 = r0.longValue()
            r4.append(r0)
            java.lang.String r1 = r4.toString()
            r0 = 0
            r2[r0] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r2)
            com.bytedance.bdp.appbase.base.bdptask.BdpTask$TaskType r2 = com.bytedance.bdp.appbase.base.bdptask.BdpTask.TaskType.IO
            kotlin.jvm.internal.ALambdaS320S0300000_47 r1 = new kotlin.jvm.internal.ALambdaS320S0300000_47
            r0 = 15
            r1.<init>(r7, r8, r9, r0)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.execute(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudUploadFileApiHandler.handleApi(com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCloudUploadFileApiHandler$ParamParser, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }

    public final void realCall(AbsCloudUploadFileApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo, String str) throws IOException {
        String str2 = paramParser.filePath;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.filePath");
        PathService pathService = (PathService) getContext().getService(PathService.class);
        File file = new File(pathService.toRealPath(str2)).getCanonicalFile();
        Intrinsics.checkNotNullExpressionValue(file, "file");
        if (!pathService.isReadable(file)) {
            callbackFilePathPermissionDenied(str2);
            return;
        }
        if (pathService.isDirCodeRootPath(str2)) {
            pathService.syncExtractFile(str2);
        }
        if (!file.exists()) {
            callbackNoFileExist(str2);
            return;
        }
        if (!file.isFile()) {
            callbackOperationNotPermitted(str2);
            return;
        }
        BdpAppContext context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        AwemeCloudRequester awemeCloudRequester = new AwemeCloudRequester(context);
        String str3 = paramParser.envID;
        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.envID");
        String str4 = paramParser.cloudPath;
        Intrinsics.checkNotNullExpressionValue(str4, "paramParser.cloudPath");
        awemeCloudRequester.LIZJ(str3, str4, AwemeCloudConstant$Action.PUT, str).map(new ALambdaS184S0400000_47(this, paramParser, file, apiInvokeInfo, 2)).start();
    }
}
