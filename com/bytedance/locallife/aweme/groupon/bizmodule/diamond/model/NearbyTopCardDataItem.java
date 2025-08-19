package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NearbyTopCardDataItem {
    public final int cardType;
    public final int height;
    public final String initData;
    public final String name;
    public final String schema;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.cardType), Integer.valueOf(this.height), this.initData, this.name, this.schema};
    }

    public final NearbyTopCardDataItem copy(int i, int i2, String initData, String name, String schema) {
        Intrinsics.checkNotNullParameter(initData, "initData");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(schema, "schema");
        return new NearbyTopCardDataItem(i, i2, initData, name, schema);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyTopCardDataItem) {
            return CheckNpe.checkEqual(((NearbyTopCardDataItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearbyTopCardDataItem:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getInitData() {
        return this.initData;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSchema() {
        return this.schema;
    }

    public NearbyTopCardDataItem(int i, int i2, String initData, String name, String schema) {
        Intrinsics.checkNotNullParameter(initData, "initData");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.cardType = i;
        this.height = i2;
        this.initData = initData;
        this.name = name;
        this.schema = schema;
    }
}
