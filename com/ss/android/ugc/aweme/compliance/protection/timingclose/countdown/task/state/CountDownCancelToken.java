package com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class CountDownCancelToken {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CountDownCancelToken[] $VALUES;
    public static final CountDownCancelToken COUNT_DOWN_END;
    public static final CountDownCancelToken DEBUG_CANCEL;
    public static final CountDownCancelToken ELDER_MODE_STATE_CHANGED;
    public static final CountDownCancelToken GUEST_MODE_STATE_CHANGED;
    public static final CountDownCancelToken HAS_NEW_AVOID_COUNT_DOWN_TASK;
    public static final CountDownCancelToken HAS_NEW_COUNT_DOWN_TASK;
    public static final CountDownCancelToken HAS_NEW_POLLING_COUNT_DOWN_TASK;
    public static final CountDownCancelToken OVER_BACKGROUND_DURATION_LIMIT;
    public static final CountDownCancelToken TEEN_MODE_STATE_CHANGED;
    public static final CountDownCancelToken USER_CANCEL;
    public static final CountDownCancelToken USER_CHANGED;
    public final String reason;

    public static EnumEntries<CountDownCancelToken> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static CountDownCancelToken[] values() {
        return (CountDownCancelToken[]) $VALUES.clone();
    }

    static {
        CountDownCancelToken countDownCancelToken = new CountDownCancelToken("HAS_NEW_COUNT_DOWN_TASK", 0, "有新的倒计时任务需要执行");
        HAS_NEW_COUNT_DOWN_TASK = countDownCancelToken;
        CountDownCancelToken countDownCancelToken2 = new CountDownCancelToken("HAS_NEW_AVOID_COUNT_DOWN_TASK", 1, "有新的避让倒计时任务需要执行");
        HAS_NEW_AVOID_COUNT_DOWN_TASK = countDownCancelToken2;
        CountDownCancelToken countDownCancelToken3 = new CountDownCancelToken("HAS_NEW_POLLING_COUNT_DOWN_TASK", 2, "有新的轮询倒计时任务需要执行");
        HAS_NEW_POLLING_COUNT_DOWN_TASK = countDownCancelToken3;
        CountDownCancelToken countDownCancelToken4 = new CountDownCancelToken("COUNT_DOWN_END", 3, "倒计时任务正常结束");
        COUNT_DOWN_END = countDownCancelToken4;
        CountDownCancelToken countDownCancelToken5 = new CountDownCancelToken("OVER_BACKGROUND_DURATION_LIMIT", 4, "退后台时间超过限制");
        OVER_BACKGROUND_DURATION_LIMIT = countDownCancelToken5;
        CountDownCancelToken countDownCancelToken6 = new CountDownCancelToken("USER_CANCEL", 5, "用户主动关闭倒计时任务");
        USER_CANCEL = countDownCancelToken6;
        CountDownCancelToken countDownCancelToken7 = new CountDownCancelToken("USER_CHANGED", 6, "登录用户发生改变");
        USER_CHANGED = countDownCancelToken7;
        CountDownCancelToken countDownCancelToken8 = new CountDownCancelToken("TEEN_MODE_STATE_CHANGED", 7, "青模状态发生改变");
        TEEN_MODE_STATE_CHANGED = countDownCancelToken8;
        CountDownCancelToken countDownCancelToken9 = new CountDownCancelToken("GUEST_MODE_STATE_CHANGED", 8, "基本模式状态发生改变");
        GUEST_MODE_STATE_CHANGED = countDownCancelToken9;
        CountDownCancelToken countDownCancelToken10 = new CountDownCancelToken("ELDER_MODE_STATE_CHANGED", 9, "长辈模式状态发生改变");
        ELDER_MODE_STATE_CHANGED = countDownCancelToken10;
        CountDownCancelToken countDownCancelToken11 = new CountDownCancelToken("DEBUG_CANCEL", 10, "在测试面板手动取消");
        DEBUG_CANCEL = countDownCancelToken11;
        CountDownCancelToken[] countDownCancelTokenArr = {countDownCancelToken, countDownCancelToken2, countDownCancelToken3, countDownCancelToken4, countDownCancelToken5, countDownCancelToken6, countDownCancelToken7, countDownCancelToken8, countDownCancelToken9, countDownCancelToken10, countDownCancelToken11};
        $VALUES = countDownCancelTokenArr;
        $ENTRIES = EnumEntriesKt.enumEntries(countDownCancelTokenArr);
    }

    public static CountDownCancelToken valueOf(String str) {
        return (CountDownCancelToken) Enum.valueOf(CountDownCancelToken.class, str);
    }

    public CountDownCancelToken(String str, int i, String str2) {
        this.reason = str2;
    }
}
