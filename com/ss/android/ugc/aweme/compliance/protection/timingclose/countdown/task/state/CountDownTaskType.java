package com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class CountDownTaskType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CountDownTaskType[] $VALUES;
    public static final CountDownTaskType AVOID;
    public static final CountDownTaskType COUNTDOWN;
    public static final CountDownTaskType POLLING;
    public final String tag;

    public static EnumEntries<CountDownTaskType> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static CountDownTaskType[] values() {
        return (CountDownTaskType[]) $VALUES.clone();
    }

    static {
        CountDownTaskType countDownTaskType = new CountDownTaskType("COUNTDOWN", 0, "正常倒计时");
        COUNTDOWN = countDownTaskType;
        CountDownTaskType countDownTaskType2 = new CountDownTaskType("AVOID", 1, "避让任务倒计时");
        AVOID = countDownTaskType2;
        CountDownTaskType countDownTaskType3 = new CountDownTaskType("POLLING", 2, "轮询任务倒计时");
        POLLING = countDownTaskType3;
        CountDownTaskType[] countDownTaskTypeArr = {countDownTaskType, countDownTaskType2, countDownTaskType3};
        $VALUES = countDownTaskTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(countDownTaskTypeArr);
    }

    public static CountDownTaskType valueOf(String str) {
        return (CountDownTaskType) Enum.valueOf(CountDownTaskType.class, str);
    }

    public CountDownTaskType(String str, int i, String str2) {
        this.tag = str2;
    }
}
