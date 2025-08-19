package com.ss.android.ugc.aweme.refactor.douyin.live.share.model;

import X.AbstractC1066610dkm;
import X.AbstractC1088120eJT;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.ug.OnPermissionResult;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LiveSaveVideoItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LiveSaveVideoItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1088120eJT() { // from class: X.0eDc
            public final ChannelKey d = ChannelKey.download;

            @Override // X.AbstractC1066610dkm
            public final InterfaceC1081140e8D Y() {
                return this.d;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
            public final boolean X() {
                ShareChannelModel shareChannelModel;
                C1084170eD6 c1084170eD6LJIL;
                AbstractC1069140dor abstractC1069140dorZ = Z();
                if (abstractC1069140dorZ instanceof ShareChannelModel) {
                    shareChannelModel = (ShareChannelModel) abstractC1069140dorZ;
                } else {
                    shareChannelModel = null;
                }
                if (shareChannelModel != null && (c1084170eD6LJIL = shareChannelModel.LJIL()) != null) {
                    c1084170eD6LJIL.LIZ(Z().LJIIJ(), true);
                }
                FragmentActivity fragmentActivityActivity = getQContext().activity();
                UGPermissionsCert.LIZ.getClass();
                UGFileUtilsKt.doWithStoragePermission(fragmentActivityActivity, UGPermissionsCert.LJ, new OnPermissionResult() { // from class: X.0eDe
                    @Override // com.bytedance.android.ug.OnPermissionResult
                    public final void onSuccess() {
                        C14NO c14no;
                        C1084170eD6 c1084170eD6LJIL2;
                        C1084490eDc c1084490eDc = this.LIZ;
                        AbstractC1069060doj abstractC1069060doj = c1084490eDc.a0().l;
                        Parcelable parcelableLIZIZ = null;
                        if (abstractC1069060doj != null) {
                            parcelableLIZIZ = abstractC1069060doj.LIZIZ();
                        }
                        if ((parcelableLIZIZ instanceof C14NO) && (c14no = (C14NO) parcelableLIZIZ) != null) {
                            ShareParams shareParamsLIZIZ = c14no.LIZIZ();
                            AbstractC1069140dor abstractC1069140dorZ2 = c1084490eDc.Z();
                            if ((abstractC1069140dorZ2 instanceof ShareChannelModel) && (c1084170eD6LJIL2 = ((ShareChannelModel) abstractC1069140dorZ2).LJIL()) != null) {
                                c1084170eD6LJIL2.LIZ(abstractC1069140dorZ2.LJIIJ(), true);
                            }
                            LiveOuterService.LLLLLLIL().LJJ(c1084490eDc.getQContext().activity(), shareParamsLIZIZ);
                        }
                    }
                });
                return true;
            }

            @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
                QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
                d0((C1069070dok) qModel);
                if (!(qModel2 instanceof ShareChannelModel)) {
                    return;
                }
                c0((AbstractC1069140dor) qModel2);
                k0((ShareChannelModel) qModel2, new InterfaceC1428105bg() { // from class: X.0eDd
                    @Override // X.InterfaceC1428105bg
                    public final void LIZ() {
                        X();
                    }
                });
            }
        };
    }

    public LiveSaveVideoItem(int i) {
        super(i);
    }
}
