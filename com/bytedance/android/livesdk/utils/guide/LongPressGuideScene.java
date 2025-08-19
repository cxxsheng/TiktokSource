package com.bytedance.android.livesdk.utils.guide;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class LongPressGuideScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LongPressGuideScene[] $VALUES;
    public static final LongPressGuideScene RECOMMEND_LIVE;
    public static final LongPressGuideScene STREAM_RECOGNITION;
    public final int priority;

    public static EnumEntries<LongPressGuideScene> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static LongPressGuideScene[] values() {
        return (LongPressGuideScene[]) $VALUES.clone();
    }

    static {
        LongPressGuideScene longPressGuideScene = new LongPressGuideScene("RECOMMEND_LIVE", 0, 100);
        RECOMMEND_LIVE = longPressGuideScene;
        LongPressGuideScene longPressGuideScene2 = new LongPressGuideScene("STREAM_RECOGNITION", 1, 50);
        STREAM_RECOGNITION = longPressGuideScene2;
        LongPressGuideScene[] longPressGuideSceneArr = {longPressGuideScene, longPressGuideScene2};
        $VALUES = longPressGuideSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(longPressGuideSceneArr);
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongPressGuideScene(name=");
        sb.append(name());
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static LongPressGuideScene valueOf(String str) {
        return (LongPressGuideScene) Enum.valueOf(LongPressGuideScene.class, str);
    }

    public LongPressGuideScene(String str, int i, int i2) {
        this.priority = i2;
    }
}
