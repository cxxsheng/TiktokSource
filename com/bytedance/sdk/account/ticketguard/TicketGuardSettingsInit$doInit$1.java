package com.bytedance.sdk.account.ticketguard;

import X.C803780VYf;
import X.InterfaceC802610VTs;
import android.content.Context;
import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final /* synthetic */ class TicketGuardSettingsInit$doInit$1 extends FunctionReference implements Function0<JSONObject> {
    public TicketGuardSettingsInit$doInit$1(TicketGuardSettingsInit ticketGuardSettingsInit) {
        super(0, ticketGuardSettingsInit);
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
    public final String getName() {
        return "getTicketGuardSettings";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinClass(TicketGuardSettingsInit.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "getTicketGuardSettings()Lorg/json/JSONObject;";
    }

    @Override // kotlin.jvm.functions.Function0
    public final JSONObject invoke() {
        Context applicationContext;
        this.receiver.getClass();
        TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
        if (tTAccountConfig == null || (applicationContext = tTAccountConfig.getApplicationContext()) == null) {
            return null;
        }
        InterfaceC802610VTs interfaceC802610VTsLJIIIIZZ = C803780VYf.LJIIIIZZ(applicationContext);
        Intrinsics.checkExpressionValueIsNotNull(interfaceC802610VTsLJIIIIZZ, "BDAccountDelegateInner.getSettingsInstance(it)");
        JSONObject jSONObjectLJFF = interfaceC802610VTsLJIIIIZZ.LJFF();
        if (jSONObjectLJFF == null) {
            return null;
        }
        return jSONObjectLJFF.optJSONObject("bd_ticket_guard_config");
    }
}
