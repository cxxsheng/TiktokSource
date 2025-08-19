package com.lynx.tasm.behavior.ui.list;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;

/* loaded from: classes32.dex */
public class ScrollContainerDrawHelper {
    public Rect mUiBound;

    public void setUiBound(Rect rect) {
        this.mUiBound = rect;
    }

    public Path getClipPath(View view) {
        if (view == null) {
            return null;
        }
        Path path = new Path();
        Drawable background = view.getBackground();
        int scrollX = view.getScrollX();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
        int width = view.getWidth();
        int height = view.getHeight();
        if (background instanceof BackgroundDrawable) {
            BackgroundDrawable backgroundDrawable = (BackgroundDrawable) background;
            RectF directionAwareBorderInsets = backgroundDrawable.getDirectionAwareBorderInsets();
            BorderRadius borderRadius = backgroundDrawable.getBorderRadius();
            Rect bounds = this.mUiBound;
            if (bounds == null) {
                bounds = background.getBounds();
            }
            RectF rectF = new RectF(bounds.left + scrollX + directionAwareBorderInsets.left, bounds.top + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + directionAwareBorderInsets.top, (scrollX + bounds.right) - directionAwareBorderInsets.right, (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + bounds.bottom) - directionAwareBorderInsets.bottom);
            if (borderRadius == null) {
                path.addRect(rectF, Path.Direction.CW);
                return path;
            }
            path.addRoundRect(rectF, BackgroundDrawable.RoundRectPath.newBorderRadius(borderRadius.getArray(), directionAwareBorderInsets, 1.0f), Path.Direction.CW);
            return path;
        }
        Rect rect = this.mUiBound;
        if (rect == null) {
            rect = new Rect(0, 0, width, height);
        }
        path.addRect(new RectF(rect.left + scrollX, rect.top + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, scrollX + rect.right, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + rect.bottom), Path.Direction.CW);
        return path;
    }
}
