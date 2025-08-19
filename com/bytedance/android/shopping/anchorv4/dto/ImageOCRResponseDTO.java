package com.bytedance.android.shopping.anchorv4.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes53.dex */
public final class ImageOCRResponseDTO extends CommerceBaseResponse {

    @SerializedName("result")
    public final List<String> ocrTexts;

    public final List<String> getOcrTexts() {
        return this.ocrTexts;
    }
}
