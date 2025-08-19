package com.ss.android.excitingvideo.sdk;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes40.dex */
public enum RewardAdVideoNativeEvent {
    SHOW("show", null, null, 6, null),
    SHOW_OVER("show_over", null, null, 6, null),
    OTHER_SHOW("othershow", "card", null, 4, null),
    CLICK_AVATAR("click", UGCMonitor.TYPE_PHOTO, null, 4, null),
    CLICK_SOURCE("click", "source", null, 4, null),
    CLICK_TITLE("click", MiPushMessage.KEY_TITLE, null, 4, null),
    CLICK_BUTTON("click", "more_button", null, 4, null),
    CLICK_OTHER("click", "blank", null, 4, null),
    CLICK_ACTION("click", "call_button", null, 4, null),
    CLICK_CALL_ACTION("click_call", "call_button", null, 4, null),
    CLICK_COUNSEL("click", "consult_button", null, 4, null),
    CLICK_FORM("click", "reserve_button", null, 4, null),
    CLOSE("close", null, null, 6, null),
    DIALOG_CONTINUE("otherclick", "cancel", null, 4, null),
    DIALOG_CLOSE("otherclick", "confirm", null, 4, null),
    CLOSE_VOICE("mute", null, null, 6, null),
    OPEN_VOICE("vocal", null, null, 6, null),
    RECEIVE_AWARD("receive_award", null, null, 6, null);

    public final String label;
    public final String refer;
    public final String tag;

    RewardAdVideoNativeEvent() {
        throw null;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getRefer() {
        return this.refer;
    }

    public final String getTag() {
        return this.tag;
    }

    RewardAdVideoNativeEvent(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? "detail_ad" : str3;
        this.label = str;
        this.refer = str2;
        this.tag = str3;
    }
}
