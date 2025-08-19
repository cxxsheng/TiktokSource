package com.bytedance.android.sdk.bdticketguard.setting;

import X.C0VZ6;
import X.C809830Vj0;
import android.os.Build;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class BaseTicketGuardSettings {
    public final Set<Function1<JSONObject, Unit>> LIZ;
    public volatile JSONObject LIZIZ;
    public Function0<? extends JSONObject> LIZJ;

    public final JSONObject LIZ() {
        Function0<? extends JSONObject> function0 = this.LIZJ;
        if (function0 != null) {
            LIZLLL(function0.invoke());
        }
        return this.LIZIZ;
    }

    public BaseTicketGuardSettings() {
        Set<Function1<JSONObject, Unit>> setNewSetFromMap;
        if (Build.VERSION.SDK_INT >= 24) {
            setNewSetFromMap = ConcurrentHashMap.newKeySet();
            Intrinsics.checkExpressionValueIsNotNull(setNewSetFromMap, "ConcurrentHashMap.newKeySet()");
        } else {
            setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            Intrinsics.checkExpressionValueIsNotNull(setNewSetFromMap, "Collections.newSetFromMa…ct?) -> Unit, Boolean>())");
        }
        this.LIZ = setNewSetFromMap;
    }

    public final void LIZLLL(JSONObject jSONObject) {
        if (this.LIZIZ != jSONObject) {
            this.LIZIZ = jSONObject;
            Iterator<T> it = this.LIZ.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(jSONObject);
            }
        }
    }

    public final C809830Vj0<Boolean> LIZIZ(final String str, final boolean z) {
        final BaseTicketGuardSettings$ticketSettingBoolean$1 baseTicketGuardSettings$ticketSettingBoolean$1 = new BaseTicketGuardSettings$ticketSettingBoolean$1(this);
        return new C809830Vj0<>(new C0VZ6<Boolean>(str, baseTicketGuardSettings$ticketSettingBoolean$1, z) { // from class: X.0Viy
            {
                Boolean boolValueOf = Boolean.valueOf(z);
            }

            @Override // X.C0VZ6
            public final Object LIZIZ(String str2, Object obj, JSONObject jSONObject) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (jSONObject != null) {
                    zBooleanValue = jSONObject.optBoolean(str2, zBooleanValue);
                }
                return Boolean.valueOf(zBooleanValue);
            }
        });
    }

    public final C809830Vj0<String> LIZJ(final String str, final String str2) {
        final BaseTicketGuardSettings$ticketSettingString$1 baseTicketGuardSettings$ticketSettingString$1 = new BaseTicketGuardSettings$ticketSettingString$1(this);
        return new C809830Vj0<>(new C0VZ6<String>(str, str2, baseTicketGuardSettings$ticketSettingString$1) { // from class: X.0Vix
            @Override // X.C0VZ6
            public final Object LIZIZ(String str3, Object obj, JSONObject jSONObject) {
                String strOptString;
                String str4 = (String) obj;
                if (jSONObject != null && (strOptString = jSONObject.optString(str3, str4)) != null) {
                    return strOptString;
                }
                return str4;
            }
        });
    }
}
