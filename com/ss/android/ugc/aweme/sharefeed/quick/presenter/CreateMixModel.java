package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1090950eO2;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes18.dex */
public final class CreateMixModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.others, SceneType.isprivate});
    public final ChannelKey u = ChannelKey.createMix;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return CreateMixItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        return ShareActionImpl.LJJJLIIL().LJJJJLL(C1081400e8d.LIZ(this));
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f0859be, R.drawable.__res_0x7f0859be);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082d25, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082d20, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(C1090950eO2.LIZ(C1081400e8d.LIZIZ(this), "drawer_panel", true), "default");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    @Override // X.AbstractC1069140dor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI() {
        /*
            r6 = this;
            X.0eAY r1 = r6.k
            java.util.List<? extends X.0eAY> r0 = com.ss.android.ugc.aweme.sharefeed.quick.presenter.CreateMixModel.w
            boolean r0 = X.C1085280eEt.LIZ(r0, r1)
            r5 = 0
            if (r0 != 0) goto Lc
            return r5
        Lc:
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = X.C1081400e8d.LIZ(r6)
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r4 = r6.LJJ()
            int r1 = r3.getAwemeType()
            r0 = 13
            if (r1 == r0) goto L39
            boolean r0 = r3.isStory()
            if (r0 != 0) goto L39
            boolean r0 = r3.isMeteor()
            if (r0 != 0) goto L39
            boolean r0 = r3.isAwemeFromXiGua()
            if (r0 != 0) goto L39
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r3.getVideoControl()
            r2 = 1
            if (r0 == 0) goto L3a
            int r0 = r0.timerStatus
            if (r0 != 0) goto L3a
        L39:
            return r5
        L3a:
            com.bytedance.ies.ugc.aweme.photos.service.PhotosService r0 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
            com.bytedance.ies.ugc.aweme.photos.service.ISlidesService r0 = r0.LJJJ()
            boolean r0 = r0.isSlides(r3)
            if (r0 != 0) goto L39
            boolean r0 = r3.isDelete()
            if (r0 != 0) goto L39
            boolean r0 = r3.isSelfSee()
            if (r0 != 0) goto L39
            boolean r0 = r3.isProhibited()
            if (r0 != 0) goto L39
            boolean r0 = r3.isInReviewing()
            if (r0 != 0) goto L39
            com.ss.ugc.aweme.SeriesStructV2 r0 = r3.seriesInfo
            if (r0 != 0) goto L39
            boolean r0 = X.C21629519e6.LJJJJLL(r3)
            if (r0 == 0) goto L39
            if (r4 == 0) goto L39
            android.os.Bundle r1 = r4.getExtras()
            if (r1 == 0) goto L39
            java.lang.String r0 = "in_my_publish"
            boolean r0 = r1.getBoolean(r0)
            if (r0 != r2) goto L39
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto L39
            int r0 = r0.getMixCreatePermission()
            if (r0 == 0) goto L39
            boolean r0 = X.C21629519e6.LJJJIL(r3)
            if (r0 != 0) goto L9c
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.LJFF(r3)
            if (r0 != 0) goto Lc6
            boolean r0 = r1.LJJJJLI(r3)
            if (r0 != 0) goto Lc6
        L9c:
            int r1 = r3.getAwemeType()
            r0 = 68
            if (r1 != r0) goto Lc4
            boolean r0 = X.C1086880eHT.LIZ
            if (r0 == 0) goto Lc4
            r2 = 1
        La9:
            boolean r0 = X.C1086670eH8.LIZ
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.LJFF(r3)
            if (r0 != 0) goto Lc2
            boolean r0 = r1.LJJJJLI(r3)
            if (r0 != 0) goto Lc2
            r0 = 1
        Lbc:
            if (r2 != 0) goto Lc0
            if (r0 == 0) goto L39
        Lc0:
            r5 = 1
            return r5
        Lc2:
            r0 = 0
            goto Lbc
        Lc4:
            r2 = 0
            goto La9
        Lc6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharefeed.quick.presenter.CreateMixModel.LJI():boolean");
    }
}
