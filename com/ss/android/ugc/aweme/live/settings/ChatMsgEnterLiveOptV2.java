package com.ss.android.ugc.aweme.live.settings;

import X.C959520ay3;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.ClearCacheWhenAccountChange;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;

@ClearCacheWhenAccountChange
@NoCache
@ABKey(exposure = true, preciseExperiment = true, value = "chat_msg_enter_live_opt_v2")
/* loaded from: classes17.dex */
public final class ChatMsgEnterLiveOptV2 {
    public static final ChatMsgEnterLiveOptV2 INSTANCE = new ChatMsgEnterLiveOptV2();

    @Group(isDefault = true, value = "默认")
    public static final C959520ay3 DEFAULT = new C959520ay3(true, false, 30000, 60000);

    public final C959520ay3 getDEFAULT() {
        return DEFAULT;
    }

    public final long playingRoomExpireTime() {
        C959520ay3 value = getValue();
        if (value != null) {
            return value.LIZIZ();
        }
        return 30000L;
    }

    public final boolean prePullStream() {
        C959520ay3 value = getValue();
        if (value != null) {
            return value.LIZJ();
        }
        return true;
    }

    public final long roomExpireTime() {
        C959520ay3 value = getValue();
        if (value != null) {
            return value.LIZIZ();
        }
        return 60000L;
    }

    public final boolean skipFetchInfo() {
        C959520ay3 value = getValue();
        if (value == null || !value.LIZLLL()) {
            return false;
        }
        return true;
    }

    public final C959520ay3 getValue() {
        return (C959520ay3) ABManager.getInstance().getValueSafely(false, "chat_msg_enter_live_opt_v2", 31744, C959520ay3.class, DEFAULT);
    }
}
