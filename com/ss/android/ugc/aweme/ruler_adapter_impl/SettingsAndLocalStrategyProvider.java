package com.ss.android.ugc.aweme.ruler_adapter_impl;

import X.C721202kx;
import X.InterfaceC719002kb;
import X.InterfaceC724002lP;
import X.InterfaceC724402lT;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class SettingsAndLocalStrategyProvider implements InterfaceC724402lT {
    public static final SettingsAndLocalStrategyProvider LIZ = new SettingsAndLocalStrategyProvider();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SettingsAndLocalStrategyProvider$settingsStorage$2) new Function0<InterfaceC724002lP>() { // from class: com.ss.android.ugc.aweme.ruler_adapter_impl.SettingsAndLocalStrategyProvider$settingsStorage$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ InterfaceC724002lP invoke() {
            InterfaceC719002kb interfaceC719002kb = C721202kx.LJIIJ;
            if (interfaceC719002kb != null) {
                return interfaceC719002kb.LIZ("rule_settings_storage");
            }
            return null;
        }
    });
    public static JsonObject LIZJ;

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
        return "default";
    }

    @Override // X.InterfaceC724402lT
    public final int priority() {
        return 2;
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
        return LIZJ;
    }
}
