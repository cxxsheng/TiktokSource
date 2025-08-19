package com.ss.android.ugc.aweme.shortvideo.widget.live;

import X.C1758600vkt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes49.dex */
public final class AnimState$ChildProperty {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnimState$ChildProperty[] $VALUES;
    public static final AnimState$ChildProperty Live;
    public static final AnimState$ChildProperty LiveRecordingV1;
    public static final AnimState$ChildProperty LiveRecordingV2;
    public static final AnimState$ChildProperty Other;
    public final C1758600vkt borderProperty;
    public final C1758600vkt circlePointsProperty;
    public final C1758600vkt filledCircleProperty;
    public final C1758600vkt innerProgressBgRing;
    public final C1758600vkt innerProgressRing;

    public AnimState$ChildProperty() {
        throw null;
    }

    public static EnumEntries<AnimState$ChildProperty> getEntries() {
        return $ENTRIES;
    }

    public final C1758600vkt getBorderProperty() {
        return this.borderProperty;
    }

    public final C1758600vkt getCirclePointsProperty() {
        return this.circlePointsProperty;
    }

    public final C1758600vkt getFilledCircleProperty() {
        return this.filledCircleProperty;
    }

    public final C1758600vkt getInnerProgressBgRing() {
        return this.innerProgressBgRing;
    }

    public final C1758600vkt getInnerProgressRing() {
        return this.innerProgressRing;
    }

    public static AnimState$ChildProperty[] values() {
        return (AnimState$ChildProperty[]) $VALUES.clone();
    }

    static {
        AnimState$ChildProperty animState$ChildProperty = new AnimState$ChildProperty("Other", 0, null, null, null, null, null, 31, null);
        Other = animState$ChildProperty;
        AnimState$ChildProperty animState$ChildProperty2 = new AnimState$ChildProperty("Live", 1, null, null, null, null, null, 31, null);
        Live = animState$ChildProperty2;
        AnimState$ChildProperty animState$ChildProperty3 = new AnimState$ChildProperty("LiveRecordingV1", 2, null, null, null, null, null, 31, null);
        LiveRecordingV1 = animState$ChildProperty3;
        AnimState$ChildProperty animState$ChildProperty4 = new AnimState$ChildProperty("LiveRecordingV2", 3, null, null, null, null, null, 31, null);
        LiveRecordingV2 = animState$ChildProperty4;
        AnimState$ChildProperty[] animState$ChildPropertyArr = {animState$ChildProperty, animState$ChildProperty2, animState$ChildProperty3, animState$ChildProperty4};
        $VALUES = animState$ChildPropertyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(animState$ChildPropertyArr);
    }

    public static AnimState$ChildProperty valueOf(String str) {
        return (AnimState$ChildProperty) Enum.valueOf(AnimState$ChildProperty.class, str);
    }

    public AnimState$ChildProperty(String str, int i, C1758600vkt c1758600vkt, C1758600vkt c1758600vkt2, C1758600vkt c1758600vkt3, C1758600vkt c1758600vkt4, C1758600vkt c1758600vkt5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        c1758600vkt = (i2 & 1) != 0 ? new C1758600vkt(0) : c1758600vkt;
        c1758600vkt2 = (i2 & 2) != 0 ? new C1758600vkt(0) : c1758600vkt2;
        c1758600vkt3 = (i2 & 4) != 0 ? new C1758600vkt(0) : c1758600vkt3;
        c1758600vkt4 = (i2 & 8) != 0 ? new C1758600vkt(0) : c1758600vkt4;
        c1758600vkt5 = (i2 & 16) != 0 ? new C1758600vkt(0) : c1758600vkt5;
        this.borderProperty = c1758600vkt;
        this.circlePointsProperty = c1758600vkt2;
        this.filledCircleProperty = c1758600vkt3;
        this.innerProgressBgRing = c1758600vkt4;
        this.innerProgressRing = c1758600vkt5;
    }
}
