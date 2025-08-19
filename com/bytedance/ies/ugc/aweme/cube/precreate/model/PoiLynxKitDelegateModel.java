package com.bytedance.ies.ugc.aweme.cube.precreate.model;

import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "to be deleted, use IPoiLynxKitDelegate direct")
/* loaded from: classes45.dex */
public final class PoiLynxKitDelegateModel {
    public final IPoiLynxKitDelegate delegate;
    public final String enterFrom;
    public final AtomicBoolean locked;
    public String schemaKey;

    public final IPoiLynxKitDelegate getDelegate$cube_base_release() {
        return this.delegate;
    }

    public final String getEnterFrom$cube_base_release() {
        return this.enterFrom;
    }

    public final AtomicBoolean getLocked$cube_base_release() {
        return this.locked;
    }

    public final String getSchemaKey$cube_base_release() {
        return this.schemaKey;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2 = this.delegate.hashCode() * 31;
        String str = this.enterFrom;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iHashCode2 + iHashCode) * 31;
        String str2 = this.schemaKey;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        }
        return ((i + iHashCode3) * 31) + this.locked.hashCode();
    }

    public final void setSchemaKey$cube_base_release(String str) {
        this.schemaKey = str;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(PoiLynxKitDelegateModel.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.cube.precreate.model.PoiLynxKitDelegateModel");
        PoiLynxKitDelegateModel poiLynxKitDelegateModel = (PoiLynxKitDelegateModel) obj;
        if (Intrinsics.areEqual(this.delegate, poiLynxKitDelegateModel.delegate) && Intrinsics.areEqual(this.enterFrom, poiLynxKitDelegateModel.enterFrom) && Intrinsics.areEqual(this.schemaKey, poiLynxKitDelegateModel.schemaKey) && Intrinsics.areEqual(this.locked, poiLynxKitDelegateModel.locked)) {
            return true;
        }
        return false;
    }

    public PoiLynxKitDelegateModel(IPoiLynxKitDelegate delegate, String str, String str2) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        this.enterFrom = str;
        this.schemaKey = str2;
        this.locked = new AtomicBoolean(false);
    }
}
