package com.bytedance.android.shopping.mall.homepage.card.flexible.model;

import com.google.gson.JsonDeserializer;

/* loaded from: classes7.dex */
public final class LayoutItemJsonDeserializer implements JsonDeserializer<LayoutItem> {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    @Override // com.google.gson.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem deserialize(com.google.gson.JsonElement r12, java.lang.reflect.Type r13, com.google.gson.JsonDeserializationContext r14) {
        /*
            r11 = this;
            if (r12 == 0) goto Lda
            com.google.gson.JsonObject r5 = r12.getAsJsonObject()
            if (r5 == 0) goto Lda
            java.lang.String r0 = "id"
            com.google.gson.JsonElement r0 = r5.get(r0)
            java.lang.String r6 = r0.getAsString()
            java.lang.String r0 = "type"
            com.google.gson.JsonElement r0 = r5.get(r0)
            java.lang.String r7 = r0.getAsString()
            java.lang.String r0 = "is_container"
            com.google.gson.JsonElement r0 = r5.get(r0)
            boolean r4 = r0.getAsBoolean()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.String r0 = "items"
            com.google.gson.JsonElement r0 = r5.get(r0)
            if (r0 == 0) goto L59
            com.google.gson.JsonArray r0 = r0.getAsJsonArray()
            if (r0 == 0) goto L59
            java.util.Iterator r3 = r0.iterator()
        L3d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L59
            java.lang.Object r2 = r3.next()
            com.google.gson.JsonElement r2 = (com.google.gson.JsonElement) r2
            java.lang.Class<com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem> r1 = com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem.class
            com.google.gson.Gson r0 = X.C591350N1e.LIZJ()
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r0, r2, r1)
            if (r0 == 0) goto L3d
            r10.add(r0)
            goto L3d
        L59:
            java.lang.String r0 = "params"
            com.google.gson.JsonElement r0 = r5.get(r0)
            if (r0 == 0) goto Ld8
            com.google.gson.JsonObject r1 = r0.getAsJsonObject()
            if (r1 == 0) goto Ld8
            if (r7 == 0) goto L70
            int r0 = r7.hashCode()
            switch(r0) {
                case -2018804923: goto L83;
                case -1301794660: goto L94;
                case 65299351: goto La5;
                case 68139341: goto Lb6;
                case 80818744: goto Lc7;
                default: goto L70;
            }
        L70:
            java.lang.Class<com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams> r0 = com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams.class
            java.lang.Object r9 = X.C591350N1e.LIZ(r1, r0)
            com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams r9 = (com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams) r9
        L78:
            com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem r0 = new com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r4)
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10)
            return r0
        L83:
            java.lang.String r0 = "Linear"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L70
            java.lang.Class<com.bytedance.android.shopping.mall.homepage.card.flexible.component.containers.LinearComponentParams> r0 = com.bytedance.android.shopping.mall.homepage.card.flexible.component.containers.LinearComponentParams.class
            java.lang.Object r9 = X.C591350N1e.LIZ(r1, r0)
            com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams r9 = (com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams) r9
            goto L78
        L94:
            java.lang.String r0 = "Recommend"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L70
            java.lang.Class<com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.RecommendComponent$Companion$ProductRecommendParams> r0 = com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.RecommendComponent.Companion.ProductRecommendParams.class
            java.lang.Object r9 = X.C591350N1e.LIZ(r1, r0)
            com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams r9 = (com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams) r9
            goto L78
        La5:
            java.lang.String r0 = "Cover"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L70
            java.lang.Class<com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.CoverComponentParams> r0 = com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.CoverComponentParams.class
            java.lang.Object r9 = X.C591350N1e.LIZ(r1, r0)
            com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams r9 = (com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams) r9
            goto L78
        Lb6:
            java.lang.String r0 = "Frame"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L70
            java.lang.Class<com.bytedance.android.shopping.mall.homepage.card.flexible.component.containers.FrameComponentParams> r0 = com.bytedance.android.shopping.mall.homepage.card.flexible.component.containers.FrameComponentParams.class
            java.lang.Object r9 = X.C591350N1e.LIZ(r1, r0)
            com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams r9 = (com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams) r9
            goto L78
        Lc7:
            java.lang.String r0 = "Title"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L70
            java.lang.Class<com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.TitleComponent$Companion$TitleComponentParams> r0 = com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.TitleComponent.Companion.TitleComponentParams.class
            java.lang.Object r9 = X.C591350N1e.LIZ(r1, r0)
            com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams r9 = (com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams) r9
            goto L78
        Ld8:
            r9 = 0
            goto L78
        Lda:
            com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem r0 = new com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem
            r1 = 0
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2 = r1
            r4 = r1
            r5 = r1
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItemJsonDeserializer.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
    }
}
