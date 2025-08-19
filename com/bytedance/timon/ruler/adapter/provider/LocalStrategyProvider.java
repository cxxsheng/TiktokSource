package com.bytedance.timon.ruler.adapter.provider;

import X.C718002kR;
import X.InterfaceC724402lT;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.strategy.utils.EventCenter;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LocalStrategyProvider implements InterfaceC724402lT {
    public boolean LIZ;
    public JsonObject LIZIZ;
    public final Context LIZJ;
    public final String LIZLLL;

    @Override // X.InterfaceC724402lT
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC724402lT
    public final boolean isSkip() {
        return false;
    }

    @Override // X.InterfaceC724402lT
    public final String name() {
        return "LocalStrategy";
    }

    @Override // X.InterfaceC724402lT
    public final int priority() {
        return 0;
    }

    @Override // X.InterfaceC724402lT
    public final void reset() {
    }

    @Override // X.InterfaceC724402lT
    public final String signature() {
        return "";
    }

    @Override // X.InterfaceC724402lT
    public final void update() {
    }

    @Override // X.InterfaceC724402lT
    public final JsonObject strategies() {
        if (!this.LIZ) {
            System.nanoTime();
            this.LIZ = true;
            EventCenter.LIZJ("com.ss.android.ugc.aweme.ruler_adapter_impl.provider.LocalStrategyProvider.strategies", new Function0<Unit>() { // from class: com.bytedance.timon.ruler.adapter.provider.LocalStrategyProvider.strategies.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    try {
                        InputStream inputStreamOpen = LocalStrategyProvider.this.LIZJ.getAssets().open(LocalStrategyProvider.this.LIZLLL);
                        Intrinsics.checkExpressionValueIsNotNull(inputStreamOpen, "assetManager.open(fileName)");
                        String text = TextStreamsKt.readText(new BufferedReader(new InputStreamReader(inputStreamOpen)));
                        LocalStrategyProvider.this.LIZIZ = (JsonObject) new Gson().fromJson(text, JsonObject.class);
                        C718002kR.LIZ(LocalStrategyProvider.this.LIZIZ);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.pro4.LocalStrategyProvider$strategies$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        return this.LIZIZ;
    }

    public LocalStrategyProvider(Context context, String str) {
        this.LIZJ = context;
        this.LIZLLL = str;
    }
}
