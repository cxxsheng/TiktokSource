package com.bytedance.ies.bullet.service.schema.interceptor;

import X.C1512050pLE;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class PackagesInterceptor extends SchemaInterceptor {
    public final String name;
    public final List<String> packages;

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public String getName() {
        return this.name;
    }

    public final List<String> getPackages() {
        return this.packages;
    }

    public PackagesInterceptor(List<String> packages) {
        Intrinsics.checkNotNullParameter(packages, "packages");
        this.packages = packages;
        this.name = "Packages";
    }

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public boolean convert(ISchemaMutableData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        ArrayList arrayList = new ArrayList();
        String str = schemaData.getQueryItems().get("packages");
        if (str != null) {
            for (String str2 : StringsKt__StringsKt.split$default((CharSequence) str, new char[]{','}, false, 0, 6, (Object) null)) {
                if (str2.length() > 0 && !this.packages.contains(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        arrayList.addAll(this.packages);
        schemaData.addParam("packages", new C1512050pLE(arrayList), true);
        return true;
    }
}
