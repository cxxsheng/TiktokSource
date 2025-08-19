package com.ss.android.ugc.aweme.comment.util;

import X.C1052230dNa;
import X.C1059240dYt;
import android.content.Context;
import android.os.IBinder;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentKeyboardUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(214));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(215));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(216));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(217));
    public static int LJ;

    public static int LIZIZ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    public static Keva LIZJ() {
        Object value = LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    static {
        LJ = (int) (((ScreenUtils.getScreenHeight((Context) r2.getValue()) - ScreenUtils.getNavigationBarHeight((Context) r2.getValue())) - ScreenUtils.getStatusBarHeight()) * 0.75f);
    }

    @JvmStatic
    public static final void LIZ(Context context, CommentMentionEditText commentMentionEditText) {
        InputMethodManager inputMethodManager;
        if (commentMentionEditText != null) {
            Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            boolean zHideSoftInputFromWindow = false;
            if (!((InputMethodManager) systemService).hideSoftInputFromWindow(commentMentionEditText.getWindowToken(), 0)) {
                Object systemService2 = null;
                if (context != null) {
                    systemService2 = context.getSystemService("input_method");
                }
                if ((systemService2 instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService2) != null) {
                    zHideSoftInputFromWindow = inputMethodManager.hideSoftInputFromWindow(commentMentionEditText.getWindowToken(), 0);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Application BaseKeyboardPanel#hide fail retry by fragment context ");
                sb.append(zHideSoftInputFromWindow);
                C1052230dNa.LIZJ(StringBuilderCache.release(sb));
            }
        }
    }

    @JvmStatic
    public static final int LIZLLL(boolean z, boolean z2) {
        int i;
        int i2;
        if (z) {
            i = LIZJ().getInt("keyboard_height_landscape", ((Number) LIZ.getValue()).intValue());
        } else {
            i = LIZJ().getInt("keyboard_height_portrait", LIZIZ());
            if (!z2 && i < (i2 = (int) (Constants.LIZJ * 299.5d))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("KBUtils getKeyboardHeight: panelMinHeight=");
                sb.append(i2);
                C1052230dNa.LIZJ(StringBuilderCache.release(sb));
                i = i2;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KBUtils getKeyboardHeight: ");
        sb2.append(i);
        sb2.append(", isLand=");
        sb2.append(z);
        sb2.append(", showingKB=");
        sb2.append(z2);
        C1052230dNa.LIZJ(StringBuilderCache.release(sb2));
        return i;
    }

    @JvmStatic
    public static final void LJFF(FragmentActivity fragmentActivity, CommentMentionEditText commentMentionEditText) {
        Object systemService;
        boolean zShowSoftInput;
        InputMethodManager inputMethodManager;
        Object systemService2 = AppContextManager.INSTANCE.getApplicationContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        if (!((InputMethodManager) systemService2).showSoftInput(commentMentionEditText, 1)) {
            IBinder windowToken = null;
            if (fragmentActivity != null) {
                systemService = fragmentActivity.getSystemService("input_method");
            } else {
                systemService = null;
            }
            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                zShowSoftInput = inputMethodManager.showSoftInput(commentMentionEditText, 1);
            } else {
                zShowSoftInput = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Application BaseKeyboardPanel#hide openKeyboardImplicit retry by fragment context ");
            sb.append(zShowSoftInput);
            sb.append(' ');
            if (commentMentionEditText != null) {
                windowToken = commentMentionEditText.getWindowToken();
            }
            sb.append(windowToken);
            C1052230dNa.LIZJ(StringBuilderCache.release(sb));
        }
    }

    @JvmStatic
    public static final void LJI(FragmentActivity fragmentActivity, int i, boolean z, boolean z2) {
        int iLIZIZ;
        if (i <= 100) {
            return;
        }
        if (z) {
            if (C1059240dYt.LIZ()) {
                Lazy lazy = LIZLLL;
                LJ = (int) (((ScreenUtils.getScreenHeight((Context) lazy.getValue()) - ScreenUtils.getNavigationBarHeight((Context) lazy.getValue())) - ScreenUtils.getStatusBarHeight()) * 0.75f);
            }
            if (fragmentActivity != null) {
                LJ = (int) (UIUtils.getScreenHeight(fragmentActivity) * 0.75f);
            }
            if (z2) {
                iLIZIZ = Constants.LJIILLIIL + i;
            } else {
                iLIZIZ = i;
            }
            if (!C1059240dYt.LIZ() && iLIZIZ < LIZIZ()) {
                iLIZIZ = LIZIZ();
            }
            LIZJ().storeInt("keyboard_height_portrait", iLIZIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KBUtils saveKeyboardHeight: ");
            sb.append(iLIZIZ);
            sb.append(", kbH=");
            sb.append(i);
            sb.append(", dp40=");
            sb.append(Constants.LJIILLIIL);
            sb.append(", isAddDp40=");
            sb.append(z2);
            sb.append(", sysMax=");
            sb.append(LJ);
            sb.append(", defPort=");
            sb.append(LIZIZ());
            C1052230dNa.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        Lazy lazy2 = LIZ;
        int iMax = Math.max(i, ((Number) lazy2.getValue()).intValue());
        LIZJ().storeInt("keyboard_height_landscape", iMax);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KBUtils saveKeyboardHeight: ");
        sb2.append(iMax);
        sb2.append(", kbH=");
        sb2.append(i);
        sb2.append(", defLand=");
        sb2.append(((Number) lazy2.getValue()).intValue());
        C1052230dNa.LIZJ(StringBuilderCache.release(sb2));
    }
}
