package com.ss.android.ugc.aweme.im.sdk.relations;

import X.AbstractC1853600yE7;
import X.C0WV8;
import X.C1261570ipE;
import X.C1720520ulT;
import X.C1853580yE5;
import X.C1853590yE6;
import X.C851540XLx;
import X.InterpolatorC827910WTa;
import Y.ACListenerS40S0100000_2;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.OnlineListLongPressPopupWindow;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class OnlineListLongPressPopupWindow extends PopupWindow {
    public final Context LIZ;
    public final List<AbstractC1853600yE7> LIZIZ;
    public View LIZJ;
    public final LayoutInflater LIZLLL;
    public final int[] LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final InterpolatorC827910WTa LJII;
    public final InterpolatorC827910WTa LJIIIIZZ;
    public boolean LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public float LJIILJJIL;
    public final Lazy LJIILL;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        LIZIZ(false);
        LIZJ();
    }

    public final void LIZJ() {
        final ViewGroup viewGroup;
        Activity activityLIZ = C0WV8.LIZ(this.LIZ);
        if (activityLIZ != null && (viewGroup = (ViewGroup) activityLIZ.findViewById(R.id.content)) != null) {
            Runnable runnable = new Runnable() { // from class: X.0yE8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view = this.a.LIZJ;
                    if (view != null) {
                        ViewGroup viewGroup2 = viewGroup;
                        if (viewGroup2.indexOfChild(view) != -1) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
                        }
                    }
                    this.a.LIZJ = null;
                }
            };
            if (viewGroup.isInLayout()) {
                TimonTransmit.android_view_View_post(viewGroup, runnable);
            } else {
                runnable.run();
            }
        }
    }

    public static void LIZ(OnlineListLongPressPopupWindow onlineListLongPressPopupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(onlineListLongPressPopupWindow);
        }
        super.dismiss();
    }

    public final void LIZIZ(final boolean z) {
        float f;
        float f2;
        long j;
        InterpolatorC827910WTa interpolatorC827910WTa;
        if (this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = true;
        if (z) {
            f = 0.0f;
            f2 = 1.0f;
            j = 250;
        } else {
            f = 1.0f;
            f2 = 0.0f;
            j = 300;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, this.LJIILJJIL, 0.0f);
        if (z) {
            interpolatorC827910WTa = this.LJII;
        } else {
            interpolatorC827910WTa = this.LJIIIIZZ;
        }
        TimonTransmit.android_view_View_postDelayed(getContentView(), new Runnable() { // from class: X.0yE9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OnlineListLongPressPopupWindow onlineListLongPressPopupWindow = this.a;
                onlineListLongPressPopupWindow.LJIIIZ = false;
                onlineListLongPressPopupWindow.getContentView().clearAnimation();
                if (!z) {
                    OnlineListLongPressPopupWindow.LIZ(this.a);
                }
            }
        }, j);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(0);
        animationSet.setDuration(j);
        animationSet.setInterpolator(interpolatorC827910WTa);
        getContentView().startAnimation(animationSet);
    }

    public final void LIZLLL(View view) {
        List<AbstractC1853600yE7> list;
        final float f;
        Activity activityLIZ;
        ViewGroup viewGroup;
        ImageView imageView;
        if (view != null && (list = this.LIZIZ) != null && !list.isEmpty()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.LJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) this.LJI.getValue());
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final AbstractC1853600yE7 abstractC1853600yE7 = (AbstractC1853600yE7) obj;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.LIZLLL, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d1bbc, (ViewGroup) this.LJI.getValue(), false);
                ((ViewGroup) this.LJI.getValue()).addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                if (abstractC1853600yE7 instanceof C1853590yE6) {
                    SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.l_8_res_0x7f0a530c);
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setImageResource(((C1853590yE6) abstractC1853600yE7).LIZJ);
                    }
                } else if ((abstractC1853600yE7 instanceof C1853580yE5) && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.l_8_res_0x7f0a530c)) != null) {
                    FrescoLoadParams frescoLoadParams = new FrescoLoadParams(imageView);
                    frescoLoadParams.LIZLLL = ((C1853580yE5) abstractC1853600yE7).LIZLLL;
                    frescoLoadParams.setCallerId("interactive_vh");
                    frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.CENTER_CROP;
                    ImFrescoHelper.loadFresco(frescoLoadParams);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new DebounceOnClickListener() { // from class: X.0yE4
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view2) {
                        abstractC1853600yE7.LIZ().invoke(view2);
                        OnlineListLongPressPopupWindow onlineListLongPressPopupWindow = this;
                        onlineListLongPressPopupWindow.LIZJ();
                        onlineListLongPressPopupWindow.LJIIIZ = false;
                        onlineListLongPressPopupWindow.getContentView().clearAnimation();
                        OnlineListLongPressPopupWindow.LIZ(onlineListLongPressPopupWindow);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(500L);
                    }
                });
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.lou)).setText(abstractC1853600yE7.LIZIZ());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(abstractC1853600yE7.LIZIZ());
                sb.append("，按钮");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setContentDescription(StringBuilderCache.release(sb));
                i = i2;
            }
            int width = view.getWidth();
            int iLJIIIIZZ = DuxUnitExtensionKt.LJIIIIZZ(5);
            int iLJIIIIZZ2 = DuxUnitExtensionKt.LJIIIIZZ(5);
            int i3 = width / 2;
            int i4 = this.LJ[0] + i3;
            int i5 = this.LJIIL / 2;
            if ((i4 - i5) - iLJIIIIZZ >= 0) {
                if (i4 + i5 + iLJIIIIZZ2 > ((Number) this.LJIILL.getValue()).intValue()) {
                    iLJIIIIZZ = (((Number) this.LJIILL.getValue()).intValue() - this.LJIIL) - iLJIIIIZZ2;
                } else {
                    iLJIIIIZZ = (this.LJ[0] + i3) - (this.LJIIL / 2);
                }
            }
            int height = this.LJ[1] + view.getHeight() + this.LJIIJJI;
            int i6 = this.LJ[0] + i3;
            int iIntValue = ((Number) this.LJIILL.getValue()).intValue() - iLJIIIIZZ2;
            int i7 = this.LJIILIIL;
            if (i6 < iIntValue - i7) {
                f = ((this.LJ[0] + i3) - (i7 / 2)) - iLJIIIIZZ;
            } else {
                f = (this.LJIIL - iLJIIIIZZ2) - i7;
            }
            TimonTransmit.android_view_View_post((View) this.LJFF.getValue(), new Runnable() { // from class: X.0yEA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((View) this.a.LJFF.getValue()).setTranslationX(f);
                }
            });
            this.LJIILJJIL = f + (this.LJIILIIL / 2);
            if (this.LIZJ == null && (activityLIZ = C0WV8.LIZ(this.LIZ)) != null && (viewGroup = (ViewGroup) activityLIZ.findViewById(R.id.content)) != null && this.LJIIJ) {
                View view2 = new View(this.LIZ);
                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view2.getContext(), com.ss.android.ugc.aweme.R.color.__res_0x7f060265));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 2894));
                view2.setOnKeyListener(new View.OnKeyListener() { // from class: X.0yEB
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view3, int i8, KeyEvent keyEvent) {
                        if (i8 != 4) {
                            return false;
                        }
                        if (keyEvent != null && keyEvent.getAction() == 1) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
                        }
                        return true;
                    }
                });
                if (viewGroup.indexOfChild(view2) == -1) {
                    viewGroup.addView(view2, new ViewGroup.LayoutParams(-1, -1));
                }
                this.LIZJ = view2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, view, 0, iLJIIIIZZ, height);
            LIZIZ(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OnlineListLongPressPopupWindow(Context context, List<? extends AbstractC1853600yE7> data) {
        Drawable drawableMutate;
        Drawable drawable;
        ImageView imageView;
        GradientDrawable gradientDrawable;
        LayerDrawable layerDrawable;
        Drawable drawable2;
        super(LayoutInflater.from(context).inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d1bbd, (ViewGroup) null), -2, -2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Drawable drawableMutate2 = null;
        this.LIZ = context;
        this.LIZIZ = data;
        this.LIZLLL = LayoutInflater.from(context);
        this.LJ = new int[2];
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 690));
        this.LJFF = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 691));
        this.LJI = lazy2;
        this.LJII = new InterpolatorC827910WTa(0.3f, 1.0f, 0.7f, 1.0f);
        this.LJIIIIZZ = new InterpolatorC827910WTa(0.25f, 0.1f, 0.25f, 1.0f);
        this.LJIIJ = true;
        this.LJIIJJI = DuxUnitExtensionKt.LJIIIIZZ(-35);
        this.LJIIL = DuxUnitExtensionKt.LJIIIIZZ(BalanceExecutionNormalLow.ID);
        this.LJIILIIL = DuxUnitExtensionKt.LJIIIIZZ(20);
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable());
        if (C1720520ulT.LIZJ) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((View) lazy2.getValue()).getContext(), com.ss.android.ugc.aweme.R.color.__res_0x7f060ff2);
            Drawable background = ((View) lazy2.getValue()).getBackground();
            if (background != null) {
                drawableMutate = background.mutate();
            } else {
                drawableMutate = null;
            }
            if ((drawableMutate instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) drawableMutate) != null && (drawable2 = layerDrawable.getDrawable(0)) != null) {
                drawableMutate2 = drawable2.mutate();
            }
            if ((drawableMutate2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate2) != null) {
                gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            View view = (View) lazy.getValue();
            if (view != null && (drawable = ContextCompat.getDrawable(view.getContext(), com.ss.android.ugc.aweme.R.drawable.im_ic_online_list_long_click_menu_arrow_down)) != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate3 = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate3, "mutate(...)");
                DrawableCompat.setTint(drawableMutate3, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                View view2 = (View) lazy.getValue();
                if ((view2 instanceof ImageView) && (imageView = (ImageView) view2) != null) {
                    imageView.setImageDrawable(drawableMutate3);
                }
            }
        }
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(332));
    }
}
