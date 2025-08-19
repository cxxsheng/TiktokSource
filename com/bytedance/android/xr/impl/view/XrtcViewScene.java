package com.bytedance.android.xr.impl.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class XrtcViewScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrtcViewScene[] $VALUES;
    public static final XrtcViewScene AV_CALL_VIEW_DELEGATE;
    public static final XrtcViewScene CALL_MEMBER_VIEW;
    public static final XrtcViewScene VOIP_ACTIIVTY;
    public static final XrtcViewScene VOIP_COMPONENT;
    public final String value;

    public static EnumEntries<XrtcViewScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static XrtcViewScene[] values() {
        return (XrtcViewScene[]) $VALUES.clone();
    }

    static {
        XrtcViewScene xrtcViewScene = new XrtcViewScene("VOIP_ACTIIVTY", 0, "voip_activity");
        VOIP_ACTIIVTY = xrtcViewScene;
        XrtcViewScene xrtcViewScene2 = new XrtcViewScene("VOIP_COMPONENT", 1, "voip_components");
        VOIP_COMPONENT = xrtcViewScene2;
        XrtcViewScene xrtcViewScene3 = new XrtcViewScene("CALL_MEMBER_VIEW", 2, "call_member_view");
        CALL_MEMBER_VIEW = xrtcViewScene3;
        XrtcViewScene xrtcViewScene4 = new XrtcViewScene("AV_CALL_VIEW_DELEGATE", 3, "av_call_view_delegate");
        AV_CALL_VIEW_DELEGATE = xrtcViewScene4;
        XrtcViewScene[] xrtcViewSceneArr = {xrtcViewScene, xrtcViewScene2, xrtcViewScene3, xrtcViewScene4};
        $VALUES = xrtcViewSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrtcViewSceneArr);
    }

    public static XrtcViewScene valueOf(String str) {
        return (XrtcViewScene) Enum.valueOf(XrtcViewScene.class, str);
    }

    public XrtcViewScene(String str, int i, String str2) {
        this.value = str2;
    }
}
