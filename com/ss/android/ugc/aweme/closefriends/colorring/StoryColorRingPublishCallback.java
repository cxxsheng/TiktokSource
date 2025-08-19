package com.ss.android.ugc.aweme.closefriends.colorring;

import X.C1775480wC7;
import X.C2251931CyK;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsConvertor;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StoryColorRingPublishCallback implements PublishCallback {
    public static final C2251931CyK Companion = new Object() { // from class: X.1CyK
    };

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "StoryColorRingPublishCallback";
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
        IExternalService iExternalService;
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        ICloseFriendsConvertor closeFriendsConvertor;
        IMomentPublishModel iMomentPublishModelConvert2StoryModel;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        Boolean boolIs24Story = model.getEditModel().getQuickStoryModel().is24Story();
        if (boolIs24Story != null && boolIs24Story.booleanValue() && (iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class)) != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) != null && (closeFriendsConvertor = iCloseFriendsExternalServiceCloseFriendsExternalService.getCloseFriendsConvertor()) != null && (iMomentPublishModelConvert2StoryModel = closeFriendsConvertor.convert2StoryModel(model.getDraft())) != null) {
            if (result instanceof C502410JgK) {
                EventBusWrapper.post(new C1775480wC7(StoryPublishStatus.SUCCESS, iMomentPublishModelConvert2StoryModel, ((C502410JgK) result).LIZ));
            } else if (result instanceof C519560KJb) {
                EventBusWrapper.post(new C1775480wC7(StoryPublishStatus.CANCEL, iMomentPublishModelConvert2StoryModel, null));
            } else {
                if (result instanceof C520050KKy) {
                    EventBusWrapper.post(new C1775480wC7(StoryPublishStatus.FAIL, iMomentPublishModelConvert2StoryModel, null));
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel model) {
        IExternalService iExternalService;
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        ICloseFriendsConvertor closeFriendsConvertor;
        IMomentPublishModel iMomentPublishModelConvert2StoryModel;
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onProgress(this, i, model);
        Boolean boolIs24Story = model.getEditModel().getQuickStoryModel().is24Story();
        if (boolIs24Story != null && boolIs24Story.booleanValue() && i == 0 && (iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class)) != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) != null && (closeFriendsConvertor = iCloseFriendsExternalServiceCloseFriendsExternalService.getCloseFriendsConvertor()) != null && (iMomentPublishModelConvert2StoryModel = closeFriendsConvertor.convert2StoryModel(model.getDraft())) != null) {
            EventBusWrapper.post(new C1775480wC7(StoryPublishStatus.START, iMomentPublishModelConvert2StoryModel, null));
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
