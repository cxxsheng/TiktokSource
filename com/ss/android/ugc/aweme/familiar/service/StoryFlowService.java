package com.ss.android.ugc.aweme.familiar.service;

import X.AbstractC1025500cgT;
import X.AbstractC1025520cgV;
import X.InterfaceC1025590cgc;
import X.InterfaceC1406630mbC;
import X.InterfaceC1665780tLB;
import X.InterfaceC972203kL;
import X.InterfaceC987503mo;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.friends_story.service.StoryFlowServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class StoryFlowService implements IStoryFlowService {
    public static final StoryFlowService INSTANCE = new StoryFlowService();
    public final /* synthetic */ IStoryFlowService $$delegate_0;

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public int getFlowContainerWidth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_0.getFlowContainerWidth(context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public Pair<Integer, Integer> getFlowContentSize(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.$$delegate_0.getFlowContentSize(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public AbstractC1025520cgV getStoryFlowAdapter(LifecycleOwner lifecycleOwner, InterfaceC1025590cgc interfaceC1025590cgc) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return this.$$delegate_0.getStoryFlowAdapter(lifecycleOwner, interfaceC1025590cgc);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public Intent getStoryFlowDetailIntent(String str, String str2, String str3, boolean z) {
        return this.$$delegate_0.getStoryFlowDetailIntent(str, str2, str3, z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public InterfaceC987503mo getStoryFlowHolderItemViewModel(Fragment itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        return this.$$delegate_0.getStoryFlowHolderItemViewModel(itemFragment);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public RecyclerView.LayoutManager getStoryFlowLayoutManager(RecyclerView recyclerView, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_0.getStoryFlowLayoutManager(recyclerView, context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public InterfaceC1665780tLB getStoryFlowSlidesItemViewModel(Fragment itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        return this.$$delegate_0.getStoryFlowSlidesItemViewModel(itemFragment);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public InterfaceC1406630mbC getStoryFlowVideoItemViewModel(Fragment itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        return this.$$delegate_0.getStoryFlowVideoItemViewModel(itemFragment);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public AbstractC1025500cgT getStoryFlowViewHolderRegister(AbstractC1025520cgV adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return this.$$delegate_0.getStoryFlowViewHolderRegister(adapter);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public InterfaceC1025590cgc getStoryScrollStateManager(RecyclerView recyclerView, LifecycleOwner lifecycleOwner, InterfaceC972203kL storyFlowContext) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(storyFlowContext, "storyFlowContext");
        return this.$$delegate_0.getStoryScrollStateManager(recyclerView, lifecycleOwner, storyFlowContext);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public void jumpToStoryFlowDetail(String str, String str2, String str3, boolean z) {
        this.$$delegate_0.jumpToStoryFlowDetail(str, str2, str3, z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IStoryFlowService
    public boolean shouldHideDislikeAction(Aweme aweme, String str, String str2, String str3) {
        return this.$$delegate_0.shouldHideDislikeAction(aweme, str, str2, str3);
    }

    public StoryFlowService() {
        IStoryFlowService iStoryFlowServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IStoryFlowService.class, false);
        if (serviceFromMap != null) {
            iStoryFlowServiceLIZ = (IStoryFlowService) serviceFromMap;
        } else {
            iStoryFlowServiceLIZ = StoryFlowServiceImpl.LIZ();
        }
        this.$$delegate_0 = iStoryFlowServiceLIZ;
    }
}
