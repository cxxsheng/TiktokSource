package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1082920eB5;
import X.C1084640eDr;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1094210eTI;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.jingxuan.core.api.praise.JXPraiseTriggerScene;
import com.ss.android.ugc.aweme.share.ShareChannelImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class IMModel extends ShareChannelModel {
    public final ChannelKey u = ChannelKey.chat_merge;
    public final int v = 1;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return IMItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f0830c2, R.drawable.__res_0x7f0830c2);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082ab0, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082aac, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        AbstractC1082920eB5 c1084640eDr = this.p;
        if (c1084640eDr == null) {
            c1084640eDr = new C1084640eDr();
        }
        if (c1084640eDr.LJI() == 1 && !TextUtils.isEmpty(ImFeedShareAndReplyIconSettings.LIZIZ())) {
            Uri uri = Uri.parse(ImFeedShareAndReplyIconSettings.LIZIZ());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            return new C1HEQ(R.drawable.__res_0x7f083365, R.drawable.__res_0x7f083365, "im_uri_icom", uri);
        }
        return new C1HEQ("default", R.drawable.__res_0x7f083365, R.drawable.__res_0x7f083365);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final InterfaceC1094210eTI LJIILLIIL() {
        Bundle extras;
        String string;
        AbstractC1082920eB5 abstractC1082920eB5 = this.p;
        if (abstractC1082920eB5 != null && abstractC1082920eB5.LJI() == 1) {
            SharePackage sharePackageLJJ = LJJ();
            if (sharePackageLJJ != null) {
                SharePackage sharePackageLJJ2 = LJJ();
                final String str = "";
                if (sharePackageLJJ2 != null && (extras = sharePackageLJJ2.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                    str = string;
                }
                return ShareChannelImpl.LJI().LIZLLL(sharePackageLJJ, str, 8, new Callback(str, this) { // from class: X.0eDt
                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                    public final void run(Object obj) {
                        ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LJIILJJIL(JXPraiseTriggerScene.SHARE);
                    }
                });
            }
            return null;
        }
        SharePackage sharePackageLJJ3 = LJJ();
        if (sharePackageLJJ3 != null) {
            return ShareChannelImpl.LJI().LIZLLL(sharePackageLJJ3, "", -1, null);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1085200eEl LJIJJLI() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.share.ShareDependService r0 = com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJJLIIIJ()
            com.ss.android.ugc.aweme.im.service.IIMService r0 = r0.LJIILLIIL()
            r3 = 0
            r1 = 1
            if (r0 == 0) goto L52
            X.10ZF r0 = r0.getXPlanService()
            if (r0 == 0) goto L52
            boolean r0 = r0.LIZIZ()
            if (r0 != r1) goto L52
            r0 = 1
        L19:
            java.lang.String r1 = ""
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.share.ShareDependService r0 = com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJJLIIIJ()
            X.1Isj r0 = r0.LJJJJLL()
            if (r0 == 0) goto L4f
            java.lang.String r0 = r0.LIZLLL()
            if (r0 != 0) goto L50
        L2d:
            X.1HOC r0 = com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp.LIZ()
            java.lang.String r0 = r0.LIZ()
            java.lang.String r1 = com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp.LIZIZ(r1, r0)
            if (r1 == 0) goto L41
            int r0 = r1.length()
            if (r0 != 0) goto L42
        L41:
            r3 = 1
        L42:
            java.lang.String r2 = "default"
            if (r3 == 0) goto L54
            X.0eEl r0 = new X.0eEl
            r1 = 2131853561(0x7f1180f9, float:1.9340772E38)
            r0.<init>(r1, r2)
            return r0
        L4f:
            r0 = r1
        L50:
            r1 = r0
            goto L2d
        L52:
            r0 = 0
            goto L19
        L54:
            X.0eEl r0 = new X.0eEl
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharefeed.quick.presenter.IMModel.LJIJJLI():X.0eEl");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    @Override // X.AbstractC1069140dor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI() {
        /*
            r4 = this;
            X.0eB5 r0 = r4.p
            r1 = 1
            if (r0 == 0) goto Le5
            int r0 = r0.LJI()
            if (r0 != r1) goto Le5
            com.ss.android.ugc.aweme.share.ShareDependService r0 = com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJJLIIIJ()
            com.ss.android.ugc.aweme.im.service.IIMService r0 = r0.LJIILLIIL()
            if (r0 == 0) goto L22
            boolean r0 = r0.isImReduction()
            if (r0 != r1) goto L22
            java.lang.String r0 = "Share panel isImReduction false"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
        L20:
            r1 = 0
        L21:
            return r1
        L22:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1081400e8d.LIZ(r4)
            int r2 = X.C1390260mAn.LJI(r0)
            r0 = 8
            boolean r3 = X.C1390260mAn.LJII(r2, r0)
            boolean r0 = X.C1390260mAn.LJIIIIZZ(r2)
            if (r0 != 0) goto L69
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1081400e8d.LIZ(r4)
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1081400e8d.LIZ(r4)
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isSecret()
            if (r0 != 0) goto L69
        L51:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1081400e8d.LIZ(r4)
            boolean r0 = r0.isLiveReplay()
            if (r0 != 0) goto L69
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1081400e8d.LIZ(r4)
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r0.getVideoControl()
            if (r0 == 0) goto L71
            int r0 = r0.timerStatus
            if (r0 != 0) goto L71
        L69:
            if (r3 == 0) goto L7e
            java.lang.String r0 = "Share panel banChatChannel false"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            goto L20
        L71:
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r2 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1081400e8d.LIZ(r4)
            boolean r0 = r2.LJIIJJI(r0)
            if (r0 == 0) goto L7e
            goto L69
        L7e:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1081400e8d.LIZ(r4)
            com.ss.android.ugc.aweme.feed.model.AwemeControl r0 = r0.getAwemeControl()
            boolean r0 = r0.canShare()
            if (r0 != 0) goto Lb7
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1081400e8d.LIZ(r4)
            com.ss.android.ugc.aweme.feed.model.AwemeControl r0 = r0.getAwemeControl()
            boolean r0 = r0.fromGoldenHouse()
            if (r0 != 0) goto Lb7
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Share panel aweme canShare false aweme aid"
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1081400e8d.LIZ(r4)
            java.lang.String r0 = r0.getAid()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            goto L20
        Lb7:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1081400e8d.LIZ(r4)
            boolean r0 = r0.isAwemeFromXiGua()
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1081400e8d.LIZ(r4)
            com.ss.android.ugc.aweme.feed.model.AwemeControl r0 = r0.getAwemeControl()
            boolean r0 = r0.canShare()
            if (r0 == 0) goto Lde
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1081400e8d.LIZ(r4)
            com.ss.android.ugc.aweme.feed.model.AwemeControl r0 = r0.getAwemeControl()
            boolean r0 = r0.fromGoldenHouse()
            if (r0 != 0) goto Lde
            return r1
        Lde:
            java.lang.String r0 = "Share panel aweme isAwemeFromXiGua false"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            goto L20
        Le5:
            com.ss.android.ugc.aweme.share.ShareDependService r0 = com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJJLIIIJ()
            com.ss.android.ugc.aweme.im.service.IIMService r0 = r0.LJIILLIIL()
            if (r0 == 0) goto L20
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharefeed.quick.presenter.IMModel.LJI():boolean");
    }
}
