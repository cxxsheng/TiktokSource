package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import X.C2282071EDy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class MusicChartResult<T> {
    public final ResultMsg LIZ;
    public final T LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ResultMsg {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ResultMsg[] $VALUES;
        public static final ResultMsg CACHE_IS_REMOVING;
        public static final ResultMsg CLIENT_EXCEPTION;
        public static final C2282071EDy Companion;
        public static final ResultMsg INVALID_ARG;
        public static final ResultMsg NETWORK_FAILED;
        public static final ResultMsg NO_SESSION_ID;
        public static final ResultMsg OPEN_DETAIL_ERROR;
        public static final ResultMsg SUCCESS;
        public static final ResultMsg SUCCESS_NO_CACHE;
        public static final ResultMsg SUCCESS_WITHOUT_VIDEOCUT;
        public final int code;
        public String msg;

        public static EnumEntries<ResultMsg> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getMsg() {
            return this.msg;
        }

        public static ResultMsg[] values() {
            return (ResultMsg[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v15, types: [X.1EDy] */
        static {
            ResultMsg resultMsg = new ResultMsg("SUCCESS_WITHOUT_VIDEOCUT", 0, 2, "videocut information error");
            SUCCESS_WITHOUT_VIDEOCUT = resultMsg;
            ResultMsg resultMsg2 = new ResultMsg("SUCCESS_NO_CACHE", 1, 1, "cache not found");
            SUCCESS_NO_CACHE = resultMsg2;
            ResultMsg resultMsg3 = new ResultMsg("SUCCESS", 2, 1, "success");
            SUCCESS = resultMsg3;
            ResultMsg resultMsg4 = new ResultMsg("CACHE_IS_REMOVING", 3, 0, "specific cache is removing!");
            CACHE_IS_REMOVING = resultMsg4;
            ResultMsg resultMsg5 = new ResultMsg("NETWORK_FAILED", 4, -3, "exception occurs while requesting");
            NETWORK_FAILED = resultMsg5;
            ResultMsg resultMsg6 = new ResultMsg("CLIENT_EXCEPTION", 5, -4, "client exception occurs");
            CLIENT_EXCEPTION = resultMsg6;
            ResultMsg resultMsg7 = new ResultMsg("OPEN_DETAIL_ERROR", 6, -4, "client exception: essential data loss");
            OPEN_DETAIL_ERROR = resultMsg7;
            ResultMsg resultMsg8 = new ResultMsg("INVALID_ARG", 7, 0, "invalid jsb arguments");
            INVALID_ARG = resultMsg8;
            ResultMsg resultMsg9 = new ResultMsg("NO_SESSION_ID", 8, 0, "session id not found");
            NO_SESSION_ID = resultMsg9;
            ResultMsg[] resultMsgArr = {resultMsg, resultMsg2, resultMsg3, resultMsg4, resultMsg5, resultMsg6, resultMsg7, resultMsg8, resultMsg9};
            $VALUES = resultMsgArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resultMsgArr);
            Companion = new Object() { // from class: X.1EDy
            };
        }

        public final void setMsg(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.msg = str;
        }

        public static ResultMsg valueOf(String str) {
            return (ResultMsg) Enum.valueOf(ResultMsg.class, str);
        }

        public ResultMsg(String str, int i, int i2, String str2) {
            this.code = i2;
            this.msg = str2;
        }
    }

    public final boolean LIZ() {
        if (this.LIZ.getCode() >= 1) {
            return true;
        }
        return false;
    }

    public MusicChartResult(ResultMsg result, T t2) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = result;
        this.LIZIZ = t2;
    }
}
