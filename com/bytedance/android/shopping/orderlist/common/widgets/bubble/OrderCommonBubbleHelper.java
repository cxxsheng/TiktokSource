package com.bytedance.android.shopping.orderlist.common.widgets.bubble;

import X.C362720E3v;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.common.utility.UIUtils;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonBubbleHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static PopupWindow LIZ(C362720E3v info, final Function0 function0) {
        Point point;
        Intrinsics.checkNotNullParameter(info, "info");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderCommonBubbleHelper", AFLambdaS303S0000000_7.get$arr$(489));
        BubbleContainer bubbleContainer = new BubbleContainer(info.LIZ);
        BubbleOrientation bubbleOrientation = info.LJIIIIZZ;
        BubbleOrientation bubbleOrientation2 = BubbleOrientation.BOTTOM;
        if (bubbleOrientation == bubbleOrientation2) {
            Point pointLIZ = info.LIZ();
            point = new Point(pointLIZ.x - ((info.LIZLLL + (info.LJII * 2)) / 2), pointLIZ.y);
            if (point.y > UIUtils.getScreenHeight(info.LIZ)) {
                info.LJIIIIZZ = BubbleOrientation.TOP;
                Point pointLIZIZ = info.LIZIZ();
                point = new Point(pointLIZIZ.x - ((info.LIZLLL + (info.LJII * 2)) / 2), (pointLIZIZ.y - info.LJ) - info.LJI);
            }
        } else {
            int statusBarHeight = StatusBarUtils.getStatusBarHeight(info.LIZ);
            Point pointLIZIZ2 = info.LIZIZ();
            point = new Point(pointLIZIZ2.x - ((info.LIZLLL + (info.LJII * 2)) / 2), (pointLIZIZ2.y - info.LJ) - info.LJI);
            if (point.y < statusBarHeight) {
                info.LJIIIIZZ = bubbleOrientation2;
                Point pointLIZ2 = info.LIZ();
                point = new Point(pointLIZ2.x - ((info.LIZLLL + (info.LJII * 2)) / 2), pointLIZ2.y);
            }
        }
        info.LJIIIZ.set(point.x, point.y);
        if (info.LJIIIIZZ == bubbleOrientation2) {
            bubbleContainer.b.setVisibility(0);
            bubbleContainer.c.setVisibility(8);
            BubbleContainer.LIZ(bubbleContainer.b, info);
        } else {
            bubbleContainer.b.setVisibility(8);
            bubbleContainer.c.setVisibility(0);
            BubbleContainer.LIZ(bubbleContainer.c, info);
        }
        ViewGroup.LayoutParams layoutParams = bubbleContainer.b.getLayoutParams();
        layoutParams.width = info.LJFF;
        layoutParams.height = info.LJI;
        ViewGroup.LayoutParams layoutParams2 = bubbleContainer.c.getLayoutParams();
        layoutParams2.width = info.LJFF;
        layoutParams2.height = info.LJI;
        ViewGroup viewGroup = bubbleContainer.a;
        int i = info.LJII;
        viewGroup.setPadding(i, i, i, i);
        bubbleContainer.d.addView(info.LIZIZ);
        bubbleContainer.e.setShadowRadius(Math.max(info.LJII, info.LJI));
        PopupWindow popupWindow = new PopupWindow((View) bubbleContainer, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        Point point2 = info.LJIIIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, info.LIZJ, 0, point2.x, point2.y);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0E3w
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        return popupWindow;
    }
}
