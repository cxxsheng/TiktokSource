package com.tt.miniapp.component.nativeview.livepreview.event;

import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.component.Event;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class LivePreviewEvents {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* loaded from: classes30.dex */
    public static final class OnPreviewErrorEvent extends Event {
        public final String errMsg;
        public final int errNo;

        public final String getErrMsg() {
            return this.errMsg;
        }

        public final int getErrNo() {
            return this.errNo;
        }

        @Override // com.tt.miniapp.component.Event
        public JSONObject toJson(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            super.toJson(jsonObject);
            jsonObject.put("errNo", this.errNo);
            jsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, this.errMsg);
            return jsonObject;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnPreviewErrorEvent(int i, String errMsg) {
            super("onPreviewError");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            this.errNo = i;
            this.errMsg = errMsg;
        }
    }

    public static final class OnPreviewComponentDestroyedEvent extends Event {
        public OnPreviewComponentDestroyedEvent() {
            super("onPreviewComponentDestroyed");
        }
    }

    public static final class OnPreviewFollowUpEvent extends Event {
        public OnPreviewFollowUpEvent() {
            super("onPreviewFollowUp");
        }
    }

    public static final class OnPreviewJumpIntoAwemePageEvent extends Event {
        public OnPreviewJumpIntoAwemePageEvent() {
            super("onPreviewJumpIntoAwemePage");
        }
    }

    public static final class OnPreviewJumpIntoLiveRoomEvent extends Event {
        public OnPreviewJumpIntoLiveRoomEvent() {
            super("onPreviewJumpIntoLiveRoom");
        }
    }

    public static final class OnPreviewShowFollowBtnEvent extends Event {
        public OnPreviewShowFollowBtnEvent() {
            super("onPreviewShowFollowBtn");
        }
    }

    public static final class OnPreviewShowLiveRoomEvent extends Event {
        public OnPreviewShowLiveRoomEvent() {
            super("onPreviewShowLiveRoom");
        }
    }
}
