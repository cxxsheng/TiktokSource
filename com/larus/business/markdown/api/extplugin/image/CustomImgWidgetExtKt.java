package com.larus.business.markdown.api.extplugin.image;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CustomImgWidgetExtKt {
    public static final void clearWidgetCache(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        viewGroup.setTag(R.id.pp5, null);
    }
}
