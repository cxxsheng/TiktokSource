package com.ss.android.ugc.aweme.feed.visual_speech.ui.widget;

import X.C0QS2;
import X.C21592119Vk;
import Y.ACListenerS17S0300000_16;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes40.dex */
public final class VisualSpeechActionMenu {
    public final TextView LIZ;
    public final List<C0QS2> LIZIZ;
    public final C21592119Vk LIZJ;
    public final Context LIZLLL;
    public final PopupWindow LJ;
    public final ViewGroup LJFF;
    public final int[] LJI;
    public final Rect LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final Bitmap LJIILL;
    public final Canvas LJIILLIIL;
    public final Paint LJIIZILJ;
    public final Lazy LJIJ;

    public VisualSpeechActionMenu(TextView textView, List<C0QS2> menuItems, C21592119Vk selectionSegment) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(menuItems, "menuItems");
        Intrinsics.checkNotNullParameter(selectionSegment, "selectionSegment");
        this.LIZ = textView;
        this.LIZIZ = menuItems;
        this.LIZJ = selectionSegment;
        Context context = textView.getContext();
        this.LIZLLL = context;
        this.LJI = new int[2];
        this.LJII = new Rect();
        this.LJIIIIZZ = ScreenUtils.getScreenWidth2(context);
        float f = 8;
        this.LJIILIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIILJJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        float f2 = 14;
        linearLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        this.LJFF = linearLayout;
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            this.LJIIIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 59.8d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.LJIIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 49.449999999999996d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            this.LJIIIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.LJIIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 43, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        for (C0QS2 c0qs2 : menuItems) {
            RelativeLayout relativeLayout = new RelativeLayout(this.LIZLLL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.LayoutParams(this.LJIIIZ, this.LJIIJ));
            AppCompatImageView appCompatImageView = new AppCompatImageView(relativeLayout.getContext());
            float f3 = 24;
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams2.addRule(14);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, layoutParams2);
            appCompatImageView.setSupportImageTintList(ColorStateList.valueOf(-1));
            Integer num = c0qs2.LIZIZ;
            if (num != null) {
                appCompatImageView.setImageResource(num.intValue());
            }
            Drawable drawable = c0qs2.LIZJ;
            if (drawable != null) {
                appCompatImageView.setImageDrawable(drawable);
            }
            relativeLayout.addView(appCompatImageView);
            TextView textView2 = new TextView(relativeLayout.getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(14);
            layoutParams3.addRule(12);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams3);
            textView2.setTextColor(-1);
            textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
            textView2.setTextSize(2, 12.0f);
            textView2.setGravity(17);
            textView2.setText(c0qs2.LIZ);
            relativeLayout.addView(textView2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS17S0300000_16(c0qs2, this, relativeLayout, 7));
            this.LJFF.addView(relativeLayout);
        }
        this.LJFF.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.LJFF.getMeasuredWidth();
        this.LJIIJJI = measuredWidth;
        int measuredHeight = this.LJFF.getMeasuredHeight() + this.LJIILIIL;
        this.LJIIL = measuredHeight;
        PopupWindow popupWindow = new PopupWindow((View) this.LJFF, -2, -2, false);
        this.LJ = popupWindow;
        popupWindow.setElevation(8.0f);
        popupWindow.setClippingEnabled(false);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        this.LJIILL = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        this.LJIILLIIL = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
        this.LJIIZILJ = paint;
        this.LJIJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS875S0100000_44(this, 358));
    }
}
