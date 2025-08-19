package com.ss.android.ugc.aweme.feed.quick.uimodule;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class QUIModuleBusinessScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QUIModuleBusinessScene[] $VALUES;
    public static final QUIModuleBusinessScene ALL;
    public static final QUIModuleBusinessScene COMMENT;
    public static final QUIModuleBusinessScene FEED;
    public static final QUIModuleBusinessScene FEED_LAYER_MASK;
    public static final QUIModuleBusinessScene FEED_PLAYER_CTRL;
    public static final QUIModuleBusinessScene FOLLOW_NEW_FEED;
    public static final QUIModuleBusinessScene RELATED_VIDEO;
    public static final QUIModuleBusinessScene UNINITIALIZE;

    public static EnumEntries<QUIModuleBusinessScene> getEntries() {
        return $ENTRIES;
    }

    public static QUIModuleBusinessScene[] values() {
        return (QUIModuleBusinessScene[]) $VALUES.clone();
    }

    static {
        QUIModuleBusinessScene qUIModuleBusinessScene = new QUIModuleBusinessScene("UNINITIALIZE", 0);
        UNINITIALIZE = qUIModuleBusinessScene;
        QUIModuleBusinessScene qUIModuleBusinessScene2 = new QUIModuleBusinessScene("ALL", 1);
        ALL = qUIModuleBusinessScene2;
        QUIModuleBusinessScene qUIModuleBusinessScene3 = new QUIModuleBusinessScene("FEED", 2);
        FEED = qUIModuleBusinessScene3;
        QUIModuleBusinessScene qUIModuleBusinessScene4 = new QUIModuleBusinessScene("COMMENT", 3);
        COMMENT = qUIModuleBusinessScene4;
        QUIModuleBusinessScene qUIModuleBusinessScene5 = new QUIModuleBusinessScene("FEED_LAYER_MASK", 4);
        FEED_LAYER_MASK = qUIModuleBusinessScene5;
        QUIModuleBusinessScene qUIModuleBusinessScene6 = new QUIModuleBusinessScene("RELATED_VIDEO", 5);
        RELATED_VIDEO = qUIModuleBusinessScene6;
        QUIModuleBusinessScene qUIModuleBusinessScene7 = new QUIModuleBusinessScene("FEED_PLAYER_CTRL", 6);
        FEED_PLAYER_CTRL = qUIModuleBusinessScene7;
        QUIModuleBusinessScene qUIModuleBusinessScene8 = new QUIModuleBusinessScene("FOLLOW_NEW_FEED", 7);
        FOLLOW_NEW_FEED = qUIModuleBusinessScene8;
        QUIModuleBusinessScene[] qUIModuleBusinessSceneArr = {qUIModuleBusinessScene, qUIModuleBusinessScene2, qUIModuleBusinessScene3, qUIModuleBusinessScene4, qUIModuleBusinessScene5, qUIModuleBusinessScene6, qUIModuleBusinessScene7, qUIModuleBusinessScene8};
        $VALUES = qUIModuleBusinessSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qUIModuleBusinessSceneArr);
    }

    public static QUIModuleBusinessScene valueOf(String str) {
        return (QUIModuleBusinessScene) Enum.valueOf(QUIModuleBusinessScene.class, str);
    }

    public QUIModuleBusinessScene(String str, int i) {
    }
}
