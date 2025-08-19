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
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Pair;

/* loaded from: classes28.dex */
public interface IStoryFlowService {
    int getFlowContainerWidth(Context context);

    Pair<Integer, Integer> getFlowContentSize(Context context, Aweme aweme);

    AbstractC1025520cgV getStoryFlowAdapter(LifecycleOwner lifecycleOwner, InterfaceC1025590cgc interfaceC1025590cgc);

    Intent getStoryFlowDetailIntent(String str, String str2, String str3, boolean z);

    InterfaceC987503mo getStoryFlowHolderItemViewModel(Fragment fragment);

    RecyclerView.LayoutManager getStoryFlowLayoutManager(RecyclerView recyclerView, Context context);

    InterfaceC1665780tLB getStoryFlowSlidesItemViewModel(Fragment fragment);

    InterfaceC1406630mbC getStoryFlowVideoItemViewModel(Fragment fragment);

    AbstractC1025500cgT getStoryFlowViewHolderRegister(AbstractC1025520cgV abstractC1025520cgV);

    InterfaceC1025590cgc getStoryScrollStateManager(RecyclerView recyclerView, LifecycleOwner lifecycleOwner, InterfaceC972203kL interfaceC972203kL);

    void jumpToStoryFlowDetail(String str, String str2, String str3, boolean z);

    boolean shouldHideDislikeAction(Aweme aweme, String str, String str2, String str3);
}
