package com.ss.android.ecom.pigeon.user.dto;

import X.C1099620ec1;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class DarenInfo {
    public static final /* synthetic */ int LIZIZ = 0;

    @SerializedName("service_entity_info")
    public final C1099620ec1 LIZ;

    public final String getAuthorId() {
        return this.LIZ.LIZ();
    }

    public final JSONObject getExt() {
        return this.LIZ.LIZIZ();
    }

    public final String getLogo() {
        return this.LIZ.LIZLLL();
    }

    public final String getPigeonShopId() {
        return this.LIZ.LIZJ();
    }

    public final String getShopName() {
        return this.LIZ.LJ();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DarenInfo(pigeonShopId='");
        sb.append(getPigeonShopId());
        sb.append("', logo='");
        sb.append(getLogo());
        sb.append("', shopName='");
        sb.append(getShopName());
        sb.append("', authorId='");
        sb.append(getAuthorId());
        sb.append("', ext=");
        sb.append(getExt());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public DarenInfo(C1099620ec1 serviceEntityInfo) {
        Intrinsics.checkNotNullParameter(serviceEntityInfo, "serviceEntityInfo");
        this.LIZ = serviceEntityInfo;
    }
}
