package com.ss.android.ugc.aweme.share;

import X.C1081320e8V;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel;
import com.ss.android.ugc.aweme.share.improve.AwemeToutiaoChannel;
import com.ss.android.ugc.aweme.share.improve.channel.CreateGroupShareChannel;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.improve.strategy.GrDownloadForbiddenChannel;
import com.ss.android.ugc.aweme.sharer.ext.LarkChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareChannelImpl implements ShareChannelService {
    public static volatile ShareChannelImpl LIZ;

    public static ShareChannelImpl LJFF() {
        if (LIZ == null) {
            synchronized (ShareChannelImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShareChannelImpl();
                }
            }
        }
        return LIZ;
    }

    public static ShareChannelService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ShareChannelService.class, false);
        if (serviceFromMap != null) {
            return (ShareChannelService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareChannelService
    public final GrDownloadForbiddenChannel LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new GrDownloadForbiddenChannel(new LarkChannel(), LJII(aweme), "");
    }

    public static Aweme LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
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

    @Override // com.ss.android.ugc.aweme.share.ShareChannelService
    public final GrDownloadForbiddenChannel LIZIZ(Aweme aweme, AwemeSharePackage awemePackage, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemePackage, "awemePackage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new GrDownloadForbiddenChannel(new ShareToDailyChannel(awemePackage, enterFrom), aweme, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareChannelService
    public final GrDownloadForbiddenChannel LIZ(Aweme aweme, SharePackage awemePackage, ArrayList arrayList, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemePackage, "awemePackage");
        return new GrDownloadForbiddenChannel(new CreateGroupShareChannel(awemePackage, arrayList, str), aweme, "");
    }

    @Override // com.ss.android.ugc.aweme.share.ShareChannelService
    public final InterfaceC1094210eTI LIZLLL(SharePackage awemePackage, String enterFrom, int i, Callback<RelationPanelData> callback) {
        Intrinsics.checkNotNullParameter(awemePackage, "awemePackage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ShareDependService.LIZ.getClass();
        return C1081320e8V.LIZ().LJJJI(awemePackage, enterFrom, i, callback);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareChannelService
    public final GrDownloadForbiddenChannel LIZJ(Activity activity, Aweme aweme, SharePackage sharePackage, String mEventType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        return new GrDownloadForbiddenChannel(new AwemeToutiaoChannel(0), LJII(aweme), mEventType);
    }
}
