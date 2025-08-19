package io.noties.markwon.image;

import X.C2298451ErA;
import X.RunnableC2298441Er9;
import android.text.Spanned;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import io.noties.markwon.image.AsyncDrawableScheduler;

/* loaded from: classes46.dex */
public abstract class AsyncDrawableScheduler {
    public static AsyncDrawableSpan[] LIZ(TextView textView) {
        int length;
        CharSequence text = textView.getText();
        if (text != null && (length = text.length()) != 0 && (text instanceof Spanned)) {
            return (AsyncDrawableSpan[]) ((Spanned) text).getSpans(0, length, AsyncDrawableSpan.class);
        }
        return null;
    }

    public static void unschedule(TextView textView) {
        if (textView.getTag(R.id.qix) == null) {
            return;
        }
        textView.setTag(R.id.qix, null);
        AsyncDrawableSpan[] asyncDrawableSpanArrLIZ = LIZ(textView);
        if (asyncDrawableSpanArrLIZ != null && asyncDrawableSpanArrLIZ.length > 0) {
            for (AsyncDrawableSpan asyncDrawableSpan : asyncDrawableSpanArrLIZ) {
                asyncDrawableSpan.getDrawable().LIZLLL(null);
            }
        }
    }

    public static void schedule(final TextView textView) {
        Integer num = (Integer) textView.getTag(R.id.qix);
        int iHashCode = textView.getText().hashCode();
        if (num != null && num.intValue() == iHashCode) {
            return;
        }
        textView.setTag(R.id.qix, Integer.valueOf(iHashCode));
        AsyncDrawableSpan[] asyncDrawableSpanArrLIZ = LIZ(textView);
        if (asyncDrawableSpanArrLIZ != null && asyncDrawableSpanArrLIZ.length > 0) {
            if (textView.getTag(R.id.qiv) == null) {
                View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: X.1ErB
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view) {
                        AsyncDrawableScheduler.unschedule(textView);
                        view.removeOnAttachStateChangeListener(this);
                        view.setTag(R.id.qiv, null);
                    }
                };
                textView.addOnAttachStateChangeListener(onAttachStateChangeListener);
                textView.setTag(R.id.qiv, onAttachStateChangeListener);
            }
            RunnableC2298441Er9 runnableC2298441Er9 = new RunnableC2298441Er9(textView);
            for (AsyncDrawableSpan asyncDrawableSpan : asyncDrawableSpanArrLIZ) {
                AsyncDrawable drawable = asyncDrawableSpan.getDrawable();
                drawable.LIZLLL(new C2298451ErA(textView, runnableC2298441Er9, drawable.getBounds()));
            }
        }
    }
}
