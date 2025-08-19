package com.ss.android.ugc.aweme.textcorrection;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes13.dex */
public final class TextCorrectionResponse extends BaseResponse {
    public List<String> data;

    public final List<String> getData() {
        return this.data;
    }

    public TextCorrectionResponse() {
        this(null);
    }

    public final void setData(List<String> list) {
        this.data = list;
    }

    public TextCorrectionResponse(List<String> list) {
        this.data = list;
    }
}
