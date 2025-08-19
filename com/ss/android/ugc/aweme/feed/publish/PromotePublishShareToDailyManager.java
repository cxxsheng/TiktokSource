package com.ss.android.ugc.aweme.feed.publish;

import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PromotePublishShareToDailyManager implements PublishCallback {
    public static final PromotePublishShareToDailyManager INSTANCE = new PromotePublishShareToDailyManager();
    public static int progressAll = 100;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "PromotePublishShareToDailyManager";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult endResult, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onFinish(this, endResult, publishModel);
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
        if (i == 0 && (Intrinsics.areEqual(model.getEditModel().getEditReportModel().getShootEnterFrom(), "click_video_template") || Intrinsics.areEqual(model.getEditModel().getEditReportModel().getShootEnterFrom(), "click_music_template"))) {
            EventBusWrapper.post(new Object() { // from class: X.039Y
            });
        }
        if (Intrinsics.areEqual(model.getEditModel().getEditReportModel().getTemplateType(), "prop_card")) {
            if (i == 0 || i < progressAll) {
                EventBusWrapper.post(new Object() { // from class: X.039Z
                });
            }
            progressAll = i;
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
