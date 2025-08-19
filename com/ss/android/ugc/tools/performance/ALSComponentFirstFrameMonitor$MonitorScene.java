package com.ss.android.ugc.tools.performance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class ALSComponentFirstFrameMonitor$MonitorScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ALSComponentFirstFrameMonitor$MonitorScene[] $VALUES;
    public static final ALSComponentFirstFrameMonitor$MonitorScene ADV_EDITOR_PAGE;
    public static final ALSComponentFirstFrameMonitor$MonitorScene AI_CREATE_PAGE;
    public static final ALSComponentFirstFrameMonitor$MonitorScene ALBUM_PAGE;
    public static final ALSComponentFirstFrameMonitor$MonitorScene EDIT_PAGE;
    public static final ALSComponentFirstFrameMonitor$MonitorScene PUBLISH_COVER_EDIT_PAGE;
    public static final ALSComponentFirstFrameMonitor$MonitorScene PUBLISH_PAGE;
    public static final ALSComponentFirstFrameMonitor$MonitorScene SHOOT_PAGE;
    public final String sceneName;

    public static EnumEntries<ALSComponentFirstFrameMonitor$MonitorScene> getEntries() {
        return $ENTRIES;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public static ALSComponentFirstFrameMonitor$MonitorScene[] values() {
        return (ALSComponentFirstFrameMonitor$MonitorScene[]) $VALUES.clone();
    }

    static {
        ALSComponentFirstFrameMonitor$MonitorScene aLSComponentFirstFrameMonitor$MonitorScene = new ALSComponentFirstFrameMonitor$MonitorScene("SHOOT_PAGE", 0, "shoot_page");
        SHOOT_PAGE = aLSComponentFirstFrameMonitor$MonitorScene;
        ALSComponentFirstFrameMonitor$MonitorScene aLSComponentFirstFrameMonitor$MonitorScene2 = new ALSComponentFirstFrameMonitor$MonitorScene("AI_CREATE_PAGE", 1, "ai_create_page");
        AI_CREATE_PAGE = aLSComponentFirstFrameMonitor$MonitorScene2;
        ALSComponentFirstFrameMonitor$MonitorScene aLSComponentFirstFrameMonitor$MonitorScene3 = new ALSComponentFirstFrameMonitor$MonitorScene("EDIT_PAGE", 2, "edit_page");
        EDIT_PAGE = aLSComponentFirstFrameMonitor$MonitorScene3;
        ALSComponentFirstFrameMonitor$MonitorScene aLSComponentFirstFrameMonitor$MonitorScene4 = new ALSComponentFirstFrameMonitor$MonitorScene("PUBLISH_PAGE", 3, "publish_page");
        PUBLISH_PAGE = aLSComponentFirstFrameMonitor$MonitorScene4;
        ALSComponentFirstFrameMonitor$MonitorScene aLSComponentFirstFrameMonitor$MonitorScene5 = new ALSComponentFirstFrameMonitor$MonitorScene("PUBLISH_COVER_EDIT_PAGE", 4, "publish_cover_edit_page");
        PUBLISH_COVER_EDIT_PAGE = aLSComponentFirstFrameMonitor$MonitorScene5;
        ALSComponentFirstFrameMonitor$MonitorScene aLSComponentFirstFrameMonitor$MonitorScene6 = new ALSComponentFirstFrameMonitor$MonitorScene("ADV_EDITOR_PAGE", 5, "adv_editor_page");
        ADV_EDITOR_PAGE = aLSComponentFirstFrameMonitor$MonitorScene6;
        ALSComponentFirstFrameMonitor$MonitorScene aLSComponentFirstFrameMonitor$MonitorScene7 = new ALSComponentFirstFrameMonitor$MonitorScene("ALBUM_PAGE", 6, "album_page");
        ALBUM_PAGE = aLSComponentFirstFrameMonitor$MonitorScene7;
        ALSComponentFirstFrameMonitor$MonitorScene[] aLSComponentFirstFrameMonitor$MonitorSceneArr = {aLSComponentFirstFrameMonitor$MonitorScene, aLSComponentFirstFrameMonitor$MonitorScene2, aLSComponentFirstFrameMonitor$MonitorScene3, aLSComponentFirstFrameMonitor$MonitorScene4, aLSComponentFirstFrameMonitor$MonitorScene5, aLSComponentFirstFrameMonitor$MonitorScene6, aLSComponentFirstFrameMonitor$MonitorScene7};
        $VALUES = aLSComponentFirstFrameMonitor$MonitorSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aLSComponentFirstFrameMonitor$MonitorSceneArr);
    }

    public static ALSComponentFirstFrameMonitor$MonitorScene valueOf(String str) {
        return (ALSComponentFirstFrameMonitor$MonitorScene) Enum.valueOf(ALSComponentFirstFrameMonitor$MonitorScene.class, str);
    }

    public ALSComponentFirstFrameMonitor$MonitorScene(String str, int i, String str2) {
        this.sceneName = str2;
    }
}
