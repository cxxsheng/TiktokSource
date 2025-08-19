package com.bytedance.android.window.shop.eventcard.windowability;

import X.C0NPE;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowAnchorAbility {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final int LIZIZ;
    public final AnchorPosition LIZJ;
    public final List<C0NPE> LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnchorPosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnchorPosition[] $VALUES;

        @SerializedName("above")
        public static final AnchorPosition ABOVE;

        @SerializedName("after")
        public static final AnchorPosition AFTER;

        @SerializedName("before")
        public static final AnchorPosition BEFORE;

        @SerializedName("below")
        public static final AnchorPosition BELOW;

        public static EnumEntries<AnchorPosition> getEntries() {
            return $ENTRIES;
        }

        public static AnchorPosition[] values() {
            return (AnchorPosition[]) $VALUES.clone();
        }

        static {
            AnchorPosition anchorPosition = new AnchorPosition("BEFORE", 0);
            BEFORE = anchorPosition;
            AnchorPosition anchorPosition2 = new AnchorPosition("AFTER", 1);
            AFTER = anchorPosition2;
            AnchorPosition anchorPosition3 = new AnchorPosition("ABOVE", 2);
            ABOVE = anchorPosition3;
            AnchorPosition anchorPosition4 = new AnchorPosition("BELOW", 3);
            BELOW = anchorPosition4;
            AnchorPosition[] anchorPositionArr = {anchorPosition, anchorPosition2, anchorPosition3, anchorPosition4};
            $VALUES = anchorPositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(anchorPositionArr);
        }

        public static AnchorPosition valueOf(String str) {
            return (AnchorPosition) Enum.valueOf(AnchorPosition.class, str);
        }

        public AnchorPosition(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WindowAnchorAbility(String anchorTarget, int i, AnchorPosition anchorPosition, List<? extends C0NPE> cardList) {
        Intrinsics.checkNotNullParameter(anchorTarget, "anchorTarget");
        Intrinsics.checkNotNullParameter(anchorPosition, "anchorPosition");
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        this.LIZ = anchorTarget;
        this.LIZIZ = i;
        this.LIZJ = anchorPosition;
        this.LIZLLL = cardList;
    }
}
