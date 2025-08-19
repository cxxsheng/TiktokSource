package com.bytedance.minigame.nativegame.handler;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCheckFollowAwemeStateApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CheckBindAwemeApiHandler extends AbsCheckFollowAwemeStateApiHandler {
    public final String TAG;

    private final boolean isDouyin(String str) {
        if (str == null) {
            return false;
        }
        return Intrinsics.areEqual(str, "1128");
    }

    private final boolean isDouyinLite(String str) {
        if (str == null) {
            return false;
        }
        return Intrinsics.areEqual(str, "2329");
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String appId = HostAppInfoUtil.getHostInfo().getAppId();
        if (!isDouyin(appId) && !isDouyinLite(appId)) {
            callbackFeatureNotSupport();
        } else {
            ((AwemeService) getContext().getService(AwemeService.class)).getFollowAwemeModel(new AwemeCallback() { // from class: com.bytedance.minigame.nativegame.handler.CheckBindAwemeApiHandler.handleApi.1
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
                public void onFailure(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    CheckBindAwemeApiHandler.this.callbackFailure(msg);
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
                public void onSuccess(FollowAwemeModel awemeModel) {
                    Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
                    String uid = awemeModel.getUid();
                    String secUid = awemeModel.getSecUid();
                    String str = CheckBindAwemeApiHandler.this.TAG;
                    boolean z = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CheckBindAwemeApiHandler ： onBindAwemeResult : ");
                    sb.append(uid);
                    sb.append(' ');
                    sb.append(secUid);
                    BdpLogger.i(str, StringBuilderCache.release(sb));
                    if ((TextUtils.isEmpty(uid) || TextUtils.equals("0", uid)) && TextUtils.isEmpty(secUid)) {
                        z = false;
                    }
                    SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                    sandboxJsonObject.put("result", Boolean.valueOf(z));
                    CheckBindAwemeApiHandler.this.callbackOk(sandboxJsonObject);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckBindAwemeApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "CheckBindAwemeApiHandler";
    }
}
