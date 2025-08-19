package com.ss.android.ugc.aweme.ml.video.channel.dislike.model;

import X.C1ANM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedDislikeParam {
    public final Aweme LIZ;
    public final C1ANM LIZIZ;
    public final ConcurrentHashMap<String, String> LIZJ;
    public String LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DislikeType implements C1ANM {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DislikeType[] $VALUES;
        public static final DislikeType DISLIKE_AUTHOR;
        public static final DislikeType DISLIKE_CATEGORY;
        public static final DislikeType DISLIKE_ITEM;
        public final String key;
        public final String label;
        public final int value;

        public DislikeType() {
            throw null;
        }

        public static EnumEntries<DislikeType> getEntries() {
            return $ENTRIES;
        }

        @Override // X.C1ANM
        public String getKey() {
            return this.key;
        }

        @Override // X.C1ANM
        public String getLabel() {
            return this.label;
        }

        @Override // X.C1ANM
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
            DislikeType dislikeType3 = new DislikeType("DISLIKE_CATEGORY", 2, null, 3, "category", 1, null);
            DISLIKE_CATEGORY = dislikeType3;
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
    public static final class FeedbackType implements C1ANM {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FeedbackType[] $VALUES;
        public static final FeedbackType AD;
        public static final FeedbackType HAS_WATCHED;
        public static final FeedbackType LOW_QUALITY;
        public static final FeedbackType SEX;
        public static final FeedbackType SIMILAR;
        public static final FeedbackType VIOLENCE;
        public final String key;
        public final String label;
        public final int value;

        public FeedbackType() {
            throw null;
        }

        public static EnumEntries<FeedbackType> getEntries() {
            return $ENTRIES;
        }

        @Override // X.C1ANM
        public String getKey() {
            return this.key;
        }

        @Override // X.C1ANM
        public String getLabel() {
            return this.label;
        }

        @Override // X.C1ANM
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
            FeedbackType feedbackType3 = new FeedbackType("HAS_WATCHED", 2, null, 3, "has_watched", 1, null);
            HAS_WATCHED = feedbackType3;
            FeedbackType feedbackType4 = new FeedbackType("SEX", 3, null, 4, "sex", 1, null);
            SEX = feedbackType4;
            FeedbackType feedbackType5 = new FeedbackType("VIOLENCE", 4, null, 5, "violence", 1, null);
            VIOLENCE = feedbackType5;
            FeedbackType feedbackType6 = new FeedbackType("LOW_QUALITY", 5, null, 6, "lowqua", 1, null);
            LOW_QUALITY = feedbackType6;
            FeedbackType[] feedbackTypeArr = {feedbackType, feedbackType2, feedbackType3, feedbackType4, feedbackType5, feedbackType6};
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
            this.LIZJ.put(key, obj.toString());
        }
    }

    public FeedDislikeParam(Aweme aweme, C1ANM type) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = aweme;
        this.LIZIZ = type;
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = "";
        LIZ(1, "homepage_mediumvideo");
        LIZ(aweme.getAid(), "aweme_id");
        LIZ(aweme.getAuthorUid(), "author_id");
        LIZ(Integer.valueOf(type.getValue()), type.getKey());
    }
}
