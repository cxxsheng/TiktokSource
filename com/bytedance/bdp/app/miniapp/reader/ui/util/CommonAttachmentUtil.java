package com.bytedance.bdp.app.miniapp.reader.ui.util;

import X.C1095904Ag;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes24.dex */
public final class CommonAttachmentUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static View LJ(int i, Context context, String title, Function0 onClick, boolean z) {
        int color;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        int dimension = (int) context.getResources().getDimension(R.dimen.__res_0x7f07077c);
        ImageView imageView = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimension, dimension);
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageDrawable(context.getDrawable(R.drawable.__res_0x7f0846f2));
        if (z) {
            color = -1;
        } else {
            color = ResUtils.getColor(R.color.__res_0x7f0604f1);
        }
        imageView.setColorFilter(color);
        imageView.setContentDescription(ResUtils.getString(R.string.__res_0x7f110ce5));
        TextView textView = new TextView(context);
        textView.setTag(Integer.valueOf(R.id.bjy));
        if (z) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8A8A8A");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#222222");
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        textView.setSingleLine(true);
        textView.setTextSize(17.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxWidth(RangesKt___RangesKt.coerceAtLeast(i - dimension, (int) UIUtils.dip2Px(context, 168.0f)));
        textView.setText(title);
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, (int) UIUtils.dip2Px(context, 28.0f)));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(imageView);
        linearLayout.addView(textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(onClick, 1021));
        return linearLayout;
    }

    public static View LIZIZ(Context context, boolean z, int i, int i2, String text, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        int iDip2Px = (int) UIUtils.dip2Px(context, 37.0f);
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, i2 + iDip2Px + i3));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        View view = new View(context);
        if (z) {
            view.setBackground(context.getDrawable(R.drawable.__res_0x7f0846c6));
        } else {
            view.setBackground(context.getDrawable(R.drawable.__res_0x7f0846c7));
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UIUtils.dip2Px(context, 40.0f), (int) UIUtils.dip2Px(context, 1.0f));
        layoutParams.setMarginEnd((int) UIUtils.dip2Px(context, 20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView = new TextView(context);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, iDip2Px);
        textView.setGravity(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        textView.setText(text);
        textView.setTextColor(i);
        textView.setTextSize(21.0f);
        textView.setLetterSpacing(0.3f);
        textView.setMaxLines(1);
        linearLayout.addView(textView);
        View view2 = new View(context);
        if (z) {
            view2.setBackground(context.getDrawable(R.drawable.__res_0x7f0846c6));
        } else {
            view2.setBackground(context.getDrawable(R.drawable.__res_0x7f0846c7));
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) UIUtils.dip2Px(context, 40.0f), (int) UIUtils.dip2Px(context, 1.0f));
        layoutParams3.setMarginStart((int) UIUtils.dip2Px(context, 20.0f));
        linearLayout.addView(view2, layoutParams3);
        return linearLayout;
    }

    public static View LIZ(Context context, final int i, final float f, String text, int i2, String iconUrl, float f2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        C1095904Ag c1095904Ag = new C1095904Ag(context, new Function1<Canvas, Unit>() { // from class: com.bytedance.bdp.app.miniapp.reader.ui.util.CommonAttachmentUtil$createChapterLockedMaskAttachmentView$linearView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
                Canvas it = canvas;
                Intrinsics.checkNotNullParameter(it, "it");
                float width = it.getWidth();
                float f3 = 2;
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, f / f3, 0, i, Shader.TileMode.CLAMP);
                Paint paint = new Paint();
                paint.setShader(linearGradient);
                it.drawRect(0.0f, 0.0f, width, f / f3, paint);
                float f4 = f;
                Paint paint2 = new Paint();
                paint2.setColor(i);
                it.drawRect(0.0f, f4 / f3, width, f4, paint2);
                return Unit.INSTANCE;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1095904Ag, new ViewGroup.LayoutParams(-1, -1));
        ImageView imageView = new ImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams((int) UIUtils.dip2Px(context, 32.0f), (int) UIUtils.dip2Px(context, 32.0f)));
        TextView textView = new TextView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
        textView.setText(text);
        textView.setTextColor(i2);
        textView.setTextSize(17.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = (int) UIUtils.dip2Px(context, 9.0f);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.addView(imageView);
        linearLayout.addView(textView, layoutParams);
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(iconUrl);
        bdpLoadImageOptions.centerInside();
        bdpLoadImageOptions.into(imageView);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(context, bdpLoadImageOptions);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, (int) f);
        layoutParams2.gravity = 81;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
        frameLayout.addView(c1095904Ag);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) f2;
        frameLayout.addView(linearLayout, layoutParams3);
        return frameLayout;
    }

    public static View LIZJ(Context context, int i, int i2, int i3, String blurUrl, String text, int i4, String iconUrl, float f, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(blurUrl, "blurUrl");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        ImageView imageView = new ImageView(context);
        imageView.setBackgroundColor(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(-1, -1));
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(blurUrl);
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0BAP
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception exc) {
                String message;
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("blur load fail, e=");
                if (exc != null) {
                    message = exc.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.e("CommonAttachmentUtil", objArr);
            }
        });
        bdpLoadImageOptions.fitStart();
        bdpLoadImageOptions.resize(i2, i3);
        bdpLoadImageOptions.into(imageView);
        ImageView imageView2 = new ImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, new ViewGroup.LayoutParams((int) UIUtils.dip2Px(context, 32.0f), (int) UIUtils.dip2Px(context, 32.0f)));
        TextView textView = new TextView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
        textView.setText(text);
        textView.setTextColor(i4);
        textView.setTextSize(17.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = (int) UIUtils.dip2Px(context, 9.0f);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.addView(imageView2);
        linearLayout.addView(textView, layoutParams);
        BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(iconUrl);
        bdpLoadImageOptions2.centerInside();
        bdpLoadImageOptions2.into(imageView2);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(context, bdpLoadImageOptions);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(context, bdpLoadImageOptions2);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, i3);
        layoutParams2.gravity = 81;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
        frameLayout.addView(imageView);
        if (z) {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 81;
            layoutParams3.bottomMargin = (int) f;
            frameLayout.addView(linearLayout, layoutParams3);
        }
        return frameLayout;
    }
}
