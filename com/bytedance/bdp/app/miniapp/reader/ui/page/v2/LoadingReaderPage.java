package com.bytedance.bdp.app.miniapp.reader.ui.page.v2;

import X.AbstractC2222311Bre;
import X.AbstractC2222631BsA;
import X.C0XNL;
import X.C1095904Ag;
import X.C2223141Bsz;
import X.InterfaceC2222531Bs0;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.reader.ReaderEventListener;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS171S1200000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public final class LoadingReaderPage extends AbstractC2222311Bre {
    public final View h;
    public final View i;
    public Integer j;

    @Override // X.AbstractC2222311Bre
    public boolean LJIIIZ() {
        return true;
    }

    @Override // X.AbstractC2222311Bre
    public boolean LJIIJ() {
        return true;
    }

    @Override // X.AbstractC2222311Bre
    public boolean LJIIJJI() {
        return false;
    }

    public boolean LJIIL(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // X.AbstractC2222311Bre
    public String getViewType() {
        return MiPushMessage.KEY_CONTENT;
    }

    @Override // X.AbstractC2222311Bre, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return LJIILIIL(this, motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Integer num = this.j;
        if (num != null) {
            BdpPool.cancelTask(num.intValue());
            this.j = null;
        }
    }

    private final View LJIILL() {
        final float fDip2Px = UIUtils.dip2Px(getContext(), 24.0f);
        float fDip2Px2 = UIUtils.dip2Px(getContext(), 56.0f);
        final float fDip2Px3 = UIUtils.dip2Px(getContext(), 32.0f);
        final float fDip2Px4 = UIUtils.dip2Px(getContext(), 16.0f);
        final RectF rectF = new RectF(fDip2Px, fDip2Px, getLayoutConfig().LIZ - fDip2Px, fDip2Px + fDip2Px2);
        final RectF rectF2 = new RectF(fDip2Px, rectF.bottom + fDip2Px4, (getLayoutConfig().LIZ - fDip2Px) - fDip2Px, rectF.bottom + fDip2Px4 + fDip2Px2);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new C1095904Ag(context, new Function1<Canvas, Unit>() { // from class: com.bytedance.bdp.app.miniapp.reader.ui.page.v2.LoadingReaderPage$createLoadingView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
                Canvas it = canvas;
                Intrinsics.checkNotNullParameter(it, "it");
                Paint paint = new Paint();
                LoadingReaderPage loadingReaderPage = this;
                paint.setAntiAlias(true);
                if (loadingReaderPage.LJFF()) {
                    paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8A8A8A"));
                    paint.setAlpha(26);
                } else {
                    paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                    paint.setAlpha(26);
                }
                it.drawRect(rectF, paint);
                it.drawRect(rectF2, paint);
                float f = rectF2.bottom;
                float f2 = fDip2Px4;
                float f3 = f + f2;
                while (true) {
                    float f4 = f3 + f2;
                    if (fDip2Px3 + f4 < this.getLayoutConfig().LIZIZ - fDip2Px) {
                        RectF rectF3 = new RectF(fDip2Px, f4, this.getLayoutConfig().LIZ - fDip2Px, fDip2Px3 + f4);
                        it.drawRect(rectF3, paint);
                        f3 = rectF3.bottom;
                        f2 = fDip2Px4;
                    } else {
                        return Unit.INSTANCE;
                    }
                }
            }
        });
    }

    public final void LJIILLIIL() {
        getListener().LJII(getContentId(), getViewType(), ReaderEventListener.ViewState.WaitingForContentDetail, null, null, null, false, null, null, null);
        Integer num = this.j;
        if (num != null) {
            BdpPool.cancelTask(num.intValue());
            this.j = null;
        }
        this.h.setVisibility(0);
        this.i.setVisibility(4);
        this.j = Integer.valueOf(BdpPool.postMain(5000L, new ALambdaS878S0100000_47(this, 43)));
    }

    private final View LJIILJJIL() {
        ImageView imageView = new ImageView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new FrameLayout.LayoutParams((int) UIUtils.dip2Px(imageView.getContext(), 80.0f), (int) UIUtils.dip2Px(imageView.getContext(), 80.0f)));
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(getLayoutConfig().LJIILLIIL);
        bdpLoadImageOptions.centerInside();
        bdpLoadImageOptions.into(imageView);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
        TextView textView = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = (int) UIUtils.dip2Px(textView.getContext(), 16.0f);
        layoutParams.bottomMargin = (int) UIUtils.dip2Px(textView.getContext(), 4.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        String str = getLayoutConfig().LJIIZILJ;
        if (!Boolean.valueOf(!StringsKt__StringsKt.isBlank(str)).booleanValue() || str == null) {
            str = "网络错误";
        }
        textView.setText(str);
        textView.setTextSize(20.0f);
        if (LJFF()) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        } else {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        }
        TextView textView2 = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = (int) UIUtils.dip2Px(textView2.getContext(), 40.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
        String str2 = getLayoutConfig().LJIJ;
        if (!Boolean.valueOf(!StringsKt__StringsKt.isBlank(str2)).booleanValue() || str2 == null) {
            str2 = "请检查网络连接后重试";
        }
        textView2.setText(str2);
        textView2.setTextSize(16.0f);
        if (LJFF()) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        } else {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        }
        textView2.setAlpha(0.6f);
        LinearLayout linearLayout = new LinearLayout(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams((int) UIUtils.dip2Px(linearLayout.getContext(), 165.0f), (int) UIUtils.dip2Px(linearLayout.getContext(), 44.0f)));
        if (LJFF()) {
            linearLayout.setBackground(linearLayout.getContext().getDrawable(R.drawable.__res_0x7f0846c4));
        } else {
            linearLayout.setBackground(linearLayout.getContext().getDrawable(R.drawable.__res_0x7f0846c5));
        }
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        TextView textView3 = new TextView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, new FrameLayout.LayoutParams(-2, -2));
        String str3 = getLayoutConfig().LJIJI;
        if (!Boolean.valueOf(!StringsKt__StringsKt.isBlank(str3)).booleanValue() || str3 == null) {
            str3 = "刷新";
        }
        textView3.setText(str3);
        textView3.setTextSize(16.0f);
        if (LJFF()) {
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        } else {
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        }
        linearLayout.addView(textView3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 1020));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new FrameLayout.LayoutParams(-1, -1));
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout2.addView(imageView);
        linearLayout2.addView(textView);
        linearLayout2.addView(textView2);
        linearLayout2.addView(linearLayout);
        return linearLayout2;
    }

    @Override // X.AbstractC2222311Bre
    public boolean LIZLLL(AbstractC2222311Bre abstractC2222311Bre, boolean z) {
        if (abstractC2222311Bre != null && LJII()) {
            return false;
        }
        return true;
    }

    public static boolean LJIILIIL(LoadingReaderPage loadingReaderPage, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(loadingReaderPage.LJIIL(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, loadingReaderPage);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.pag.v2.LoadingReaderPage", "com_bytedance_bdp_app_miniapp_reader_ui_page_v2_LoadingReaderPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingReaderPage(Context context, String contentId, AbstractC2222631BsA indexOfContent, C2223141Bsz layoutConfig, boolean z, InterfaceC2222531Bs0 listener) {
        float f;
        super(context, contentId, indexOfContent, layoutConfig, z, listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(indexOfContent, "indexOfContent");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(listener, "listener");
        View viewLJIILL = LJIILL();
        this.h = viewLJIILL;
        View viewLJIILJJIL = LJIILJJIL();
        this.i = viewLJIILJJIL;
        if (z) {
            f = layoutConfig.LJJIZ;
        } else {
            f = layoutConfig.LIZIZ;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, (int) f));
        addView(viewLJIILL);
        addView(viewLJIILJJIL);
        viewLJIILJJIL.setVisibility(4);
        this.j = Integer.valueOf(BdpPool.postMain(5000L, new ALambdaS171S1200000_47(this, listener, contentId, 4)));
    }
}
