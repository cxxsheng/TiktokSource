package io.noties.markwon.html.customdata;

import android.text.Spanned;
import android.util.Size;
import android.view.View;
import android.widget.TextView;
import java.util.Map;

/* loaded from: classes14.dex */
public interface ICustomDataWidget {

    public static final class DefaultImpls {
        public static void onRecycle(ICustomDataWidget iCustomDataWidget) {
        }

        public static Size onReuse(ICustomDataWidget iCustomDataWidget, TextView textView, ICustomDataSpan iCustomDataSpan, Map<String, ? extends Object> map) {
            return null;
        }
    }

    View asView();

    Size bindData(TextView textView, Spanned spanned, ICustomDataSpan iCustomDataSpan, int i, Map<String, ? extends Object> map);

    void onRecycle();

    Size onReuse(TextView textView, ICustomDataSpan iCustomDataSpan, Map<String, ? extends Object> map);
}
