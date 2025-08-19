package com.ss.android.ugc.aweme.share;

import X.AbstractC1082920eB5;
import X.C1082940eB7;
import X.C20667915nO;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.SyncToBeautyMeChannel;
import com.ss.android.ugc.aweme.share.improve.strategy.GrDownloadForbiddenChannel;
import com.ss.android.ugc.aweme.share.improve.strategy.LinkShareChannel;
import com.ss.android.ugc.aweme.share.improve.strategy.ShareForbiddenChannel;
import com.ss.android.ugc.aweme.share.improve.strategy.ShareForbiddenChannelNew;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.InstagramChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AllSceneShareChannelImpl implements AllSceneShareChannelService {
    public static volatile AllSceneShareChannelImpl LIZ;

    public static AllSceneShareChannelImpl LJIIZILJ() {
        if (LIZ == null) {
            synchronized (AllSceneShareChannelImpl.class) {
                if (LIZ == null) {
                    LIZ = new AllSceneShareChannelImpl();
                }
            }
        }
        return LIZ;
    }

    public static AllSceneShareChannelService LJIILLIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(AllSceneShareChannelService.class, false);
        if (serviceFromMap != null) {
            return (AllSceneShareChannelService) serviceFromMap;
        }
        return LJIIZILJ();
    }

    public static Aweme LJIJ(AbstractC1082920eB5 abstractC1082920eB5) {
        Intrinsics.checkNotNull(abstractC1082920eB5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.AwemeCommonModel");
        return ((C1082940eB7) abstractC1082920eB5).LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final SyncToBeautyMeChannel LJIILIIL(AbstractC1082920eB5 commonModel) {
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        return new SyncToBeautyMeChannel(commonModel.LIZIZ());
    }

    public static Aweme LJIJJLI(Aweme aweme) {
        if (aweme.isForwardAweme() && aweme.getForwardItem() != null) {
            Aweme forwardItem = aweme.getForwardItem();
            Intrinsics.checkNotNull(forwardItem);
            if (!forwardItem.isDelete()) {
                Aweme forwardItem2 = aweme.getForwardItem();
                Intrinsics.checkNotNull(forwardItem2);
                if (forwardItem2.getShareInfo() != null && aweme.isReversionForwardAweme()) {
                    Aweme forwardItem3 = aweme.getForwardItem();
                    Intrinsics.checkNotNull(forwardItem3);
                    return forwardItem3;
                }
                return aweme;
            }
            return aweme;
        }
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final InterfaceC1094210eTI LIZJ(AbstractC1082920eB5 commonModel, String enterFrom) {
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        int iLJI = commonModel.LJI();
        if (iLJI != 1) {
            if (iLJI != 3) {
                return null;
            }
            return new ShareToDailyChannel(commonModel.LIZIZ(), enterFrom);
        }
        return new ShareForbiddenChannel(new GrDownloadForbiddenChannel(new ShareToDailyChannel(commonModel.LIZIZ(), enterFrom), LJIJ(commonModel), enterFrom), commonModel);
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final InterfaceC1094210eTI LIZLLL(AbstractC1082920eB5 commonModel, String mEventType) {
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        if (commonModel.LJI() == 1) {
            return new GrDownloadForbiddenChannel(C20667915nO.LIZIZ(new WechatMomentChannel(), commonModel, mEventType), LJIJJLI(LJIJ(commonModel)), mEventType);
        }
        return LJIJJ(ChannelKey.weixin_moments, commonModel, null);
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final InterfaceC1094210eTI LJ(AbstractC1082920eB5 commonModel, String mEventType) {
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        if (commonModel.LJI() == 1) {
            return new GrDownloadForbiddenChannel(C20667915nO.LIZIZ(new WechatChannel(), commonModel, mEventType), LJIJJLI(LJIJ(commonModel)), mEventType);
        }
        return LJIJJ(ChannelKey.weixin, commonModel, null);
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final InterfaceC1094210eTI LJII(AbstractC1082920eB5 commonModel, String mEventType) {
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        if (commonModel.LJI() == 1) {
            return new GrDownloadForbiddenChannel(C20667915nO.LIZIZ(new QzoneChannel(), commonModel, mEventType), LJIJJLI(LJIJ(commonModel)), mEventType);
        }
        return LJIJJ(ChannelKey.qzone, commonModel, null);
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final InterfaceC1094210eTI LJIIIIZZ(AbstractC1082920eB5 commonModel, String mEventType) {
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        if (commonModel.LJI() == 1) {
            return new GrDownloadForbiddenChannel(C20667915nO.LIZIZ(new QQChannel(), commonModel, mEventType), LJIJJLI(LJIJ(commonModel)), mEventType);
        }
        return LJIJJ(ChannelKey.qq, commonModel, null);
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final LinkShareChannel LIZIZ(WechatChannel channel, AbstractC1082920eB5 commonModel, String mEventType) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        return new LinkShareChannel(channel, commonModel);
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final InterfaceC1094210eTI LJIILJJIL(FragmentActivity activity, AbstractC1082920eB5 commonModel, String mEventType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        if (commonModel.LJI() == 1) {
            return new GrDownloadForbiddenChannel(C20667915nO.LIZIZ(new WeiboChannel(activity, null, 2, null), commonModel, mEventType), LJIJJLI(LJIJ(commonModel)), mEventType);
        }
        return LJIJJ(ChannelKey.weibo, commonModel, activity);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r1 != 23) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.InterfaceC1094210eTI LJIJJ(com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r5, X.AbstractC1082920eB5 r6, android.app.Activity r7) {
        /*
            com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r0 = com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey.weixin
            r3 = 2
            r2 = 0
            if (r5 != r0) goto L19
            com.ss.android.ugc.aweme.sharer.ext.WechatChannel r4 = new com.ss.android.ugc.aweme.sharer.ext.WechatChannel
            r4.<init>()
        Lb:
            int r1 = r6.LJI()
            r5 = 3
            if (r1 == r3) goto L62
            if (r1 == r5) goto L41
            r0 = 23
            if (r1 == r0) goto L62
        L18:
            return r2
        L19:
            com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r0 = com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey.weixin_moments
            if (r5 != r0) goto L23
            com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel r4 = new com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel
            r4.<init>()
            goto Lb
        L23:
            com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r0 = com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey.qq
            if (r5 != r0) goto L2d
            com.ss.android.ugc.aweme.sharer.ext.QQChannel r4 = new com.ss.android.ugc.aweme.sharer.ext.QQChannel
            r4.<init>()
            goto Lb
        L2d:
            com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r0 = com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey.qzone
            if (r5 != r0) goto L37
            com.ss.android.ugc.aweme.sharer.ext.QzoneChannel r4 = new com.ss.android.ugc.aweme.sharer.ext.QzoneChannel
            r4.<init>()
            goto Lb
        L37:
            com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r0 = com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey.weibo
            if (r5 != r0) goto L18
            com.ss.android.ugc.aweme.sharer.ext.WeiboChannel r4 = new com.ss.android.ugc.aweme.sharer.ext.WeiboChannel
            r4.<init>(r7, r2, r3, r2)
            goto Lb
        L41:
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r3 = r6.LIZIZ()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage r3 = (com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage) r3
            com.ss.android.ugc.aweme.music.model.Music r1 = r3.a
            kotlin.jvm.internal.ALambdaS247S0300000_24 r2 = new kotlin.jvm.internal.ALambdaS247S0300000_24
            r0 = 54
            r2.<init>(r4, r1, r3, r0)
            kotlin.jvm.internal.ALambdaS497S0200000_24 r1 = new kotlin.jvm.internal.ALambdaS497S0200000_24
            r0 = 140(0x8c, float:1.96E-43)
            r1.<init>(r3, r4, r0)
            r0 = 1
            X.0eTI r2 = X.C20668215nR.LIZ(r0, r4, r2, r1)
            return r2
        L62:
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.shareplatform.ChallengeCommonModel"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r3 = r6.LIZIZ()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage r3 = (com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage) r3
            android.os.Bundle r1 = r3.getExtras()
            java.lang.String r0 = "from_group_id"
            java.lang.String r1 = r1.getString(r0)
            kotlin.jvm.internal.ALambdaS106S1200000_24 r2 = new kotlin.jvm.internal.ALambdaS106S1200000_24
            r0 = 5
            r2.<init>(r4, r3, r1, r0)
            kotlin.jvm.internal.ALambdaS497S0200000_24 r1 = new kotlin.jvm.internal.ALambdaS497S0200000_24
            r0 = 138(0x8a, float:1.93E-43)
            r1.<init>(r3, r4, r0)
            X.0eTI r2 = X.C20668215nR.LIZ(r5, r4, r2, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.AllSceneShareChannelImpl.LJIJJ(com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey, X.0eB5, android.app.Activity):X.0eTI");
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final LinkOutWrapChannel LJIIJ(IntentChannel channel, int i, SharePackage sharePackage, String mEventType) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        return new LinkOutWrapChannel(channel, i, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final InterfaceC1094210eTI LIZ(int i, Aweme aweme, SharePackage sharePackage, String mEventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        if (i == 1) {
            return new GrDownloadForbiddenChannel(C20667915nO.LIZ(aweme, new QzoneChannel(), sharePackage, mEventType), LJIJJLI(aweme), mEventType);
        }
        return LJIJI(ChannelKey.qzone, i, sharePackage, null);
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final InterfaceC1094210eTI LJFF(int i, Aweme aweme, SharePackage sharePackage, String mEventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        if (i == 1) {
            return new GrDownloadForbiddenChannel(C20667915nO.LIZ(aweme, new QQChannel(), sharePackage, mEventType), LJIJJLI(aweme), mEventType);
        }
        return LJIJI(ChannelKey.qq, i, sharePackage, null);
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final InterfaceC1094210eTI LJIIIZ(int i, Aweme aweme, SharePackage sharePackage, String mEventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        if (i == 1) {
            return new GrDownloadForbiddenChannel(C20667915nO.LIZ(aweme, new WechatMomentChannel(), sharePackage, mEventType), LJIJJLI(aweme), mEventType);
        }
        return LJIJI(ChannelKey.weixin_moments, i, sharePackage, null);
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final InterfaceC1094210eTI LJIILL(int i, Aweme aweme, SharePackage sharePackage, String mEventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        if (i == 1) {
            return new GrDownloadForbiddenChannel(C20667915nO.LIZ(aweme, new WechatChannel(), sharePackage, mEventType), LJIJJLI(aweme), mEventType);
        }
        return LJIJI(ChannelKey.weixin, i, sharePackage, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        if (r5 != 23) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.InterfaceC1094210eTI LJIJI(com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r4, int r5, com.ss.android.ugc.aweme.sharer.ui.SharePackage r6, android.app.Activity r7) {
        /*
            com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r0 = com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey.weixin
            r2 = 2
            r1 = 0
            if (r4 != r0) goto L15
            com.ss.android.ugc.aweme.sharer.ext.WechatChannel r3 = new com.ss.android.ugc.aweme.sharer.ext.WechatChannel
            r3.<init>()
        Lb:
            r4 = 3
            if (r5 == r2) goto L5a
            if (r5 == r4) goto L3d
            r0 = 23
            if (r5 == r0) goto L5a
        L14:
            return r1
        L15:
            com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r0 = com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey.weixin_moments
            if (r4 != r0) goto L1f
            com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel r3 = new com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel
            r3.<init>()
            goto Lb
        L1f:
            com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r0 = com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey.qq
            if (r4 != r0) goto L29
            com.ss.android.ugc.aweme.sharer.ext.QQChannel r3 = new com.ss.android.ugc.aweme.sharer.ext.QQChannel
            r3.<init>()
            goto Lb
        L29:
            com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r0 = com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey.qzone
            if (r4 != r0) goto L33
            com.ss.android.ugc.aweme.sharer.ext.QzoneChannel r3 = new com.ss.android.ugc.aweme.sharer.ext.QzoneChannel
            r3.<init>()
            goto Lb
        L33:
            com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r0 = com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey.weibo
            if (r4 != r0) goto L14
            com.ss.android.ugc.aweme.sharer.ext.WeiboChannel r3 = new com.ss.android.ugc.aweme.sharer.ext.WeiboChannel
            r3.<init>(r7, r1, r2, r1)
            goto Lb
        L3d:
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
            com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage r6 = (com.ss.android.ugc.aweme.share.improve.pkg.MusicSharePackage) r6
            com.ss.android.ugc.aweme.music.model.Music r1 = r6.a
            kotlin.jvm.internal.ALambdaS247S0300000_24 r2 = new kotlin.jvm.internal.ALambdaS247S0300000_24
            r0 = 54
            r2.<init>(r3, r1, r6, r0)
            kotlin.jvm.internal.ALambdaS497S0200000_24 r1 = new kotlin.jvm.internal.ALambdaS497S0200000_24
            r0 = 140(0x8c, float:1.96E-43)
            r1.<init>(r6, r3, r0)
            r0 = 1
            X.0eTI r1 = X.C20668215nR.LIZ(r0, r3, r2, r1)
            return r1
        L5a:
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
            com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage r6 = (com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage) r6
            android.os.Bundle r1 = r6.getExtras()
            java.lang.String r0 = "from_group_id"
            java.lang.String r1 = r1.getString(r0)
            kotlin.jvm.internal.ALambdaS106S1200000_24 r2 = new kotlin.jvm.internal.ALambdaS106S1200000_24
            r0 = 6
            r2.<init>(r3, r6, r1, r0)
            kotlin.jvm.internal.ALambdaS497S0200000_24 r1 = new kotlin.jvm.internal.ALambdaS497S0200000_24
            r0 = 139(0x8b, float:1.95E-43)
            r1.<init>(r6, r3, r0)
            X.0eTI r1 = X.C20668215nR.LIZ(r4, r3, r2, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.AllSceneShareChannelImpl.LJIJI(com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey, int, com.ss.android.ugc.aweme.sharer.ui.SharePackage, android.app.Activity):X.0eTI");
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final VideoOutWrapChannel LJI(Activity activity, InstagramChannel channel, SharePackage sharePackage, Aweme aweme, String mEventType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        return new VideoOutWrapChannel(activity, channel, aweme, sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final InterfaceC1094210eTI LJIIJJI(Activity activity, Aweme aweme, SharePackage sharePackage, String mEventType, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        if (i == 1) {
            return new GrDownloadForbiddenChannel(C20667915nO.LIZ(aweme, new WeiboChannel(activity, null, 2, null), sharePackage, mEventType), LJIJJLI(aweme), mEventType);
        }
        return LJIJI(ChannelKey.weibo, i, sharePackage, activity);
    }

    @Override // com.ss.android.ugc.aweme.share.AllSceneShareChannelService
    public final InterfaceC1094210eTI LJIIL(boolean z, String enterFrom, SharePackage sharePackage, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (i != 1) {
            if (i != 3) {
                return null;
            }
            return new ShareToDailyChannel(sharePackage, enterFrom);
        }
        return new ShareForbiddenChannelNew(new GrDownloadForbiddenChannel(new ShareToDailyChannel(sharePackage, enterFrom), aweme, enterFrom), z);
    }
}
