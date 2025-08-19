package com.ss.android.ugc.aweme.detail.ultra.component.arch.anim.exit;

import X.AbstractC1296810jk4;
import X.AbstractC551380Ld7;
import X.C0LOB;
import X.C1296820jk5;
import X.C549580LaD;
import X.C551210Lcq;
import X.C841900Wtd;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitAB;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.anim.exit.DragExitComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.anim.exit.ExitAnimComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.ScreenAdaptionComponent;
import com.ss.android.ugc.aweme.detail.ultra.context.FinishMethod;
import com.ss.android.ugc.aweme.experiment.DetailSeekBarEnableDragJudge;
import com.ss.android.ugc.aweme.experiment.QuickDragExitDurationExp;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.view.swipe.SwipeDismissFrameLayout;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class DragExitComponent extends C0LOB {
    public int b;
    public final Lazy c = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 196));

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        C551210Lcq c551210Lcq = LJIILL().getConfig().LIZ.LJIIIIZZ;
        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
        C841900Wtd c841900WtdLIZIZ = SlidesStaggerScaleAnimStore.LIZIZ(LJIILL().LJJIL().getAid());
        if (c841900WtdLIZIZ == null) {
            ((AbstractC551380Ld7) LJIILL().XR0(Reflection.getOrCreateKotlinClass(ExitAnimComponent.class))).LJIJJLI();
            return;
        }
        C1296820jk5.LIZ(C549580LaD.LIZ(LJIILL()), LJIILL().LJJIL().getAid());
        View viewFindViewById = LJIILL().getActivity().findViewById(R.id.fyh);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        final SwipeDismissFrameLayout swipeDismissFrameLayout = (SwipeDismissFrameLayout) viewFindViewById;
        swipeDismissFrameLayout.setEnableSwipeDismiss(true);
        swipeDismissFrameLayout.setEnableDragDown(c551210Lcq.LIZIZ);
        swipeDismissFrameLayout.setDismissMinDragWidthRatio(DetailDragExitAB.LIZJ().LIZLLL());
        swipeDismissFrameLayout.setQuickDragExitDuration(((Number) QuickDragExitDurationExp.LIZ.getValue()).intValue());
        View viewFindViewById2 = LJIILL().getActivity().findViewById(R.id.i7o);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        final ImageView imageView = (ImageView) viewFindViewById2;
        View viewFindViewById3 = LJIILL().getActivity().findViewById(R.id.hkp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        final FrameLayout frameLayout = (FrameLayout) viewFindViewById3;
        imageView.setVisibility(8);
        View viewFindViewById4 = LJIILL().getActivity().findViewById(R.id.i7n);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        final ImageView imageView2 = (ImageView) viewFindViewById4;
        final View viewFindViewById5 = LJIILL().getActivity().findViewById(R.id.giw);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        viewFindViewById5.setVisibility(0);
        if (viewFindViewById5.getBackground() instanceof ColorDrawable) {
            Drawable background = viewFindViewById5.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
            this.b = ((ColorDrawable) background).getColor();
        }
        swipeDismissFrameLayout.LIZIZ(LJIILL().getActivity(), c841900WtdLIZIZ);
        Bitmap bitmap = c841900WtdLIZIZ.LJFF;
        if (bitmap != null && bitmap.isRecycled()) {
            swipeDismissFrameLayout.setEnableSwipeDismiss(false);
            C1296820jk5.LIZIZ(1, C549580LaD.LIZ(LJIILL()), LJIILL().LJJIL().getAid());
        } else {
            imageView2.setImageDrawable(new BitmapDrawable(c841900WtdLIZIZ.LJFF));
        }
        Bitmap bitmap2 = c841900WtdLIZIZ.LJ;
        if (bitmap2 == null || !bitmap2.isRecycled()) {
            imageView.setImageDrawable(new BitmapDrawable(c841900WtdLIZIZ.LJ));
        }
        swipeDismissFrameLayout.LIZ(new AbstractC1296810jk4() { // from class: X.0jk0
            public final CleanModeCommand LIZ;

            @Override // X.InterfaceC2354961H0h
            public final void LIZIZ(SwipeDismissFrameLayout layout) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                viewFindViewById5.setAlpha(0.0f);
                CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(this.LIZIZ.LJIILL().getActivity(), C549580LaD.LIZ(this.LIZIZ.LJIILL()), this.LIZ.LJ());
                this.LIZIZ.LJIJJ(ViewCompat.MEASURED_STATE_MASK);
            }

            @Override // X.InterfaceC2354961H0h
            public final void LIZ(SwipeDismissFrameLayout layout) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                C1296820jk5.LIZLLL(C549580LaD.LIZ(this.LIZIZ.LJIILL()), this.LIZIZ.LJIILL().LJJIL().getAid());
                SwipeDismissFrameLayout swipeDismissFrameLayout2 = swipeDismissFrameLayout;
                String aid = this.LIZIZ.LJIILL().LJJIL().getAid();
                Intrinsics.checkNotNullExpressionValue(aid, "getAid(...)");
                swipeDismissFrameLayout2.setCurAid(aid);
                LruCache<String, C841900Wtd> lruCache2 = SlidesStaggerScaleAnimStore.LIZ;
                C841900Wtd c841900WtdLIZIZ2 = SlidesStaggerScaleAnimStore.LIZIZ(this.LIZIZ.LJIILL().LJJIL().getAid());
                if (c841900WtdLIZIZ2 != null) {
                    Bitmap bitmap3 = c841900WtdLIZIZ2.LJFF;
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        imageView2.setImageDrawable(new BitmapDrawable(c841900WtdLIZIZ2.LJFF));
                        Bitmap bitmap4 = c841900WtdLIZIZ2.LJ;
                        if (bitmap4 != null && !bitmap4.isRecycled()) {
                            imageView.setImageDrawable(new BitmapDrawable(c841900WtdLIZIZ2.LJ));
                        }
                    } else {
                        C1296820jk5.LIZIZ(2, C549580LaD.LIZ(this.LIZIZ.LJIILL()), this.LIZIZ.LJIILL().LJJIL().getAid());
                    }
                }
                CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(this.LIZIZ.LJIILL().getActivity(), C549580LaD.LIZ(this.LIZIZ.LJIILL()), this.LIZ);
                layout.getIsDragDown();
            }

            @Override // X.InterfaceC2354961H0h
            public final boolean LIZLLL(MotionEvent ev) {
                Rect delegateBound;
                int rawX;
                float rawY;
                Intrinsics.checkNotNullParameter(ev, "ev");
                DragExitComponent dragExitComponent = this.LIZIZ;
                boolean z = false;
                if (((ScreenAdaptionComponent) dragExitComponent.LJIILL().XR0(Reflection.getOrCreateKotlinClass(ScreenAdaptionComponent.class))).c) {
                    C546670LPi.LIZIZ("ExitAnim", " Window 发生变化，降级动画");
                } else {
                    FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                    IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(dragExitComponent.LJIILL().getActivity(), C549580LaD.LIZ(dragExitComponent.LJIILL()));
                    if (pinchViewModel != null && pinchViewModel.Eg1()) {
                        C546670LPi.LIZIZ("ExitAnim", " pinch中不支持滑动");
                    } else if (feedPinchService.getSpeedService().LIZ()) {
                        C546670LPi.LIZIZ("ExitAnim", " 倍速中不支持滑动");
                    } else if (DialogShowingManager.Companion.getInstance(dragExitComponent.LJIILL().getActivity()).isAnyDialogShowing(false)) {
                        C546670LPi.LIZIZ("ExitAnim", "有弹窗展示，不支持滑动");
                    } else {
                        Aweme awemeLJIJJ = dragExitComponent.LJIILL().Iw().LJIJJ();
                        if (awemeLJIJJ != null && awemeLJIJJ.isLive()) {
                            C546670LPi.LIZIZ("ExitAnim", "是直播视频，不支持滑动");
                        } else {
                            C1679780thl c1679780thl = (C1679780thl) ViewModelProviders.of(dragExitComponent.LJIILL().getActivity()).get(C1679780thl.class);
                            C1681330tkG c1681330tkG = c1679780thl.w;
                            if (c1681330tkG != null) {
                                delegateBound = c1681330tkG.getDelegateBound();
                            } else {
                                delegateBound = null;
                            }
                            if (((Boolean) DetailSeekBarEnableDragJudge.LIZ.getValue()).booleanValue()) {
                                rawX = (int) ev.getX();
                                rawY = ev.getY();
                            } else {
                                rawX = (int) ev.getRawX();
                                rawY = ev.getRawY();
                            }
                            int i = (int) rawY;
                            if (delegateBound != null && delegateBound.contains(rawX, i)) {
                                C546670LPi.LIZIZ("ExitAnim", "触摸到进度条热区，不支持滑动");
                            } else if (!c1679780thl.q) {
                                z = true;
                            }
                        }
                    }
                }
                return !z;
            }

            @Override // X.InterfaceC2354961H0h
            public final void LIZJ(SwipeDismissFrameLayout layout, float f) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                viewFindViewById5.setAlpha(1 - f);
                DragExitComponent dragExitComponent = this.LIZIZ;
                dragExitComponent.LJIJJ(ColorUtils.setAlphaComponent(dragExitComponent.b, (int) Math.max(0.0d, Math.min((int) (Color.alpha(dragExitComponent.b) * r1), 255.0d))));
            }

            @Override // X.InterfaceC2354961H0h
            public final void LJ(SwipeDismissFrameLayout layout, boolean z) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSwipeDismissed ");
                sb.append(z);
                C546670LPi.LIZIZ("ExitAnimComponent", StringBuilderCache.release(sb));
                if (!z) {
                    frameLayout.setVisibility(8);
                    imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = -1;
                        layoutParams.height = -1;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                    }
                    imageView.setAlpha(1.0f);
                    imageView.setScaleX(1.0f);
                    imageView.setScaleY(1.0f);
                    imageView.setVisibility(0);
                    return;
                }
                C1296820jk5.LIZJ(C549580LaD.LIZ(this.LIZIZ.LJIILL()), this.LIZIZ.LJIILL().LJJIL().getAid());
                ((AbstractC551380Ld7) this.LIZIZ.LJIILL().XR0(Reflection.getOrCreateKotlinClass(ExitAnimComponent.class))).LJIJJLI();
                this.LIZIZ.LJIILL().LJIIJ(FinishMethod.DRAG, "finish_method");
                this.LIZIZ.LJIILL().getActivity().finish();
                this.LIZIZ.LJIILL().getActivity().overridePendingTransition(0, R.anim.__res_0x7f010478);
            }

            {
                CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "drag_exit");
                cleanModeCommand.LJFF = false;
                this.LIZ = cleanModeCommand;
            }
        });
    }

    public final void LJIJJ(int i) {
        if (!((Boolean) this.c.getValue()).booleanValue()) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(LJIILL().getActivity().getWindow(), i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ul.com3.arc.ani2.exi1.DragExitComponent", "updateNavBarColor", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }
}
