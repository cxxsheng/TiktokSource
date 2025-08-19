package com.ss.android.ugc.aweme.upload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class UploadScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UploadScene[] $VALUES;
    public static final UploadScene RedPacketVideo;
    public static final UploadScene SmartStickPoint;
    public static final UploadScene Subtitle;

    public static EnumEntries<UploadScene> getEntries() {
        return $ENTRIES;
    }

    public static UploadScene[] values() {
        return (UploadScene[]) $VALUES.clone();
    }

    static {
        UploadScene uploadScene = new UploadScene("Subtitle", 0);
        Subtitle = uploadScene;
        UploadScene uploadScene2 = new UploadScene("SmartStickPoint", 1);
        SmartStickPoint = uploadScene2;
        UploadScene uploadScene3 = new UploadScene("RedPacketVideo", 2);
        RedPacketVideo = uploadScene3;
        UploadScene[] uploadSceneArr = {uploadScene, uploadScene2, uploadScene3};
        $VALUES = uploadSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uploadSceneArr);
    }

    public static UploadScene valueOf(String str) {
        return (UploadScene) Enum.valueOf(UploadScene.class, str);
    }

    public UploadScene(String str, int i) {
    }
}
