package com.ss.android.ugc.aweme.services.composer.feature.settings;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class CameraSettingsPage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CameraSettingsPage[] $VALUES;
    public static final CameraSettingsPage RECORD = new CameraSettingsPage("RECORD", 0);
    public static final CameraSettingsPage EDIT = new CameraSettingsPage("EDIT", 1);
    public static final CameraSettingsPage PUBLISH = new CameraSettingsPage("PUBLISH", 2);
    public static final CameraSettingsPage ALBUM = new CameraSettingsPage("ALBUM", 3);

    public static final /* synthetic */ CameraSettingsPage[] $values() {
        return new CameraSettingsPage[]{RECORD, EDIT, PUBLISH, ALBUM};
    }

    public static EnumEntries<CameraSettingsPage> getEntries() {
        return $ENTRIES;
    }

    public static CameraSettingsPage[] values() {
        return (CameraSettingsPage[]) $VALUES.clone();
    }

    static {
        CameraSettingsPage[] cameraSettingsPageArr$values = $values();
        $VALUES = cameraSettingsPageArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cameraSettingsPageArr$values);
    }

    public static CameraSettingsPage valueOf(String str) {
        return (CameraSettingsPage) Enum.valueOf(CameraSettingsPage.class, str);
    }

    public CameraSettingsPage(String str, int i) {
    }
}
