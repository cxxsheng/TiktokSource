package com.ss.android.ugc.aweme.search.helper;

import X.C1181120gjT;
import X.C1209850hTo;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.Touch;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchSpanLinkMovementMethod extends LinkMovementMethod {
    public static final Lazy<SearchSpanLinkMovementMethod> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(759));
    public int LIZ = -1;
    public int LIZIZ = -1;

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action == 1) {
            }
            return Touch.onTouchEvent(widget, buffer, event);
        }
        this.LIZ = (int) event.getX();
        this.LIZIZ = (int) event.getY();
        ClickableSpan clickableSpan = (ClickableSpan) C1209850hTo.LIZ(event, widget, ClickableSpan.class);
        if (clickableSpan != null) {
            if (action != 0) {
                int x = (int) event.getX();
                int y = (int) event.getY();
                if (Math.abs(x - this.LIZ) <= 10 && Math.abs(y - this.LIZIZ) <= 10) {
                    clickableSpan.onClick(widget);
                } else {
                    C1181120gjT.LIZ("SearchLog", "EditText's span has moved");
                }
                this.LIZ = -1;
                this.LIZIZ = -1;
                return true;
            }
            Selection.setSelection(buffer, buffer.getSpanStart(clickableSpan), buffer.getSpanEnd(clickableSpan));
            return true;
        }
        Selection.removeSelection(buffer);
        return Touch.onTouchEvent(widget, buffer, event);
    }
}
