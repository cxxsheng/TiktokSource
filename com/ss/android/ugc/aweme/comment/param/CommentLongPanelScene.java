package com.ss.android.ugc.aweme.comment.param;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CommentLongPanelScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentLongPanelScene[] $VALUES;
    public static final CommentLongPanelScene JSB;
    public String eventType;
    public final String value;

    public CommentLongPanelScene() {
        throw null;
    }

    public static EnumEntries<CommentLongPanelScene> getEntries() {
        return $ENTRIES;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getValue() {
        return this.value;
    }

    public static CommentLongPanelScene[] values() {
        return (CommentLongPanelScene[]) $VALUES.clone();
    }

    static {
        CommentLongPanelScene commentLongPanelScene = new CommentLongPanelScene("JSB", 0, "jsb", null, 2, null);
        JSB = commentLongPanelScene;
        CommentLongPanelScene[] commentLongPanelSceneArr = {commentLongPanelScene};
        $VALUES = commentLongPanelSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentLongPanelSceneArr);
    }

    public final void setEventType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventType = str;
    }

    public static CommentLongPanelScene valueOf(String str) {
        return (CommentLongPanelScene) Enum.valueOf(CommentLongPanelScene.class, str);
    }

    public CommentLongPanelScene(String str, int i, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        str3 = (i2 & 2) != 0 ? "" : str3;
        this.value = str2;
        this.eventType = str3;
    }
}
