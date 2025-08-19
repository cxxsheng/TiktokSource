package com.bytedance.android.livesdk.revenue.broadcast.xplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RevXplayScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevXplayScene[] $VALUES;
    public static final RevXplayScene RevenueLink;
    public static final RevXplayScene TalkRoom;
    public static final RevXplayScene Video;
    public final int sceneId;

    public static EnumEntries<RevXplayScene> getEntries() {
        return $ENTRIES;
    }

    public final int getSceneId() {
        return this.sceneId;
    }

    public static RevXplayScene[] values() {
        return (RevXplayScene[]) $VALUES.clone();
    }

    static {
        RevXplayScene revXplayScene = new RevXplayScene("Video", 0, 1);
        Video = revXplayScene;
        RevXplayScene revXplayScene2 = new RevXplayScene("TalkRoom", 1, 2);
        TalkRoom = revXplayScene2;
        RevXplayScene revXplayScene3 = new RevXplayScene("RevenueLink", 2, 3);
        RevenueLink = revXplayScene3;
        RevXplayScene[] revXplaySceneArr = {revXplayScene, revXplayScene2, revXplayScene3};
        $VALUES = revXplaySceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revXplaySceneArr);
    }

    public static RevXplayScene valueOf(String str) {
        return (RevXplayScene) Enum.valueOf(RevXplayScene.class, str);
    }

    public RevXplayScene(String str, int i, int i2) {
        this.sceneId = i2;
    }
}
