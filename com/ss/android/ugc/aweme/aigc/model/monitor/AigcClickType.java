package com.ss.android.ugc.aweme.aigc.model.monitor;

import X.C417440GIh;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AigcClickType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcClickType[] $VALUES;
    public static final List<String> AIGC_TEMPLATE_NON_BLOCK_ERROR;

    @SerializedName("ai_live_cancel_to_async")
    public static final AigcClickType AI_LIVE_CANCEL_TO_ASYNC;

    @SerializedName("apply_fail")
    public static final AigcClickType APPLY_FAIL;

    @SerializedName("back")
    public static final AigcClickType BACK;

    @SerializedName("BACK_EXIT")
    public static final AigcClickType BACK_EXIT;

    @SerializedName("back_to_async")
    public static final AigcClickType BACK_TO_ASYNC;

    @SerializedName("back_to_record")
    public static final AigcClickType BACK_TO_RECORD;

    @SerializedName("button")
    public static final AigcClickType BUTTON;

    @SerializedName("cancel")
    public static final AigcClickType CANCEL;
    public static final C417440GIh Companion;

    @SerializedName("effect_notify_exit")
    public static final AigcClickType EFFECT_NOTIFY_EXIT;

    @SerializedName("exit")
    public static final AigcClickType EXIT;

    @SerializedName("exit_to_async")
    public static final AigcClickType EXIT_TO_ASYNC;

    @SerializedName("next")
    public static final AigcClickType NEXT;

    @SerializedName("background_exit")
    public static final AigcClickType ON_BACKGROUND_EXIT;

    @SerializedName("stay_window_notice")
    public static final AigcClickType STAY_WINDOW_NOTICE;

    @SerializedName("template_aigc_argument_fail")
    public static final AigcClickType TEMPLATE_AIGC_ARGUMENT_ERROR;

    @SerializedName("template_aigc_fail")
    public static final AigcClickType TEMPLATE_AIGC_ERROR;

    @SerializedName("value")
    public final String value;

    public static EnumEntries<AigcClickType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AigcClickType[] values() {
        return (AigcClickType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [X.0GIh] */
    static {
        AigcClickType aigcClickType = new AigcClickType("EXIT", 0, "exit");
        EXIT = aigcClickType;
        AigcClickType aigcClickType2 = new AigcClickType("EXIT_TO_ASYNC", 1, "exit_to_async");
        EXIT_TO_ASYNC = aigcClickType2;
        AigcClickType aigcClickType3 = new AigcClickType("NEXT", 2, "next");
        NEXT = aigcClickType3;
        AigcClickType aigcClickType4 = new AigcClickType("BUTTON", 3, "button");
        BUTTON = aigcClickType4;
        AigcClickType aigcClickType5 = new AigcClickType("BACK", 4, "back");
        BACK = aigcClickType5;
        AigcClickType aigcClickType6 = new AigcClickType("CANCEL", 5, "cancel");
        CANCEL = aigcClickType6;
        AigcClickType aigcClickType7 = new AigcClickType("APPLY_FAIL", 6, "apply_fail");
        APPLY_FAIL = aigcClickType7;
        AigcClickType aigcClickType8 = new AigcClickType("TEMPLATE_AIGC_ERROR", 7, "template_aigc_fail");
        TEMPLATE_AIGC_ERROR = aigcClickType8;
        AigcClickType aigcClickType9 = new AigcClickType("TEMPLATE_AIGC_ARGUMENT_ERROR", 8, "template_aigc_argument_fail");
        TEMPLATE_AIGC_ARGUMENT_ERROR = aigcClickType9;
        AigcClickType aigcClickType10 = new AigcClickType("STAY_WINDOW_NOTICE", 9, "stay_window_notice");
        STAY_WINDOW_NOTICE = aigcClickType10;
        AigcClickType aigcClickType11 = new AigcClickType("BACK_TO_ASYNC", 10, "back_to_async");
        BACK_TO_ASYNC = aigcClickType11;
        AigcClickType aigcClickType12 = new AigcClickType("BACK_EXIT", 11, "BACK_EXIT");
        BACK_EXIT = aigcClickType12;
        AigcClickType aigcClickType13 = new AigcClickType("ON_BACKGROUND_EXIT", 12, "background_exit");
        ON_BACKGROUND_EXIT = aigcClickType13;
        AigcClickType aigcClickType14 = new AigcClickType("BACK_TO_RECORD", 13, "back_to_record");
        BACK_TO_RECORD = aigcClickType14;
        AigcClickType aigcClickType15 = new AigcClickType("EFFECT_NOTIFY_EXIT", 14, "effect_notify_exit");
        EFFECT_NOTIFY_EXIT = aigcClickType15;
        AigcClickType aigcClickType16 = new AigcClickType("AI_LIVE_CANCEL_TO_ASYNC", 15, "ai_live_cancel_to_async");
        AI_LIVE_CANCEL_TO_ASYNC = aigcClickType16;
        AigcClickType[] aigcClickTypeArr = {aigcClickType, aigcClickType2, aigcClickType3, aigcClickType4, aigcClickType5, aigcClickType6, aigcClickType7, aigcClickType8, aigcClickType9, aigcClickType10, aigcClickType11, aigcClickType12, aigcClickType13, aigcClickType14, aigcClickType15, aigcClickType16};
        $VALUES = aigcClickTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcClickTypeArr);
        Companion = new Object() { // from class: X.0GIh
        };
        AIGC_TEMPLATE_NON_BLOCK_ERROR = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{aigcClickType7.value, aigcClickType8.value, aigcClickType9.value});
    }

    public static AigcClickType valueOf(String str) {
        return (AigcClickType) Enum.valueOf(AigcClickType.class, str);
    }

    public AigcClickType(String str, int i, String str2) {
        this.value = str2;
    }
}
