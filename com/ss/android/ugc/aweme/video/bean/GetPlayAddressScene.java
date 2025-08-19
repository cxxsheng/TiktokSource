package com.ss.android.ugc.aweme.video.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class GetPlayAddressScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GetPlayAddressScene[] $VALUES;
    public static final GetPlayAddressScene FORCE_SR;
    public static final GetPlayAddressScene LOCAL_URL_HOOK;
    public final String uniqueName;

    public static EnumEntries<GetPlayAddressScene> getEntries() {
        return $ENTRIES;
    }

    public final String getUniqueName() {
        return this.uniqueName;
    }

    public static GetPlayAddressScene[] values() {
        return (GetPlayAddressScene[]) $VALUES.clone();
    }

    static {
        GetPlayAddressScene getPlayAddressScene = new GetPlayAddressScene("FORCE_SR", 0, "FORCE_SR");
        FORCE_SR = getPlayAddressScene;
        GetPlayAddressScene getPlayAddressScene2 = new GetPlayAddressScene("LOCAL_URL_HOOK", 1, "LOCAL_URL_HOOK");
        LOCAL_URL_HOOK = getPlayAddressScene2;
        GetPlayAddressScene[] getPlayAddressSceneArr = {getPlayAddressScene, getPlayAddressScene2};
        $VALUES = getPlayAddressSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(getPlayAddressSceneArr);
    }

    public static GetPlayAddressScene valueOf(String str) {
        return (GetPlayAddressScene) Enum.valueOf(GetPlayAddressScene.class, str);
    }

    public GetPlayAddressScene(String str, int i, String str2) {
        this.uniqueName = str2;
    }
}
