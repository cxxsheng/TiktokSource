package com.ss.android.ugc.aweme.sharefeed.subScene;

import X.InterfaceC1085420eF7;
import com.ss.android.ugc.aweme.share.service.IShareChanelInterceptService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class JINGXUANShareChanelInterceptServiceImp implements IShareChanelInterceptService {
    @Override // com.ss.android.ugc.aweme.share.service.IShareChanelInterceptService
    public void intercept(List<String> channelList, String channelName) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareChanelInterceptService
    public boolean isIntercept(SharePackage sharePackage, InterfaceC1085420eF7 model) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(model, "model");
        return false;
    }
}
