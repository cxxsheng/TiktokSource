package com.ss.android.ugc.aweme.ruler_adapter_impl.provider;

import X.C705202iN;
import X.C717902kQ;
import X.InterfaceC724402lT;
import android.content.Context;
import com.bytedance.ruler.strategy.utils.EventCenter;
import com.google.gson.JsonObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LocalStrategyProvider implements InterfaceC724402lT {
    public final Context LIZ;
    public JsonObject LIZIZ;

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
        return "内置策略";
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
        EventCenter.LIZJ("com.ss.android.ugc.aweme.ruler_adapter_impl.provider.LocalStrategyProvider.strategies", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.ruler_adapter_impl.provider.LocalStrategyProvider.strategies.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                LocalStrategyProvider localStrategyProvider = LocalStrategyProvider.this;
                localStrategyProvider.LIZIZ = C705202iN.LIZ(localStrategyProvider.LIZ);
                C717902kQ.LIZ(LocalStrategyProvider.this.LIZIZ);
                return Unit.INSTANCE;
            }
        });
        return this.LIZIZ;
    }

    public LocalStrategyProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }
}
