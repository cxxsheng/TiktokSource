package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt;

import X.C2245751CoM;
import X.C2245761CoN;
import X.C2245771CoO;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.IInnerPushHandlerService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ColdLaunchFriendOnlinePushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveInnerPushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.MultiAccountIMInnerPushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.MultiAccountSocialInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes44.dex */
public final class InnerPushHandlerServiceImpl implements IInnerPushHandlerService {
    public static volatile InnerPushHandlerServiceImpl LIZ;

    public static InnerPushHandlerServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (InnerPushHandlerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new InnerPushHandlerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.IInnerPushHandlerService
    public final List<AbsBaseInnerPushHandler> getHandler() {
        AbsBaseInnerPushHandler absBaseInnerPushHandlerProvideStationLetterPushHandler;
        MultiAccountSocialInnerPushHandler.Companion.getClass();
        MultiAccountIMInnerPushHandler.Companion.getClass();
        List<AbsBaseInnerPushHandler> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(C2245761CoN.LIZIZ.LIZ(), new FriendActivePushHandler(), new LiveInnerPushHandler(), C2245751CoM.LIZ, C2245771CoO.LIZ, new ColdLaunchFriendOnlinePushHandler());
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null && (absBaseInnerPushHandlerProvideStationLetterPushHandler = iGoldBoosterServiceLIZ.provideStationLetterPushHandler()) != null) {
            listMutableListOf.add(absBaseInnerPushHandlerProvideStationLetterPushHandler);
        }
        return listMutableListOf;
    }
}
