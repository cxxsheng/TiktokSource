package com.ss.android.ugc.aweme.sharefeed.subScene;

import X.C1086290eGW;
import X.InterfaceC1085420eF7;
import X.InterfaceC1086620eH3;
import com.ss.android.ugc.aweme.experiment.InterceptHubbleEntrance;
import com.ss.android.ugc.aweme.share.service.IShareChanelInterceptService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class HubbleShareChanelInterceptServiceImp implements IShareChanelInterceptService {
    public List<String> blackList = CollectionsKt__CollectionsKt.mutableListOf(ChannelKey.douPlus.getValue(), ChannelKey.douShop.getValue(), ChannelKey.localPromotion.getValue(), ChannelKey.liveWallPaper.getValue(), ChannelKey.adIntra.getValue(), ChannelKey.toutiao.getValue());

    @Override // com.ss.android.ugc.aweme.share.service.IShareChanelInterceptService
    public void intercept(List<String> channelList, String channelName) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        List<InterfaceC1086620eH3> list = C1086290eGW.LIZ;
        C1086290eGW.LIZ(channelList, this.blackList);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareChanelInterceptService
    public boolean isIntercept(SharePackage sharePackage, InterfaceC1085420eF7 model) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(model, "model");
        return ((Boolean) InterceptHubbleEntrance.LIZ.getValue()).booleanValue();
    }
}
