package com.ss.android.ugc.aweme.im.service.model;

import com.ss.android.ugc.aweme.emoji.model.Emoji;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SendEmojiRequest {
    public final SceneType LIZ;
    public int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public Emoji LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SceneType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SceneType[] $VALUES;
        public static final SceneType DOUYIN;
        public static final SceneType HUOSHAN_SAYHELLO;

        public static EnumEntries<SceneType> getEntries() {
            return $ENTRIES;
        }

        public static SceneType[] values() {
            return (SceneType[]) $VALUES.clone();
        }

        static {
            SceneType sceneType = new SceneType("HUOSHAN_SAYHELLO", 0);
            HUOSHAN_SAYHELLO = sceneType;
            SceneType sceneType2 = new SceneType("DOUYIN", 1);
            DOUYIN = sceneType2;
            SceneType[] sceneTypeArr = {sceneType, sceneType2};
            $VALUES = sceneTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneTypeArr);
        }

        public static SceneType valueOf(String str) {
            return (SceneType) Enum.valueOf(SceneType.class, str);
        }

        public SceneType(String str, int i) {
        }
    }

    public SendEmojiRequest(SceneType source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = 1;
    }
}
