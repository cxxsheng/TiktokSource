package com.ss.android.ugc.aweme.c2page.common.model;

import X.InterfaceC2201071AyU;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedDislikeParam {
    public final Aweme LIZ;
    public final InterfaceC2201071AyU LIZIZ;
    public final int LIZJ;
    public final ConcurrentHashMap<String, String> LIZLLL;
    public boolean LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DislikeType implements InterfaceC2201071AyU {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DislikeType[] $VALUES;
        public static final DislikeType DISLIKE_AUTHOR;
        public static final DislikeType DISLIKE_ITEM;
        public static final DislikeType INNER_DISLIKE;
        public final String key;
        public final String label;
        public final int value;

        public DislikeType() {
            throw null;
        }

        public static EnumEntries<DislikeType> getEntries() {
            return $ENTRIES;
        }

        @Override // X.InterfaceC2201071AyU
        public String getKey() {
            return this.key;
        }

        @Override // X.InterfaceC2201071AyU
        public String getLabel() {
            return this.label;
        }

        @Override // X.InterfaceC2201071AyU
        public int getValue() {
            return this.value;
        }

        public static DislikeType[] values() {
            return (DislikeType[]) $VALUES.clone();
        }

        static {
            DislikeType dislikeType = new DislikeType("DISLIKE_ITEM", 0, null, 0, "item", 1, null);
            DISLIKE_ITEM = dislikeType;
            DislikeType dislikeType2 = new DislikeType("DISLIKE_AUTHOR", 1, null, 2, "author", 1, null);
            DISLIKE_AUTHOR = dislikeType2;
            DislikeType dislikeType3 = new DislikeType("INNER_DISLIKE", 2, null, 9, "dislike", 1, null);
            INNER_DISLIKE = dislikeType3;
            DislikeType[] dislikeTypeArr = {dislikeType, dislikeType2, dislikeType3};
            $VALUES = dislikeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dislikeTypeArr);
        }

        public static DislikeType valueOf(String str) {
            return (DislikeType) Enum.valueOf(DislikeType.class, str);
        }

        public DislikeType(String str, int i, String str2, int i2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            str2 = (i3 & 1) != 0 ? "button_type" : str2;
            str3 = (i3 & 4) != 0 ? "" : str3;
            this.key = str2;
            this.value = i2;
            this.label = str3;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FeedbackType implements InterfaceC2201071AyU {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FeedbackType[] $VALUES;
        public static final FeedbackType AD;
        public static final FeedbackType SEX;
        public static final FeedbackType SIMILAR;
        public static final FeedbackType UNCOMFORTABLE;
        public final String key;
        public final String label;
        public final int value;

        public FeedbackType() {
            throw null;
        }

        public static EnumEntries<FeedbackType> getEntries() {
            return $ENTRIES;
        }

        @Override // X.InterfaceC2201071AyU
        public String getKey() {
            return this.key;
        }

        @Override // X.InterfaceC2201071AyU
        public String getLabel() {
            return this.label;
        }

        @Override // X.InterfaceC2201071AyU
        public int getValue() {
            return this.value;
        }

        public static FeedbackType[] values() {
            return (FeedbackType[]) $VALUES.clone();
        }

        static {
            FeedbackType feedbackType = new FeedbackType("AD", 0, null, 1, "advertising", 1, null);
            AD = feedbackType;
            FeedbackType feedbackType2 = new FeedbackType("SIMILAR", 1, null, 2, "similar", 1, null);
            SIMILAR = feedbackType2;
            FeedbackType feedbackType3 = new FeedbackType("SEX", 2, null, 3, "sex", 1, null);
            SEX = feedbackType3;
            FeedbackType feedbackType4 = new FeedbackType("UNCOMFORTABLE", 3, null, 4, "discomfort", 1, null);
            UNCOMFORTABLE = feedbackType4;
            FeedbackType[] feedbackTypeArr = {feedbackType, feedbackType2, feedbackType3, feedbackType4};
            $VALUES = feedbackTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(feedbackTypeArr);
        }

        public static FeedbackType valueOf(String str) {
            return (FeedbackType) Enum.valueOf(FeedbackType.class, str);
        }

        public FeedbackType(String str, int i, String str2, int i2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this.key = (i3 & 1) != 0 ? "feedback_type" : str2;
            this.value = i2;
            this.label = str3;
        }
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            this.LIZLLL.put(key, obj.toString());
        }
    }

    public FeedDislikeParam(Aweme aweme, InterfaceC2201071AyU type, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = aweme;
        this.LIZIZ = type;
        this.LIZJ = i;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "";
        LIZ(1, "homepage_square");
        LIZ(aweme.getAid(), "aweme_id");
        LIZ(aweme.getAuthorUid(), "author_id");
        LIZ(Integer.valueOf(type.getValue()), type.getKey());
    }
}
