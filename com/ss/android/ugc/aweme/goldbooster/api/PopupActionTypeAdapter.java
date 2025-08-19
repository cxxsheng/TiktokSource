package com.ss.android.ugc.aweme.goldbooster.api;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PopupActionTypeAdapter implements JsonSerializer<PopupAction>, JsonDeserializer<PopupAction> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(PopupAction popupAction, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(GsonUtil.getGson(), popupAction).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return asJsonObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    @Override // com.google.gson.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction deserialize(com.google.gson.JsonElement r7, java.lang.reflect.Type r8, com.google.gson.JsonDeserializationContext r9) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            r6 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction.class
            java.lang.Object r2 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r7, r0)
            com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction r2 = (com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction) r2
            com.google.gson.JsonObject r0 = r7.getAsJsonObject()
            r3 = 1
            java.lang.String r4 = "params"
            if (r0 == 0) goto L8b
            com.google.gson.JsonElement r5 = r0.get(r4)
            if (r5 == 0) goto L8b
            int r1 = r2.getType()
            if (r1 == 0) goto L80
            if (r1 == r3) goto L75
            r0 = 2
            if (r1 == r0) goto L6a
            r0 = 3
            if (r1 == r0) goto L5f
            r0 = 5
            if (r1 == r0) goto L54
            r0 = 6
            if (r1 != r0) goto L8b
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.UpdatePendantInfoParams> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.UpdatePendantInfoParams.class
            java.lang.Object r5 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r5, r0)
        L3e:
            java.lang.Class r0 = r2.getClass()
            java.lang.reflect.Field r1 = r0.getDeclaredField(r4)
            r1.setAccessible(r3)
            r1.set(r2, r5)
            r0 = 0
            r1.setAccessible(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            return r2
        L54:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.JumpActionParams> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.JumpActionParams.class
            java.lang.Object r5 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r5, r0)
            goto L3e
        L5f:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.JumpActionParams> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.JumpActionParams.class
            java.lang.Object r5 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r5, r0)
            goto L3e
        L6a:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.RequestActionParams> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.RequestActionParams.class
            java.lang.Object r5 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r5, r0)
            goto L3e
        L75:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.ReserveActionParams> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.ReserveActionParams.class
            java.lang.Object r5 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r5, r0)
            goto L3e
        L80:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.LoginActionParams> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.LoginActionParams.class
            java.lang.Object r5 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r5, r0)
            goto L3e
        L8b:
            r5 = 0
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.api.PopupActionTypeAdapter.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
    }
}
