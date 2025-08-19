package com.ss.android.ugc.aweme.im.business.huolongguo.settings;

import X.C0G0H;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class HuolongguoTaskGroupPanelConfig {

    @SerializedName("group_type_allowed")
    public final List<Integer> allowedGroupTypes;

    @SerializedName("public_group_forbid")
    public final String forbidPublicGroup = ProfileManager.VERSION;

    @SerializedName("max_group_member_count")
    public final Integer maxCount;

    @SerializedName("min_group_member_count")
    public final Integer minCount;

    public final List<Integer> getAllowedGroupTypes() {
        return this.allowedGroupTypes;
    }

    public final String getForbidPublicGroup() {
        return this.forbidPublicGroup;
    }

    public final int getMaxCount() {
        Integer num = this.maxCount;
        if (num != null) {
            return num.intValue();
        }
        return 20;
    }

    public final int getMinCount() {
        Integer num = this.minCount;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public HuolongguoTaskGroupPanelConfig() {
        CreateGroupParams.Companion.getClass();
        this.allowedGroupTypes = CollectionsKt___CollectionsKt.toList(CreateGroupParams.socialGroupTypes);
        this.maxCount = 20;
        this.minCount = 0;
    }

    public final boolean enableByTaskTypeConfig(Conversation conversation) {
        List<Integer> list;
        if (conversation == null) {
            return false;
        }
        if ((Intrinsics.areEqual(this.forbidPublicGroup, ProfileManager.VERSION) && ConversationExtKt.LLILLL(conversation)) || (list = this.allowedGroupTypes) == null || !list.contains(Integer.valueOf(C0G0H.LIZ(ConversationExtKt.LJJJJ(conversation)))) || conversation.getMemberCount() > getMaxCount() || conversation.getMemberCount() < getMinCount()) {
            return false;
        }
        return true;
    }
}
