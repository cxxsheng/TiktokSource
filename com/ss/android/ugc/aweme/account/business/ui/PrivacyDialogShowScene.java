package com.ss.android.ugc.aweme.account.business.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PrivacyDialogShowScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrivacyDialogShowScene[] $VALUES;
    public static final PrivacyDialogShowScene LOGIN_BUTTON;
    public static final PrivacyDialogShowScene NONE;
    public static final PrivacyDialogShowScene SMS_CODE_SEND_BUTTON;
    public static final PrivacyDialogShowScene THIRD_PARTY_BUTTON;
    public final int scene;

    public static EnumEntries<PrivacyDialogShowScene> getEntries() {
        return $ENTRIES;
    }

    public final int getScene() {
        return this.scene;
    }

    public static PrivacyDialogShowScene[] values() {
        return (PrivacyDialogShowScene[]) $VALUES.clone();
    }

    static {
        PrivacyDialogShowScene privacyDialogShowScene = new PrivacyDialogShowScene("NONE", 0, 0);
        NONE = privacyDialogShowScene;
        PrivacyDialogShowScene privacyDialogShowScene2 = new PrivacyDialogShowScene("LOGIN_BUTTON", 1, 1);
        LOGIN_BUTTON = privacyDialogShowScene2;
        PrivacyDialogShowScene privacyDialogShowScene3 = new PrivacyDialogShowScene("THIRD_PARTY_BUTTON", 2, 2);
        THIRD_PARTY_BUTTON = privacyDialogShowScene3;
        PrivacyDialogShowScene privacyDialogShowScene4 = new PrivacyDialogShowScene("SMS_CODE_SEND_BUTTON", 3, 3);
        SMS_CODE_SEND_BUTTON = privacyDialogShowScene4;
        PrivacyDialogShowScene[] privacyDialogShowSceneArr = {privacyDialogShowScene, privacyDialogShowScene2, privacyDialogShowScene3, privacyDialogShowScene4};
        $VALUES = privacyDialogShowSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(privacyDialogShowSceneArr);
    }

    public static PrivacyDialogShowScene valueOf(String str) {
        return (PrivacyDialogShowScene) Enum.valueOf(PrivacyDialogShowScene.class, str);
    }

    public PrivacyDialogShowScene(String str, int i, int i2) {
        this.scene = i2;
    }
}
