package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsOperateCloudSocketTaskApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OperateCloudSocketTaskApiHandler extends AbsOperateCloudSocketTaskApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateCloudSocketTaskApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0152, code lost:
    
        if (r9.equals("exit_group") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x015c, code lost:
    
        if (r9.equals("join_group") == false) goto L4;
     */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.OperateCloudSocketTaskApiHandler$handleApi$5] */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsOperateCloudSocketTaskApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleApi(com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsOperateCloudSocketTaskApiHandler.ParamParser r15, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r16) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.OperateCloudSocketTaskApiHandler.handleApi(com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsOperateCloudSocketTaskApiHandler$ParamParser, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }
}
