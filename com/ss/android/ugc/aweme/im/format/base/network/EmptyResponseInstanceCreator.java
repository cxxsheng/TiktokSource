package com.ss.android.ugc.aweme.im.format.base.network;

import X.C12MI;
import X.C12MJ;
import X.C12MR;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class EmptyResponseInstanceCreator implements JsonDeserializer<C12MR> {
    public final Gson LIZ;

    public EmptyResponseInstanceCreator(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.LIZ = gson;
    }

    @Override // com.google.gson.JsonDeserializer
    public final C12MR deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        if (json.isJsonObject()) {
            JsonObject asJsonObject = json.getAsJsonObject();
            JsonElement jsonElement = asJsonObject.get("status_code");
            if (jsonElement != null) {
                int asInt = jsonElement.getAsInt();
                if (asInt == 0) {
                    Object objFromJson = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), (Class<Object>) Extra.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    final Extra extra = (Extra) objFromJson;
                    return new C12MJ(extra) { // from class: X.12MH
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(extra);
                            Intrinsics.checkNotNullParameter(extra, "extra");
                        }
                    };
                }
                Object objFromJson2 = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get("data"), (Class<Object>) RequestError.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                Object objFromJson3 = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), (Class<Object>) Extra.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson3, "fromJson(...)");
                return new C12MI(asInt, (RequestError) objFromJson2, (Extra) objFromJson3);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("status_code not found in response: ");
            sb.append(json);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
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
}
