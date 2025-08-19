package com.ss.android.ugc.aweme.teen.detailfeed.api;

import android.view.View;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class TeenDetailFeedServiceProxy implements ITeenDetailFeedService {
    public static final TeenDetailFeedServiceProxy INSTANCE = new TeenDetailFeedServiceProxy();
    public final /* synthetic */ ITeenDetailFeedService LIZ;

    @Override // com.ss.android.ugc.aweme.teen.detailfeed.api.ITeenDetailFeedService
    public void openMineWorkDetailFeed(View clickView, String mobEnterFrom, String aid, ViewModel outerViewModel) {
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mobEnterFrom, "mobEnterFrom");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(outerViewModel, "outerViewModel");
        this.LIZ.openMineWorkDetailFeed(clickView, mobEnterFrom, aid, outerViewModel);
    }

    @Override // com.ss.android.ugc.aweme.teen.detailfeed.api.ITeenDetailFeedService
    public final void openMineWorkDetailFeed(View clickView, String mobEnterFrom, List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mobEnterFrom, "mobEnterFrom");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        this.LIZ.openMineWorkDetailFeed(clickView, mobEnterFrom, awemeList);
    }

    public TeenDetailFeedServiceProxy() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        this.LIZ = (ITeenDetailFeedService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ITeenDetailFeedService.class));
    }
}
