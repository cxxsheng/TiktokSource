package com.bytedance.minigame.merge.appbase.service.protocol.announcement;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class AnnouncementService extends ContextService<BdpAppContext> {

    public interface AncCallBack {
        void onDismiss(boolean z);

        void onShow();
    }

    public abstract boolean isFirstFrameReady();

    public abstract void loadAncInfo();

    public abstract void setAncCallBack(AncCallBack ancCallBack);

    public abstract void setFirstFrameReady(boolean z);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnouncementService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
