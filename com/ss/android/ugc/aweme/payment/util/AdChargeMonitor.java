package com.ss.android.ugc.aweme.payment.util;

import X.C1693090u3E;
import X.C16EO;
import X.C1972707hK;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class AdChargeMonitor {
    public static final AdChargeMonitor LIZ = new AdChargeMonitor();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class ErrorCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ErrorCode[] $VALUES;
        public static final ErrorCode CANCEL;
        public static final ErrorCode PLUGIN_NOT_READY;
        public static final ErrorCode SDK_AD_LOAD_FAIL;
        public static final ErrorCode SDK_AD_SHOW_FAIL;
        public static final ErrorCode SUCCESS;
        public final int value;

        public static EnumEntries<ErrorCode> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) $VALUES.clone();
        }

        static {
            ErrorCode errorCode = new ErrorCode("SUCCESS", 0, 0);
            SUCCESS = errorCode;
            ErrorCode errorCode2 = new ErrorCode("CANCEL", 1, 201);
            CANCEL = errorCode2;
            ErrorCode errorCode3 = new ErrorCode("SDK_AD_LOAD_FAIL", 2, 101);
            SDK_AD_LOAD_FAIL = errorCode3;
            ErrorCode errorCode4 = new ErrorCode("SDK_AD_SHOW_FAIL", 3, 102);
            SDK_AD_SHOW_FAIL = errorCode4;
            ErrorCode errorCode5 = new ErrorCode("PLUGIN_NOT_READY", 4, 202);
            PLUGIN_NOT_READY = errorCode5;
            ErrorCode[] errorCodeArr = {errorCode, errorCode2, errorCode3, errorCode4, errorCode5};
            $VALUES = errorCodeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(errorCodeArr);
        }

        public static ErrorCode valueOf(String str) {
            return (ErrorCode) Enum.valueOf(ErrorCode.class, str);
        }

        public ErrorCode(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class SuccessType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SuccessType[] $VALUES;
        public static final SuccessType SUCCESS;
        public static final SuccessType SUCCESS_CLOSE;
        public static final SuccessType SUCCESS_COMPLETE;
        public static final SuccessType SUCCESS_SHOW;
        public final int value;

        public static EnumEntries<SuccessType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static SuccessType[] values() {
            return (SuccessType[]) $VALUES.clone();
        }

        static {
            SuccessType successType = new SuccessType("SUCCESS", 0, 1);
            SUCCESS = successType;
            SuccessType successType2 = new SuccessType("SUCCESS_SHOW", 1, 2);
            SUCCESS_SHOW = successType2;
            SuccessType successType3 = new SuccessType("SUCCESS_COMPLETE", 2, 3);
            SUCCESS_COMPLETE = successType3;
            SuccessType successType4 = new SuccessType("SUCCESS_CLOSE", 3, 4);
            SUCCESS_CLOSE = successType4;
            SuccessType[] successTypeArr = {successType, successType2, successType3, successType4};
            $VALUES = successTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(successTypeArr);
        }

        public static SuccessType valueOf(String str) {
            return (SuccessType) Enum.valueOf(SuccessType.class, str);
        }

        public SuccessType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final void LIZIZ(Aweme aweme, String eventType, String parentContentId, String from) {
        VideoUrlModel playAddr;
        String aKVar;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(parentContentId, "parentContentId");
        Intrinsics.checkNotNullParameter(from, "from");
        Video video = aweme.getVideo();
        if (video != null && (playAddr = video.getPlayAddr()) != null && (aKVar = playAddr.getaK()) != null && aKVar.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", 0);
                jSONObject.put("error_code", 0);
                jSONObject.put("parent_content_id", parentContentId);
                jSONObject.put("aweme_id", aweme.getAid());
                jSONObject.put(PushMessageHelper.ERROR_TYPE, 0);
                jSONObject.put("enter_from", eventType);
                String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme));
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                jSONObject.put("logid", strLIZIZ);
                if (C1693090u3E.LJIIL(aweme)) {
                    ApmAgent.monitorEvent("iap_turn_iaa_video_play", jSONObject, null, null);
                } else {
                    ApmAgent.monitorEvent("iaa_video_play", jSONObject, null, null);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.uti.adc1", "oadcha11su", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        LIZ(103, -2, aweme, eventType, parentContentId, from, null);
    }

    public static void LIZ(int i, int i2, Aweme aweme, String eventType, String parentContentId, String errorDesc, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(parentContentId, "parentContentId");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", 1);
            jSONObject.put("error_code", i);
            jSONObject.put("parent_content_id", parentContentId);
            jSONObject.put("aweme_id", aweme.getAid());
            jSONObject.put("error_desc", errorDesc);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, i2);
            jSONObject.put("enter_from", eventType);
            if ((str == null || str.length() <= 0) && (str = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme))) == null) {
                str = "";
            }
            jSONObject.put("logid", str);
            if (C1693090u3E.LJIIL(aweme)) {
                ApmAgent.monitorEvent("iap_turn_iaa_video_play", jSONObject, null, null);
            } else {
                ApmAgent.monitorEvent("iaa_video_play", jSONObject, null, null);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.uti.adc1", "oadcha11fai", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
