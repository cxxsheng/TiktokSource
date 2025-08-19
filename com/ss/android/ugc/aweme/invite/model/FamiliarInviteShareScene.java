package com.ss.android.ugc.aweme.invite.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FamiliarInviteShareScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FamiliarInviteShareScene[] $VALUES;
    public static final FamiliarInviteShareScene FEED_LIVE_SHARE;
    public static final FamiliarInviteShareScene LIVE;
    public final String schema = "sslocal://live?roomId=%s&user_id=%s&liveId=%s&from=share&style=share&enter_method=click_share";
    public final Integer schemaType;

    public static EnumEntries<FamiliarInviteShareScene> getEntries() {
        return $ENTRIES;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Integer getSchemaType() {
        return this.schemaType;
    }

    public static FamiliarInviteShareScene[] values() {
        return (FamiliarInviteShareScene[]) $VALUES.clone();
    }

    static {
        FamiliarInviteShareScene familiarInviteShareScene = new FamiliarInviteShareScene(0, 5, "LIVE");
        LIVE = familiarInviteShareScene;
        FamiliarInviteShareScene familiarInviteShareScene2 = new FamiliarInviteShareScene(1, 36, "FEED_LIVE_SHARE");
        FEED_LIVE_SHARE = familiarInviteShareScene2;
        FamiliarInviteShareScene[] familiarInviteShareSceneArr = {familiarInviteShareScene, familiarInviteShareScene2};
        $VALUES = familiarInviteShareSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(familiarInviteShareSceneArr);
    }

    public static FamiliarInviteShareScene valueOf(String str) {
        return (FamiliarInviteShareScene) Enum.valueOf(FamiliarInviteShareScene.class, str);
    }

    public FamiliarInviteShareScene(int i, Integer num, String str) {
        this.schemaType = num;
    }
}
