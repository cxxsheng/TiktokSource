package com.ss.android.ugc.aweme.feature.api;

import X.C488660IzF;
import X.C488670IzG;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class SmartFullEventService implements ISmartFullEventService {
    public static final C488670IzG Companion = new Object() { // from class: X.0IzG
    };

    @Override // com.ss.android.ugc.aweme.feature.api.ISmartFullEventService
    public abstract /* synthetic */ void onAppLogEvent(String str, JSONObject jSONObject);

    @JvmStatic
    public static final ISmartFullEventService instance() {
        Companion.getClass();
        return C488660IzF.LIZ;
    }
}
