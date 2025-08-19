package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public final class GameLivePlayerDisplayRatioConfig {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("switch")
    public final boolean LIZIZ;

    @SerializedName("support_player_scene")
    public final List<Integer> LIZJ = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(DisplayPlayerScene.SCENE_PLAYER_NORMAL.getValue()));

    @SerializedName("support_room_scene")
    public final List<Integer> LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(DisplayRoomScene.SCENE_ROOM_THIRD.getValue()), Integer.valueOf(DisplayRoomScene.SCENE_ROOM_SCREEN_RECORD.getValue()));

    @SerializedName("support_ratio")
    public final List<SupportRatio> LJ = new ArrayList();

    @SerializedName("is_foldscreen_enable")
    public final boolean LJFF;

    @SerializedName("enter_room_opt_enable")
    public final boolean LJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DisplayPlayerScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DisplayPlayerScene[] $VALUES;
        public static final DisplayPlayerScene SCENE_PLAYER_NORMAL;
        public static final DisplayPlayerScene SCENE_PLAYER_WITH_EXTRA;
        public final int value;

        public static EnumEntries<DisplayPlayerScene> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static DisplayPlayerScene[] values() {
            return (DisplayPlayerScene[]) $VALUES.clone();
        }

        static {
            DisplayPlayerScene displayPlayerScene = new DisplayPlayerScene("SCENE_PLAYER_NORMAL", 0, 0);
            SCENE_PLAYER_NORMAL = displayPlayerScene;
            DisplayPlayerScene displayPlayerScene2 = new DisplayPlayerScene("SCENE_PLAYER_WITH_EXTRA", 1, 1);
            SCENE_PLAYER_WITH_EXTRA = displayPlayerScene2;
            DisplayPlayerScene[] displayPlayerSceneArr = {displayPlayerScene, displayPlayerScene2};
            $VALUES = displayPlayerSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(displayPlayerSceneArr);
        }

        public static DisplayPlayerScene valueOf(String str) {
            return (DisplayPlayerScene) Enum.valueOf(DisplayPlayerScene.class, str);
        }

        public DisplayPlayerScene(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DisplayRoomScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DisplayRoomScene[] $VALUES;
        public static final DisplayRoomScene SCENE_ROOM_SCREEN_RECORD;
        public static final DisplayRoomScene SCENE_ROOM_THIRD;
        public final int value;

        public static EnumEntries<DisplayRoomScene> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static DisplayRoomScene[] values() {
            return (DisplayRoomScene[]) $VALUES.clone();
        }

        static {
            DisplayRoomScene displayRoomScene = new DisplayRoomScene("SCENE_ROOM_THIRD", 0, 2);
            SCENE_ROOM_THIRD = displayRoomScene;
            DisplayRoomScene displayRoomScene2 = new DisplayRoomScene("SCENE_ROOM_SCREEN_RECORD", 1, 3);
            SCENE_ROOM_SCREEN_RECORD = displayRoomScene2;
            DisplayRoomScene[] displayRoomSceneArr = {displayRoomScene, displayRoomScene2};
            $VALUES = displayRoomSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(displayRoomSceneArr);
        }

        public static DisplayRoomScene valueOf(String str) {
            return (DisplayRoomScene) Enum.valueOf(DisplayRoomScene.class, str);
        }

        public DisplayRoomScene(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static final class SupportRatio {

        @SerializedName("w")
        public final int LIZ;

        @SerializedName("h")
        public final int LIZIZ;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SupportRatio) {
                return CheckNpe.checkEqual(((SupportRatio) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("GameLivePlayerDisplayRatioConfig$SupportRatio:%s,%s", LIZ());
        }

        public final int getRatioHeight() {
            return this.LIZIZ;
        }

        public final int getRatioWidth() {
            return this.LIZ;
        }

        public SupportRatio() {
            this(0, 0);
        }

        public SupportRatio(int i, int i2) {
            this.LIZ = i;
            this.LIZIZ = i2;
        }
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final boolean getEnterRoomOptEnable() {
        return this.LJI;
    }

    public final List<Integer> getSupportPlayerScene() {
        return this.LIZJ;
    }

    public final List<SupportRatio> getSupportRatio() {
        return this.LJ;
    }

    public final List<Integer> getSupportRoomScene() {
        return this.LIZLLL;
    }

    public final boolean getSwitch() {
        return this.LIZIZ;
    }

    public final boolean isFoldScreenEnable() {
        return this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameLivePlayerDisplayRatioConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", switch=");
        sb.append(this.LIZIZ);
        sb.append(", supportPlayerScene=");
        sb.append(this.LIZJ);
        sb.append(", supportRoomScene=");
        sb.append(this.LIZLLL);
        sb.append(", supportRatio=");
        sb.append(this.LJ);
        sb.append(", isFoldScreenEnable=");
        sb.append(this.LJFF);
        sb.append(", enter_room_opt_enable=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
