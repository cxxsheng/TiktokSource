package com.minigame.merge.miniapp.component.nativeview.video;

import X.C1CBU;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class Events$OnVideoControlTap extends C1CBU {
    public final ControlType LIZIZ;

    public enum ControlType {
        PLAY("play"),
        PAUSE("pause"),
        FULLSCREEN("fullscreen"),
        MUTE("mute"),
        PLAYBACK_RATE("playbackRate"),
        PROGRESS("progress");

        public final String controlName;

        public final String getControlName() {
            return this.controlName;
        }

        ControlType(String str) {
            this.controlName = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Events$OnVideoControlTap(ControlType type) {
        super("onVideoControlTap");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZIZ = type;
    }

    @Override // X.C1CBU
    public final JSONObject LIZ(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        jsonObject.put("controlType", this.LIZIZ.getControlName());
        return jsonObject;
    }
}
