package com.bytedance.android.shopping.store.repository.dto;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class StoreModuleDetailDTO extends CommerceBaseResponse {

    @SerializedName("background_img")
    public final ECUrlModel backgroundImg;

    public final StoreModuleDetailDTO copy(ECUrlModel eCUrlModel) {
        return new StoreModuleDetailDTO(eCUrlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StoreModuleDetailDTO) && Intrinsics.areEqual(this.backgroundImg, ((StoreModuleDetailDTO) obj).backgroundImg);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.backgroundImg;
        if (eCUrlModel == null) {
            return 0;
        }
        return eCUrlModel.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreModuleDetailDTO(backgroundImg=");
        sb.append(this.backgroundImg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getBackgroundImg() {
        return this.backgroundImg;
    }

    public StoreModuleDetailDTO() {
        this(null);
    }

    public StoreModuleDetailDTO(ECUrlModel eCUrlModel) {
        this.backgroundImg = eCUrlModel;
    }
}
