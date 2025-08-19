package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui;

import com.bytedance.android.livesdk.chatroom.OverScrollRecyclerView;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes34.dex */
public interface ITabView {
    void LIZIZ();

    void onDestroy();

    void onVisible();

    OverScrollRecyclerView view();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TabType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TabType[] $VALUES;
        public static final TabType TYPE_LINKED_ROOM;
        public static final TabType TYPE_MULTI_CAMERA;
        public final String tabName;

        public static EnumEntries<TabType> getEntries() {
            return $ENTRIES;
        }

        public final String getTabName() {
            return this.tabName;
        }

        public static TabType[] values() {
            return (TabType[]) $VALUES.clone();
        }

        static {
            TabType tabType = new TabType("TYPE_MULTI_CAMERA", 0, "more_machine");
            TYPE_MULTI_CAMERA = tabType;
            TabType tabType2 = new TabType("TYPE_LINKED_ROOM", 1, "relevant_live");
            TYPE_LINKED_ROOM = tabType2;
            TabType[] tabTypeArr = {tabType, tabType2};
            $VALUES = tabTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tabTypeArr);
        }

        public static TabType valueOf(String str) {
            return (TabType) Enum.valueOf(TabType.class, str);
        }

        public TabType(String str, int i, String str2) {
            this.tabName = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Scene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scene[] $VALUES;
        public static final Scene SCENE_LANDSCAPE;
        public static final Scene SCENE_PAD_LANDSCAPE;
        public static final Scene SCENE_PORTRAIT_HORIZONTAL;
        public static final Scene SCENE_PORTRAIT_VERTICAL;

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        public final boolean enableCameraSelectBg() {
            if (this != SCENE_PORTRAIT_VERTICAL && this != SCENE_PAD_LANDSCAPE && this != SCENE_LANDSCAPE) {
                return false;
            }
            return true;
        }

        public final boolean enableLinkedGoWatchBtn() {
            if (this != SCENE_PORTRAIT_VERTICAL && this != SCENE_PAD_LANDSCAPE && this != SCENE_LANDSCAPE) {
                return false;
            }
            return true;
        }

        public final boolean enablePaidCameraBuyButton() {
            if (this != SCENE_PORTRAIT_VERTICAL && this != SCENE_LANDSCAPE && this != SCENE_PAD_LANDSCAPE) {
                return false;
            }
            return true;
        }

        static {
            Scene scene = new Scene("SCENE_PORTRAIT_HORIZONTAL", 0);
            SCENE_PORTRAIT_HORIZONTAL = scene;
            Scene scene2 = new Scene("SCENE_PORTRAIT_VERTICAL", 1);
            SCENE_PORTRAIT_VERTICAL = scene2;
            Scene scene3 = new Scene("SCENE_LANDSCAPE", 2);
            SCENE_LANDSCAPE = scene3;
            Scene scene4 = new Scene("SCENE_PAD_LANDSCAPE", 3);
            SCENE_PAD_LANDSCAPE = scene4;
            Scene[] sceneArr = {scene, scene2, scene3, scene4};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public Scene(String str, int i) {
        }
    }
}
