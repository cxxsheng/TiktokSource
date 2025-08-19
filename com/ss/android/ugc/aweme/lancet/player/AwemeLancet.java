package com.ss.android.ugc.aweme.lancet.player;

import com.ss.ttvideoengine.model.VideoInfo;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class AwemeLancet {
    public void extractFields(JSONObject jSONObject) {
        VideoInfo videoInfo;
        int valueInt;
        Origin.callVoid();
        if (DashVideoModelBitrateFixExp.val && (valueInt = (videoInfo = (VideoInfo) This.get()).getValueInt(44)) > 0) {
            videoInfo.setValue(3, valueInt);
        }
    }
}
