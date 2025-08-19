package com.ss.android.ugc.aweme.model.router;

import X.C0UWS;
import X.C0UWU;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RelatedAnimationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RelatedAnimationType[] $VALUES;
    public static final C0UWU Companion;

    @SerializedName("default")
    public static final RelatedAnimationType DEFAULT;

    @SerializedName("page_complex")
    public static final RelatedAnimationType PAGE_COMPLEX;

    @SerializedName("scale_in_fade_out")
    public static final RelatedAnimationType SCALE_IN_FADE_OUT;

    @SerializedName("slide_right_left")
    public static final RelatedAnimationType SLIDE_RIGHT_LEFT;
    public final Lazy animation$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 534));

    public static EnumEntries<RelatedAnimationType> getEntries() {
        return $ENTRIES;
    }

    public static RelatedAnimationType[] values() {
        return (RelatedAnimationType[]) $VALUES.clone();
    }

    public final C0UWS getAnimation() {
        return (C0UWS) this.animation$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0UWU] */
    static {
        RelatedAnimationType relatedAnimationType = new RelatedAnimationType("DEFAULT", 0);
        DEFAULT = relatedAnimationType;
        RelatedAnimationType relatedAnimationType2 = new RelatedAnimationType("SLIDE_RIGHT_LEFT", 1);
        SLIDE_RIGHT_LEFT = relatedAnimationType2;
        RelatedAnimationType relatedAnimationType3 = new RelatedAnimationType("PAGE_COMPLEX", 2);
        PAGE_COMPLEX = relatedAnimationType3;
        RelatedAnimationType relatedAnimationType4 = new RelatedAnimationType("SCALE_IN_FADE_OUT", 3);
        SCALE_IN_FADE_OUT = relatedAnimationType4;
        RelatedAnimationType[] relatedAnimationTypeArr = {relatedAnimationType, relatedAnimationType2, relatedAnimationType3, relatedAnimationType4};
        $VALUES = relatedAnimationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(relatedAnimationTypeArr);
        Companion = new Object() { // from class: X.0UWU
        };
    }

    public static RelatedAnimationType valueOf(String str) {
        return (RelatedAnimationType) Enum.valueOf(RelatedAnimationType.class, str);
    }

    public RelatedAnimationType(String str, int i) {
    }
}
