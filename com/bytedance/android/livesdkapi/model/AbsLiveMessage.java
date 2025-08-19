package com.bytedance.android.livesdkapi.model;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public abstract class AbsLiveMessage {
    public abstract String getActionType();

    public abstract int getBusinessType();

    public abstract Function1<JSONObject, Unit> getCallback();

    public abstract JSONObject getExtra();
}
