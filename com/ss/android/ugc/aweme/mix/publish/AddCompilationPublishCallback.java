package com.ss.android.ugc.aweme.mix.publish;

import X.C20840716aA;
import X.C502410JgK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.chapter.IChapterService;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.ugc.aweme.creative.AddCompilationModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AddCompilationPublishCallback implements PublishCallback {
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "AddCompilationPublishCallback";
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
        String firstMixId;
        String str;
        String str2;
        String enterMethod;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        if (result instanceof C502410JgK) {
            AddCompilationModel addCompilationModel = model.getEditModel().getPublishModel().getAddCompilationModel();
            String str3 = "";
            if (addCompilationModel == null || (firstMixId = addCompilationModel.getFirstMixId()) == null) {
                firstMixId = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("publish success!, add compilation id is ");
            sb.append(firstMixId);
            CrashlyticsWrapper.log("AddCompilation", StringBuilderCache.release(sb));
            if (firstMixId.length() > 0) {
                CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
                Intrinsics.checkNotNull(createBaseAwemeResponse, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse");
                Aweme aweme = ((CreateAwemeResponse) createBaseAwemeResponse).aweme;
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                String curUserId = AccountProxyService.userService().getCurUserId();
                if (addCompilationModel != null && (enterMethod = addCompilationModel.getEnterMethod()) != null) {
                    str3 = enterMethod;
                }
                if (Intrinsics.areEqual(str3, "add_compilation")) {
                    str = "video_post_page";
                } else {
                    str = "compilation_preview_page";
                }
                if (aweme.isVr()) {
                    str2 = "2";
                } else if (aweme.isMultiImage()) {
                    str2 = "3";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Intrinsics.checkNotNull(curUserId);
                linkedHashMap.put("user_id", curUserId);
                linkedHashMap.put("enter_from", str);
                linkedHashMap.put("compilation_id", firstMixId);
                linkedHashMap.put("group_id", aid);
                linkedHashMap.put("group_type", str2);
                linkedHashMap.put("previous_page", "video_post_page");
                linkedHashMap.put("enter_method", str3);
                linkedHashMap.put("create_type", "build");
                linkedHashMap.put("count", ProfileManager.VERSION);
                linkedHashMap.put("creation_id", model.getCreationId());
                Hive.INSTANCE.loadServiceByUser(IChapterService.class, str, new ALambdaS588S0200000_12(model, (PublishModel) linkedHashMap, (Map<String, String>) 16));
                C20840716aA.LIZ(linkedHashMap);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
