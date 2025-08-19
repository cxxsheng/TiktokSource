package com.minigame.merge.miniapp.game.live;

import X.C0J9S;
import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public interface IBdpLiveAuthService extends IBdpService {
    public static final C0J9S Companion = new Object() { // from class: X.0J9S
    };

    void authorize(Boolean bool, Context context, Function1<? super Integer, Unit> function1);
}
