package com.bytedance.bdp.app.interactgame.biz.ime;

import X.AbstractC493420JGn;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.bdp.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractShareServiceImpl extends ShareService {
    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void addGlobalShareListener(AbstractC493420JGn shareObserver) {
        Intrinsics.checkNotNullParameter(shareObserver, "shareObserver");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void clearShareInterceptor() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void getShareInfo(String channel, String from, ShareService.OnGetShareInfoListener onGetShareInfoListener) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public ShareService.ShareInterceptor getShareInterceptor() {
        return null;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void removeGlobalShareListener(AbstractC493420JGn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void setSharePosition(String position) {
        Intrinsics.checkNotNullParameter(position, "position");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void shareAppMessage(ShareAppMessageEntity shareAppMessageEntity, String originParam, ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> shareAppMessageListener) {
        Intrinsics.checkNotNullParameter(shareAppMessageEntity, "shareAppMessageEntity");
        Intrinsics.checkNotNullParameter(originParam, "originParam");
        Intrinsics.checkNotNullParameter(shareAppMessageListener, "shareAppMessageListener");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public void shareAppMessageV2(ShareAppMessageEntity shareAppMessageEntity, String originParam, ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> shareAppMessageListener) {
        Intrinsics.checkNotNullParameter(shareAppMessageEntity, "shareAppMessageEntity");
        Intrinsics.checkNotNullParameter(originParam, "originParam");
        Intrinsics.checkNotNullParameter(shareAppMessageListener, "shareAppMessageListener");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService
    public boolean showShareButton() {
        if (getAppContext().getAppInfo().getShareLevel() == 3 || !getAppContext().getAppInfo().isInteractGame()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractShareServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
