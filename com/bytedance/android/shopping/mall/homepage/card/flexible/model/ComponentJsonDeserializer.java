package com.bytedance.android.shopping.mall.homepage.card.flexible.model;

import com.google.gson.JsonDeserializer;

/* loaded from: classes7.dex */
public final class ComponentJsonDeserializer implements JsonDeserializer<ComponentDataItem> {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    @Override // com.google.gson.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.shopping.mall.homepage.card.flexible.model.ComponentDataItem deserialize(com.google.gson.JsonElement r11, java.lang.reflect.Type r12, com.google.gson.JsonDeserializationContext r13) {
        /*
            r10 = this;
            if (r11 == 0) goto Le5
            com.google.gson.JsonObject r4 = r11.getAsJsonObject()
            if (r4 == 0) goto Le5
            java.lang.String r0 = "id"
            com.google.gson.JsonElement r0 = r4.get(r0)
            java.lang.String r5 = r0.getAsString()
            java.lang.String r0 = "type"
            com.google.gson.JsonElement r0 = r4.get(r0)
            java.lang.String r6 = r0.getAsString()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.lang.String r0 = "component_events"
            com.google.gson.JsonElement r0 = r4.get(r0)
            if (r0 == 0) goto L4f
            com.google.gson.JsonArray r0 = r0.getAsJsonArray()
            if (r0 == 0) goto L4f
            java.util.Iterator r3 = r0.iterator()
        L33:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r2 = r3.next()
            com.google.gson.JsonElement r2 = (com.google.gson.JsonElement) r2
            java.lang.Class<X.0Mzt> r1 = X.C590980Mzt.class
            com.google.gson.Gson r0 = X.C591350N1e.LIZJ()
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r0, r2, r1)
            if (r0 == 0) goto L33
            r8.add(r0)
            goto L33
        L4f:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.String r0 = "global_events"
            com.google.gson.JsonElement r0 = r4.get(r0)
            if (r0 == 0) goto L84
            com.google.gson.JsonArray r0 = r0.getAsJsonArray()
            if (r0 == 0) goto L84
            java.util.Iterator r3 = r0.iterator()
        L66:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L84
            java.lang.Object r2 = r3.next()
            com.google.gson.JsonElement r2 = (com.google.gson.JsonElement) r2
            if (r2 == 0) goto L66
            java.lang.Class<X.0Mzu> r1 = X.C590990Mzu.class
            com.google.gson.Gson r0 = X.C591350N1e.LIZJ()
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r0, r2, r1)
            if (r0 == 0) goto L66
            r9.add(r0)
            goto L66
        L84:
            com.google.gson.JsonObject r1 = r11.getAsJsonObject()
            if (r1 == 0) goto La1
            java.lang.String r0 = "data"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto La1
            com.google.gson.JsonObject r1 = r0.getAsJsonObject()
            if (r1 == 0) goto La1
            if (r6 == 0) goto La1
            int r0 = r6.hashCode()
            switch(r0) {
                case -1301794660: goto La9;
                case 65299351: goto Lb8;
                case 77381929: goto Lc7;
                case 80818744: goto Ld6;
                default: goto La1;
            }
        La1:
            r7 = 0
        La2:
            com.bytedance.android.shopping.mall.homepage.card.flexible.model.ComponentDataItem r0 = new com.bytedance.android.shopping.mall.homepage.card.flexible.model.ComponentDataItem
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9)
            return r0
        La9:
            java.lang.String r0 = "Recommend"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto La1
            java.lang.Class<com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.RecommendComponent$Companion$ProductRecommendData> r0 = com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.RecommendComponent.Companion.ProductRecommendData.class
            java.lang.Object r7 = X.C591350N1e.LIZ(r1, r0)
            goto La2
        Lb8:
            java.lang.String r0 = "Cover"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto La1
            java.lang.Class<com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.MainCoverData> r0 = com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.MainCoverData.class
            java.lang.Object r7 = X.C591350N1e.LIZ(r1, r0)
            goto La2
        Lc7:
            java.lang.String r0 = "Price"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto La1
            java.lang.Class<com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.PriceComponent$Companion$PriceData> r0 = com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.PriceComponent.Companion.PriceData.class
            java.lang.Object r7 = X.C591350N1e.LIZ(r1, r0)
            goto La2
        Ld6:
            java.lang.String r0 = "Title"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto La1
            java.lang.Class<com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.TitleComponent$Companion$TitleData> r0 = com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.TitleComponent.Companion.TitleData.class
            java.lang.Object r7 = X.C591350N1e.LIZ(r1, r0)
            goto La2
        Le5:
            com.bytedance.android.shopping.mall.homepage.card.flexible.model.ComponentDataItem r0 = new com.bytedance.android.shopping.mall.homepage.card.flexible.model.ComponentDataItem
            r1 = 0
            r2 = r1
            r3 = r1
            r4 = r1
            r5 = r1
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.card.flexible.model.ComponentJsonDeserializer.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
    }
}
