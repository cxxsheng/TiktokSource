package com.ss.android.ugc.aweme.ui;

import O.O;
import X.C1132940fTl;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes19.dex */
public final class UIExtKt {
    public static final Activity LIZJ(View view) {
        View view2;
        if (view == null) {
            return null;
        }
        Activity activity = getActivity(view);
        if (activity == null) {
            Object parent = view.getParent();
            if (!(parent instanceof View) || (view2 = (View) parent) == null) {
                return null;
            }
            return LIZJ(view2);
        }
        return activity;
    }

    public static final void LJ(View view) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);
        if (view != null) {
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        }
    }

    public static final Integer LJI(String str) {
        try {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ui.uie", "pacolfhexstr", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("text_view_config", "parseColorFromHexString failed, str=" + str + ", t=" + th);
            return null;
        }
    }

    public static final Activity getActivity(View view) {
        if (view == null) {
            return null;
        }
        Context context = view.getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        if (!(baseContext instanceof Activity)) {
            return null;
        }
        return (Activity) baseContext;
    }

    public static final Typeface LIZLLL(String fontName) {
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ui.uie", "gfonty", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("text_view_config", O.C("getFontType error, msg = ", e.getMessage()));
        }
        if (Intrinsics.areEqual(fontName, FontType.DOUYIN_NUMBER_EXTRA_BOLD.getFontName())) {
            return ResourcesCompat.getFont(AppContextManager.INSTANCE.getApplicationContext(), R.font.__res_0x7f090005);
        }
        if (Intrinsics.areEqual(fontName, FontType.DOUYIN_NUMBER_EXTRA_MEDIUM.getFontName())) {
            return ResourcesCompat.getFont(AppContextManager.INSTANCE.getApplicationContext(), R.font.__res_0x7f090013);
        }
        if (Intrinsics.areEqual(fontName, FontType.DOUYIN_PING_FANG.getFontName())) {
            return Typeface.create("PingFang SC", 0);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Integer LJFF(float r11, java.lang.String r12) {
        /*
            r2 = 0
            r10 = 0
            r5 = r12
            if (r5 == 0) goto Ld
            int r0 = r5.length()     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto Ld
            r0 = 0
            goto Le
        Ld:
            r0 = 1
        Le:
            if (r0 != 0) goto L79
            java.lang.String r1 = "#"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r5, r1, r2, r0, r10)     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L79
            java.lang.String r6 = "#"
            java.lang.String r7 = ""
            r8 = 0
            r9 = 4
            java.lang.String r1 = kotlin.text.StringsKt.replace$default(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L48
            r0 = 16
            kotlin.text.CharsKt.checkRadix(r0)     // Catch: java.lang.Throwable -> L48
            r0 = 16
            int r3 = java.lang.Integer.parseInt(r1, r0)     // Catch: java.lang.Throwable -> L48
            r0 = 16711680(0xff0000, float:2.3418052E-38)
            r0 = r0 & r3
            int r2 = r0 >> 16
            r0 = 65280(0xff00, float:9.1477E-41)
            r0 = r0 & r3
            int r1 = r0 >> 8
            r0 = 255(0xff, float:3.57E-43)
            r3 = r3 & r0
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L48
            float r0 = r0 * r11
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L48
            int r0 = android.graphics.Color.argb(r0, r2, r1, r3)     // Catch: java.lang.Throwable -> L48
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L48
            return r10
        L48:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ui.uie"
            java.lang.String r0 = "pacolfhexstr"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "parseColorFromHexString failed, str="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", alpha="
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = ", t="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "text_view_config"
            com.ss.android.agilelogger.ALog.e(r0, r1)
        L79:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ui.UIExtKt.LJFF(float, java.lang.String):java.lang.Integer");
    }

    public static final CharSequence LIZ(float f, List list) {
        String strLIZJ;
        boolean z;
        boolean z2;
        int i;
        Typeface typefaceLIZLLL;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1132940fTl c1132940fTl = (C1132940fTl) it.next();
                if (c1132940fTl != null) {
                    try {
                        strLIZJ = c1132940fTl.LIZJ();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ui.uie", "gespa1str", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("append string failed: textAttr=");
                        sb.append(c1132940fTl);
                        sb.append(", t=");
                        sb.append(th);
                        ALog.e("text_view_config", StringBuilderCache.release(sb));
                    }
                } else {
                    strLIZJ = null;
                }
                boolean z3 = true;
                if (strLIZJ != null && strLIZJ.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    SpannableString spannableString = new SpannableString(strLIZJ);
                    String strLIZLLL = c1132940fTl.LIZLLL();
                    if (strLIZLLL != null && strLIZLLL.length() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1132940fTl.LIZLLL())), 0, strLIZJ.length(), 33);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(c1132940fTl.LJ() * f), true), 0, strLIZJ.length(), 33);
                    if (c1132940fTl.LIZIZ()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(i), 0, strLIZJ.length(), 33);
                    String strLIZ = c1132940fTl.LIZ();
                    if (strLIZ != null && strLIZ.length() != 0) {
                        z3 = false;
                    }
                    if (!z3 && (typefaceLIZLLL = LIZLLL(strLIZ)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CustomTypefaceSpan(typefaceLIZLLL), 0, strLIZJ.length(), 33);
                    }
                    spannableStringBuilder.append((CharSequence) spannableString);
                }
            }
        }
        return spannableStringBuilder;
    }
}
