package com.ss.android.ugc.aweme.im.test.test_constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ConversationSelectScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConversationSelectScene[] $VALUES;
    public static final ConversationSelectScene DELETE_CON;
    public static final ConversationSelectScene SEND_MSG;

    public static EnumEntries<ConversationSelectScene> getEntries() {
        return $ENTRIES;
    }

    public static ConversationSelectScene[] values() {
        return (ConversationSelectScene[]) $VALUES.clone();
    }

    static {
        ConversationSelectScene conversationSelectScene = new ConversationSelectScene("SEND_MSG", 0);
        SEND_MSG = conversationSelectScene;
        ConversationSelectScene conversationSelectScene2 = new ConversationSelectScene("DELETE_CON", 1);
        DELETE_CON = conversationSelectScene2;
        ConversationSelectScene[] conversationSelectSceneArr = {conversationSelectScene, conversationSelectScene2};
        $VALUES = conversationSelectSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(conversationSelectSceneArr);
    }

    public static ConversationSelectScene valueOf(String str) {
        return (ConversationSelectScene) Enum.valueOf(ConversationSelectScene.class, str);
    }

    public ConversationSelectScene(String str, int i) {
    }
}
