package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1143210fkK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction;
import com.ss.android.ugc.aweme.goldbooster_api.popup.WidgetWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PopupInfoTypeAdapter implements JsonDeserializer<C1143210fkK>, JsonSerializer<C1143210fkK> {
    public final Gson LIZ;

    public PopupInfoTypeAdapter() {
        GsonBuilder gsonBuilderNewBuilder = GsonUtil.getGson().newBuilder();
        gsonBuilderNewBuilder.registerTypeAdapter(WidgetWrapper.class, new WidgetWrapperTypeAdapter());
        gsonBuilderNewBuilder.registerTypeAdapter(PopupAction.class, new PopupActionTypeAdapter());
        Gson gsonCreate = gsonBuilderNewBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        this.LIZ = gsonCreate;
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(C1143210fkK c1143210fkK, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(GsonUtil.getGson(), c1143210fkK).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return asJsonObject;
    }

    @Override // com.google.gson.JsonDeserializer
    public final C1143210fkK deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        try {
            C1143210fkK c1143210fkK = (C1143210fkK) this.LIZ.fromJson(jsonElement, C1143210fkK.class);
            if (jsonElement != null && c1143210fkK != null) {
                c1143210fkK.LJJIFFI = new JSONObject(jsonElement.toString());
            }
            Intrinsics.checkNotNull(c1143210fkK);
            return c1143210fkK;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.api.pop16", "des2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            throw new IllegalArgumentException("popup info deserialize error");
        }
    }
}
