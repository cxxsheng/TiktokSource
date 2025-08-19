package com.bytedance.timon.ruler.adapter.provider;

import X.C718002kR;
import X.InterfaceC724402lT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.strategy.utils.EventCenter;
import com.google.gson.JsonObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class SettingsStrategyProvider implements InterfaceC724402lT {
    public final Function0<JsonObject> LIZ;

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
        return "SettingsStrategy";
    }

    @Override // X.InterfaceC724402lT
    public final int priority() {
        return 1;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.google.gson.JsonObject] */
    @Override // X.InterfaceC724402lT
    public final JsonObject strategies() {
        try {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new JsonObject();
            EventCenter.LIZJ("com.ss.android.ugc.aweme.ruler_adapter_impl.provider.SettingsStrategyProvider.strategies", new Function0<Unit>() { // from class: com.bytedance.timon.ruler.adapter.provider.SettingsStrategyProvider.strategies.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    objectRef.element = SettingsStrategyProvider.this.LIZ.invoke();
                    return Unit.INSTANCE;
                }
            });
            C718002kR.LIZ((JsonObject) objectRef.element);
            return (JsonObject) objectRef.element;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.rul3.ada.pro4.set41", "str10", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public SettingsStrategyProvider(Function0<JsonObject> function0) {
        this.LIZ = function0;
    }
}
