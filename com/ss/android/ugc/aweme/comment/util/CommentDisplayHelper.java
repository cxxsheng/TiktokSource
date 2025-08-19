package com.ss.android.ugc.aweme.comment.util;

import X.C1HGI;
import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class CommentDisplayHelper {
    static {
        new CommentDisplayHelper();
    }

    @JvmStatic
    public static final String getDisplayCount(Long l) {
        if (l != null) {
            l.longValue();
            String strLIZIZ = C1HGI.LIZIZ(l.longValue());
            if (strLIZIZ != null) {
                return strLIZIZ;
            }
        }
        return "0";
    }

    @JvmStatic
    public static final void LIZ(final View view, final int i, final int i2, final int i3, final int i4) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        final View view2 = (View) parent;
        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.04A2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Rect rect = new Rect();
                view.setEnabled(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                rect.top -= i;
                rect.bottom += i2;
                rect.left -= i3;
                rect.right += i4;
                view2.setTouchDelegate(new TouchDelegate(rect, view));
            }
        });
    }
}
