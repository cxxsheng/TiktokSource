package com.ss.android.ugc.aweme.shortvideo.callback;

import X.C1808540x3R;
import X.C502410JgK;
import X.C519560KJb;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class MiniAppShortVideoPublishCallback implements PublishCallback {
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "MiniAppShortVideoPublishCallback";
    }

    public final String parseStringPublishType(int i) {
        return i != 0 ? i != 10 ? i != 200 ? "other" : "video_image" : "image" : UGCMonitor.TYPE_VIDEO;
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
        Anchor anchor;
        boolean z;
        String content;
        String strOptString;
        String strLJJJLL;
        String musicId;
        String musicId2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        boolean z2 = result instanceof C502410JgK;
        boolean z3 = result instanceof C519560KJb;
        CommerceModel commerceModel = model.getEditModel().getCommerceModel();
        String str = null;
        if (commerceModel != null) {
            anchor = commerceModel.getAnchor();
        } else {
            anchor = null;
        }
        int miniAppShareBgmStatusCode = 0;
        if (anchor != null && !TextUtils.isEmpty(anchor.getContent())) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z) {
            try {
                if (anchor == null || (content = anchor.getContent()) == null) {
                    content = "";
                }
                strOptString = new JSONObject(content).optString("appId", null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cal1.min106", "senpube", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            strOptString = null;
        }
        BaseShortVideoContext editModel = model.getEditModel();
        if (!(editModel instanceof VideoPublishEditModel)) {
            strLJJJLL = "";
            musicId = "";
        } else {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) editModel;
            strLJJJLL = videoPublishEditModel.getStickers();
            if (strLJJJLL == null) {
                strLJJJLL = "";
            }
            AVMusic aVMusic = videoPublishEditModel.miniAppShareBgm;
            if (aVMusic == null || (musicId = aVMusic.getMusicId()) == null) {
                musicId = "";
            }
            miniAppShareBgmStatusCode = videoPublishEditModel.miniAppShareBgmStatusCode;
        }
        if (editModel instanceof CreationData) {
            CreationData creationData = (CreationData) editModel;
            strLJJJLL = CreationReviewerExtKt.LJJJLL(creationData);
            AVMusic miniAppShareBgm = creationData.getMiniAppModel().getMiniAppShareBgm();
            if (miniAppShareBgm != null && (musicId2 = miniAppShareBgm.getMusicId()) != null) {
                str2 = musicId2;
            }
            miniAppShareBgmStatusCode = creationData.getMiniAppModel().getMiniAppShareBgmStatusCode();
        } else {
            str2 = musicId;
        }
        String creationId = model.getCreationId();
        if (z2) {
            str = ((C502410JgK) result).LIZ.itemAwemeId;
        }
        EventBus.getDefault().post(new C1808540x3R(creationId, z2, z3, z, strLJJJLL, str2, miniAppShareBgmStatusCode, strOptString, str, parseStringPublishType(model.getPublishType()), model.getEditModel().getPublishModel().isFromShortCutPublish()));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
