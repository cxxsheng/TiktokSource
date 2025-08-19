package com.ss.android.ugc.aweme.goldbooster.entrance.task;

import X.C1143920flT;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface IEntranceTaskManager {
    boolean anchorBySelf(String str, String str2, JSONObject jSONObject, Function2<? super String, ? super JSONObject, Unit> function2);

    String getTipsActivityName();

    String getTipsBubbleName();

    void updateTask(C1143920flT c1143920flT, String str);
}
