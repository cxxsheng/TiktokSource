package com.ss.android.ugc.aweme.servicimpl.aicreation.model;

import X.C419570GQm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.port.in.common.model.AiCreationMainPartEnum;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InspirationRecommendRequest {
    public final Part LIZ;
    public final Gender LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InspirationRecommendRequest)) {
            return false;
        }
        InspirationRecommendRequest inspirationRecommendRequest = (InspirationRecommendRequest) obj;
        return this.LIZ == inspirationRecommendRequest.LIZ && this.LIZIZ == inspirationRecommendRequest.LIZIZ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Gender gender = this.LIZIZ;
        return iHashCode + (gender == null ? 0 : gender.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InspirationRecommendRequest(part=");
        sb.append(this.LIZ);
        sb.append(", gender=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Gender {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Gender[] $VALUES;
        public static final C419570GQm Companion;
        public static final Gender FEMALE;
        public static final Gender MALE;
        public final String value;

        public static EnumEntries<Gender> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Gender[] values() {
            return (Gender[]) $VALUES.clone();
        }

        static {
            Gender gender = new Gender("MALE", 0, "male");
            MALE = gender;
            Gender gender2 = new Gender("FEMALE", 1, "female");
            FEMALE = gender2;
            Gender[] genderArr = {gender, gender2};
            $VALUES = genderArr;
            $ENTRIES = EnumEntriesKt.enumEntries(genderArr);
            Companion = new C419570GQm();
        }

        public static Gender valueOf(String str) {
            return (Gender) Enum.valueOf(Gender.class, str);
        }

        public Gender(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Part {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Part[] $VALUES;
        public static final Part ALL;
        public static final Part IMAGE;
        public static final Part PORTRAIT;
        public final List<AiCreationMainPartEnum> value;

        public static EnumEntries<Part> getEntries() {
            return $ENTRIES;
        }

        public final List<AiCreationMainPartEnum> getValue() {
            return this.value;
        }

        public static Part[] values() {
            return (Part[]) $VALUES.clone();
        }

        static {
            AiCreationMainPartEnum aiCreationMainPartEnum = AiCreationMainPartEnum.AiCreationMainPartEnumImage;
            AiCreationMainPartEnum aiCreationMainPartEnum2 = AiCreationMainPartEnum.AiCreationMainPartEnumPortrait;
            Part part = new Part("ALL", 0, CollectionsKt__CollectionsKt.listOf((Object[]) new AiCreationMainPartEnum[]{aiCreationMainPartEnum, aiCreationMainPartEnum2}));
            ALL = part;
            Part part2 = new Part("PORTRAIT", 1, CollectionsKt__CollectionsJVMKt.listOf(aiCreationMainPartEnum2));
            PORTRAIT = part2;
            Part part3 = new Part("IMAGE", 2, CollectionsKt__CollectionsJVMKt.listOf(aiCreationMainPartEnum));
            IMAGE = part3;
            Part[] partArr = {part, part2, part3};
            $VALUES = partArr;
            $ENTRIES = EnumEntriesKt.enumEntries(partArr);
        }

        public static Part valueOf(String str) {
            return (Part) Enum.valueOf(Part.class, str);
        }

        public Part(String str, int i, List list) {
            this.value = list;
        }
    }

    public InspirationRecommendRequest(Part part, Gender gender) {
        Intrinsics.checkNotNullParameter(part, "part");
        this.LIZ = part;
        this.LIZIZ = gender;
    }
}
