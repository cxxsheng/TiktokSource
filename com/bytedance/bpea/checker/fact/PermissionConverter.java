package com.bytedance.bpea.checker.fact;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PermissionConverter implements StatementConverter<PermissionStatement> {
    public final Gson gson = new Gson();

    @Override // com.bytedance.bpea.checker.fact.StatementConverter, X.InterfaceC1241650iJ6
    public PermissionStatement convert(JsonObject jsonObject) {
        Object objFromJson = GsonProtectorUtils.fromJson(this.gson, (JsonElement) jsonObject, (Class<Object>) PermissionStatement.class);
        Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gson.fromJson(json, Perm…ionStatement::class.java)");
        return (PermissionStatement) objFromJson;
    }
}
