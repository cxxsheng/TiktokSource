package com.ss.android.ugc.aweme.familiar.service;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.friends_story.service.FamiliarStoryFlowServiceImpl;
import com.ss.android.ugc.aweme.feed.bean.InteractiveInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarStoryFlowService implements IFamiliarStoryFlowService {
    public static final FamiliarStoryFlowService INSTANCE = new FamiliarStoryFlowService();
    public final /* synthetic */ IFamiliarStoryFlowService $$delegate_0;

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public void forceSyncFocusItem() {
        this.$$delegate_0.forceSyncFocusItem();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public String getAnchoredPlayAid() {
        return this.$$delegate_0.getAnchoredPlayAid();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public DuxPopupNotice getPublishSnackBar(Context context, Aweme aweme) {
        return this.$$delegate_0.getPublishSnackBar(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public String getStoryFlowDetailCommentHint(FragmentActivity fragmentActivity) {
        return this.$$delegate_0.getStoryFlowDetailCommentHint(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public boolean isNewStoryFlowEnable() {
        return this.$$delegate_0.isNewStoryFlowEnable();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public boolean isStoryFlowDetailPage(FragmentActivity fragmentActivity) {
        return this.$$delegate_0.isStoryFlowDetailPage(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public void putInteractiveInfoInDisk(String str, InteractiveInfo interactiveInfo) {
        Intrinsics.checkNotNullParameter(interactiveInfo, "interactiveInfo");
        this.$$delegate_0.putInteractiveInfoInDisk(str, interactiveInfo);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public String storyFlowDetailPageMob(FragmentActivity fragmentActivity, Boolean bool) {
        return this.$$delegate_0.storyFlowDetailPageMob(fragmentActivity, bool);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public boolean storyFlowPageMob(FragmentActivity fragmentActivity, Boolean bool) {
        return this.$$delegate_0.storyFlowPageMob(fragmentActivity, bool);
    }

    public FamiliarStoryFlowService() {
        IFamiliarStoryFlowService iFamiliarStoryFlowServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarStoryFlowService.class, false);
        if (serviceFromMap != null) {
            iFamiliarStoryFlowServiceLIZ = (IFamiliarStoryFlowService) serviceFromMap;
        } else {
            iFamiliarStoryFlowServiceLIZ = FamiliarStoryFlowServiceImpl.LIZ();
        }
        this.$$delegate_0 = iFamiliarStoryFlowServiceLIZ;
    }
}
