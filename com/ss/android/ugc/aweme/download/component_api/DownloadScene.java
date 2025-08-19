package com.ss.android.ugc.aweme.download.component_api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class DownloadScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DownloadScene[] $VALUES;
    public static final DownloadScene APK;
    public static final DownloadScene DEFAULT;
    public static final DownloadScene IMAGE;
    public static final DownloadScene PDF;
    public static final DownloadScene VIDEO;
    public static final DownloadScene ZIP;

    public static EnumEntries<DownloadScene> getEntries() {
        return $ENTRIES;
    }

    public static DownloadScene[] values() {
        return (DownloadScene[]) $VALUES.clone();
    }

    static {
        DownloadScene downloadScene = new DownloadScene("IMAGE", 0);
        IMAGE = downloadScene;
        DownloadScene downloadScene2 = new DownloadScene("VIDEO", 1);
        VIDEO = downloadScene2;
        DownloadScene downloadScene3 = new DownloadScene("ZIP", 2);
        ZIP = downloadScene3;
        DownloadScene downloadScene4 = new DownloadScene("PDF", 3);
        PDF = downloadScene4;
        DownloadScene downloadScene5 = new DownloadScene("APK", 4);
        APK = downloadScene5;
        DownloadScene downloadScene6 = new DownloadScene("DEFAULT", 5);
        DEFAULT = downloadScene6;
        DownloadScene[] downloadSceneArr = {downloadScene, downloadScene2, downloadScene3, downloadScene4, downloadScene5, downloadScene6};
        $VALUES = downloadSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadSceneArr);
    }

    public static DownloadScene valueOf(String str) {
        return (DownloadScene) Enum.valueOf(DownloadScene.class, str);
    }

    public DownloadScene(String str, int i) {
    }
}
