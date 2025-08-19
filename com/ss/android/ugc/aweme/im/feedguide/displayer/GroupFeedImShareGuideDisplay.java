package com.ss.android.ugc.aweme.im.feedguide.displayer;

import X.C1723450uqC;
import X.C1849400y7L;
import X.C968700bCr;
import X.C968710bCs;
import Y.AContinuationS190S0300000_36;
import Y.AContinuationS676S0100000_28;
import Y.AContinuationS681S0100000_36;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenterV2;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.ugc.aweme.IMShortcutShareInfo;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class GroupFeedImShareGuideDisplay extends RemoteFeedImShareGuideDisplayV2 {
    public static final /* synthetic */ int LJ = 0;

    @Override // com.ss.android.ugc.aweme.im.feedguide.displayer.RemoteFeedImShareGuideDisplayV2, com.ss.android.ugc.aweme.im.feedguide.displayer.FeedImShareGuideDisplayV2
    public final boolean LIZ(VideoItemParams videoItemParams) {
        IMShortcutShareInfo iMShortcutShareInfo;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (iMShortcutShareInfo = aweme.imShortcutShareInfo) != null) {
            Intrinsics.checkNotNull(iMShortcutShareInfo);
            if (iMShortcutShareInfo.recGroupType != 1) {
                IMShortcutShareInfo iMShortcutShareInfo2 = aweme.imShortcutShareInfo;
                Intrinsics.checkNotNull(iMShortcutShareInfo2);
                if (iMShortcutShareInfo2.recGroupType != 2) {
                    return false;
                }
            }
            C968700bCr c968700bCr = C968710bCs.LIZ;
            FeedImShareGuidePresenterV2.Companion.getClass();
            if (C1849400y7L.LIZ(videoItemParams) > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.feedguide.displayer.RemoteFeedImShareGuideDisplayV2
    public final Task<List<FastShareTarget>> LJ(FeedImShareGuidePresenterV2 presenterV2, CopyOnWriteArrayList<FastShareTarget> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(presenterV2, "presenterV2");
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        presenterV2.queryRelationDataAsync(new ALambdaS920S0100000_36(taskCompletionSource, (TaskCompletionSource<List<FastShareTarget>>) BalanceExecutionNormalLow.ID), new ALambdaS896S0100000_12(taskCompletionSource, (TaskCompletionSource<String>) 403));
        Task<List<FastShareTarget>> taskContinueWith = taskCompletionSource.getTask().continueWith(new AContinuationS681S0100000_36(copyOnWriteArrayList, 9));
        Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
        return taskContinueWith;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.lang.Object, java.util.concurrent.CopyOnWriteArrayList] */
    @Override // com.ss.android.ugc.aweme.im.feedguide.displayer.RemoteFeedImShareGuideDisplayV2, com.ss.android.ugc.aweme.im.feedguide.displayer.FeedImShareGuideDisplayV2
    public final void LIZIZ(FeedImShareGuidePresenterV2 presenterV2, VideoItemParams videoItemParams) {
        List<Long> list;
        final String strValueOf;
        Task taskContinueWith;
        Intrinsics.checkNotNullParameter(presenterV2, "presenterV2");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return;
        }
        IMShortcutShareInfo iMShortcutShareInfo = videoItemParams.getAweme().imShortcutShareInfo;
        Long l = null;
        if (iMShortcutShareInfo != null) {
            list = iMShortcutShareInfo.recGroupIdList;
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            Aweme aweme = videoItemParams.getAweme();
            Intrinsics.checkNotNull(aweme);
            IMShortcutShareInfo iMShortcutShareInfo2 = aweme.imShortcutShareInfo;
            Intrinsics.checkNotNull(iMShortcutShareInfo2);
            List<Long> list2 = iMShortcutShareInfo2.recGroupIdList;
            if (list2 != null) {
                l = list2.get(0);
            }
            strValueOf = String.valueOf(l);
        } else {
            strValueOf = "";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? copyOnWriteArrayList = new CopyOnWriteArrayList();
        objectRef.element = copyOnWriteArrayList;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (strValueOf.length() == 0) {
            taskCompletionSource.trySetResult(CollectionsKt__CollectionsKt.emptyList());
            taskContinueWith = taskCompletionSource.getTask();
            Intrinsics.checkNotNullExpressionValue(taskContinueWith, "getTask(...)");
        } else {
            C1723450uqC.LIZ().LJIIJJI(0L, new IRequestListener<Conversation>() { // from class: X.0y4G
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    taskCompletionSource.trySetResult(CollectionsKt__CollectionsKt.emptyList());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GroupFeedImShareGuideDisplay get conversation ");
                    sb.append(strValueOf);
                    sb.append(" fail");
                    IMLog.e("RemoteFeedImShareGuideDisplayV2", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    Conversation conversation2 = conversation;
                    if (conversation2 == null) {
                        taskCompletionSource.trySetResult(CollectionsKt__CollectionsKt.emptyList());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("GroupFeedImShareGuideDisplay get conversation ");
                        sb.append(strValueOf);
                        sb.append(" null");
                        IMLog.e("RemoteFeedImShareGuideDisplayV2", StringBuilderCache.release(sb));
                        return;
                    }
                    IMContact iMContactLIZIZ = C1748520vUd.LIZIZ(conversation2, "GroupFeedImShareGuideDisplay");
                    if (iMContactLIZIZ != null && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation2) && !C1711230uWU.LIZLLL(conversation2.getMember())) {
                        taskCompletionSource.trySetResult(CollectionsKt__CollectionsJVMKt.listOf(new FastShareTarget(iMContactLIZIZ, null)));
                    } else {
                        taskCompletionSource.trySetResult(CollectionsKt__CollectionsKt.emptyList());
                    }
                }
            }, strValueOf);
            taskContinueWith = taskCompletionSource.getTask().continueWith(new AContinuationS676S0100000_28(copyOnWriteArrayList, 7));
            Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
        }
        Task.whenAll(CollectionsKt__CollectionsKt.listOf((Object[]) new Task[]{taskContinueWith, LJ(presenterV2, (CopyOnWriteArrayList) objectRef.element)})).continueWith(new AContinuationS190S0300000_36(this, presenterV2, objectRef, 0));
    }
}
