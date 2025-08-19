package com.ss.android.ugc.aweme.video.simkit.picker.portrait;

import com.google.gson.JsonObject;

/* loaded from: classes21.dex */
public interface IServerPortraitService {
    JsonObject getPortraitMap();

    void onNearLinePortraitsPulled(JsonObject jsonObject);

    int portraitsStatus();

    JsonObject readLastStartupPortraits();
}
