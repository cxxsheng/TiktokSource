package io.noties.markwon.html.customdata;

import android.text.Spanned;
import android.widget.TextView;

/* loaded from: classes20.dex */
public interface ICustomDataSpan {
    void LIZ(TextView textView);

    void afterAttach(TextView textView);

    void beforeAttach(TextView textView, Spanned spanned);

    String getDataExtra();

    String getDataTag();

    String getDataType();

    String getDataValue();

    String getDataValueId();

    void onDetach(TextView textView);

    void onRecycle(TextView textView);

    void setNeedRefresh(boolean z);
}
