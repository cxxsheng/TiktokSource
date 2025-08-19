package com.bytedance.android.sdk.bdticketguard.setting;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final /* synthetic */ class BaseTicketGuardSettings$ticketSettingBoolean$1 extends FunctionReference implements Function0<JSONObject> {
    public BaseTicketGuardSettings$ticketSettingBoolean$1(BaseTicketGuardSettings baseTicketGuardSettings) {
        super(0, baseTicketGuardSettings);
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
    public final String getName() {
        return "getLatestSettings";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinClass(BaseTicketGuardSettings.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "getLatestSettings$bd_ticket_guard_api_release()Lorg/json/JSONObject;";
    }

    @Override // kotlin.jvm.functions.Function0
    public final JSONObject invoke() {
        return ((BaseTicketGuardSettings) this.receiver).LIZ();
    }
}
