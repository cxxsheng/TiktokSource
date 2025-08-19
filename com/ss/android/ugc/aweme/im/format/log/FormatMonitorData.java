package com.ss.android.ugc.aweme.im.format.log;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class FormatMonitorData {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FormatMonitorData[] $VALUES;
    public static final FormatMonitorData ChatStateDiff;
    public static final FormatMonitorData ClearHistory;
    public static final FormatMonitorData DHFailLogoClick;
    public static final FormatMonitorData DeepSeekFirstToken;
    public static final FormatMonitorData DeepSeekLastToken;
    public static final FormatMonitorData DeleteHistory;
    public static final FormatMonitorData EnterBackground;
    public static final FormatMonitorData EnterForeground;
    public static final FormatMonitorData EnterRoom;
    public static final FormatMonitorData FailLogoAdd;
    public static final FormatMonitorData GreetDuration;
    public static final FormatMonitorData Interrupt;
    public static final FormatMonitorData LeaveRoom;
    public static final FormatMonitorData OpenFormatDuration;
    public static final FormatMonitorData OpeningChat;
    public static final FormatMonitorData PingUnnormal;
    public static final FormatMonitorData ResponseCaptionDuration;
    public static final FormatMonitorData ResponseCaptionInterval;
    public static final FormatMonitorData StreamAudio;
    public static final FormatMonitorData SwitchMode;
    public static final FormatMonitorData UserAsrDuration;
    public String description;
    public String eventName;

    public static EnumEntries<FormatMonitorData> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public static FormatMonitorData[] values() {
        return (FormatMonitorData[]) $VALUES.clone();
    }

    static {
        FormatMonitorData formatMonitorData = new FormatMonitorData("EnterRoom", 0, "formatsdk_enter_room", "请求进房接口进房");
        EnterRoom = formatMonitorData;
        FormatMonitorData formatMonitorData2 = new FormatMonitorData("LeaveRoom", 1, "formatsdk_leave_room", "请求退房接口执行退房");
        LeaveRoom = formatMonitorData2;
        FormatMonitorData formatMonitorData3 = new FormatMonitorData("Interrupt", 2, "formatsdk_interrupt", "请求打断接口");
        Interrupt = formatMonitorData3;
        FormatMonitorData formatMonitorData4 = new FormatMonitorData("EnterBackground", 3, "formatsdk_enter_background", "进入后台");
        EnterBackground = formatMonitorData4;
        FormatMonitorData formatMonitorData5 = new FormatMonitorData("EnterForeground", 4, "formatsdk_enter_foreground", "回到前台");
        EnterForeground = formatMonitorData5;
        FormatMonitorData formatMonitorData6 = new FormatMonitorData("StreamAudio", 5, "formatsdk_audio_stream", "/webcast/format/api/v1/stream_audio/接口请求");
        StreamAudio = formatMonitorData6;
        FormatMonitorData formatMonitorData7 = new FormatMonitorData("OpeningChat", 6, "formatsdk_streaming_open_chat", "/webcast/format/stream_opening_chat_for_im接口请求，开启");
        OpeningChat = formatMonitorData7;
        FormatMonitorData formatMonitorData8 = new FormatMonitorData("ClearHistory", 7, "formatsdk_clear_history", "/webcast/format/chat/clear_history接口请求，关闭");
        ClearHistory = formatMonitorData8;
        FormatMonitorData formatMonitorData9 = new FormatMonitorData("DeleteHistory", 8, "formatsdk_delete_history", "/webcast/format/chat/delete_history接口请求，关闭");
        DeleteHistory = formatMonitorData9;
        FormatMonitorData formatMonitorData10 = new FormatMonitorData("PingUnnormal", 9, "formatsdk_ping_unnormal", "/webcast/format/ping接口返回1/2时上报");
        PingUnnormal = formatMonitorData10;
        FormatMonitorData formatMonitorData11 = new FormatMonitorData("SwitchMode", 10, "formatsdk_switch_mode", "切换接口");
        SwitchMode = formatMonitorData11;
        FormatMonitorData formatMonitorData12 = new FormatMonitorData("FailLogoAdd", 11, "formatsdk_fail_logo_add", "失败标识出现");
        FailLogoAdd = formatMonitorData12;
        FormatMonitorData formatMonitorData13 = new FormatMonitorData("DHFailLogoClick", 12, "formatsdk_dh_fail_logo_click", "点击数字人回复的失败标识");
        DHFailLogoClick = formatMonitorData13;
        FormatMonitorData formatMonitorData14 = new FormatMonitorData("ChatStateDiff", 13, "formatsdk_chat_state_diff", "server聊天状态和端上不一致");
        ChatStateDiff = formatMonitorData14;
        FormatMonitorData formatMonitorData15 = new FormatMonitorData("GreetDuration", 14, "formatsdk_greet_duration", "打招呼耗时:点击-打招呼首字出现");
        GreetDuration = formatMonitorData15;
        FormatMonitorData formatMonitorData16 = new FormatMonitorData("ResponseCaptionDuration", 15, "formatsdk_response_caption_duration", "问答首字响应耗时：输入完成-首字出现");
        ResponseCaptionDuration = formatMonitorData16;
        FormatMonitorData formatMonitorData17 = new FormatMonitorData("UserAsrDuration", 16, "formatsdk_user_asr_duration", "用户说话的ASR识别耗时");
        UserAsrDuration = formatMonitorData17;
        FormatMonitorData formatMonitorData18 = new FormatMonitorData("ResponseCaptionInterval", 17, "formatsdk_response_caption_interval", "回包间隔");
        ResponseCaptionInterval = formatMonitorData18;
        FormatMonitorData formatMonitorData19 = new FormatMonitorData("DeepSeekFirstToken", 18, "format_deepthink_first_token", "深度思考首token");
        DeepSeekFirstToken = formatMonitorData19;
        FormatMonitorData formatMonitorData20 = new FormatMonitorData("DeepSeekLastToken", 19, "format_deepthink_last_token", "深度思考尾token");
        DeepSeekLastToken = formatMonitorData20;
        FormatMonitorData formatMonitorData21 = new FormatMonitorData("OpenFormatDuration", 20, "formatsdk_open_format_duration", "从点击到首帧的耗时");
        OpenFormatDuration = formatMonitorData21;
        FormatMonitorData[] formatMonitorDataArr = {formatMonitorData, formatMonitorData2, formatMonitorData3, formatMonitorData4, formatMonitorData5, formatMonitorData6, formatMonitorData7, formatMonitorData8, formatMonitorData9, formatMonitorData10, formatMonitorData11, formatMonitorData12, formatMonitorData13, formatMonitorData14, formatMonitorData15, formatMonitorData16, formatMonitorData17, formatMonitorData18, formatMonitorData19, formatMonitorData20, formatMonitorData21};
        $VALUES = formatMonitorDataArr;
        $ENTRIES = EnumEntriesKt.enumEntries(formatMonitorDataArr);
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setEventName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventName = str;
    }

    public static FormatMonitorData valueOf(String str) {
        return (FormatMonitorData) Enum.valueOf(FormatMonitorData.class, str);
    }

    public FormatMonitorData(String str, int i, String str2, String str3) {
        this.eventName = str2;
        this.description = str3;
    }
}
