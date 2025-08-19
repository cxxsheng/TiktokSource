package com.bytedance.minigame.merge.appbase.service.protocol.share;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.minigame.merge.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.minigame.merge.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class ShareService extends ContextService<BdpAppContext> {

    public interface OnGetShareInfoListener {
        void onFail(String str);

        void onSuccess(JSONObject jSONObject);
    }

    public interface ShareAppMessageListener {
        void onCancel();

        void onFail(int i);

        void onInternalError(String str);

        void onNativeException(Throwable th);

        void onSuccess();

        void onSuccess(SandboxJsonObject sandboxJsonObject);
    }

    /* loaded from: classes30.dex */
    public interface ShareInterceptor {
        boolean onIntercept(boolean z, JSONObject jSONObject, String str);
    }

    public abstract void clearShareInterceptor();

    public abstract void getShareInfo(String str, boolean z, OnGetShareInfoListener onGetShareInfoListener);

    public abstract void getShareInfoForUnity(String str, boolean z, OnGetShareInfoListener onGetShareInfoListener);

    public abstract ShareInterceptor getShareInterceptor();

    public abstract void registerScreenshotObserver();

    public abstract void shareAppMessage(ShareAppMessageEntity shareAppMessageEntity, String str, ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> extendDataFetchListener);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
