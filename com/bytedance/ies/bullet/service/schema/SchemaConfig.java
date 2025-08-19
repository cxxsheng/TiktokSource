package com.bytedance.ies.bullet.service.schema;

import com.bytedance.ies.bullet.service.base.ISchemaConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "Only for LuckyCat plugin")
/* loaded from: classes17.dex */
public final class SchemaConfig implements ISchemaConfig {
    public final List<String> _prefixList;

    @Override // com.bytedance.ies.bullet.service.base.ISchemaConfig
    public List<String> getPrefixList() {
        return this._prefixList;
    }

    public static final class Builder {
        public List<String> prefixList = new ArrayList();

        public final SchemaConfig build() {
            return new SchemaConfig(this.prefixList);
        }

        public final Builder setPrefixList(List<String> prefixList) {
            Intrinsics.checkNotNullParameter(prefixList, "prefixList");
            this.prefixList.addAll(prefixList);
            return this;
        }
    }

    public SchemaConfig(List<String> list) {
        this._prefixList = list;
    }
}
