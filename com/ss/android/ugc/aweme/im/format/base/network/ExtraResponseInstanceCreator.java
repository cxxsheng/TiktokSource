package com.ss.android.ugc.aweme.im.format.base.network;

import X.C12MK;
import X.C12MM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ExtraResponseInstanceCreator implements JsonDeserializer<ExtraResponse<?, ?>> {
    public final Gson LIZ;

    public ExtraResponseInstanceCreator(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.LIZ = gson;
    }

    @Override // com.google.gson.JsonDeserializer
    public final ExtraResponse<?, ?> deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        if (typeOfT instanceof ParameterizedType) {
            if (json.isJsonObject()) {
                JsonObject asJsonObject = json.getAsJsonObject();
                JsonElement jsonElement = asJsonObject.get("status_code");
                if (jsonElement == null && (jsonElement = asJsonObject.get("errno")) == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("status_code not found in response: ");
                    sb.append(json);
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
                int asInt = jsonElement.getAsInt();
                if (asInt == 0) {
                    ParameterizedType parameterizedType = (ParameterizedType) typeOfT;
                    final Object objFromJson = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get("data"), parameterizedType.getActualTypeArguments()[0]);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    Object objFromJson2 = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), parameterizedType.getActualTypeArguments()[1]);
                    Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                    final Extra extra = (Extra) objFromJson2;
                    return new C12MK<Object, Extra>(objFromJson, extra) { // from class: X.12MP
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(objFromJson, extra);
                            Intrinsics.checkNotNullParameter(objFromJson, "data");
                            Intrinsics.checkNotNullParameter(extra, "extra");
                        }
                    };
                }
                Object objFromJson3 = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get("data"), (Class<Object>) RequestError.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson3, "fromJson(...)");
                Object objFromJson4 = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), ((ParameterizedType) typeOfT).getActualTypeArguments()[1]);
                Intrinsics.checkNotNullExpressionValue(objFromJson4, "fromJson(...)");
                return new C12MM(asInt, (RequestError) objFromJson3, (Extra) objFromJson4);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("wrong type of json element for ");
            sb2.append(typeOfT);
            sb2.append(", current: ");
            sb2.append(json);
            String strRelease2 = StringBuilderCache.release(sb2);
            strRelease2.toString();
            throw new IllegalStateException(strRelease2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("typeOfT must be ParameterizedType, current is: ");
        sb3.append(typeOfT);
        String strRelease3 = StringBuilderCache.release(sb3);
        strRelease3.toString();
        throw new IllegalStateException(strRelease3);
    }
}
