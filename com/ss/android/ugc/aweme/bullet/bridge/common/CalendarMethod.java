package com.ss.android.ugc.aweme.bullet.bridge.common;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes40.dex */
public final class CalendarMethod extends AbstractC1506330pC0 {
    public final Gson a;
    public final String b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = GsonHolder.LIZ().create();
        this.b = "calendar";
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00f5 A[PHI: r2
      0x00f5: PHI (r2v5 java.lang.String) = (r2v2 java.lang.String), (r2v6 java.lang.String) binds: [B:37:0x00f3, B:35:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r9, X.InterfaceC537170KvI r10) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.common.CalendarMethod.handle(org.json.JSONObject, X.0KvI):void");
    }

    public final void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, ICalendarManager.ErrorCode errorCode, JsonElement jsonElement) {
        if (interfaceC537170KvI == null) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("code", (Number) 1);
        jsonObject.addProperty("status_code", Integer.valueOf(errorCode.getValue()));
        if (jsonElement != null) {
            jsonObject.add("data", jsonElement);
        }
        Object objNextValue = new JSONTokener(GsonProtectorUtils.toJson(this.a, (JsonElement) jsonObject)).nextValue();
        Intrinsics.checkNotNull(objNextValue, "null cannot be cast to non-null type org.json.JSONObject");
        interfaceC537170KvI.onRawSuccess((JSONObject) objNextValue);
    }
}
