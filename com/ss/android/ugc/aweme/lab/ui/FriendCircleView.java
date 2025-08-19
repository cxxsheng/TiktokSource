package com.ss.android.ugc.aweme.lab.ui;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FriendCircleView extends RemoteImageView implements GestureDetector.OnGestureListener {
    public final GestureDetector a;
    public final int b;
    public final int c;
    public float d;
    public float e;
    public float f;
    public float g;
    public boolean h;
    public View i;
    public Function0<Unit> j;

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    public final Function0<Unit> getViewCall() {
        return this.j;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setViewCall(Function0<Unit> function0) {
        this.j = function0;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.h = true;
        return false;
    }

    public final void setParentGroup(View parentGroup) {
        Intrinsics.checkNotNullParameter(parentGroup, "parentGroup");
        this.i = parentGroup;
        parentGroup.setBackgroundColor(LJI(this.g));
    }

    public static int LJI(float f) {
        String str;
        String hexString = Integer.toHexString((int) (Math.min(1.0f, Math.max(0.0f, f)) * 255));
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        String lowerCase = hexString.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        if (lowerCase.length() < 2) {
            str = "0";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(lowerCase);
        sb.append("161823");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    @Override // com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lab.ui.FriendCircleView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendCircleView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = new GestureDetector(context, this);
        this.g = 1.0f;
        this.c = ScreenUtils.getScreenHeight(context);
        this.b = Build.VERSION.SDK_INT;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (motionEvent == null) {
            return true;
        }
        float rawX = e2.getRawX() - motionEvent.getRawX();
        float rawY = e2.getRawY() - motionEvent.getRawY();
        if (Math.abs(rawX) <= Math.abs(rawY) && rawY >= 0.0f) {
            this.h = true;
        }
        return true;
    }
}
