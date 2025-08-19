package com.ss.android.ugc.aweme.im.sdk.group.tag;

import X.C1723450uqC;
import X.C1740710vI2;
import X.C397300FbB;
import com.bd.im.model.group.tag.DisplayTagSetting;
import com.bd.im.model.group.tag.TagDisplayStyle;
import com.bd.im.model.group.tag.TagItem;
import com.bd.im.model.group.tag.TagStyleType;
import com.bd.im.model.group.tag.UserTagLevel;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.GroupMemberTagLocalConfig;
import com.ss.android.ugc.aweme.im.group.api.exp.ImGroupMemberTagLocalSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.DisplayTagSettingSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberTagHelper {
    public static final Set<String> LIZ = SetsKt__SetsKt.mutableSetOf("local_tag_key_identity");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(643));
    public static final TagDisplayStyle LIZJ;
    public static final UserTagModel LIZLLL;
    public static final UserTagModel LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes54.dex */
    public static final class TagType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TagType[] $VALUES;
        public static final TagType IDENTITY;
        public static final TagType MEMBER_TAG;

        public static EnumEntries<TagType> getEntries() {
            return $ENTRIES;
        }

        public static TagType[] values() {
            return (TagType[]) $VALUES.clone();
        }

        static {
            TagType tagType = new TagType("IDENTITY", 0);
            IDENTITY = tagType;
            TagType tagType2 = new TagType("MEMBER_TAG", 1);
            MEMBER_TAG = tagType2;
            TagType[] tagTypeArr = {tagType, tagType2};
            $VALUES = tagTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tagTypeArr);
        }

        public static TagType valueOf(String str) {
            return (TagType) Enum.valueOf(TagType.class, str);
        }

        public TagType(String str, int i) {
        }
    }

    public static long LIZIZ() {
        if (((GroupMemberTagLocalConfig) ImGroupMemberTagLocalSetting.LIZIZ.getValue()).getLocal_time()) {
            return TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        }
        return PlatformAbility.LIZIZ.getSpecAct().getServerTime();
    }

    static {
        TagDisplayStyle tagDisplayStyle = new TagDisplayStyle(2, null, null, null, null, null, null);
        tagDisplayStyle.setType(Integer.valueOf(TagStyleType.TEXT.getType()));
        tagDisplayStyle.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114166));
        tagDisplayStyle.setTextColorLight("#99161823");
        tagDisplayStyle.setTextColorDark("#80FFFFFF");
        tagDisplayStyle.setBackgroundColorLight("#0D161823");
        tagDisplayStyle.setBackgroundColorDark("#26FFFFFF");
        LIZJ = tagDisplayStyle;
        UserTagModel userTagModel = new UserTagModel();
        userTagModel.setTagKey("local_tag_key_identity");
        UserTagLevel userTagLevel = new UserTagLevel(null);
        userTagLevel.setLevelKeys(CollectionsKt__CollectionsJVMKt.listOf("local_tag_key_identity_owner"));
        userTagModel.setUserTagLevel(userTagLevel);
        LIZLLL = userTagModel;
        UserTagModel userTagModel2 = new UserTagModel();
        userTagModel2.setTagKey("local_tag_key_identity");
        UserTagLevel userTagLevel2 = new UserTagLevel(null);
        userTagLevel2.setLevelKeys(CollectionsKt__CollectionsJVMKt.listOf("local_tag_key_identity_manager"));
        userTagModel2.setUserTagLevel(userTagLevel2);
        LJ = userTagModel2;
    }

    public static boolean LJ(TagItem tagItem) {
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        Long expire = tagItem.getExpire();
        if (expire != null && expire.longValue() > 0 && expire.longValue() < LIZIZ()) {
            return true;
        }
        return false;
    }

    public static Map LIZLLL(String conversationId) {
        LocalGroupMemberTagInfo localGroupMemberTagInfoLIZLLL;
        Map<String, TagItem> tagItemMap;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (ConversationExtKt.LJJIJIL(C1723450uqC.LIZ().LJII(conversationId), SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT)).isTagSwitchOpen() && (localGroupMemberTagInfoLIZLLL = GroupMemberTagManager.LIZLLL(conversationId)) != null && (tagItemMap = localGroupMemberTagInfoLIZLLL.getTagItemMap()) != null) {
            linkedHashMap.putAll(tagItemMap);
        }
        linkedHashMap.putAll((Map) LIZIZ.getValue());
        return linkedHashMap;
    }

    public static boolean LJFF(String conversationId, DisplayTagSetting displayTagSetting) {
        Map<String, TagItem> tagItemMap;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LocalGroupMemberTagInfo localGroupMemberTagInfoLIZLLL = GroupMemberTagManager.LIZLLL(conversationId);
        TagItem tagItem = null;
        String choose = null;
        tagItem = null;
        if (localGroupMemberTagInfoLIZLLL != null && (tagItemMap = localGroupMemberTagInfoLIZLLL.getTagItemMap()) != null) {
            if (displayTagSetting != null) {
                choose = displayTagSetting.getChoose();
            }
            tagItem = tagItemMap.get(choose);
        }
        if (displayTagSetting != null && tagItem != null && LJ(tagItem)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.0vW5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final java.lang.String r10, final com.bd.im.model.group.tag.TagItem r11, final java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagHelper.LIZ(java.lang.String, com.bd.im.model.group.tag.TagItem, java.lang.String):void");
    }

    public static List LIZJ(String conversationId, IMMember imMember, List type) {
        UserTagModel userTagModel;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(imMember, "imMember");
        Intrinsics.checkNotNullParameter(type, "type");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (!ConversationExtKt.LLIIII(conversationLJII)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = type.iterator();
        while (it.hasNext()) {
            int i = C397300FbB.LIZ[((TagType) it.next()).ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (ConversationExtKt.LJJIJIL(conversationLJII, SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT)).isTagSwitchOpen()) {
                        arrayList.addAll(imMember.getMemberTagModelList());
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                Integer numValueOf = null;
                Member member = imMember.getMember();
                if (member != null) {
                    numValueOf = Integer.valueOf(member.getRole());
                }
                int value = GroupRole.OWNER.getValue();
                if (numValueOf != null && numValueOf.intValue() == value) {
                    userTagModel = LIZLLL;
                } else {
                    int value2 = GroupRole.MANAGER.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value2) {
                        userTagModel = LJ;
                    }
                }
                if (userTagModel != null) {
                    arrayList.add(userTagModel);
                }
            }
        }
        return arrayList;
    }
}
