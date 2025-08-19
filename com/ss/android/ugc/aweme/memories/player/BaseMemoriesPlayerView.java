package com.ss.android.ugc.aweme.memories.player;

import X.C1374970lm8;
import X.C1386710m54;
import X.InterfaceC20176913qO;
import Y.AObserverS259S0100000_29;
import android.app.Activity;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.memories.utils.MemoriesTimer;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class BaseMemoriesPlayerView extends BaseFeedPlayerView {
    public final VideoViewHolderProducerParams a;
    public boolean b;
    public IFeedViewHolder c;
    public final C1374970lm8 d;
    public Aweme e;
    public final Lazy f;

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LIZ(InterfaceC20176913qO interfaceC20176913qO) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final VideoSurfaceHolder LJ() {
        return null;
    }

    @Override // X.InterfaceC1653220t0v
    public final IPlayer.VideoMediaMeta LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJJIFFI(InterfaceC20176913qO interfaceC20176913qO) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final int getContentType() {
        return 3;
    }

    @Override // X.InterfaceC1653220t0v
    public final long getCurrentPosition() {
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final Surface getSurface() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final boolean isTextureAvailable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void makeTexturePaused(boolean z) {
    }

    @Override // X.InterfaceC1653220t0v
    public final void pause() {
    }

    @Override // X.InterfaceC1653220t0v
    public final void release() {
    }

    @Override // X.InterfaceC1653220t0v
    public final void resume() {
    }

    @Override // X.InterfaceC1653220t0v
    public final void stopSamplePlayProgress() {
    }

    public final LaunchConfig LJJIIZ() {
        return (LaunchConfig) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final View getVideoView() {
        IFeedPlayerView feedPlayerView;
        IFeedViewHolder iFeedViewHolderLIZJ = LIZJ();
        if (iFeedViewHolderLIZJ != null && (feedPlayerView = iFeedViewHolderLIZJ.getFeedPlayerView()) != null) {
            return feedPlayerView.getVideoView();
        }
        return null;
    }

    public final void LJJIJ() {
        String aid;
        Aweme aweme = this.e;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C1374970lm8 c1374970lm8 = this.d;
            String str = String.format("player_%s", Arrays.copyOf(new Object[]{aid}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            c1374970lm8.LIZJ = str;
            String str2 = this.d.LIZJ;
            if (str2 == null) {
                return;
            }
            MemoriesTimer.LIZ(str2).LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJJ() {
        FeedItemFragmentVM feedVM;
        QLiveData<Pair<Integer, Boolean>> qLiveData;
        Pair<Integer, Boolean> value;
        ComponentActivity componentActivity;
        IFeedViewHolder iFeedViewHolder;
        FeedItemFragmentVM feedVM2;
        QLiveData<Unit> qLiveData2;
        if (!this.b) {
            return;
        }
        Activity activityP = this.a.LIZLLL.getActivityP();
        if ((activityP instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityP) != null && (iFeedViewHolder = this.c) != null && (feedVM2 = iFeedViewHolder.getFeedVM()) != null && (qLiveData2 = feedVM2.h6) != null) {
            qLiveData2.removeObservers(componentActivity);
        }
        this.b = false;
        LJJIIZI();
        IFeedViewHolder iFeedViewHolder2 = this.c;
        if (iFeedViewHolder2 != null && (feedVM = iFeedViewHolder2.getFeedVM()) != null && (qLiveData = feedVM.f6) != null && (value = qLiveData.getValue()) != null && value.getFirst().intValue() == 1 && !value.getSecond().booleanValue()) {
            qLiveData.setValue(new Pair<>(1, Boolean.TRUE));
        }
    }

    public final void LJJIIZI() {
        C1386710m54 c1386710m54;
        long jLongValue;
        IMemoriesService iMemoriesServiceMemoriesService;
        IMemoriesDataService iMemoriesDataServiceDataService;
        String str = this.d.LIZJ;
        if (str != null && (c1386710m54 = (C1386710m54) ((LinkedHashMap) MemoriesTimer.LIZ).get(str)) != null) {
            long jLIZ = c1386710m54.LIZ();
            IExternalService orNull = IExternalService.Companion.getOrNull();
            long jLongValue2 = 0;
            if (orNull != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iMemoriesDataServiceDataService = iMemoriesServiceMemoriesService.dataService()) != null) {
                Long l = iMemoriesDataServiceDataService.totalCountOf(MemoryType.LOCAL);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                Long l2 = iMemoriesDataServiceDataService.totalCountOf(MemoryType.AWEME);
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                }
            } else {
                jLongValue = 0;
                jLongValue2 = 0;
            }
            List<Aweme> list = MemoriesDataCenter.LIZ;
            int size = MemoriesDataCenter.LIZLLL(AFLambdaS387S0000000_29.get$arr$(133)).size();
            int size2 = MemoriesDataCenter.LIZLLL(AFLambdaS387S0000000_29.get$arr$(132)).size();
            LaunchConfig launchConfigLJJIIZ = LJJIIZ();
            int size3 = this.d.LIZ.size();
            C1374970lm8 c1374970lm8 = this.d;
            boolean z = c1374970lm8.LIZIZ;
            long j = jLongValue + jLongValue2;
            List<Memento> list2 = c1374970lm8.LIZLLL;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!(((Memento) next).getPlayerAweme() instanceof LocalThemeVideoMemoryAweme)) {
                    arrayList.add(next);
                }
            }
            int size4 = arrayList.size();
            List<Memento> list3 = this.d.LIZLLL;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = ((ArrayList) list3).iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((Memento) next2).getPlayerAweme() instanceof LocalThemeVideoMemoryAweme) {
                    arrayList2.add(next2);
                }
            }
            MemoriesPlayerMob.LJJII(launchConfigLJJIIZ, jLIZ, size3, z, jLongValue, jLongValue2, j, size4, arrayList2.size(), size2, size);
            C1374970lm8 c1374970lm82 = this.d;
            c1374970lm82.LIZ.clear();
            c1374970lm82.LIZIZ = false;
            c1374970lm82.LIZJ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJIL(int i) {
        ComponentActivity componentActivity;
        IFeedViewHolder iFeedViewHolder;
        FeedItemFragmentVM feedVM;
        QLiveData<Unit> qLiveData;
        if (this.b) {
            return;
        }
        this.c = this.a.LIZLLL.getCurrentViewHolderP();
        Activity activityP = this.a.LIZLLL.getActivityP();
        if ((activityP instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityP) != null && (iFeedViewHolder = this.c) != null && (feedVM = iFeedViewHolder.getFeedVM()) != null && (qLiveData = feedVM.h6) != null) {
            qLiveData.observe(componentActivity, new AObserverS259S0100000_29(this, 110));
        }
        this.b = true;
        LJJIJ();
        this.c = this.a.LIZLLL.getCurrentViewHolderP();
    }

    public BaseMemoriesPlayerView(ViewGroup rootView, VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.d = new C1374970lm8();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 536));
    }
}
