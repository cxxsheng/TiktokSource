package com.bytedance.minigame.merge.appbase.service.protocol.engine;

import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface IMglGameEngineService extends IBdpService {
    IMglGameEngineAbility createGameEngine(Context context, GameEngineType gameEngineType);
}
