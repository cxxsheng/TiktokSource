package com.bytedance.minigame.merge.appbase.service.protocol.unity;

import android.content.Context;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.tt.miniapp.jsbridge.JsRuntime;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public interface BdpUnityGameSdkService extends IBdpService {
    void checkUnityScriptLoadState(JsRuntime jsRuntime);

    GameEngineType getUnityWebGLEngineType();

    Chain<Throwable> loadUnityGameScript(String str, JsRuntime jsRuntime, Function0<Unit> function0);

    void preloadUnityJsCore(Context context, JsRuntime jsRuntime);
}
