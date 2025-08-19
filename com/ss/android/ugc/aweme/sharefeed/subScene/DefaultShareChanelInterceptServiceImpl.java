package com.ss.android.ugc.aweme.sharefeed.subScene;

import X.InterfaceC1085420eF7;
import com.ss.android.ugc.aweme.share.service.IShareChanelInterceptService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DefaultShareChanelInterceptServiceImpl implements IShareChanelInterceptService {
    public static volatile DefaultShareChanelInterceptServiceImpl LIZ;

    public static DefaultShareChanelInterceptServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (DefaultShareChanelInterceptServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DefaultShareChanelInterceptServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareChanelInterceptService
    public final void intercept(List<String> channelList, String channelName) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareChanelInterceptService
    public final boolean isIntercept(SharePackage sharePackage, InterfaceC1085420eF7 model) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(model, "model");
        return false;
    }
}
