package com.ss.android.ugc.aweme.im.feedguide;

import X.C0FF8;
import X.C1D94;
import X.C21643019gH;
import Y.AContinuationS681S0100000_36;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImBeSharedGuidePresenterSetting;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.experiment.ImDebugShareBtnSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "新增FeedImShareGuidePresenterV2后，这个presenter被收敛进去了")
/* loaded from: classes31.dex */
public final class BeSharedPromoteFeedImShareGuidePresenter extends PromoteFeedImShareGuidePresenter {
    public final String TAG = "BeSharedPromoteFeedImShareGuidePresenter";
    public List<Long> imSharedUidListInAweme;
    public CopyOnWriteArrayList<FastShareTarget> imSharedUserList;
    public int isImSharedUidRec;

    private final void resetData() {
        this.isImSharedUidRec = 0;
        this.imSharedUidListInAweme = null;
        this.imSharedUserList = null;
    }

    private final Task<List<FastShareTarget>> tryShowBySharePanel() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        queryRelationDataAsync(new ALambdaS896S0100000_12(taskCompletionSource, (TaskCompletionSource<String>) 401), new ALambdaS896S0100000_12(taskCompletionSource, (TaskCompletionSource<String>) 402));
        Task<List<FastShareTarget>> taskContinueWith = taskCompletionSource.getTask().continueWith(new AContinuationS681S0100000_36(this, 8));
        Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
        return taskContinueWith;
    }

    private final Task<List<FastShareTarget>> tryShowByAweme() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LJ = "BeSharedPromoteFeedImShareGuidePresenter-tryShowByAweme";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        List<Long> list = this.imSharedUidListInAweme;
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZJ = arrayList;
        IMUserRepository.LJIILLIIL(userRequestParam, new ALambdaS920S0100000_36(taskCompletionSource, (TaskCompletionSource<List<FastShareTarget>>) 157));
        Task<List<FastShareTarget>> taskContinueWith = taskCompletionSource.getTask().continueWith(new AContinuationS681S0100000_36(this, 7));
        Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
        return taskContinueWith;
    }

    public final void checkAndBindUserAndShowBtn() {
        CopyOnWriteArrayList<FastShareTarget> copyOnWriteArrayList = this.imSharedUserList;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            CopyOnWriteArrayList<FastShareTarget> copyOnWriteArrayList2 = this.imSharedUserList;
            Intrinsics.checkNotNull(copyOnWriteArrayList2);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            Iterator<FastShareTarget> it = copyOnWriteArrayList2.iterator();
            while (it.hasNext()) {
                FastShareTarget next = it.next();
                if (hashSet.add(next.LIZ.getSingleId())) {
                    arrayList.add(next);
                }
            }
            this.imSharedUserList = new CopyOnWriteArrayList<>(arrayList);
            if (ImBeSharedGuidePresenterSetting.LIZ()) {
                CopyOnWriteArrayList<FastShareTarget> copyOnWriteArrayList3 = this.imSharedUserList;
                if (copyOnWriteArrayList3 != null) {
                    ThreadUtilsKt.runOnMainThread(new ALambdaS561S0200000_36(this, (BeSharedPromoteFeedImShareGuidePresenter) copyOnWriteArrayList3, (CopyOnWriteArrayList<FastShareTarget>) 87));
                }
            } else {
                CopyOnWriteArrayList<FastShareTarget> copyOnWriteArrayList4 = this.imSharedUserList;
                Intrinsics.checkNotNull(copyOnWriteArrayList4);
                bindFeedShareBottomBar(copyOnWriteArrayList4);
                showWithAnimation();
            }
        } else {
            IMLog.i("no contact, reset gone");
        }
        this.imSharedUserList = null;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.PromoteFeedImShareGuidePresenter
    public void showBottomInputView() {
        if (this.imSharedUserList != null) {
            IMLog.LIZJ(" : imSharedUserList must be null!");
            return;
        }
        List<Long> list = this.imSharedUidListInAweme;
        if ((list == null || list.isEmpty()) && ImDebugShareBtnSetting.LJ(9)) {
            this.imSharedUidListInAweme = CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(ImDebugShareBtnSetting.LIZIZ().LIZLLL()));
        }
        List<Long> list2 = this.imSharedUidListInAweme;
        if (list2 != null && !list2.isEmpty()) {
            this.imSharedUserList = new CopyOnWriteArrayList<>();
            Task.whenAll(CollectionsKt__CollectionsKt.listOf((Object[]) new Task[]{tryShowByAweme(), tryShowBySharePanel()})).continueWith(new AContinuationS681S0100000_36(this, 6));
        } else {
            IMLog.LIZJ(" : imSharedUidListInAweme.isNullOrEmpty");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.PromoteFeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public void addMobParam(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        super.addMobParam(eventMapBuilder);
        eventMapBuilder.appendParam("show_type", "quick_share");
    }

    private final boolean checkTypeAndTag(Aweme aweme) {
        if ((aweme != null && aweme.getGuideBtnType() == 9 && aweme.isImSharedUidRec == 1) || ImDebugShareBtnSetting.LJ(9)) {
            return true;
        }
        return false;
    }

    private final void setData(VideoItemParams videoItemParams) {
        this.isImSharedUidRec = videoItemParams.getAweme().isImSharedUidRec;
        this.imSharedUidListInAweme = videoItemParams.getAweme().imSharedUidList;
        this.imSharedUserList = null;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.PromoteFeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter, com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter
    public boolean shouldShowAfterPriority(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String eventType = videoItemParams.getEventType();
        Aweme aweme = videoItemParams.getAweme();
        boolean zLIZIZ = BottomActionReverseConfig.LIZIZ(aweme, getDelegate().LIZ(videoItemParams), eventType, null);
        if (canShow()) {
            FeedImShareGuidePresenter.Companion.getClass();
            if (C1D94.LIZLLL(aweme) && checkTypeAndTag(aweme) && !zLIZIZ) {
                if (ImDebugShareBtnSetting.LIZLLL(9)) {
                    IMLog iMLog = IMLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.TAG);
                    sb.append(" force other btn show, so not show");
                    C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
                    return false;
                }
                setData(videoItemParams);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" : shouldShow value is :");
                sb2.append(true);
                IMLog.LIZ(StringBuilderCache.release(sb2));
                return true;
            }
        }
        resetData();
        return false;
    }
}
