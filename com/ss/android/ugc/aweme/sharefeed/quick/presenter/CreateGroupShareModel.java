package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1094210eTI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.ShareChannelImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;

/* loaded from: classes18.dex */
public final class CreateGroupShareModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.create_group_share;
    public final int v = 1;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return CreateGroupShareItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl("建群分享", "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f085990, R.drawable.__res_0x7f085990);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082b5c, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final InterfaceC1094210eTI LJIILLIIL() {
        SharePackage sharePackageLJJ = LJJ();
        if (sharePackageLJJ == null) {
            return null;
        }
        return ShareChannelImpl.LJI().LIZ(C1081400e8d.LIZ(this), sharePackageLJJ, null, null);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082b57, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    @Override // X.AbstractC1069140dor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI() {
        /*
            r6 = this;
            r5 = 0
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(r5)
            com.ss.android.ugc.aweme.im.service.service.IExternalGroupService r0 = r0.getGroupService()
            r0.LJIILJJIL()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            boolean r0 = r0.getOnlyCreateServiceGroup()
            if (r0 == 0) goto L1b
            return r5
        L1b:
            X.0eB5 r0 = r6.p
            r1 = 1
            if (r0 == 0) goto L9b
            int r0 = r0.LJI()
            if (r0 != r1) goto L9b
            com.ss.android.ugc.aweme.share.ShareDependService r0 = com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJJLIIIJ()
            com.ss.android.ugc.aweme.im.service.IIMService r0 = r0.LJIILLIIL()
            if (r0 == 0) goto L37
            boolean r0 = r0.isImReduction()
            if (r0 != r1) goto L37
            return r5
        L37:
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = X.C1081400e8d.LIZ(r6)
            r6.LJJ()
            int r4 = X.C1390260mAn.LJI(r3)
            r0 = 8
            boolean r2 = X.C1390260mAn.LJII(r4, r0)
            boolean r0 = X.C1390260mAn.LJIIIIZZ(r4)
            if (r0 != 0) goto L71
            com.ss.android.ugc.aweme.profile.model.User r0 = r3.getAuthor()
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.profile.model.User r0 = r3.getAuthor()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isSecret()
            if (r0 != 0) goto L71
        L61:
            boolean r0 = r3.isLiveReplay()
            if (r0 != 0) goto L71
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r3.getVideoControl()
            if (r0 == 0) goto L74
            int r0 = r0.timerStatus
            if (r0 != 0) goto L74
        L71:
            if (r2 == 0) goto L7d
            return r5
        L74:
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LJIIJJI(r3)
            if (r0 == 0) goto L7d
            goto L71
        L7d:
            com.ss.android.ugc.aweme.feed.model.AwemeControl r0 = r3.getAwemeControl()
            boolean r0 = r0.canShare()
            if (r0 != 0) goto L88
            return r5
        L88:
            boolean r0 = r3.isAwemeFromXiGua()
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.feed.model.AwemeControl r0 = r3.getAwemeControl()
            boolean r0 = r0.canShare()
            if (r0 == 0) goto L99
            return r1
        L99:
            return r5
        L9a:
            return r1
        L9b:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.SharePanelCreateGroupMultiMessageExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb4
            com.ss.android.ugc.aweme.share.ShareDependService r0 = com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJJLIIIJ()
            com.ss.android.ugc.aweme.im.service.IIMService r0 = r0.LJIILLIIL()
            if (r0 == 0) goto Lb4
            r5 = 1
        Lb4:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharefeed.quick.presenter.CreateGroupShareModel.LJI():boolean");
    }
}
