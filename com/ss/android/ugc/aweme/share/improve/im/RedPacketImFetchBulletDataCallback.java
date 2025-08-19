package com.ss.android.ugc.aweme.share.improve.im;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService;
import com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketUtilService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class RedPacketImFetchBulletDataCallback implements IImFetchBulletDataCallback {
    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback
    public final void onDataNotReady(SharePackage unreadySharePackage, Function1<? super SharePackage, Unit> onDataReady) {
        IRedPacketUtilService iRedPacketUtilServiceLIZ;
        Intrinsics.checkNotNullParameter(unreadySharePackage, "unreadySharePackage");
        Intrinsics.checkNotNullParameter(onDataReady, "onDataReady");
        if ((unreadySharePackage instanceof AwemeSharePackage) && (iRedPacketUtilServiceLIZ = RedPacketUtilService.LIZ()) != null) {
            Aweme aweme = ((AwemeSharePackage) unreadySharePackage).a;
            String str = aweme.favourRpNo;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String aid = aweme.getAid();
            if (aid != null) {
                str2 = aid;
            }
            iRedPacketUtilServiceLIZ.getRedPacketShareIm(str, str2, String.valueOf(unreadySharePackage.getExtras().getInt("image_index")), unreadySharePackage, new ALambdaS925S0100000_41(onDataReady, 104));
        }
    }
}
