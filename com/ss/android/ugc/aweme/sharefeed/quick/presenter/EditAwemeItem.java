package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.EditAwemeBarInfo;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import kotlin.KotlinNothingValueException;

/* loaded from: classes18.dex */
public final class EditAwemeItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "EditAwemeItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eIx
            public final ChannelKey d = ChannelKey.reEdit;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean U() {
                EditAwemeBarInfo editAwemeBarInfo;
                XiGuaBaseInfo xiGuaBaseInfo;
                if (AccountProxyService.userService().getCurUser().canChangedXGPermission() && C1081400e8d.LIZIZ(Z()).isVideoHorizontal() && !AccountProxyService.userService().getCurUser().isDxVisibleSetPermission() && (xiGuaBaseInfo = C1081400e8d.LIZIZ(Z()).xiguaBaseInfo) != null && xiGuaBaseInfo.starAltarType == 1) {
                    return false;
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult();
                    AwemeStatus status = C1081400e8d.LIZIZ(Z()).getStatus();
                    if (status != null && (editAwemeBarInfo = status.awemeEditInfo) != null && editAwemeBarInfo.buttonStatus == 0) {
                        return true;
                    }
                    return false;
                }
                callScope.getCallResult();
                throw new KotlinNothingValueException();
            }
        };
    }

    public EditAwemeItem(int i) {
        super(i);
    }
}
