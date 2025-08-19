package com.ss.android.ugc.aweme.video.control;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class AVScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AVScene[] $VALUES;
    public static final AVScene DEFAULT;
    public static final AVScene MALL_PREVIEW_LYNX;
    public static final AVScene MALL_PREVIEW_NATIVE;
    public static final AVScene MALL_PREVIEW_NATIVE_HEVC;
    public static final AVScene ORDER_GIFT_DEFAULT;
    public static final AVScene ORDER_GIFT_LIST;
    public String subTag;
    public String tag;

    public static EnumEntries<AVScene> getEntries() {
        return $ENTRIES;
    }

    public final String getSubTag() {
        return this.subTag;
    }

    public final String getTag() {
        return this.tag;
    }

    public static AVScene[] values() {
        return (AVScene[]) $VALUES.clone();
    }

    static {
        AVScene aVScene = new AVScene("DEFAULT", 0, "", "video_control");
        DEFAULT = aVScene;
        AVScene aVScene2 = new AVScene("MALL_PREVIEW_LYNX", 1, "mall", "default_lynx");
        MALL_PREVIEW_LYNX = aVScene2;
        AVScene aVScene3 = new AVScene("MALL_PREVIEW_NATIVE", 2, "mall", "default_native");
        MALL_PREVIEW_NATIVE = aVScene3;
        AVScene aVScene4 = new AVScene("ORDER_GIFT_DEFAULT", 3, "order", "gift_default");
        ORDER_GIFT_DEFAULT = aVScene4;
        AVScene aVScene5 = new AVScene("MALL_PREVIEW_NATIVE_HEVC", 4, "mall", "default_native_hevc");
        MALL_PREVIEW_NATIVE_HEVC = aVScene5;
        AVScene aVScene6 = new AVScene("ORDER_GIFT_LIST", 5, "order", "gift_list");
        ORDER_GIFT_LIST = aVScene6;
        AVScene[] aVSceneArr = {aVScene, aVScene2, aVScene3, aVScene4, aVScene5, aVScene6};
        $VALUES = aVSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aVSceneArr);
    }

    public final void setSubTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subTag = str;
    }

    public final void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }

    public static AVScene valueOf(String str) {
        return (AVScene) Enum.valueOf(AVScene.class, str);
    }

    public AVScene(String str, int i, String str2, String str3) {
        this.tag = str2;
        this.subTag = str3;
    }
}
