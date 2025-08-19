package com.ss.android.ugc.aweme.interaction.clonex;

import X.C502410JgK;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXService;
import com.ss.android.ugc.aweme.interaction.clonex.service.ProfileNaviServiceHelper;
import com.ss.android.ugc.aweme.interaction.clonex.service.ProfileNaviServiceHelper$createPublishCallback$1;
import com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class CloneXServiceImpl implements ICloneXService {
    public static volatile CloneXServiceImpl LIZ;

    public static CloneXServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (CloneXServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CloneXServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.interaction.clonex.service.ProfileNaviServiceHelper$createPublishCallback$1] */
    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXService
    public final ProfileNaviServiceHelper$createPublishCallback$1 createPublishCallback() {
        NaviPublishMediaInfo naviPublishMediaInfo = ProfileNaviServiceHelper.LIZ;
        return new PublishCallback() { // from class: com.ss.android.ugc.aweme.interaction.clonex.service.ProfileNaviServiceHelper$createPublishCallback$1
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "avatar_publish_config";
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

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult result, PublishModel model) {
                NaviPublishMediaInfo naviPublishMediaInfo2;
                String str;
                boolean z;
                Object obj;
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(model, "model");
                PublishCallback.DefaultImpls.onFinish(this, result, model);
                if (Intrinsics.areEqual(model.getShootWay(), "aweme_avatar") && (naviPublishMediaInfo2 = ProfileNaviServiceHelper.LIZ) != null && (result instanceof C502410JgK)) {
                    boolean zIsFromShortCutPublish = model.getEditModel().getPublishModel().isFromShortCutPublish();
                    Map mutableMap = MapsKt__MapsKt.toMutableMap(naviPublishMediaInfo2.getEvents());
                    if (zIsFromShortCutPublish) {
                        String str2 = (String) mutableMap.get("publish_page");
                        if (str2 != null && StringsKt__StringsKt.isBlank(str2)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        str = "avatar_post_page";
                        if (!z && (obj = mutableMap.get("publish_page")) != 0) {
                            str = obj;
                        }
                    } else {
                        str = "avatar_edit_page";
                    }
                    mutableMap.put("publish_page", str);
                    mutableMap.put("params_for_activity", "ug_activity");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("avatar_publish", (Map<String, String>) mutableMap, "com.ss.android.ugc.aweme.interaction.clonex.service.ProfileNaviServiceHelper", "com.ss.android.ugc.aweme.interaction.clonex.service.ProfileNaviServiceHelper$createPublishCallback$1", "onFinish", "(Lcom/ss/android/ugc/aweme/shortvideo/publish/EndResult;Lcom/ss/android/ugc/aweme/shortvideo/publish/PublishModel;)V", "0");
                    if (naviPublishMediaInfo2.getType() == 1 && zIsFromShortCutPublish) {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_at_when_publish", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("to_user_id", naviPublishMediaInfo2.getOtherUserId()), TuplesKt.to("at_method", "text"), TuplesKt.to("relation_tag", "2")), "com.ss.android.ugc.aweme.interaction.clonex.service.ProfileNaviServiceHelper", "com.ss.android.ugc.aweme.interaction.clonex.service.ProfileNaviServiceHelper$createPublishCallback$1", "onFinish", "(Lcom/ss/android/ugc/aweme/shortvideo/publish/EndResult;Lcom/ss/android/ugc/aweme/shortvideo/publish/PublishModel;)V", "0");
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            @Deprecated(message = "请使用onStageUpdateV2")
            public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
            }
        };
    }
}
