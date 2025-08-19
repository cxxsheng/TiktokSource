package com.ixigua.utility;

import X.InterfaceC19837112cg;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public class XGUIUtils {
    public static int LIZ = -1;
    public static int LIZIZ = -1;

    public static boolean isAboveLollipop() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Activity safeCastActivity(Context context) {
        if (context == 0) {
            return null;
        }
        if (Activity.class.isInstance(context)) {
            return (Activity) context;
        }
        if (InterfaceC19837112cg.class.isInstance(context)) {
            return ((InterfaceC19837112cg) context).getActivity();
        }
        if (!ContextWrapper.class.isInstance(context)) {
            return null;
        }
        return safeCastActivity(((ContextWrapper) context).getBaseContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String getDisplayCount(long j) {
        String str;
        String strRelease;
        String str2 = "";
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            strRelease = String.valueOf(j);
        } else if (j < 100000000) {
            str = "万";
            if (j < 11000.0d) {
                str2 = "万";
                strRelease = ProfileManager.VERSION;
            } else {
                long j2 = (j * 10) / ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                if (j2 % 10 == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(j2 / 10);
                    sb.append("");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = String.format("%.1f", Float.valueOf(j2 / 10.0f));
                }
                Pair pair = new Pair(strRelease, str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) pair.first);
                sb2.append((String) pair.second);
                return StringBuilderCache.release(sb2);
            }
        } else {
            str = "亿";
            if (j < 1.1E8d) {
                str2 = "亿";
                strRelease = ProfileManager.VERSION;
            } else {
                long j3 = (j * 10) / 100000000;
                if (j3 % 10 == 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(j3 / 10);
                    sb3.append("");
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    strRelease = String.format("%.1f", Float.valueOf(j3 / 10.0f));
                }
                Pair pair2 = new Pair(strRelease, str);
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append((String) pair2.first);
                sb22.append((String) pair2.second);
                return StringBuilderCache.release(sb22);
            }
        }
        str = str2;
        Pair pair22 = new Pair(strRelease, str);
        StringBuilder sb222 = StringBuilderCache.get();
        sb222.append((String) pair22.first);
        sb222.append((String) pair22.second);
        return StringBuilderCache.release(sb222);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isConcaveScreen(android.content.Context r8) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.utility.XGUIUtils.isConcaveScreen(android.content.Context):boolean");
    }

    public static int dp2Px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void getPosition(int[] iArr, View view, View view2) {
        Object parent;
        if (iArr != null && iArr.length >= 2) {
            iArr[1] = 0;
            iArr[0] = 0;
            if (view == null || view2 == null) {
                return;
            }
            do {
                int scrollX = iArr[0] - view2.getScrollX();
                iArr[0] = scrollX;
                iArr[0] = scrollX + view2.getLeft();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = iArr[1] - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view2);
                iArr[1] = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                iArr[1] = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + view2.getTop();
                parent = view2.getParent();
                if (parent instanceof View) {
                    view2 = (View) parent;
                } else {
                    iArr[1] = 0;
                    iArr[0] = 0;
                    return;
                }
            } while (parent != view);
            return;
        }
        throw new IllegalArgumentException("location must be an array of two integers");
    }

    public static void updatePadding(View view, int i, int i2, int i3, int i4) {
        if (view == null) {
            return;
        }
        int paddingLeft = view.getPaddingLeft();
        int paddingTop = view.getPaddingTop();
        int paddingRight = view.getPaddingRight();
        int paddingBottom = view.getPaddingBottom();
        if (i == -3) {
            i = paddingLeft;
        }
        if (i2 == -3) {
            i2 = paddingTop;
        }
        if (i3 == -3) {
            i3 = paddingRight;
        }
        if (i4 == -3) {
            i4 = paddingBottom;
        }
        if (paddingLeft == i && paddingTop == i2 && paddingRight == i3 && paddingBottom == i4) {
            return;
        }
        view.setPadding(i, i2, i3, i4);
    }
}
