package com.ss.android.ugc.aweme.commerce.sdk.anchor.ordershow;

import X.C1027390cjW;
import X.C1384400m1L;
import X.C502410JgK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.ordershow.api.OrderShowInfoUploadApi;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class OrderShowPublishCallback implements PublishCallback {
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "OrderShowPublishCallback";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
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
    public void onFinish(EndResult result, PublishModel model) {
        CreateAwemeResponse createAwemeResponse;
        String strOptString;
        Integer type;
        String aid;
        String anchorContent;
        JSONObject jSONObjectLJ;
        String strOptString2;
        JSONObject jSONObjectLJ2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        if (result instanceof C502410JgK) {
            CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
            if ((createBaseAwemeResponse instanceof CreateAwemeResponse) && (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse) != null) {
                AnchorInfo anchorInfo = createAwemeResponse.aweme.getAnchorInfo();
                SimplePromotion promotion = createAwemeResponse.aweme.getPromotion();
                if ((promotion instanceof SimplePromotion) && promotion != null && (anchorContent = promotion.getAnchorContent()) != null && (jSONObjectLJ = C1027390cjW.LJ(anchorContent)) != null && (strOptString2 = jSONObjectLJ.optString("pack_info")) != null && (jSONObjectLJ2 = C1027390cjW.LJ(strOptString2)) != null) {
                    strOptString = jSONObjectLJ2.optString("anchor_source");
                } else {
                    strOptString = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(strOptString, ProfileManager.VERSION);
                if (anchorInfo != null && (type = anchorInfo.getType()) != null && type.intValue() == 20002 && !zAreEqual && (aid = createAwemeResponse.aweme.getAid()) != null) {
                    OrderShowInfoUploadApi.LIZ.getClass();
                    C1384400m1L.LIZ(aid, "", "", null, null);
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
