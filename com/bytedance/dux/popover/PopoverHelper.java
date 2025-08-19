package com.bytedance.dux.popover;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class PopoverHelper {
    public static final PopoverHelper LIZ = new PopoverHelper();

    public final void autoOffsetShow(DuxPopover popover, View anchor, int i, boolean z, int i2, int i3) {
        Intrinsics.checkNotNullParameter(popover, "popover");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchor, iArr);
        int i4 = iArr[0];
        int i5 = iArr[1];
        popover.LJIIZILJ(i);
        int[] iArrLJ = DuxPopover.LJ(popover, z, i, anchor.getMeasuredWidth(), anchor.getMeasuredHeight());
        popover.LJIIZILJ(3);
        if (i != 48 && i != 80) {
            popover.LJIIZILJ(i);
            int iLJIIIZ = popover.LJIIIZ();
            popover.LJIIZILJ(3);
            Context context = anchor.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLIZIZ = DuxUnitExtensionKt.LIZIZ(context);
            int i6 = iArrLJ[1];
            int i7 = i5 + i6;
            if (i7 < 0) {
                popover.show(anchor, i, z, i7, i2, (-i5) - i6);
                return;
            }
            int i8 = i7 + iLJIIIZ;
            if (i8 > iLIZIZ) {
                popover.show(anchor, i, z, i8 - iLIZIZ, i2, iLIZIZ - i8);
                return;
            } else {
                popover.show(anchor, i, z);
                return;
            }
        }
        popover.LJIIZILJ(i);
        int measuredWidth = popover.getMeasuredWidth();
        popover.LJIIZILJ(3);
        Context context2 = anchor.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iLIZJ = DuxUnitExtensionKt.LIZJ(context2);
        int i9 = iArrLJ[0];
        int i10 = i4 + i9;
        if (i10 < 0) {
            popover.show(anchor, i, z, i10, (-i4) - i9, i3);
            return;
        }
        int i11 = i10 + measuredWidth;
        if (i11 > iLIZJ) {
            popover.show(anchor, i, z, i11 - iLIZJ, iLIZJ - i11, i3);
        } else {
            popover.show(anchor, i, z);
        }
    }

    public final void showPopoverSmartly(DuxPopover popover, View anchor, int i, boolean z, float f, int i2, int i3, boolean z2) {
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(popover, "popover");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchor, iArr);
        int i4 = iArr[0];
        int i5 = iArr[1];
        popover.LJIIZILJ(i);
        popover.setXOffset(i2);
        popover.LJIIIZ = i3;
        popover.LJIILLIIL = true;
        int[] iArrLJ = DuxPopover.LJ(popover, z, i, anchor.getMeasuredWidth(), anchor.getMeasuredHeight());
        popover.LJIIZILJ(3);
        if (i != 48 && i != 80) {
            popover.LJIIZILJ(i);
            int iLJIIIZ = popover.LJIIIZ();
            int measuredWidth = popover.getMeasuredWidth();
            popover.LJIIZILJ(3);
            Context context = anchor.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLIZIZ = DuxUnitExtensionKt.LIZIZ(context);
            Context context2 = anchor.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iLIZJ = DuxUnitExtensionKt.LIZJ(context2);
            int i6 = i4 + iArrLJ[0];
            if (i6 + i2 < 0) {
                if (z2) {
                    showPopoverSmartly(popover, anchor, 48, z, f, -i3, -Math.abs(i2), true);
                    return;
                } else {
                    showPopoverSmartly(popover, anchor, 5, z, f, -i2, i3, true);
                    return;
                }
            }
            if (i6 + measuredWidth + i2 > iLIZJ) {
                if (z2) {
                    showPopoverSmartly(popover, anchor, 48, z, f, -i3, -Math.abs(i2), true);
                    return;
                } else {
                    showPopoverSmartly(popover, anchor, 3, z, f, -i2, i3, true);
                    return;
                }
            }
            int i7 = iArrLJ[1] + i5;
            if (i7 < 0) {
                if (z) {
                    showPopoverSmartly(popover, anchor, i, false, f, i2, i3, true);
                    return;
                } else if (f == 0.0f && i2 == 0 && i3 == 0) {
                    popover.show(anchor, i, z, (i5 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) + anchor.getHeight(), i2, (-i5) - iArrLJ[1]);
                    return;
                } else {
                    showPopoverSmartly(popover, anchor, i, z, 0.0f, 0, 0, false);
                    return;
                }
            }
            if (i7 + iLJIIIZ > iLIZIZ) {
                if (z) {
                    showPopoverSmartly(popover, anchor, i, false, f, i2, i3, true);
                    return;
                } else if (f == 0.0f && i2 == 0 && i3 == 0) {
                    popover.show(anchor, i, z, -(((iLIZIZ - (anchor.getHeight() + i5)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) + (anchor.getHeight() / 2)), i2, iLIZIZ - ((i5 + iArrLJ[1]) + iLJIIIZ));
                    return;
                } else {
                    showPopoverSmartly(popover, anchor, i, z, 0.0f, 0, 0, false);
                    return;
                }
            }
            popover.show(anchor, i, z, f, i2, i3);
            return;
        }
        popover.LJIIZILJ(i);
        int iLJIIIZ2 = popover.LJIIIZ();
        int measuredWidth2 = popover.getMeasuredWidth();
        popover.LJIIZILJ(3);
        Context context3 = anchor.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iLIZIZ2 = DuxUnitExtensionKt.LIZIZ(context3);
        Context context4 = anchor.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        int iLIZJ2 = DuxUnitExtensionKt.LIZJ(context4);
        int i8 = i5 + iArrLJ[1];
        if (i8 < 0 && !z2) {
            showPopoverSmartly(popover, anchor, 80, z, f, i2, -i3, true);
            return;
        }
        if (i8 + iLJIIIZ2 > iLIZIZ2 && !z2) {
            showPopoverSmartly(popover, anchor, 48, z, f, i2, -i3, true);
            return;
        }
        int i9 = iArrLJ[0] + i4;
        if (i9 < 0) {
            if (z) {
                showPopoverSmartly(popover, anchor, i, false, f, i2, i3, true);
                return;
            }
            if (f == 0.0f && i2 == 0 && i3 == 0) {
                popover.show(anchor, i, z, (((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + i4) + (anchor.getMeasuredWidth() / 2)) - popover.LJI()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), ((-(i4 + iArrLJ[0])) - popover.LJI()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), i3);
                return;
            }
            showPopoverSmartly(popover, anchor, i, z, 0.0f, 0, 0, false);
            return;
        }
        if (i9 + measuredWidth2 > iLIZJ2) {
            if (z) {
                showPopoverSmartly(popover, anchor, i, false, f, i2, i3, true);
                return;
            }
            if (!popover.LJJJJIZL && (f != 0.0f || i2 != 0 || i3 != 0)) {
                showPopoverSmartly(popover, anchor, i, z, 0.0f, 0, 0, false);
                return;
            }
            int measuredWidth3 = (iLIZJ2 - popover.getMeasuredWidth()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (popover.LJJJJIZL) {
                numberValueOf = Float.valueOf(((anchor.getWidth() / 2) + i4) - (measuredWidth3 / 2.0f));
            } else {
                numberValueOf = Integer.valueOf(((((anchor.getWidth() / 2) + i4) - measuredWidth3) - popover.LJI()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            popover.show(anchor, i, z, numberValueOf.floatValue(), (iLIZJ2 - (((i4 + iArrLJ[0]) + measuredWidth2) - popover.LJI())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), i3);
            return;
        }
        popover.show(anchor, i, z, f, i2, i3);
    }

    public final void showPopoverSmartlyEdge(DuxPopover popover, View anchor, int i, boolean z, float f, int i2, int i3, boolean z2) {
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(popover, "popover");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchor, iArr);
        int i4 = iArr[0];
        int i5 = iArr[1];
        popover.LJIIZILJ(i);
        popover.setXOffset(i2);
        popover.LJIIIZ = i3;
        popover.LJIILLIIL = true;
        int[] iArrLJ = DuxPopover.LJ(popover, z, i, anchor.getMeasuredWidth(), anchor.getMeasuredHeight());
        popover.LJIIZILJ(3);
        if (i != 48 && i != 80) {
            popover.LJIIZILJ(i);
            int iLJIIIZ = popover.LJIIIZ();
            int measuredWidth = popover.getMeasuredWidth();
            popover.LJIIZILJ(3);
            Context context = anchor.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLIZIZ = DuxUnitExtensionKt.LIZIZ(context);
            Context context2 = anchor.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iLIZJ = DuxUnitExtensionKt.LIZJ(context2);
            int i6 = i4 + iArrLJ[0];
            if (i6 + i2 < 0) {
                if (z2) {
                    showPopoverSmartlyEdge(popover, anchor, 48, z, f, -i3, -Math.abs(i2), true);
                    return;
                } else {
                    showPopoverSmartlyEdge(popover, anchor, 5, z, f, -i2, i3, true);
                    return;
                }
            }
            if (i6 + measuredWidth + i2 > iLIZJ) {
                if (z2) {
                    showPopoverSmartlyEdge(popover, anchor, 48, z, f, -i3, -Math.abs(i2), true);
                    return;
                } else {
                    showPopoverSmartlyEdge(popover, anchor, 3, z, f, -i2, i3, true);
                    return;
                }
            }
            int i7 = iArrLJ[1] + i5;
            if (i7 < 0) {
                if (z) {
                    showPopoverSmartlyEdge(popover, anchor, i, false, f, i2, i3, true);
                    return;
                } else if (f == 0.0f && i2 == 0 && i3 == 0) {
                    popover.show(anchor, i, z, (i5 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) + anchor.getHeight(), i2, (-i5) - iArrLJ[1]);
                    return;
                } else {
                    showPopoverSmartlyEdge(popover, anchor, i, z, 0.0f, 0, 0, false);
                    return;
                }
            }
            if (i7 + iLJIIIZ > iLIZIZ) {
                if (z) {
                    showPopoverSmartlyEdge(popover, anchor, i, false, f, i2, i3, true);
                    return;
                } else if (f == 0.0f && i2 == 0 && i3 == 0) {
                    popover.show(anchor, i, z, -(((iLIZIZ - (anchor.getHeight() + i5)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) + (anchor.getHeight() / 2)), i2, iLIZIZ - ((i5 + iArrLJ[1]) + iLJIIIZ));
                    return;
                } else {
                    showPopoverSmartlyEdge(popover, anchor, i, z, 0.0f, 0, 0, false);
                    return;
                }
            }
            popover.show(anchor, i, z, f, i2, i3);
            return;
        }
        popover.LJIIZILJ(i);
        int iLJIIIZ2 = popover.LJIIIZ();
        int measuredWidth2 = popover.getMeasuredWidth();
        popover.LJIIZILJ(3);
        Context context3 = anchor.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iLIZIZ2 = DuxUnitExtensionKt.LIZIZ(context3);
        Context context4 = anchor.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        int iLIZJ2 = DuxUnitExtensionKt.LIZJ(context4);
        int i8 = i5 + iArrLJ[1];
        if (i8 < 0 && !z2) {
            showPopoverSmartlyEdge(popover, anchor, 80, z, f, i2, -i3, true);
            return;
        }
        if (i8 + iLJIIIZ2 > iLIZIZ2 && !z2) {
            showPopoverSmartlyEdge(popover, anchor, 48, z, f, i2, -i3, true);
            return;
        }
        int i9 = iArrLJ[0] + i4;
        if (i9 < 0) {
            if (z) {
                showPopoverSmartlyEdge(popover, anchor, i, false, f, i2, i3, true);
                return;
            }
            if (f == 0.0f && i2 == 0 && i3 == 0) {
                popover.show(anchor, i, z, (((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + i4) + (anchor.getMeasuredWidth() / 2)) - popover.LJI()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), ((-(i4 + iArrLJ[0])) - popover.LJI()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), i3);
                return;
            }
            showPopoverSmartlyEdge(popover, anchor, i, z, 0.0f, 0, 0, false);
            return;
        }
        if (i9 + measuredWidth2 > iLIZJ2) {
            if (z) {
                showPopoverSmartlyEdge(popover, anchor, i, false, f, i2, i3, true);
                return;
            }
            if (!popover.LJJJJIZL && (f != 0.0f || i2 != 0 || i3 != 0)) {
                showPopoverSmartlyEdge(popover, anchor, i, z, 0.0f, 0, 0, false);
                return;
            }
            int measuredWidth3 = (iLIZJ2 - popover.getMeasuredWidth()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (popover.LJJJJIZL) {
                numberValueOf = Float.valueOf(((anchor.getWidth() / 2) + i4) - (measuredWidth3 / 2.0f));
            } else {
                numberValueOf = Integer.valueOf(((((anchor.getWidth() / 2) + i4) - measuredWidth3) - popover.LJI()) + 10);
            }
            popover.show(anchor, i, z, numberValueOf.floatValue(), (iLIZJ2 - (((i4 + iArrLJ[0]) + measuredWidth2) - popover.LJI())) + 10, i3);
            return;
        }
        popover.show(anchor, i, z, f, i2, i3);
    }
}
