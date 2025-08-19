package com.ss.android.ugc.aweme.comment.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class CommentConstants$PermissionChangeScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentConstants$PermissionChangeScene[] $VALUES;
    public static final CommentConstants$PermissionChangeScene PUBLISH;
    public static final CommentConstants$PermissionChangeScene VIDEO;

    public static EnumEntries<CommentConstants$PermissionChangeScene> getEntries() {
        return $ENTRIES;
    }

    public static CommentConstants$PermissionChangeScene[] values() {
        return (CommentConstants$PermissionChangeScene[]) $VALUES.clone();
    }

    static {
        CommentConstants$PermissionChangeScene commentConstants$PermissionChangeScene = new CommentConstants$PermissionChangeScene("VIDEO", 0);
        VIDEO = commentConstants$PermissionChangeScene;
        CommentConstants$PermissionChangeScene commentConstants$PermissionChangeScene2 = new CommentConstants$PermissionChangeScene("PUBLISH", 1);
        PUBLISH = commentConstants$PermissionChangeScene2;
        CommentConstants$PermissionChangeScene[] commentConstants$PermissionChangeSceneArr = {commentConstants$PermissionChangeScene, commentConstants$PermissionChangeScene2};
        $VALUES = commentConstants$PermissionChangeSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentConstants$PermissionChangeSceneArr);
    }

    public static CommentConstants$PermissionChangeScene valueOf(String str) {
        return (CommentConstants$PermissionChangeScene) Enum.valueOf(CommentConstants$PermissionChangeScene.class, str);
    }

    public CommentConstants$PermissionChangeScene(String str, int i) {
    }
}
