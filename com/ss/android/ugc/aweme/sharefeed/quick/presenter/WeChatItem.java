package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.C1084180eD7;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class WeChatItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "WeChatItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new C1084180eD7() { // from class: X.0eD8
            /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
            @Override // X.AbstractC1088120eJT
            public final boolean k0(ShareChannelModel channelModel, InterfaceC1428105bg callBack) {
                Intrinsics.checkNotNullParameter(channelModel, "channelModel");
                Intrinsics.checkNotNullParameter(callBack, "callBack");
                boolean zK0 = super.k0(channelModel, callBack);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                C1081400e8d.LIZ(channelModel);
                return zK0;
            }
        };
    }

    public WeChatItem(int i) {
        super(i);
    }
}
