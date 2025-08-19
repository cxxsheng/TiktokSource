package com.bytedance.ies.ugc.aweme.hangout.feed.api;

import X.InterfaceC2181351AIo;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedDislikeParam {
    public final FeedScene LIZ;
    public final Aweme LIZIZ;
    public final InterfaceC2181351AIo LIZJ;
    public final HashMap<String, String> LIZLLL;
    public String LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DislikeType implements InterfaceC2181351AIo {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DislikeType[] $VALUES;
        public static final DislikeType DISLIKE_AUTHOR;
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

        @Override // X.InterfaceC2181351AIo
        public String getKey() {
            return this.key;
        }

        @Override // X.InterfaceC2181351AIo
        public String getLabel() {
            return this.label;
        }

        @Override // X.InterfaceC2181351AIo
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
            DislikeType[] dislikeTypeArr = {dislikeType, dislikeType2};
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
    public static final class FeedbackType implements InterfaceC2181351AIo {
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

        @Override // X.InterfaceC2181351AIo
        public String getKey() {
            return this.key;
        }

        @Override // X.InterfaceC2181351AIo
        public String getLabel() {
            return this.label;
        }

        @Override // X.InterfaceC2181351AIo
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

    public FeedDislikeParam(FeedScene scene, Aweme aweme, InterfaceC2181351AIo type) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = scene;
        this.LIZIZ = aweme;
        this.LIZJ = type;
        HashMap<String, String> map = new HashMap<>();
        this.LIZLLL = map;
        this.LJ = "";
        Integer num = 1;
        if (num != null) {
            map.put("req_from", num.toString());
        }
        String aid = aweme.getAid();
        if (aid != null) {
            aid.toString();
            map.put("aweme_id", aid);
        }
        String authorUid = aweme.getAuthorUid();
        if (authorUid != null) {
            authorUid.toString();
            map.put("author_id", authorUid);
        }
        String key = type.getKey();
        Integer numValueOf = Integer.valueOf(type.getValue());
        if (numValueOf != null) {
            map.put(key, numValueOf.toString());
        }
    }
}
