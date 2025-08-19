package com.bytedance.android.ug.legacy.shortcut;

import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes3.dex */
public interface IShortcutListener extends Serializable {
    void onInstallResult(InstallResult installResult);

    void onMiddleUIClick(String str);

    void onMiddleUIShow();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InstallResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InstallResult[] $VALUES;
        public static final InstallResult FAILED;
        public static final InstallResult SUCCESS;
        public final String type;

        public static EnumEntries<InstallResult> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static InstallResult[] values() {
            return (InstallResult[]) $VALUES.clone();
        }

        static {
            InstallResult installResult = new InstallResult("SUCCESS", 0, "success");
            SUCCESS = installResult;
            InstallResult installResult2 = new InstallResult("FAILED", 1, "failed");
            FAILED = installResult2;
            InstallResult[] installResultArr = {installResult, installResult2};
            $VALUES = installResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(installResultArr);
        }

        public static InstallResult valueOf(String str) {
            return (InstallResult) Enum.valueOf(InstallResult.class, str);
        }

        public InstallResult(String str, int i, String str2) {
            this.type = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ShortcutClickType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShortcutClickType[] $VALUES;
        public static final ShortcutClickType CLICK_CANCEL_TYPE;
        public static final ShortcutClickType CLICK_ENTER_TYPE;
        public static final ShortcutClickType CLICK_SET_TYPE;
        public final String type;

        public static EnumEntries<ShortcutClickType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static ShortcutClickType[] values() {
            return (ShortcutClickType[]) $VALUES.clone();
        }

        static {
            ShortcutClickType shortcutClickType = new ShortcutClickType("CLICK_SET_TYPE", 0, "set");
            CLICK_SET_TYPE = shortcutClickType;
            ShortcutClickType shortcutClickType2 = new ShortcutClickType("CLICK_ENTER_TYPE", 1, "enter");
            CLICK_ENTER_TYPE = shortcutClickType2;
            ShortcutClickType shortcutClickType3 = new ShortcutClickType("CLICK_CANCEL_TYPE", 2, "cancel");
            CLICK_CANCEL_TYPE = shortcutClickType3;
            ShortcutClickType[] shortcutClickTypeArr = {shortcutClickType, shortcutClickType2, shortcutClickType3};
            $VALUES = shortcutClickTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shortcutClickTypeArr);
        }

        public static ShortcutClickType valueOf(String str) {
            return (ShortcutClickType) Enum.valueOf(ShortcutClickType.class, str);
        }

        public ShortcutClickType(String str, int i, String str2) {
            this.type = str2;
        }
    }
}
