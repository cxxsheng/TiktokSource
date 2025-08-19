package com.bytedance.minigame.merge.app.minigame.live.api.audience;

import com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface ILiveAudience {
    void destroy();

    void fetchAudienceList(Function1<? super JSONObject, Unit> function1);

    void fetchLiveData(Function1<? super JSONObject, Unit> function1);

    void follow(String str, IActionCallback iActionCallback);

    void setAudienceCountListener(IAudienceCountListener iAudienceCountListener);
}
