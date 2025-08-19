package com.ss.android.ugc.aweme.scheduler.imagegroup;

import X.C502410JgK;
import X.C504280JjL;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ImageGroupAlbumFirstCallback implements PublishCallback {
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "ImageGroupAlbumFirstCallback";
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
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        if (result instanceof C502410JgK) {
            CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
            if (createBaseAwemeResponse instanceof CreateAwemeResponse) {
                String aid = null;
                CreateAwemeResponse createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse;
                if (createAwemeResponse != null && (aweme = createAwemeResponse.aweme) != null) {
                    aid = aweme.getAid();
                }
                if (!TextUtils.isEmpty(aid) && (model.getEditModel() instanceof VideoPublishEditModel)) {
                    C504280JjL c504280JjL = new C504280JjL();
                    Intrinsics.checkNotNull(aid);
                    Intrinsics.checkNotNullParameter(aid, "aid");
                    c504280JjL.LIZ.storeString("publish_aid", aid);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
