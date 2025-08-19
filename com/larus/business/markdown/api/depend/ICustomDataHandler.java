package com.larus.business.markdown.api.depend;

import android.text.Spanned;
import android.widget.FrameLayout;
import android.widget.TextView;
import io.noties.markwon.html.customdata.ICustomDataSpan;
import io.noties.markwon.html.customdata.ICustomDataWidget;
import java.util.Map;

/* loaded from: classes14.dex */
public interface ICustomDataHandler {
    boolean accept(String str);

    ICustomDataWidget getWidget(FrameLayout frameLayout, TextView textView, Spanned spanned, ICustomDataSpan iCustomDataSpan, Map<String, ? extends Object> map);
}
