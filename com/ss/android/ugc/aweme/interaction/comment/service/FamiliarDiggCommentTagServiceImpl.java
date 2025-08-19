package com.ss.android.ugc.aweme.interaction.comment.service;

import X.C03CW;
import X.C1DCZ;
import X.C21629519e6;
import X.InterfaceC19380410lD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowPassDiffService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.api.comment.IFamiliarDiggCommentTagService;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarDiggCommentTagServiceImpl implements IFamiliarDiggCommentTagService {
    public static volatile FamiliarDiggCommentTagServiceImpl LIZ;

    public static FamiliarDiggCommentTagServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (FamiliarDiggCommentTagServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarDiggCommentTagServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.comment.IFamiliarDiggCommentTagService
    public final void LIZ(Aweme aweme, Integer num, String str, String tagType, String actionType) {
        String aid;
        String authorUid;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("tag_type", tagType);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("interaction_num", num);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        boolean zLIZIZ = interfaceC19380410lDLIZ.LIZIZ("InteractionTag", authorUid);
        String str4 = ProfileManager.VERSION;
        if (!zLIZIZ) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_friend", str2);
        if (aweme == null || !aweme.isStory()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_story", str3);
        if (!C21629519e6.LJJL(aweme)) {
            str4 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_new_story", str4);
        eventMapBuilderNewBuilder.appendParam("is_waterfall_detail", FamiliarStoryFlowPassDiffService.INSTANCE.storyFlowDetailPageMob(null, Boolean.TRUE));
        TrackerAttributionWrapper.LJFF("interaction_tag", eventMapBuilderNewBuilder.builder(), CollectionsKt__CollectionsJVMKt.listOf(new C03CW(aweme, str)), "com.ss.android.ugc.aweme.interaction.comment.service.FamiliarDiggCommentTagServiceImpl", "com.ss.android.ugc.aweme.interaction.comment.service.FamiliarDiggCommentTagServiceImpl", "mobInteractionTag", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V");
    }
}
