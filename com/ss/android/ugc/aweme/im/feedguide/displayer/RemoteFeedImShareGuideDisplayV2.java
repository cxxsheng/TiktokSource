package com.ss.android.ugc.aweme.im.feedguide.displayer;

import X.C0FF8;
import X.C21643019gH;
import X.C968700bCr;
import X.C968710bCs;
import Y.AContinuationS190S0300000_36;
import Y.AContinuationS681S0100000_36;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenterV2;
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
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public class RemoteFeedImShareGuideDisplayV2 extends FeedImShareGuideDisplayV2 {
    public static final /* synthetic */ int LIZLLL = 0;

    @Override // com.ss.android.ugc.aweme.im.feedguide.displayer.FeedImShareGuideDisplayV2
    public boolean LIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        C968700bCr c968700bCr = C968710bCs.LIZ;
        if (ImDebugShareBtnSetting.LIZ() > 0) {
            return true;
        }
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null || aweme.isImSharedUidRec != 1 || !super.LIZ(videoItemParams)) {
            return false;
        }
        return true;
    }

    public Task<List<FastShareTarget>> LJ(FeedImShareGuidePresenterV2 presenterV2, CopyOnWriteArrayList<FastShareTarget> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(presenterV2, "presenterV2");
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        presenterV2.queryRelationDataAsync(new ALambdaS896S0100000_12(taskCompletionSource, (TaskCompletionSource<String>) 404), new ALambdaS896S0100000_12(taskCompletionSource, (TaskCompletionSource<String>) 405));
        Task<List<FastShareTarget>> taskContinueWith = taskCompletionSource.getTask().continueWith(new AContinuationS681S0100000_36(copyOnWriteArrayList, 10));
        Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
        return taskContinueWith;
    }

    public final void LIZLLL(FeedImShareGuidePresenterV2 presenterV2, CopyOnWriteArrayList<FastShareTarget> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(presenterV2, "presenterV2");
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            Iterator<FastShareTarget> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                FastShareTarget next = it.next();
                if (hashSet.add(next.LIZ.getSingleId())) {
                    arrayList.add(next);
                }
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList(arrayList);
            if (ImBeSharedGuidePresenterSetting.LIZ()) {
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS310S0300000_36(this, (RemoteFeedImShareGuideDisplayV2) copyOnWriteArrayList2, (CopyOnWriteArrayList<FastShareTarget>) presenterV2, (FeedImShareGuidePresenterV2) 22));
                return;
            } else {
                FeedImShareGuideDisplayV2.LIZJ(copyOnWriteArrayList2, presenterV2);
                return;
            }
        }
        IMLog.i("no contact, reset gone");
        presenterV2.makeUiStateWaiting();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.concurrent.CopyOnWriteArrayList] */
    @Override // com.ss.android.ugc.aweme.im.feedguide.displayer.FeedImShareGuideDisplayV2
    public void LIZIZ(FeedImShareGuidePresenterV2 presenterV2, VideoItemParams videoItemParams) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(presenterV2, "presenterV2");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        List<Long> listListOf = videoItemParams.getAweme().imSharedUidList;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new CopyOnWriteArrayList();
        if ((listListOf == null || listListOf.isEmpty()) && ImDebugShareBtnSetting.LJ(12)) {
            C21643019gH.LIZJ(IMLog.LIZ, "  RemoteFeedImShareGuideDisplayV2 : server did not publish show uid , so show share panel ");
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(ImDebugShareBtnSetting.LIZIZ().LIZLLL()));
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) objectRef.element;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LJ = "RemoteFeedImShareGuideDisplayV2-tryShowByAweme";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        if (listListOf != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            Iterator<T> it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
        } else {
            arrayList = null;
        }
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZJ = arrayList;
        IMUserRepository.LJIILLIIL(userRequestParam, new ALambdaS920S0100000_36(taskCompletionSource, (TaskCompletionSource<List<FastShareTarget>>) 161));
        Task taskContinueWith = taskCompletionSource.getTask().continueWith(new AContinuationS681S0100000_36(copyOnWriteArrayList, 11));
        Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
        Task.whenAll(CollectionsKt__CollectionsKt.listOf((Object[]) new Task[]{taskContinueWith, LJ(presenterV2, (CopyOnWriteArrayList) objectRef.element)})).continueWith(new AContinuationS190S0300000_36(this, presenterV2, objectRef, 1));
    }
}
