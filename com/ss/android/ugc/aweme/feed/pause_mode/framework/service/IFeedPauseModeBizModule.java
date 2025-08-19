package com.ss.android.ugc.aweme.feed.pause_mode.framework.service;

import X.C03XX;
import X.InterfaceC904903Yu;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes12.dex */
public interface IFeedPauseModeBizModule {
    boolean LIZIZ(VideoItemParams videoItemParams);

    C03XX LIZJ();

    InterfaceC904903Yu LIZLLL();

    View createView(Context context);

    ModuleName name();

    PositionType position();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ModuleName {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ModuleName[] $VALUES;
        public static final ModuleName AI_SEARCH;
        public static final ModuleName C2_RELATED_BOTTOM_TAB;
        public static final ModuleName C2_RELATED_INTRO;
        public static final ModuleName DEMO;
        public static final ModuleName KEY_FRAMES;
        public final String value;

        public static EnumEntries<ModuleName> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ModuleName[] values() {
            return (ModuleName[]) $VALUES.clone();
        }

        static {
            ModuleName moduleName = new ModuleName("DEMO", 0, "demo");
            DEMO = moduleName;
            ModuleName moduleName2 = new ModuleName("C2_RELATED_INTRO", 1, "c2_related_intro");
            C2_RELATED_INTRO = moduleName2;
            ModuleName moduleName3 = new ModuleName("C2_RELATED_BOTTOM_TAB", 2, "c2_related_bottom_tab");
            C2_RELATED_BOTTOM_TAB = moduleName3;
            ModuleName moduleName4 = new ModuleName("AI_SEARCH", 3, "ai_search");
            AI_SEARCH = moduleName4;
            ModuleName moduleName5 = new ModuleName("KEY_FRAMES", 4, "key_frames");
            KEY_FRAMES = moduleName5;
            ModuleName[] moduleNameArr = {moduleName, moduleName2, moduleName3, moduleName4, moduleName5};
            $VALUES = moduleNameArr;
            $ENTRIES = EnumEntriesKt.enumEntries(moduleNameArr);
        }

        public static ModuleName valueOf(String str) {
            return (ModuleName) Enum.valueOf(ModuleName.class, str);
        }

        public ModuleName(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PositionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PositionType[] $VALUES;
        public static final PositionType BOTTOM_BAR;
        public static final PositionType BOTTOM_TAB;
        public static final PositionType INTRO;

        public static EnumEntries<PositionType> getEntries() {
            return $ENTRIES;
        }

        public static PositionType[] values() {
            return (PositionType[]) $VALUES.clone();
        }

        static {
            PositionType positionType = new PositionType("BOTTOM_TAB", 0);
            BOTTOM_TAB = positionType;
            PositionType positionType2 = new PositionType("BOTTOM_BAR", 1);
            BOTTOM_BAR = positionType2;
            PositionType positionType3 = new PositionType("INTRO", 2);
            INTRO = positionType3;
            PositionType[] positionTypeArr = {positionType, positionType2, positionType3};
            $VALUES = positionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(positionTypeArr);
        }

        public static PositionType valueOf(String str) {
            return (PositionType) Enum.valueOf(PositionType.class, str);
        }

        public PositionType(String str, int i) {
        }
    }
}
