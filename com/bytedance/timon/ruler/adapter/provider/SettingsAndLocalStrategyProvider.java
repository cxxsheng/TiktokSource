package com.bytedance.timon.ruler.adapter.provider;

import X.C1243720iMR;
import X.C1244540iNl;
import X.C705102iM;
import X.C721202kx;
import X.InterfaceC719002kb;
import X.InterfaceC724002lP;
import X.InterfaceC724402lT;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.strategy.utils.EventCenter;
import com.bytedance.timonbase.TMEnv;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SettingsAndLocalStrategyProvider implements InterfaceC724402lT {
    public static Function0<JsonObject> LIZIZ;
    public static JsonObject LIZJ;
    public static final SettingsAndLocalStrategyProvider LIZLLL = new SettingsAndLocalStrategyProvider();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SettingsAndLocalStrategyProvider$settingsStorage$2) new Function0<InterfaceC724002lP>() { // from class: com.bytedance.timon.ruler.adapter.provider.SettingsAndLocalStrategyProvider$settingsStorage$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ InterfaceC724002lP invoke() {
            InterfaceC719002kb interfaceC719002kb = C721202kx.LJIIJ;
            if (interfaceC719002kb != null) {
                return interfaceC719002kb.LIZ("rule_settings_storage");
            }
            return null;
        }
    });

    public final InterfaceC724002lP LIZIZ() {
        return (InterfaceC724002lP) LIZ.getValue();
    }

    @Override // X.InterfaceC724402lT
    public final boolean isSkip() {
        return false;
    }

    @Override // X.InterfaceC724402lT
    public final String name() {
        return "Keva缓存配置";
    }

    @Override // X.InterfaceC724402lT
    public final int priority() {
        return 2;
    }

    @Override // X.InterfaceC724402lT
    public final void reset() {
    }

    @Override // X.InterfaceC724402lT
    public final void update() {
    }

    @Override // X.InterfaceC724402lT
    public final boolean LIZ() {
        return C1244540iNl.LJI;
    }

    @Override // X.InterfaceC724402lT
    public final String signature() {
        String string;
        InterfaceC724002lP interfaceC724002lPLIZIZ = LIZIZ();
        if (interfaceC724002lPLIZIZ != null && (string = interfaceC724002lPLIZIZ.getString("signature")) != null) {
            return string;
        }
        return "";
    }

    @Override // X.InterfaceC724402lT
    public final JsonObject strategies() {
        JsonElement jsonElement;
        String asString;
        String asString2;
        InterfaceC724002lP interfaceC724002lPLIZIZ;
        String string;
        JsonElement jsonElement2;
        Function0<JsonObject> function0;
        if (LIZJ == null && (function0 = LIZIZ) != null) {
            LIZJ = function0.invoke();
            LIZIZ = null;
        }
        String str = "";
        if (C1244540iNl.LJI) {
            JsonObject jsonObject = LIZJ;
            if (jsonObject == null || (jsonElement2 = jsonObject.get("signature")) == null || (asString2 = jsonElement2.getAsString()) == null) {
                asString2 = "";
            }
            InterfaceC724002lP interfaceC724002lPLIZIZ2 = LIZIZ();
            if ((interfaceC724002lPLIZIZ2 == null || (string = interfaceC724002lPLIZIZ2.getString("signature")) == null || string.length() == 0) && !TextUtils.isEmpty(asString2) && (interfaceC724002lPLIZIZ = LIZIZ()) != null) {
                interfaceC724002lPLIZIZ.putString("signature", asString2);
            }
        }
        if (TMEnv.LIZ) {
            JsonObject jsonObject2 = LIZJ;
            if (jsonObject2 != null && (jsonElement = jsonObject2.get("signature")) != null && (asString = jsonElement.getAsString()) != null) {
                str = asString;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Ruler running signature: ");
            sb.append(str);
            C1243720iMR.LIZ("gaming.dev-ruler", StringBuilderCache.release(sb));
        }
        return LIZJ;
    }

    public final void LIZLLL(JsonObject jsonObject) {
        String asString;
        synchronized (jsonObject) {
            SettingsAndLocalStrategyProvider settingsAndLocalStrategyProvider = LIZLLL;
            InterfaceC724002lP interfaceC724002lPLIZIZ = settingsAndLocalStrategyProvider.LIZIZ();
            if (interfaceC724002lPLIZIZ != null) {
                interfaceC724002lPLIZIZ.remove("signature");
            }
            InterfaceC724002lP interfaceC724002lPLIZIZ2 = settingsAndLocalStrategyProvider.LIZIZ();
            if (interfaceC724002lPLIZIZ2 != null) {
                String string = jsonObject.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "it.toString()");
                interfaceC724002lPLIZIZ2.putString(MiPushMessage.KEY_CONTENT, string);
            }
            InterfaceC724002lP interfaceC724002lPLIZIZ3 = settingsAndLocalStrategyProvider.LIZIZ();
            if (interfaceC724002lPLIZIZ3 != null) {
                JsonElement jsonElement = jsonObject.get("signature");
                if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                    asString = "";
                }
                interfaceC724002lPLIZIZ3.putString("signature", asString);
            }
        }
    }

    public final void LIZJ(final Context context, final String str) {
        EventCenter.LIZJ("com.ss.android.ugc.aweme.ruler_adapter_impl.SettingsAndLocalStrategyProvider.initContent", new Function0<Unit>() { // from class: com.bytedance.timon.ruler.adapter.provider.SettingsAndLocalStrategyProvider$initContent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                JsonObject jsonObjectInvoke;
                Lazy lazy = SettingsAndLocalStrategyProvider.LIZ;
                SettingsAndLocalStrategyProvider.LIZIZ = new Function0<JsonObject>() { // from class: com.bytedance.timon.ruler.adapter.provider.SettingsAndLocalStrategyProvider$initContent$1.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ JsonObject invoke() {
                        String string;
                        try {
                            InterfaceC724002lP interfaceC724002lPLIZIZ = SettingsAndLocalStrategyProvider.LIZLLL.LIZIZ();
                            if (interfaceC724002lPLIZIZ != null && (string = interfaceC724002lPLIZIZ.getString(MiPushMessage.KEY_CONTENT)) != null && string.length() > 0) {
                                return (JsonObject) new Gson().fromJson(string, JsonObject.class);
                            }
                            SettingsAndLocalStrategyProvider$initContent$1 settingsAndLocalStrategyProvider$initContent$1 = SettingsAndLocalStrategyProvider$initContent$1.this;
                            return C705102iM.LIZ(context, str);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.pro4.SettingsAndLocalStrategyProvider$initContent$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            return null;
                        }
                    }
                };
                if (!C1244540iNl.LJI) {
                    Function0<JsonObject> function0 = SettingsAndLocalStrategyProvider.LIZIZ;
                    if (function0 != null) {
                        jsonObjectInvoke = function0.invoke();
                    } else {
                        jsonObjectInvoke = null;
                    }
                    SettingsAndLocalStrategyProvider.LIZJ = jsonObjectInvoke;
                    SettingsAndLocalStrategyProvider.LIZIZ = null;
                }
                return Unit.INSTANCE;
            }
        });
    }
}
