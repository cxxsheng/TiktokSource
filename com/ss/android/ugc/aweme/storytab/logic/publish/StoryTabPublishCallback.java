package com.ss.android.ugc.aweme.storytab.logic.publish;

import X.C1D04;
import X.C1D05;
import X.C1D06;
import X.C2253271D1e;
import X.C502410JgK;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import io.reactivex.subjects.PublishSubject;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StoryTabPublishCallback implements PublishCallback {
    public Function2<? super Boolean, ? super PublishModel, Unit> onFinish;
    public final C1D04 task;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "story_tab";
    }

    public final Function2<Boolean, PublishModel, Unit> getOnFinish() {
        return this.onFinish;
    }

    public final void setOnFinish(Function2<? super Boolean, ? super PublishModel, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.onFinish = function2;
    }

    public StoryTabPublishCallback(C1D04 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.task = task;
        this.onFinish = AFLambdaS425S0000000_12.get$arr$(31);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onProgress(this, i, model);
        C1D04 c1d04 = this.task;
        c1d04.LIZJ = i;
        PublishSubject<C1D06> publishSubject = StoryTabPublishManager.LIZ;
        StoryTabPublishManager.LIZ.onNext(new C1D06(c1d04.LIZ, c1d04.LIZJ));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        IAVPublishService iAVPublishServicePublishService;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publishId ");
        sb.append(this.task.LIZ);
        sb.append(", finish result:");
        sb.append(result);
        C2253271D1e.LJ("publish", StringBuilderCache.release(sb));
        this.onFinish.invoke(Boolean.valueOf(result instanceof C502410JgK), model);
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAVPublishServicePublishService = orNull.publishService()) != null) {
            iAVPublishServicePublishService.removePublishCallback(this, this.task.LIZ);
        }
        PublishSubject<C1D06> publishSubject = StoryTabPublishManager.LIZ;
        C1D04 task = this.task;
        Intrinsics.checkNotNullParameter(task, "task");
        PublishSubject<C1D05> publishSubject2 = StoryTabPublishManager.LIZIZ;
        C1D05 c1d05 = new C1D05(task, false);
        c1d05.LIZJ = result;
        publishSubject2.onNext(c1d05);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
