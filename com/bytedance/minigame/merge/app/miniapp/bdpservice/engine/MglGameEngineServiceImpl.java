package com.bytedance.minigame.merge.app.miniapp.bdpservice.engine;

import android.content.Context;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class MglGameEngineServiceImpl implements IMglGameEngineService {
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineService
    public IMglGameEngineAbility createGameEngine(Context context, GameEngineType engineType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        throw new RuntimeException("Should not reach here!!!");
    }
}
