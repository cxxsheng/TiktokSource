package com.ss.android.ugc.aweme.services;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.main.HomePageUIServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomePageUIService implements IHomePageUIService {
    public static final HomePageUIService INSTANCE = new HomePageUIService();
    public final /* synthetic */ IHomePageUIService $$delegate_0;

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public void addRootFragment(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.$$delegate_0.addRootFragment(activity);
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public int getBottomTabDividerResId() {
        return this.$$delegate_0.getBottomTabDividerResId();
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public int getCommonTitleBarRedId() {
        return this.$$delegate_0.getCommonTitleBarRedId();
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public int getGlobalCommentContainerId() {
        return this.$$delegate_0.getGlobalCommentContainerId();
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public int getTitleBarContainerResId() {
        return this.$$delegate_0.getTitleBarContainerResId();
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public int getTitleShadowRedId() {
        return this.$$delegate_0.getTitleShadowRedId();
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public int getTopLeftEntranceResId() {
        return this.$$delegate_0.getTopLeftEntranceResId();
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public void hidePublishView(FragmentActivity fragmentActivity) {
        this.$$delegate_0.hidePublishView(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.services.IHomePageUIService
    public void tryShowPublishView(FragmentActivity fragmentActivity) {
        this.$$delegate_0.tryShowPublishView(fragmentActivity);
    }

    public HomePageUIService() {
        IHomePageUIService iHomePageUIServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomePageUIService.class, false);
        if (serviceFromMap != null) {
            iHomePageUIServiceLIZ = (IHomePageUIService) serviceFromMap;
        } else {
            iHomePageUIServiceLIZ = HomePageUIServiceImpl.LIZ();
        }
        this.$$delegate_0 = iHomePageUIServiceLIZ;
    }
}
