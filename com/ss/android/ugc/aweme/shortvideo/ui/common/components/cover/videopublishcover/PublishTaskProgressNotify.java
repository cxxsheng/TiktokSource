package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover;

import com.ss.android.ugc.aweme.shortvideo.experiment.RecommendCoverAfterPrePublishExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PublishTaskProgressNotify implements PublishCallback {
    public static final PublishTaskProgressNotify INSTANCE = new PublishTaskProgressNotify();
    public static final List<Function1<Long, Unit>> compileTaskFinishListeners = new CopyOnWriteArrayList();
    public static boolean hasCompileTaskFinished;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "video_cover";
    }

    public final void removeCompileTaskFinishListener(Function1<? super Long, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        compileTaskFinishListeners.remove(listener);
    }

    public final void addCompileTaskFinishListener(Function1<? super Long, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<Function1<Long, Unit>> list = compileTaskFinishListeners;
        if (list.contains(listener)) {
            return;
        }
        list.add(listener);
        if (hasCompileTaskFinished) {
            listener.invoke(Long.valueOf(((Number) RecommendCoverAfterPrePublishExperiment.LIZLLL.getValue()).longValue()));
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        hasCompileTaskFinished = false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String currentStage, float f) {
        Intrinsics.checkNotNullParameter(currentStage, "currentStage");
        PublishCallback.DefaultImpls.onStageUpdateV2(this, currentStage, f);
        if (Intrinsics.areEqual(currentStage, "COMPILE") && !hasCompileTaskFinished && ((int) f) == 1) {
            hasCompileTaskFinished = true;
            Iterator<T> it = compileTaskFinishListeners.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(0L);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
