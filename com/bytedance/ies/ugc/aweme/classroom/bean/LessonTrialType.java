package com.bytedance.ies.ugc.aweme.classroom.bean;

import X.C843940Wwv;
import X.C843950Www;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class LessonTrialType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LessonTrialType[] $VALUES;
    public static final C843950Www Companion;
    public static final LessonTrialType Disable;
    public static final LessonTrialType Trial10Min;
    public static final LessonTrialType Trial15Min;
    public static final LessonTrialType Trial5Min;
    public static final LessonTrialType TrialWholeLesson;
    public static final LessonTrialType Unknown;
    public final int type;

    public static EnumEntries<LessonTrialType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LessonTrialType[] values() {
        return (LessonTrialType[]) $VALUES.clone();
    }

    public final boolean allowTrial() {
        if (this != Disable && this != Unknown) {
            return true;
        }
        return false;
    }

    public final boolean disallowTrial() {
        if (this != Disable && this != Unknown) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Www] */
    static {
        LessonTrialType lessonTrialType = new LessonTrialType("Unknown", 0, 0);
        Unknown = lessonTrialType;
        LessonTrialType lessonTrialType2 = new LessonTrialType("Disable", 1, 1);
        Disable = lessonTrialType2;
        LessonTrialType lessonTrialType3 = new LessonTrialType("TrialWholeLesson", 2, 2);
        TrialWholeLesson = lessonTrialType3;
        LessonTrialType lessonTrialType4 = new LessonTrialType("Trial5Min", 3, 3);
        Trial5Min = lessonTrialType4;
        LessonTrialType lessonTrialType5 = new LessonTrialType("Trial10Min", 4, 4);
        Trial10Min = lessonTrialType5;
        LessonTrialType lessonTrialType6 = new LessonTrialType("Trial15Min", 5, 5);
        Trial15Min = lessonTrialType6;
        LessonTrialType[] lessonTrialTypeArr = {lessonTrialType, lessonTrialType2, lessonTrialType3, lessonTrialType4, lessonTrialType5, lessonTrialType6};
        $VALUES = lessonTrialTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lessonTrialTypeArr);
        Companion = new Object() { // from class: X.0Www
        };
    }

    public static LessonTrialType valueOf(String str) {
        return (LessonTrialType) Enum.valueOf(LessonTrialType.class, str);
    }

    public final long trialDuration(long j) {
        long j2;
        switch (C843940Wwv.LIZ[ordinal()]) {
            case -1:
            case 1:
            case 2:
                j2 = 0;
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 3:
                j2 = j;
                break;
            case 4:
                j2 = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                break;
            case 5:
                j2 = 600000;
                break;
            case 6:
                j2 = 900000;
                break;
        }
        return RangesKt___RangesKt.coerceAtMost(j2, j);
    }

    public final String toTextString(Long l) {
        switch (C843940Wwv.LIZ[ordinal()]) {
            case 1:
            case 2:
                return "";
            case 3:
                return "可试看整节";
            case 4:
                if (l == null || l.longValue() < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                    return "可试看整节";
                }
                return "可试看5分钟";
            case 5:
                if (l == null || l.longValue() < 600000) {
                    return "可试看整节";
                }
                return "可试看10分钟";
            case 6:
                if (l == null || l.longValue() < 900000) {
                    return "可试看整节";
                }
                return "可试看15分钟";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public LessonTrialType(String str, int i, int i2) {
        this.type = i2;
    }
}
