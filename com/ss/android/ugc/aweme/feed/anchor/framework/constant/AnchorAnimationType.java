package com.ss.android.ugc.aweme.feed.anchor.framework.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class AnchorAnimationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorAnimationType[] $VALUES;
    public static final AnchorAnimationType Default;
    public static final AnchorAnimationType Double;
    public static final AnchorAnimationType ManualControl;
    public static final AnchorAnimationType VideoCompleteObserverControl;
    public static final AnchorAnimationType VideoProgressObserverControl;
    public final int value;

    public static EnumEntries<AnchorAnimationType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnchorAnimationType[] values() {
        return (AnchorAnimationType[]) $VALUES.clone();
    }

    static {
        AnchorAnimationType anchorAnimationType = new AnchorAnimationType("Default", 0, 0);
        Default = anchorAnimationType;
        AnchorAnimationType anchorAnimationType2 = new AnchorAnimationType("Double", 1, 1);
        Double = anchorAnimationType2;
        AnchorAnimationType anchorAnimationType3 = new AnchorAnimationType("ManualControl", 2, 100);
        ManualControl = anchorAnimationType3;
        AnchorAnimationType anchorAnimationType4 = new AnchorAnimationType("VideoCompleteObserverControl", 3, 101);
        VideoCompleteObserverControl = anchorAnimationType4;
        AnchorAnimationType anchorAnimationType5 = new AnchorAnimationType("VideoProgressObserverControl", 4, 102);
        VideoProgressObserverControl = anchorAnimationType5;
        AnchorAnimationType[] anchorAnimationTypeArr = {anchorAnimationType, anchorAnimationType2, anchorAnimationType3, anchorAnimationType4, anchorAnimationType5};
        $VALUES = anchorAnimationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorAnimationTypeArr);
    }

    public static AnchorAnimationType valueOf(String str) {
        return (AnchorAnimationType) Enum.valueOf(AnchorAnimationType.class, str);
    }

    public AnchorAnimationType(String str, int i, int i2) {
        this.value = i2;
    }
}
