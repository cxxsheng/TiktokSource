package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DanmukuMangerItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DanmukuMangerItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eDS
            public final ChannelKey d = ChannelKey.danmukuManager;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                List<CoCreatorStruct> list;
                IDanmakuService iDanmakuServiceLIZ;
                CooperationInfoStruct cooperationInfoStruct = C1081400e8d.LIZIZ(Z()).cooperationInfo;
                if (cooperationInfoStruct != null) {
                    list = cooperationInfoStruct.coCreators;
                } else {
                    list = null;
                }
                if ((list == null || list.isEmpty() || Intrinsics.areEqual(C1081400e8d.LIZIZ(Z()).getAuthorUid(), AccountProxyService.get().userService().getCurUserId())) && Intrinsics.areEqual(C1081400e8d.LIZIZ(Z()).getAuthorUid(), AccountProxyService.get().userService().getCurUserId()) && (iDanmakuServiceLIZ = DanmakuService.LIZ()) != null && iDanmakuServiceLIZ.v0(C1081400e8d.LIZIZ(Z()))) {
                    return true;
                }
                return false;
            }
        };
    }

    public DanmukuMangerItem(int i) {
        super(i);
    }
}
