package com.ss.android.ugc.aweme.goldbooster.api;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ss.android.ugc.aweme.goldbooster_api.popup.WidgetWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class WidgetWrapperTypeAdapter implements JsonSerializer<WidgetWrapper>, JsonDeserializer<WidgetWrapper> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(WidgetWrapper widgetWrapper, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(GsonUtil.getGson(), widgetWrapper).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return asJsonObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b8  */
    @Override // com.google.gson.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.goldbooster_api.popup.WidgetWrapper deserialize(com.google.gson.JsonElement r12, java.lang.reflect.Type r13, com.google.gson.JsonDeserializationContext r14) {
        /*
            r11 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.google.gson.JsonObject r2 = r12.getAsJsonObject()
            java.lang.String r0 = "type"
            com.google.gson.JsonElement r0 = r2.get(r0)
            int r4 = r0.getAsInt()
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.WidgetWrapper> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.WidgetWrapper.class
            java.lang.Object r5 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r2, r0)
            com.ss.android.ugc.aweme.goldbooster_api.popup.WidgetWrapper r5 = (com.ss.android.ugc.aweme.goldbooster_api.popup.WidgetWrapper) r5
            r9 = 0
            java.lang.String r0 = "ui_data"
            com.google.gson.JsonElement r3 = r2.get(r0)
            if (r3 == 0) goto Lb8
            if (r4 == 0) goto Lab
            r0 = 1
            if (r4 == r0) goto L9e
            r0 = 2
            if (r4 == r0) goto L91
            r0 = 3
            if (r4 == r0) goto L84
            r0 = 4
            if (r4 == r0) goto L77
            r0 = 5
            if (r4 != r0) goto Lb8
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.HeadTitleWidget> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.HeadTitleWidget.class
            java.lang.Object r8 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r3, r0)
            com.ss.android.ugc.aweme.goldbooster_api.popup.BaseWidget r8 = (com.ss.android.ugc.aweme.goldbooster_api.popup.BaseWidget) r8
        L45:
            java.lang.String r0 = "action"
            com.google.gson.JsonElement r0 = r2.get(r0)
            if (r0 == 0) goto Lba
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            com.google.gson.JsonArray r1 = r0.getAsJsonArray()
            java.lang.String r0 = "getAsJsonArray(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r3 = r1.iterator()
        L5f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lba
            java.lang.Object r2 = r3.next()
            com.google.gson.JsonElement r2 = (com.google.gson.JsonElement) r2
            com.google.gson.Gson r1 = X.C1145170fnU.LIZ
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction.class
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r2, r0)
            r9.add(r0)
            goto L5f
        L77:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.CountdownWidget> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.CountdownWidget.class
            java.lang.Object r8 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r3, r0)
            com.ss.android.ugc.aweme.goldbooster_api.popup.BaseWidget r8 = (com.ss.android.ugc.aweme.goldbooster_api.popup.BaseWidget) r8
            goto L45
        L84:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.ButtonWidget> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.ButtonWidget.class
            java.lang.Object r8 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r3, r0)
            com.ss.android.ugc.aweme.goldbooster_api.popup.BaseWidget r8 = (com.ss.android.ugc.aweme.goldbooster_api.popup.BaseWidget) r8
            goto L45
        L91:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.ImageWidget> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.ImageWidget.class
            java.lang.Object r8 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r3, r0)
            com.ss.android.ugc.aweme.goldbooster_api.popup.BaseWidget r8 = (com.ss.android.ugc.aweme.goldbooster_api.popup.BaseWidget) r8
            goto L45
        L9e:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.AwardWidget> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.AwardWidget.class
            java.lang.Object r8 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r3, r0)
            com.ss.android.ugc.aweme.goldbooster_api.popup.BaseWidget r8 = (com.ss.android.ugc.aweme.goldbooster_api.popup.BaseWidget) r8
            goto L45
        Lab:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.popup.TextWidget> r0 = com.ss.android.ugc.aweme.goldbooster_api.popup.TextWidget.class
            java.lang.Object r8 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r3, r0)
            com.ss.android.ugc.aweme.goldbooster_api.popup.BaseWidget r8 = (com.ss.android.ugc.aweme.goldbooster_api.popup.BaseWidget) r8
            goto L45
        Lb8:
            r8 = r9
            goto L45
        Lba:
            int r6 = r5.type
            java.lang.String r7 = r5.key
            java.util.Map<java.lang.String, java.lang.String> r10 = r5.logExtra
            com.ss.android.ugc.aweme.goldbooster_api.popup.WidgetWrapper r0 = r5.copy(r6, r7, r8, r9, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.api.WidgetWrapperTypeAdapter.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
    }
}
