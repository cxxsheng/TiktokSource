package com.bytedance.bdp.appbase.service.protocol.share;

import X.AbstractC493420JGn;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.bdp.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class ShareService extends ContextService<BdpAppContext> {

    public interface OnGetShareInfoListener {
        void LIZ(String str, ShareAppMsgError shareAppMsgError);

        void onSuccess(JSONObject jSONObject);
    }

    /* loaded from: classes30.dex */
    public interface ShareInterceptor {
        void LIZ(boolean z, JSONObject jSONObject, String str, ShareAppMsgError shareAppMsgError);
    }

    public abstract void addGlobalShareListener(AbstractC493420JGn abstractC493420JGn);

    public abstract void clearShareInterceptor();

    public abstract void getShareInfo(String str, String str2, OnGetShareInfoListener onGetShareInfoListener);

    public abstract ShareInterceptor getShareInterceptor();

    public abstract void removeGlobalShareListener(AbstractC493420JGn abstractC493420JGn);

    public abstract void setSharePosition(String str);

    public abstract void shareAppMessage(ShareAppMessageEntity shareAppMessageEntity, String str, ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> extendDataFetchListener);

    public abstract void shareAppMessageV2(ShareAppMessageEntity shareAppMessageEntity, String str, ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> extendDataFetchListener);

    public abstract boolean showShareButton();

    public boolean hitMoreMenuShareAbTest() {
        return !getAppContext().getAppInfo().isInteractGame();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
