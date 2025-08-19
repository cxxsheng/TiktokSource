package com.ss.android.ugc.aweme.privacy.snapshot;

import X.AbstractC21692319oE;
import X.C21692519oG;
import com.ss.android.ugc.aweme.privacy.snapshot.SnapshotAction;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes41.dex */
public final class SnapshotAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SnapshotAction[] $VALUES;
    public static final SnapshotAction LONG_PRESS_PANEL;
    public static final SnapshotAction PAGE_SELECT;
    public static final SnapshotAction PERMISSION_BAR;
    public static final SnapshotAction PERMISSION_CHANGE;
    public static final SnapshotAction PERMISSION_DIALOG;
    public static final SnapshotAction REAL_PLAY;
    public static final SnapshotAction REPLAY;
    public static final SnapshotAction SHARE_PANEL;
    public static final SnapshotAction STORY_PAGE_SELECT;
    public final int level;
    public final AbstractC21692319oE scene;

    public static final /* synthetic */ SnapshotAction[] $values() {
        return new SnapshotAction[]{PAGE_SELECT, STORY_PAGE_SELECT, REPLAY, REAL_PLAY, LONG_PRESS_PANEL, SHARE_PANEL, PERMISSION_BAR, PERMISSION_DIALOG, PERMISSION_CHANGE};
    }

    public static EnumEntries<SnapshotAction> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public final AbstractC21692319oE getScene() {
        return this.scene;
    }

    public static SnapshotAction[] values() {
        return (SnapshotAction[]) $VALUES.clone();
    }

    static {
        C21692519oG c21692519oG = new AbstractC21692319oE() { // from class: X.19oG
            public static final String LIZIZ = "Aweme 一致性";

            @Override // X.AbstractC21692319oE
            public final String LIZ() {
                return LIZIZ;
            }

            @Override // X.AbstractC21692319oE
            public final C21692219oD LIZIZ() {
                return new C21692219oD(this, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(SnapshotAction.PAGE_SELECT.getLevel()), Integer.valueOf(SnapshotAction.STORY_PAGE_SELECT.getLevel()), Integer.valueOf(SnapshotAction.REPLAY.getLevel()), Integer.valueOf(SnapshotAction.REAL_PLAY.getLevel())}), CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(SnapshotAction.PERMISSION_CHANGE.getLevel())));
            }
        };
        PAGE_SELECT = new SnapshotAction("PAGE_SELECT", 0, 101, c21692519oG);
        STORY_PAGE_SELECT = new SnapshotAction("STORY_PAGE_SELECT", 1, 102, c21692519oG);
        REPLAY = new SnapshotAction("REPLAY", 2, 103, c21692519oG);
        REAL_PLAY = new SnapshotAction("REAL_PLAY", 3, 105, c21692519oG);
        LONG_PRESS_PANEL = new SnapshotAction("LONG_PRESS_PANEL", 4, 201, c21692519oG);
        SHARE_PANEL = new SnapshotAction("SHARE_PANEL", 5, 202, c21692519oG);
        PERMISSION_BAR = new SnapshotAction("PERMISSION_BAR", 6, 203, c21692519oG);
        PERMISSION_DIALOG = new SnapshotAction("PERMISSION_DIALOG", 7, 204, c21692519oG);
        PERMISSION_CHANGE = new SnapshotAction("PERMISSION_CHANGE", 8, 300, c21692519oG);
        SnapshotAction[] snapshotActionArr$values = $values();
        $VALUES = snapshotActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(snapshotActionArr$values);
    }

    public static SnapshotAction valueOf(String str) {
        return (SnapshotAction) Enum.valueOf(SnapshotAction.class, str);
    }

    public SnapshotAction(String str, int i, int i2, AbstractC21692319oE abstractC21692319oE) {
        this.level = i2;
        this.scene = abstractC21692319oE;
    }
}
