package com.ss.android.ugc.aweme.teen.search.api.model;

import android.text.TextUtils;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class TeenSearchRequestParamKt {
    public static final String getLegalKeyword(TeenSearchRequestParam teenSearchRequestParam) {
        if (isKeywordILLegal(teenSearchRequestParam) || teenSearchRequestParam == null) {
            return null;
        }
        return teenSearchRequestParam.getKeyword();
    }

    public static final boolean isKeywordILLegal(TeenSearchRequestParam teenSearchRequestParam) {
        if (teenSearchRequestParam != null && !TextUtils.isEmpty(teenSearchRequestParam.getKeyword()) && !TextUtils.isEmpty(StringsKt__StringsKt.trim((CharSequence) teenSearchRequestParam.getKeyword()).toString())) {
            return false;
        }
        return true;
    }
}
