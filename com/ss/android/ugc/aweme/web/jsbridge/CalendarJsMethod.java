package com.ss.android.ugc.aweme.web.jsbridge;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes40.dex */
public final class CalendarJsMethod extends BaseCommonJavaMethod {
    public final Gson a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public CalendarJsMethod(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
        this.a = GsonHolder.LIZ().create();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f5 A[PHI: r2
      0x00f5: PHI (r2v5 java.lang.String) = (r2v2 java.lang.String), (r2v6 java.lang.String) binds: [B:44:0x00f3, B:42:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r9, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn r10) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.web.jsbridge.CalendarJsMethod.handle(org.json.JSONObject, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn):void");
    }

    public final void LJIIIIZZ(BaseCommonJavaMethod.IReturn iReturn, ICalendarManager.ErrorCode errorCode, JsonElement jsonElement) {
        if (iReturn == null) {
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
        iReturn.onRawSuccess((JSONObject) objNextValue);
    }
}
