package com.ss.android.excitingvideo.model;

import X.C18O6;
import X.C21433718nc;
import X.C21434218nh;
import X.C21437318oC;
import X.C21453918qs;
import X.C21482718vW;
import X.C318890CVg;
import X.C412470Fze;
import X.InterfaceC19874012id;
import X.InterfaceC21434818nn;
import X.InterfaceC21459018rh;
import com.bytedance.android.ad.rewarded.api.OnJsEventListener;
import com.ss.android.ad.lynx.api.ICurrentRewardInfoListener;
import com.ss.android.excitingvideo.ExcitingVideoListener;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.video.RewardAdVideoAgent;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VideoCacheModel {
    public InterfaceC21434818nn changeRewardListener;
    public InterfaceC21459018rh clientDrawLifeCycleDepend;
    public C21433718nc currentNextRewardContext;
    public ICurrentRewardInfoListener currentRewardInfoListener;
    public int currentVideoPosition;
    public C318890CVg drawBizInfo;
    public String drawContextTrace;
    public StyleTemplate drawExtraStyleTemplate;
    public InterfaceC19874012id drawRewardAdShowListener;
    public C21434218nh inspireAdPreloadModel;
    public boolean isLoadMoreDraw;
    public OnJsEventListener jsEventListener;
    public C21482718vW liveAdManager;
    public INextRewardListener nextRewardListener;
    public C18O6 oneStageModel;
    public C21453918qs preRenderVideoEngineBean;
    public IRewardCompleteListener rewardCompleteListener;
    public boolean sendRewardInTime;
    public ExcitingVideoListener videoListener;
    public final CopyOnWriteArrayList<VideoAd> videoAdList = new CopyOnWriteArrayList<>();
    public final ConcurrentHashMap<Integer, VideoAd> videoAdHashCodeMap = new ConcurrentHashMap<>();
    public int showTimes = 1;
    public int showTimesWithoutChangeAd = 1;
    public Map<VideoAd, RewardAdVideoAgent> videoAgentCacheMap = new LinkedHashMap();
    public boolean drawHasMore = true;
    public final AtomicInteger preSendCount = new AtomicInteger(0);
    public C21433718nc followingNextRewardContext = new Object() { // from class: X.18nc
    };

    public final InterfaceC21434818nn getChangeRewardListener() {
        return null;
    }

    public final ICurrentRewardInfoListener getCurrentRewardInfoListener() {
        return null;
    }

    public final void setChangeRewardListener(InterfaceC21434818nn interfaceC21434818nn) {
    }

    public final void setCurrentRewardInfoListener(ICurrentRewardInfoListener iCurrentRewardInfoListener) {
    }

    public static final class Builder {
        public final VideoCacheModel inst = new VideoCacheModel();

        public final VideoCacheModel build() {
            return this.inst;
        }

        public final Builder changeRewardListener(InterfaceC21434818nn interfaceC21434818nn) {
            this.inst.setChangeRewardListener(interfaceC21434818nn);
            return this;
        }

        public final Builder currentRewardInfoListener(ICurrentRewardInfoListener iCurrentRewardInfoListener) {
            this.inst.setCurrentRewardInfoListener(iCurrentRewardInfoListener);
            return this;
        }

        public final Builder jsEventListener(OnJsEventListener onJsEventListener) {
            this.inst.setJsEventListener(onJsEventListener);
            return this;
        }

        public final Builder nextRewardListener(INextRewardListener iNextRewardListener) {
            this.inst.setNextRewardListener(iNextRewardListener);
            return this;
        }

        public final Builder rewardCompleteListener(IRewardCompleteListener iRewardCompleteListener) {
            this.inst.setRewardCompleteListener(iRewardCompleteListener);
            return this;
        }

        public final Builder sendRewardInTime(boolean z) {
            this.inst.setSendRewardInTime(z);
            return this;
        }

        public final Builder showTimes(int i) {
            this.inst.setShowTimes(i);
            return this;
        }

        public final Builder showTimesWithoutChangeAd(int i) {
            this.inst.setShowTimesWithoutChangeAd(i);
            return this;
        }

        public final Builder videoAd(VideoAd videoAd) {
            videoAdList(CollectionsKt__CollectionsJVMKt.listOf(videoAd));
            return this;
        }

        public final Builder videoListener(ExcitingVideoListener excitingVideoListener) {
            this.inst.setVideoListener(excitingVideoListener);
            return this;
        }

        public final Builder videoAdList(List<? extends VideoAd> list) {
            List<? extends VideoAd> listFilterNotNull;
            if (list != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
                this.inst.appendVideoAdList(listFilterNotNull);
            }
            return this;
        }

        public final Builder videoAgent(RewardAdVideoAgent rewardAdVideoAgent) {
            if (rewardAdVideoAgent != null) {
                this.inst.getVideoAgentCacheMap().put(rewardAdVideoAgent.getAd(), rewardAdVideoAgent);
            }
            return this;
        }
    }

    public final InterfaceC21459018rh getClientDrawLifeCycleDepend() {
        return this.clientDrawLifeCycleDepend;
    }

    public final C21433718nc getCurrentNextRewardContext() {
        return this.currentNextRewardContext;
    }

    public final int getCurrentVideoPosition() {
        return this.currentVideoPosition;
    }

    public final C318890CVg getDrawBizInfo() {
        return this.drawBizInfo;
    }

    public final String getDrawContextTrace() {
        return this.drawContextTrace;
    }

    public final StyleTemplate getDrawExtraStyleTemplate() {
        return this.drawExtraStyleTemplate;
    }

    public final boolean getDrawHasMore() {
        return this.drawHasMore;
    }

    public final InterfaceC19874012id getDrawRewardAdShowListener() {
        return this.drawRewardAdShowListener;
    }

    public final C21433718nc getFollowingNextRewardContext() {
        return this.followingNextRewardContext;
    }

    public final C21434218nh getInspireAdPreloadModel() {
        return this.inspireAdPreloadModel;
    }

    public final OnJsEventListener getJsEventListener() {
        return this.jsEventListener;
    }

    public final C21482718vW getLiveAdManager() {
        return this.liveAdManager;
    }

    public final INextRewardListener getNextRewardListener() {
        return this.nextRewardListener;
    }

    public final C18O6 getOneStageModel() {
        return this.oneStageModel;
    }

    public final C21453918qs getPreRenderVideoEngineBean() {
        return this.preRenderVideoEngineBean;
    }

    public final AtomicInteger getPreSendCount() {
        return this.preSendCount;
    }

    public final IRewardCompleteListener getRewardCompleteListener() {
        return this.rewardCompleteListener;
    }

    public final boolean getSendRewardInTime() {
        return this.sendRewardInTime;
    }

    public final int getShowTimes() {
        return this.showTimes;
    }

    public final int getShowTimesWithoutChangeAd() {
        return this.showTimesWithoutChangeAd;
    }

    public final ConcurrentHashMap<Integer, VideoAd> getVideoAdHashCodeMap() {
        return this.videoAdHashCodeMap;
    }

    public final CopyOnWriteArrayList<VideoAd> getVideoAdList() {
        return this.videoAdList;
    }

    public final Map<VideoAd, RewardAdVideoAgent> getVideoAgentCacheMap() {
        return this.videoAgentCacheMap;
    }

    public final ExcitingVideoListener getVideoListener() {
        return this.videoListener;
    }

    public final boolean isLoadMoreDraw() {
        return this.isLoadMoreDraw;
    }

    public final VideoAd getVideoAd() {
        return (VideoAd) CollectionsKt___CollectionsKt.getOrNull(this.videoAdList, this.currentVideoPosition);
    }

    public final void release() {
        C21453918qs c21453918qs = this.preRenderVideoEngineBean;
        if (c21453918qs != null) {
            TTVideoEngine tTVideoEngine = c21453918qs.LIZ;
            if (tTVideoEngine != null) {
                tTVideoEngine.releaseAsync();
                c21453918qs.LIZ = null;
            }
            c21453918qs.LIZIZ(null);
            c21453918qs.LIZIZ.clear();
        }
    }

    public final void createVideoAgent() {
        Iterator<VideoAd> it = this.videoAdList.iterator();
        while (it.hasNext()) {
            VideoAd videoAd = it.next();
            Map<VideoAd, RewardAdVideoAgent> map = this.videoAgentCacheMap;
            Intrinsics.checkNotNullExpressionValue(videoAd, "videoAd");
            map.put(videoAd, C21437318oC.LIZ(videoAd));
        }
    }

    public final RewardAdVideoAgent getVideoAgent() {
        VideoAd videoAd;
        RewardAdVideoAgent rewardAdVideoAgent = this.videoAgentCacheMap.get(getVideoAd());
        if ((rewardAdVideoAgent == null || rewardAdVideoAgent.LJIIIZ) && (videoAd = getVideoAd()) != null) {
            this.videoAgentCacheMap.put(videoAd, C21437318oC.LIZ(getVideoAd()));
        }
        return this.videoAgentCacheMap.get(getVideoAd());
    }

    public final void setClientDrawLifeCycleDepend(InterfaceC21459018rh interfaceC21459018rh) {
        this.clientDrawLifeCycleDepend = interfaceC21459018rh;
    }

    public final void setCurrentNextRewardContext(C21433718nc c21433718nc) {
        this.currentNextRewardContext = c21433718nc;
    }

    public final void setCurrentVideoPosition(int i) {
        this.currentVideoPosition = i;
    }

    public final void setDrawBizInfo(C318890CVg c318890CVg) {
        this.drawBizInfo = c318890CVg;
    }

    public final void setDrawContextTrace(String str) {
        this.drawContextTrace = str;
    }

    public final void setDrawExtraStyleTemplate(StyleTemplate styleTemplate) {
        this.drawExtraStyleTemplate = styleTemplate;
    }

    public final void setDrawHasMore(boolean z) {
        this.drawHasMore = z;
    }

    public final void setDrawRewardAdShowListener(InterfaceC19874012id interfaceC19874012id) {
        this.drawRewardAdShowListener = interfaceC19874012id;
    }

    public final void setInspireAdPreloadModel(C21434218nh c21434218nh) {
        this.inspireAdPreloadModel = c21434218nh;
    }

    public final void setJsEventListener(OnJsEventListener onJsEventListener) {
        this.jsEventListener = onJsEventListener;
    }

    public final void setLiveAdManager(C21482718vW c21482718vW) {
        this.liveAdManager = c21482718vW;
    }

    public final void setLoadMoreDraw(boolean z) {
        this.isLoadMoreDraw = z;
    }

    public final void setNextRewardListener(INextRewardListener iNextRewardListener) {
        this.nextRewardListener = iNextRewardListener;
    }

    public final void setOneStageModel(C18O6 c18o6) {
        this.oneStageModel = c18o6;
    }

    public final void setPreRenderVideoEngineBean(C21453918qs c21453918qs) {
        this.preRenderVideoEngineBean = c21453918qs;
    }

    public final void setRewardCompleteListener(IRewardCompleteListener iRewardCompleteListener) {
        this.rewardCompleteListener = iRewardCompleteListener;
    }

    public final void setSendRewardInTime(boolean z) {
        this.sendRewardInTime = z;
    }

    public final void setShowTimes(int i) {
        this.showTimes = i;
    }

    public final void setShowTimesWithoutChangeAd(int i) {
        this.showTimesWithoutChangeAd = i;
    }

    public final void setVideoListener(ExcitingVideoListener excitingVideoListener) {
        this.videoListener = excitingVideoListener;
    }

    public final void setFollowingNextRewardContext(C21433718nc c21433718nc) {
        Intrinsics.checkNotNullParameter(c21433718nc, "<set-?>");
        this.followingNextRewardContext = c21433718nc;
    }

    public final void setVideoAgentCacheMap(Map<VideoAd, RewardAdVideoAgent> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.videoAgentCacheMap = map;
    }

    public final void transmitNextRewardContext(VideoCacheModel videoCacheModel) {
        if (videoCacheModel != null) {
            this.currentNextRewardContext = videoCacheModel.followingNextRewardContext;
        }
    }

    public final void setDrawContextInfo(C412470Fze c412470Fze) {
        if (c412470Fze != null) {
            this.drawHasMore = c412470Fze.LIZIZ();
            this.drawContextTrace = c412470Fze.LIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void appendVideoAdList(List<? extends VideoAd> adList) {
        Intrinsics.checkNotNullParameter(adList, "adList");
        this.videoAdList.addAll(adList);
        for (Object obj : adList) {
            this.videoAdHashCodeMap.put(Integer.valueOf(obj.hashCode()), obj);
        }
    }

    public final VideoAd removeVideoAd(int i) {
        if (i >= 0 && i < this.videoAdList.size()) {
            VideoAd videoAdRemove = this.videoAdList.remove(i);
            this.videoAdHashCodeMap.remove(Integer.valueOf(videoAdRemove.hashCode()));
            return videoAdRemove;
        }
        return null;
    }
}
