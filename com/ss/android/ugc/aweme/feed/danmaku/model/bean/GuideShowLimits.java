package com.ss.android.ugc.aweme.feed.danmaku.model.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GuideShowLimits {

    @SerializedName("min_danmaku_count")
    public final long LIZ;

    @SerializedName("min_video_duration")
    public final long LIZIZ;

    @SerializedName("show_video_interval")
    public final long LIZJ;

    @SerializedName(com.bytedance.scene.Scene.SCENE_SERVICE)
    public final long LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GuideShowLimits) {
            return CheckNpe.checkEqual(((GuideShowLimits) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuideShowLimits:%s,%s,%s,%s", LIZJ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Scene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scene[] $VALUES;
        public static final Scene CHANNEL_CARDS;
        public static final Scene FEED;
        public static final Scene LANDSCAPE;
        public static final Scene RELATED_VIDEO;
        public final long value;

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public final long getValue() {
            return this.value;
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        static {
            Scene scene = new Scene("FEED", 0, 1L);
            FEED = scene;
            Scene scene2 = new Scene("RELATED_VIDEO", 1, 2L);
            RELATED_VIDEO = scene2;
            Scene scene3 = new Scene("LANDSCAPE", 2, 4L);
            LANDSCAPE = scene3;
            Scene scene4 = new Scene("CHANNEL_CARDS", 3, 8L);
            CHANNEL_CARDS = scene4;
            Scene[] sceneArr = {scene, scene2, scene3, scene4};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public Scene(String str, int i, long j) {
            this.value = j;
        }
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public GuideShowLimits() {
        this(0L, 0L, 1L, 0L);
    }

    public final boolean LJ(Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if ((this.LIZLLL & scene.getValue()) != 0) {
            return true;
        }
        return false;
    }

    public GuideShowLimits(long j, long j2, long j3, long j4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
    }
}
