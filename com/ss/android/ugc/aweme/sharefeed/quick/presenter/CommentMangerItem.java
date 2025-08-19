package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.quick.presenter.CommentManagerModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentMangerItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentMangerItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eDQ
            public final ChannelKey d = ChannelKey.commentManager;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                CommentManagerModel commentManagerModel;
                List<CoCreatorStruct> list;
                AbstractC1069140dor abstractC1069140dorZ = Z();
                if (abstractC1069140dorZ instanceof CommentManagerModel) {
                    commentManagerModel = (CommentManagerModel) abstractC1069140dorZ;
                } else {
                    commentManagerModel = null;
                }
                if (commentManagerModel == null) {
                    return false;
                }
                CooperationInfoStruct cooperationInfoStruct = C1081400e8d.LIZIZ(commentManagerModel).cooperationInfo;
                if ((cooperationInfoStruct != null && (list = cooperationInfoStruct.coCreators) != null && !list.isEmpty() && !Intrinsics.areEqual(C1081400e8d.LIZIZ(commentManagerModel).getAuthorUid(), AccountProxyService.get().userService().getCurUserId())) || Math.abs(System.currentTimeMillis() - (C1081400e8d.LIZIZ(commentManagerModel).getCreateTime() * 1000)) >= commentManagerModel.u * 86400000) {
                    return false;
                }
                return true;
            }
        };
    }

    public CommentMangerItem(int i) {
        super(i);
    }
}
