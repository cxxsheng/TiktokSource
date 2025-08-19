package com.ss.android.ugc.aweme.localize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class LocalizeRelationModifyScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LocalizeRelationModifyScene[] $VALUES;
    public static final LocalizeRelationModifyScene Block;
    public static final LocalizeRelationModifyScene EnterProfile;
    public static final LocalizeRelationModifyScene Follow;
    public static final LocalizeRelationModifyScene MarkFriend;
    public static final LocalizeRelationModifyScene MyUserInfoUpdate;
    public static final LocalizeRelationModifyScene RemarkNameChange;
    public static final LocalizeRelationModifyScene RemoveFollower;
    public final String sceneValue;

    public static EnumEntries<LocalizeRelationModifyScene> getEntries() {
        return $ENTRIES;
    }

    public final String getSceneValue() {
        return this.sceneValue;
    }

    public static LocalizeRelationModifyScene[] values() {
        return (LocalizeRelationModifyScene[]) $VALUES.clone();
    }

    static {
        LocalizeRelationModifyScene localizeRelationModifyScene = new LocalizeRelationModifyScene("Block", 0, "block");
        Block = localizeRelationModifyScene;
        LocalizeRelationModifyScene localizeRelationModifyScene2 = new LocalizeRelationModifyScene("Follow", 1, "follow");
        Follow = localizeRelationModifyScene2;
        LocalizeRelationModifyScene localizeRelationModifyScene3 = new LocalizeRelationModifyScene("RemoveFollower", 2, "remove_fans");
        RemoveFollower = localizeRelationModifyScene3;
        LocalizeRelationModifyScene localizeRelationModifyScene4 = new LocalizeRelationModifyScene("MarkFriend", 3, "mark_friend");
        MarkFriend = localizeRelationModifyScene4;
        LocalizeRelationModifyScene localizeRelationModifyScene5 = new LocalizeRelationModifyScene("EnterProfile", 4, "enter_profile_homepage");
        EnterProfile = localizeRelationModifyScene5;
        LocalizeRelationModifyScene localizeRelationModifyScene6 = new LocalizeRelationModifyScene("RemarkNameChange", 5, "modify_remark_name");
        RemarkNameChange = localizeRelationModifyScene6;
        LocalizeRelationModifyScene localizeRelationModifyScene7 = new LocalizeRelationModifyScene("MyUserInfoUpdate", 6, "my_user_update");
        MyUserInfoUpdate = localizeRelationModifyScene7;
        LocalizeRelationModifyScene[] localizeRelationModifySceneArr = {localizeRelationModifyScene, localizeRelationModifyScene2, localizeRelationModifyScene3, localizeRelationModifyScene4, localizeRelationModifyScene5, localizeRelationModifyScene6, localizeRelationModifyScene7};
        $VALUES = localizeRelationModifySceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(localizeRelationModifySceneArr);
    }

    public static LocalizeRelationModifyScene valueOf(String str) {
        return (LocalizeRelationModifyScene) Enum.valueOf(LocalizeRelationModifyScene.class, str);
    }

    public LocalizeRelationModifyScene(String str, int i, String str2) {
        this.sceneValue = str2;
    }
}
