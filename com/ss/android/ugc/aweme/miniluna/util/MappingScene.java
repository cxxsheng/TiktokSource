package com.ss.android.ugc.aweme.miniluna.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MappingScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MappingScene[] $VALUES;
    public static final MappingScene DSP_TO_LUNA;
    public static final MappingScene LUNA_TO_CLIP;
    public final String serverVal;

    public static EnumEntries<MappingScene> getEntries() {
        return $ENTRIES;
    }

    public final String getServerVal() {
        return this.serverVal;
    }

    public static MappingScene[] values() {
        return (MappingScene[]) $VALUES.clone();
    }

    static {
        MappingScene mappingScene = new MappingScene("DSP_TO_LUNA", 0, "mini_im");
        DSP_TO_LUNA = mappingScene;
        MappingScene mappingScene2 = new MappingScene("LUNA_TO_CLIP", 1, "dsp_im");
        LUNA_TO_CLIP = mappingScene2;
        MappingScene[] mappingSceneArr = {mappingScene, mappingScene2};
        $VALUES = mappingSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mappingSceneArr);
    }

    public static MappingScene valueOf(String str) {
        return (MappingScene) Enum.valueOf(MappingScene.class, str);
    }

    public MappingScene(String str, int i, String str2) {
        this.serverVal = str2;
    }
}
