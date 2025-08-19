package com.larus.business.markdown.api.extplugin.image;

import android.graphics.Rect;
import android.text.Spanned;
import android.util.Size;
import android.view.View;
import android.widget.TextView;
import java.util.Map;

/* loaded from: classes14.dex */
public interface ICustomImgWidget {
    void LIZ(Spanned spanned, ICustomImgSpan iCustomImgSpan);

    View asView();

    Size bindData(TextView textView, Spanned spanned, ICustomImgSpan iCustomImgSpan, Rect rect, Map<String, ? extends Object> map);
}
