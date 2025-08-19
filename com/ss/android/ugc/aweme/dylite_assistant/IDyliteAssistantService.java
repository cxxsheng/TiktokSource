package com.ss.android.ugc.aweme.dylite_assistant;

import X.InterfaceC1137960fbr;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface IDyliteAssistantService {
    boolean anchorBySelf(String str, String str2, JSONObject jSONObject, Function2<? super String, ? super JSONObject, Unit> function2);

    InterfaceC1137960fbr assistantAbility();

    int getDelaySeconds();

    HashMap<String, Object> getLogExtra(boolean z);

    int getMaxShowCounts();

    int getProtectTime();

    int getRequestInterval();

    List<Integer> getTaskList();

    int getTipsShowCounts();

    boolean isShowingAssistantTips();

    boolean queryIsShowingOnClicked();

    void storeTipsShowCounts();
}
