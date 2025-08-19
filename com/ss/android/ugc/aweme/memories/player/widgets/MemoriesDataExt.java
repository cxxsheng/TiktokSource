package com.ss.android.ugc.aweme.memories.player.widgets;

import X.C1388370m7k;
import X.C1389970mAK;
import X.C1389980mAL;
import X.C442660HHh;
import X.InterfaceC2264641Ddj;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.utils.MemoriesTimer;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesDataExt extends CommonDataExtension<MemoriesFeedParams, List<? extends Aweme>> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return false;
    }

    private final List<Aweme> doRequest() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        return (List) getInjectData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        String scene;
        super.onDestroy();
        IMemoriesDataService iMemoriesDataServiceDataService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService();
        LaunchConfig launchConfig = ((MemoriesFeedParams) getFeedParam()).getLaunchConfig();
        if (launchConfig == null || (scene = launchConfig.getScene()) == null) {
            scene = "MemoriesDataExt";
        }
        iMemoriesDataServiceDataService.clearScene(scene);
        List<? extends Aweme> injectData = getInjectData();
        if (injectData != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : injectData) {
                if (obj instanceof MemoriesAweme) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                MemoriesAweme memoriesAweme = (MemoriesAweme) it.next();
                memoriesAweme.setValid(false);
                memoriesAweme.setStoryGroup(null);
                memoriesAweme.setAid(null);
            }
        }
        setInjectData(null);
        C1388370m7k c1388370m7k = MemoriesTimer.LIZJ;
        if (c1388370m7k != null) {
            c1388370m7k.LIZIZ();
        }
        MemoriesTimer.LIZJ = null;
        FragmentActivity context = getActivity();
        Intrinsics.checkNotNullParameter(context, "context");
        C1389970mAK c1389970mAK = C442660HHh.LIZ;
        if (c1389970mAK != null) {
            C442660HHh.LJ(context, c1389970mAK);
        }
        C1389980mAL c1389980mAL = C442660HHh.LIZIZ;
        if (c1389980mAL != null) {
            C442660HHh.LJ(context, c1389980mAL);
        }
        C442660HHh.LIZ = null;
        C442660HHh.LIZIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return doRequest();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        MemoriesTimer.LIZIZ();
        LaunchConfig launchConfig = ((MemoriesFeedParams) getFeedParam()).getLaunchConfig();
        if (launchConfig == null) {
            launchConfig = new LaunchConfig();
        }
        List<Aweme> list = MemoriesDataCenter.LIZ;
        MemoriesDataCenter.LJII = launchConfig;
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().prepareScene(getActivity(), launchConfig);
        C442660HHh.LIZLLL(getActivity(), new C1389970mAK());
        C442660HHh.LIZJ(getActivity(), new C1389980mAL());
        return super.onInit(view);
    }
}
