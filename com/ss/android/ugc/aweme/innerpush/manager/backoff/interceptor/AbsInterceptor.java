package com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitCheckInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.model.BannerStatus;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.model.BannerStatusQueue;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.model.LaunchEngine;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushSPUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes44.dex */
public abstract class AbsInterceptor implements IInterceptor {
    public InnerPushRequest innerPushRequest;
    public Map<String, BannerStatusQueue> notClickQueueMap;
    public Map<String, BannerStatusQueue> slideQueueMap;

    public abstract String getExitDimension();

    public abstract String getNotClickQueueKey(InnerPushExitCheckInfo innerPushExitCheckInfo);

    public abstract String getSlideQueueKey(InnerPushExitCheckInfo innerPushExitCheckInfo);

    private final boolean intercept() {
        if (checkExit(true) != null) {
            return true;
        }
        return false;
    }

    public final boolean checkAndReportExitStatus() {
        InnerPushExitCheckInfo innerPushExitCheckInfoCheckExit = checkExit(false);
        this.innerPushRequest = null;
        if (innerPushExitCheckInfoCheckExit == null) {
            return false;
        }
        reportExitInfo(innerPushExitCheckInfoCheckExit);
        return true;
    }

    public final void clearExitInfo() {
        Map<String, BannerStatusQueue> map = this.slideQueueMap;
        if (map != null) {
            map.clear();
        }
        Map<String, BannerStatusQueue> map2 = this.notClickQueueMap;
        if (map2 != null) {
            map2.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.IInterceptor
    public void injectRequest(InnerPushRequest innerPushRequest) {
        Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
        this.innerPushRequest = innerPushRequest;
    }

    private final long calculateTimeInterval(String str) {
        Long longOrNull;
        if (str == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) == null) {
            return -1L;
        }
        return (System.currentTimeMillis() - longOrNull.longValue()) / 1000;
    }

    private final void reportExitInfo(InnerPushExitCheckInfo innerPushExitCheckInfo) {
        String strValueOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String dimension = innerPushExitCheckInfo.getDimension();
        String str = "";
        if (dimension == null) {
            dimension = "";
        }
        if (Intrinsics.areEqual(dimension, "group_tag")) {
            dimension = "group";
        }
        if (Intrinsics.areEqual(dimension, "type_tag")) {
            dimension = "type";
        }
        linkedHashMap.put("dimension", dimension);
        String name = innerPushExitCheckInfo.getName();
        if (name != null) {
            str = name;
        }
        linkedHashMap.put("value", str);
        if (innerPushExitCheckInfo.getSlideExitPeriod() != 0) {
            strValueOf = String.valueOf(innerPushExitCheckInfo.getSlideExitPeriod());
        } else {
            strValueOf = String.valueOf(innerPushExitCheckInfo.getNotClickExitPeriod());
        }
        linkedHashMap.put("exit_until", strValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_push_exit_info", linkedHashMap, "com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.AbsInterceptor", "com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.AbsInterceptor", "reportExitInfo", "(Lcom/ss/android/ugc/aweme/innerpush/api/model/InnerPushExitCheckInfo;)V", "0");
        InnerPushLog2.i(InnerPushModuleTag.EXIT, "report exit info: ", linkedHashMap);
    }

    public InnerPushExitCheckInfo findAndMergeExitInfo(List<InnerPushExitInfo> list) {
        if (list != null && !list.isEmpty()) {
            InnerPushExitCheckInfo innerPushExitCheckInfo = new InnerPushExitCheckInfo(null, null, UserPublishActiveness.INVALID_VALUE, 0L, UserPublishActiveness.INVALID_VALUE, 0L);
            for (InnerPushExitInfo innerPushExitInfo : list) {
                if (innerPushExitInfo.getActionCount() != null && innerPushExitInfo.getHiddenPeriod() != null) {
                    Integer actionType = innerPushExitInfo.getActionType();
                    if (actionType != null && actionType.intValue() == 1) {
                        Integer actionCount = innerPushExitInfo.getActionCount();
                        Intrinsics.checkNotNull(actionCount);
                        innerPushExitCheckInfo.setSlideCount(actionCount.intValue());
                        Long hiddenPeriod = innerPushExitInfo.getHiddenPeriod();
                        Intrinsics.checkNotNull(hiddenPeriod);
                        innerPushExitCheckInfo.setSlideExitPeriod(hiddenPeriod.longValue());
                    } else {
                        Integer actionType2 = innerPushExitInfo.getActionType();
                        if (actionType2 != null && actionType2.intValue() == 2) {
                            Integer actionCount2 = innerPushExitInfo.getActionCount();
                            Intrinsics.checkNotNull(actionCount2);
                            innerPushExitCheckInfo.setNotClickCount(actionCount2.intValue());
                            Long hiddenPeriod2 = innerPushExitInfo.getHiddenPeriod();
                            Intrinsics.checkNotNull(hiddenPeriod2);
                            innerPushExitCheckInfo.setNotClickExitPeriod(hiddenPeriod2.longValue());
                        }
                    }
                }
            }
            return innerPushExitCheckInfo;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea A[PHI: r3 r12
      0x00ea: PHI (r3v14 boolean) = (r3v13 boolean), (r3v17 boolean) binds: [B:41:0x00d7, B:45:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r12v1 boolean) = (r12v0 boolean), (r12v3 boolean) binds: [B:41:0x00d7, B:45:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitCheckInfo checkExit(boolean r23) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.AbsInterceptor.checkExit(boolean):com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitCheckInfo");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.IInterceptor
    public void launch(LaunchEngine launchEngine, int i) {
        Map<String, Object> simplePushInfoMap;
        InnerPushMessage innerPushMessage;
        Intrinsics.checkNotNullParameter(launchEngine, "launchEngine");
        if (intercept()) {
            launchEngine.getInterceptStatus().setIntercept(true);
            InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.EXIT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exit by ");
            sb.append(getExitDimension());
            String strRelease = StringBuilderCache.release(sb);
            InnerPushRequest innerPushRequest = this.innerPushRequest;
            if (innerPushRequest != null && (innerPushMessage = innerPushRequest.getInnerPushMessage()) != null) {
                simplePushInfoMap = innerPushMessage.getSimplePushInfoMap();
            } else {
                simplePushInfoMap = null;
            }
            InnerPushLog2.i(innerPushModuleTag, strRelease, simplePushInfoMap);
            return;
        }
        launchEngine.next(i + 1);
    }

    public final void updateBannerStatus(String id, String newStatus) {
        Collection<BannerStatusQueue> collectionValues;
        Map<String, Object> simplePushInfoMap;
        InnerPushMessage innerPushMessage;
        Collection<BannerStatusQueue> collectionValues2;
        Map<String, Object> simplePushInfoMap2;
        InnerPushMessage innerPushMessage2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        if (!TextUtils.isEmpty(id) && !TextUtils.isEmpty(newStatus)) {
            Map<String, BannerStatusQueue> map = this.slideQueueMap;
            if (map != null && (collectionValues2 = map.values()) != null) {
                for (BannerStatusQueue bannerStatusQueue : collectionValues2) {
                    if (!Intrinsics.areEqual(newStatus, "slide")) {
                        bannerStatusQueue.clear();
                        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.EXIT;
                        InnerPushRequest innerPushRequest = this.innerPushRequest;
                        if (innerPushRequest != null && (innerPushMessage2 = innerPushRequest.getInnerPushMessage()) != null) {
                            simplePushInfoMap2 = innerPushMessage2.getSimplePushInfoMap();
                        } else {
                            simplePushInfoMap2 = null;
                        }
                        InnerPushLog2.i(innerPushModuleTag, "exit intercept: not slide, clear slide status", simplePushInfoMap2);
                    } else {
                        String strUpdateStatus = bannerStatusQueue.updateStatus(id, newStatus);
                        if (!Intrinsics.areEqual(strUpdateStatus, "update_failed")) {
                            InnerPushSPUtils.INSTANCE.setBannerStatus(strUpdateStatus, bannerStatusQueue.toList());
                        }
                    }
                }
            }
            Map<String, BannerStatusQueue> map2 = this.notClickQueueMap;
            if (map2 != null && (collectionValues = map2.values()) != null) {
                for (BannerStatusQueue bannerStatusQueue2 : collectionValues) {
                    if (Intrinsics.areEqual(newStatus, "click")) {
                        bannerStatusQueue2.clear();
                        InnerPushModuleTag innerPushModuleTag2 = InnerPushModuleTag.EXIT;
                        InnerPushRequest innerPushRequest2 = this.innerPushRequest;
                        if (innerPushRequest2 != null && (innerPushMessage = innerPushRequest2.getInnerPushMessage()) != null) {
                            simplePushInfoMap = innerPushMessage.getSimplePushInfoMap();
                        } else {
                            simplePushInfoMap = null;
                        }
                        InnerPushLog2.i(innerPushModuleTag2, "exit intercept: click opt, clear all status", simplePushInfoMap);
                    } else {
                        String strUpdateStatus2 = bannerStatusQueue2.updateStatus(id, newStatus);
                        if (!Intrinsics.areEqual(strUpdateStatus2, "update_failed")) {
                            InnerPushSPUtils.INSTANCE.setBannerStatus(strUpdateStatus2, bannerStatusQueue2.toList());
                        }
                    }
                }
            }
        }
    }

    public final void initQueue(InnerPushRequest innerPushRequest, boolean z) {
        Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
        InnerPushExitCheckInfo innerPushExitCheckInfoExitInfo = exitInfo(innerPushRequest);
        Map<String, Object> simplePushInfoMap = null;
        if (innerPushExitCheckInfoExitInfo == null) {
            InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.EXIT;
            InnerPushMessage innerPushMessage = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage != null) {
                simplePushInfoMap = innerPushMessage.getSimplePushInfoMap();
            }
            InnerPushLog2.d(innerPushModuleTag, "exit intercept: init queue, has empty exit info, skip", simplePushInfoMap);
            return;
        }
        if (TextUtils.isEmpty(innerPushExitCheckInfoExitInfo.getName())) {
            InnerPushModuleTag innerPushModuleTag2 = InnerPushModuleTag.EXIT;
            InnerPushMessage innerPushMessage2 = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage2 != null) {
                simplePushInfoMap = innerPushMessage2.getSimplePushInfoMap();
            }
            InnerPushLog2.d(innerPushModuleTag2, "exit intercept: init queue, has empty exit name, skip", simplePushInfoMap);
            return;
        }
        if (!TextUtils.equals(innerPushExitCheckInfoExitInfo.getDimension(), getExitDimension())) {
            InnerPushModuleTag innerPushModuleTag3 = InnerPushModuleTag.EXIT;
            InnerPushMessage innerPushMessage3 = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage3 != null) {
                simplePushInfoMap = innerPushMessage3.getSimplePushInfoMap();
            }
            InnerPushLog2.d(innerPushModuleTag3, "exit intercept: init queue, dimension can not match, skip", simplePushInfoMap);
            return;
        }
        if (this.slideQueueMap == null) {
            this.slideQueueMap = new LinkedHashMap();
        }
        if (this.notClickQueueMap == null) {
            this.notClickQueueMap = new LinkedHashMap();
        }
        String slideQueueKey = getSlideQueueKey(innerPushExitCheckInfoExitInfo);
        Map<String, BannerStatusQueue> map = this.slideQueueMap;
        Intrinsics.checkNotNull(map);
        BannerStatusQueue bannerStatusQueue = map.get(slideQueueKey);
        if (bannerStatusQueue == null) {
            bannerStatusQueue = new BannerStatusQueue(slideQueueKey);
            Map<String, BannerStatusQueue> map2 = this.slideQueueMap;
            Intrinsics.checkNotNull(map2);
            map2.put(slideQueueKey, bannerStatusQueue);
        }
        String notClickQueueKey = getNotClickQueueKey(innerPushExitCheckInfoExitInfo);
        Map<String, BannerStatusQueue> map3 = this.notClickQueueMap;
        Intrinsics.checkNotNull(map3);
        BannerStatusQueue bannerStatusQueue2 = map3.get(notClickQueueKey);
        if (bannerStatusQueue2 == null) {
            bannerStatusQueue2 = new BannerStatusQueue(notClickQueueKey);
            Map<String, BannerStatusQueue> map4 = this.notClickQueueMap;
            Intrinsics.checkNotNull(map4);
            map4.put(notClickQueueKey, bannerStatusQueue2);
        }
        if (!z) {
            InnerPushModuleTag innerPushModuleTag4 = InnerPushModuleTag.EXIT;
            InnerPushMessage innerPushMessage4 = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage4 != null) {
                simplePushInfoMap = innerPushMessage4.getSimplePushInfoMap();
            }
            InnerPushLog2.d(innerPushModuleTag4, "exit intercept: init queue done, will not record request", simplePushInfoMap);
            return;
        }
        if (innerPushExitCheckInfoExitInfo.getSlideExitPeriod() > 0) {
            bannerStatusQueue.offer(new BannerStatus(innerPushRequest.getId(), "default", String.valueOf(System.currentTimeMillis()), slideQueueKey));
            InnerPushSPUtils.INSTANCE.setBannerStatus(slideQueueKey, bannerStatusQueue.toList());
        }
        if (innerPushExitCheckInfoExitInfo.getNotClickExitPeriod() > 0) {
            bannerStatusQueue2.offer(new BannerStatus(innerPushRequest.getId(), "default", String.valueOf(System.currentTimeMillis()), notClickQueueKey));
            InnerPushSPUtils.INSTANCE.setBannerStatus(notClickQueueKey, bannerStatusQueue2.toList());
        }
    }

    public static /* synthetic */ void initQueue$default(AbsInterceptor absInterceptor, InnerPushRequest innerPushRequest, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = true;
            }
            absInterceptor.initQueue(innerPushRequest, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initQueue");
    }
}
