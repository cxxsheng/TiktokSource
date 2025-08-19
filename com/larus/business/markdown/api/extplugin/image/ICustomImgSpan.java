package com.larus.business.markdown.api.extplugin.image;

import android.text.Spanned;
import android.widget.TextView;
import io.noties.markwon.core.MarkwonTheme;
import java.util.Map;

/* loaded from: classes14.dex */
public interface ICustomImgSpan {
    void LIZ(Spanned spanned, ICustomImgSpan iCustomImgSpan);

    void afterAttach(TextView textView);

    void beforeAttach(TextView textView, Spanned spanned);

    int getEndIndex();

    Integer getImgBgColor();

    int getImgCornerRadius();

    Map<String, Object> getPayload();

    boolean getReplacementTextIsLink();

    int getStartIndex();

    MarkwonTheme getTheme();

    String getUrl();

    ICustomImgWidget getWidget();

    void onDetach(TextView textView);

    void setWidget(ICustomImgWidget iCustomImgWidget);
}
