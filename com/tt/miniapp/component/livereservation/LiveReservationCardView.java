package com.tt.miniapp.component.livereservation;

import X.C488690IzI;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Application;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import kotlin.jvm.internal.ALambdaS12S0220000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class LiveReservationCardView {
    public static final Companion Companion = new Companion();
    public AnimatorSet animSet;
    public final MiniAppContext appContext;
    public final LinearLayout btnBook;
    public final ImageView btnBookRight;
    public TextView btnBookText;
    public final LiveReservationCardController controller;
    public LiveReservationModel currentModel;
    public ImageView imgAvatar;
    public ImageView imgAvatarBorder;
    public ImageView imgAvatarBorder2;
    public final LinearLayout liveInfoContainer;
    public final View livePanelLayout;
    public TextView liveStatus;
    public TextView liveTime;
    public TextView liveTitle;
    public final AbsoluteLayout parent;
    public final int webviewId;

    public static final class Companion {
    }

    public final MiniAppContext getAppContext() {
        return this.appContext;
    }

    public final AbsoluteLayout getParent() {
        return this.parent;
    }

    public final int getWebviewId() {
        return this.webviewId;
    }

    public void onAvatarClick() {
        this.controller.openUserProfileOrLiveRoom();
    }

    public void onBookClick() {
        this.controller.bookLiveOrUnBook();
    }

    public final Application getContext() {
        Application applicationContext = this.appContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext");
        return applicationContext;
    }

    public final void onDestroy() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.animSet;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.animSet) != null) {
            animatorSet.cancel();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.parent, this.livePanelLayout);
    }

    public final void onBookSucceed(C488690IzI bookingModel) {
        Intrinsics.checkNotNullParameter(bookingModel, "bookingModel");
        changeBookBtnStyle(bookingModel, false, true);
    }

    public final void onUnBookSucceed(C488690IzI bookingModel) {
        Intrinsics.checkNotNullParameter(bookingModel, "bookingModel");
        changeBookBtnStyle(bookingModel, false, true);
    }

    public final void updateView(LiveReservationModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        setupPositionAndStatus(model, true);
    }

    public final View addView(LiveReservationModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.parent.addView(this.livePanelLayout);
        setupPositionAndStatus(model, false);
        return this.livePanelLayout;
    }

    private final void checkAndReplaceParams(LiveReservationModel liveReservationModel, boolean z) {
        if (z && this.currentModel == null) {
            return;
        }
        if (liveReservationModel.hasHidden) {
            if (z) {
                LiveReservationModel liveReservationModel2 = this.currentModel;
                Intrinsics.checkNotNull(liveReservationModel2);
                liveReservationModel2.hidden = liveReservationModel.hidden;
            }
        } else if (!z) {
            LiveReservationModel liveReservationModel3 = this.currentModel;
            Intrinsics.checkNotNull(liveReservationModel3);
            liveReservationModel3.hidden = false;
        }
        if (liveReservationModel.hasPosition) {
            if (z) {
                LiveReservationModel liveReservationModel4 = this.currentModel;
                Intrinsics.checkNotNull(liveReservationModel4);
                liveReservationModel4.position.width = liveReservationModel.position.width;
                LiveReservationModel liveReservationModel5 = this.currentModel;
                Intrinsics.checkNotNull(liveReservationModel5);
                liveReservationModel5.position.height = liveReservationModel.position.height;
            }
            liveReservationModel.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            if (liveReservationModel.hasWidth) {
                if (z) {
                    LiveReservationModel liveReservationModel6 = this.currentModel;
                    Intrinsics.checkNotNull(liveReservationModel6);
                    liveReservationModel6.width = liveReservationModel.width;
                }
            } else if (!z) {
                liveReservationModel.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 272, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (liveReservationModel.hasHeight) {
                if (z) {
                    LiveReservationModel liveReservationModel7 = this.currentModel;
                    Intrinsics.checkNotNull(liveReservationModel7);
                    liveReservationModel7.height = liveReservationModel.height;
                }
                liveReservationModel.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else if (!z) {
                liveReservationModel.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        }
        if (liveReservationModel.hasLeftRightPadding) {
            if (z) {
                LiveReservationModel liveReservationModel8 = this.currentModel;
                Intrinsics.checkNotNull(liveReservationModel8);
                liveReservationModel8.leftRightPadding = liveReservationModel.leftRightPadding;
            }
        } else if (!z) {
            liveReservationModel.leftRightPadding = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (liveReservationModel.hasBookingId) {
            if (z) {
                LiveReservationModel liveReservationModel9 = this.currentModel;
                Intrinsics.checkNotNull(liveReservationModel9);
                liveReservationModel9.bookingId = liveReservationModel.bookingId;
            }
        } else if (!z) {
            liveReservationModel.bookingId = "";
        }
        if (liveReservationModel.hasPosition) {
            if (z) {
                LiveReservationModel liveReservationModel10 = this.currentModel;
                Intrinsics.checkNotNull(liveReservationModel10);
                liveReservationModel10.position.left = liveReservationModel.position.left;
                LiveReservationModel liveReservationModel11 = this.currentModel;
                Intrinsics.checkNotNull(liveReservationModel11);
                liveReservationModel11.position.top = liveReservationModel.position.top;
                return;
            }
            return;
        }
        if (liveReservationModel.hasX) {
            if (z) {
                LiveReservationModel liveReservationModel12 = this.currentModel;
                Intrinsics.checkNotNull(liveReservationModel12);
                liveReservationModel12.x = liveReservationModel.x;
            }
        } else if (!z) {
            liveReservationModel.x = 0;
        }
        if (liveReservationModel.hasY) {
            if (!z) {
                return;
            }
            LiveReservationModel liveReservationModel13 = this.currentModel;
            Intrinsics.checkNotNull(liveReservationModel13);
            liveReservationModel13.y = liveReservationModel.y;
            return;
        }
        if (z) {
            return;
        }
        liveReservationModel.y = 0;
    }

    public void setupPositionAndStatus(LiveReservationModel model, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(model, "model");
        int i2 = 0;
        if (!z) {
            checkAndReplaceParams(model, false);
            this.currentModel = model;
        } else {
            checkAndReplaceParams(model, true);
        }
        LiveReservationModel liveReservationModel = this.currentModel;
        if (liveReservationModel == null) {
            return;
        }
        View view = this.livePanelLayout;
        Intrinsics.checkNotNull(liveReservationModel);
        if (!liveReservationModel.hidden) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
        LiveReservationModel liveReservationModel2 = this.currentModel;
        Intrinsics.checkNotNull(liveReservationModel2);
        if (liveReservationModel2.hidden) {
            return;
        }
        LiveReservationCardController liveReservationCardController = this.controller;
        LiveReservationModel liveReservationModel3 = this.currentModel;
        Intrinsics.checkNotNull(liveReservationModel3);
        String str = liveReservationModel3.componentId;
        LiveReservationModel liveReservationModel4 = this.currentModel;
        Intrinsics.checkNotNull(liveReservationModel4);
        String str2 = liveReservationModel4.bookingId;
        Intrinsics.checkNotNullExpressionValue(str2, "currentModel!!.bookingId");
        liveReservationCardController.setBookingId(str, str2);
        LiveReservationModel liveReservationModel5 = this.currentModel;
        Intrinsics.checkNotNull(liveReservationModel5);
        if (liveReservationModel5.hasPosition) {
            LiveReservationModel liveReservationModel6 = this.currentModel;
            Intrinsics.checkNotNull(liveReservationModel6);
            int i3 = liveReservationModel6.position.width;
            LiveReservationModel liveReservationModel7 = this.currentModel;
            Intrinsics.checkNotNull(liveReservationModel7);
            int iRoundToInt = (i3 - (liveReservationModel7.leftRightPadding * 2)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 158, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            ViewGroup.LayoutParams layoutParams = this.liveInfoContainer.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).width = iRoundToInt;
            LiveReservationModel liveReservationModel8 = this.currentModel;
            Intrinsics.checkNotNull(liveReservationModel8);
            int iRoundToInt2 = (liveReservationModel8.position.height - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 68, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2;
            if (iRoundToInt2 < 0) {
                iRoundToInt2 = 0;
            }
            LiveReservationModel liveReservationModel9 = this.currentModel;
            Intrinsics.checkNotNull(liveReservationModel9);
            int iRoundToInt3 = liveReservationModel9.leftRightPadding - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            View view2 = this.livePanelLayout;
            if (iRoundToInt3 > 0) {
                i2 = iRoundToInt3;
            }
            LiveReservationModel liveReservationModel10 = this.currentModel;
            Intrinsics.checkNotNull(liveReservationModel10);
            view2.setPadding(i2, iRoundToInt2, liveReservationModel10.leftRightPadding, iRoundToInt2);
            ViewGroup.LayoutParams layoutParams2 = this.livePanelLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
            AbsoluteLayout.LayoutParams layoutParams3 = (AbsoluteLayout.LayoutParams) layoutParams2;
            LiveReservationModel liveReservationModel11 = this.currentModel;
            Intrinsics.checkNotNull(liveReservationModel11);
            ((ViewGroup.LayoutParams) layoutParams3).width = liveReservationModel11.position.width;
            LiveReservationModel liveReservationModel12 = this.currentModel;
            Intrinsics.checkNotNull(liveReservationModel12);
            ((ViewGroup.LayoutParams) layoutParams3).height = liveReservationModel12.position.height;
            LiveReservationModel liveReservationModel13 = this.currentModel;
            Intrinsics.checkNotNull(liveReservationModel13);
            layoutParams3.x = liveReservationModel13.position.left;
            LiveReservationModel liveReservationModel14 = this.currentModel;
            Intrinsics.checkNotNull(liveReservationModel14);
            layoutParams3.y = liveReservationModel14.position.top - this.parent.getWebScrollY();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.livePanelLayout, layoutParams3);
            return;
        }
        LiveReservationModel liveReservationModel15 = this.currentModel;
        Intrinsics.checkNotNull(liveReservationModel15);
        int i4 = liveReservationModel15.width;
        LiveReservationModel liveReservationModel16 = this.currentModel;
        Intrinsics.checkNotNull(liveReservationModel16);
        int iRoundToInt4 = (i4 - (liveReservationModel16.leftRightPadding * 2)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 158, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ViewGroup.LayoutParams layoutParams4 = this.liveInfoContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams4).width = iRoundToInt4;
        LiveReservationModel liveReservationModel17 = this.currentModel;
        Intrinsics.checkNotNull(liveReservationModel17);
        int iRoundToInt5 = (liveReservationModel17.height - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 68, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2;
        if (iRoundToInt5 < 0) {
            iRoundToInt5 = 0;
        }
        LiveReservationModel liveReservationModel18 = this.currentModel;
        Intrinsics.checkNotNull(liveReservationModel18);
        int iRoundToInt6 = liveReservationModel18.leftRightPadding - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        View view3 = this.livePanelLayout;
        if (iRoundToInt6 > 0) {
            i2 = iRoundToInt6;
        }
        LiveReservationModel liveReservationModel19 = this.currentModel;
        Intrinsics.checkNotNull(liveReservationModel19);
        view3.setPadding(i2, iRoundToInt5, liveReservationModel19.leftRightPadding, iRoundToInt5);
        ViewGroup.LayoutParams layoutParams5 = this.livePanelLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
        AbsoluteLayout.LayoutParams layoutParams6 = (AbsoluteLayout.LayoutParams) layoutParams5;
        LiveReservationModel liveReservationModel20 = this.currentModel;
        Intrinsics.checkNotNull(liveReservationModel20);
        ((ViewGroup.LayoutParams) layoutParams6).width = liveReservationModel20.width;
        LiveReservationModel liveReservationModel21 = this.currentModel;
        Intrinsics.checkNotNull(liveReservationModel21);
        ((ViewGroup.LayoutParams) layoutParams6).height = liveReservationModel21.height;
        LiveReservationModel liveReservationModel22 = this.currentModel;
        Intrinsics.checkNotNull(liveReservationModel22);
        layoutParams6.x = liveReservationModel22.x;
        LiveReservationModel liveReservationModel23 = this.currentModel;
        Intrinsics.checkNotNull(liveReservationModel23);
        layoutParams6.y = liveReservationModel23.y - this.parent.getWebScrollY();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.livePanelLayout, layoutParams6);
    }

    public final void changeBookBtnStyle(C488690IzI c488690IzI, boolean z, boolean z2) {
        BdpPool.runOnMain(new ALambdaS12S0220000_11(c488690IzI, z, this, z2, 0));
    }

    public void setupBookData(C488690IzI c488690IzI, boolean z, boolean z2) {
        BdpPool.runOnMain(new ALambdaS12S0220000_11(c488690IzI, this, z, z2, 1));
    }

    public LiveReservationCardView(MiniAppContext appContext, AbsoluteLayout parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.appContext = appContext;
        this.parent = parent;
        this.webviewId = i;
        this.controller = new LiveReservationCardController(appContext, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24f5, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(getContext())\n     …ion_panel, parent, false)");
        this.livePanelLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2l5_res_0x7f0ab9f4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "livePanelLayout.findView…ervation_title_container)");
        this.liveInfoContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lk6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "livePanelLayout.findView…eservation_avatar_border)");
        this.imgAvatarBorder = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lk7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "livePanelLayout.findView…servation_avatar_border2)");
        this.imgAvatarBorder2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lk5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "livePanelLayout.findView…_live_reservation_avatar)");
        this.imgAvatar = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2l2_res_0x7f0ab9f1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "livePanelLayout.findView…_live_reservation_status)");
        this.liveStatus = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2l4_res_0x7f0ab9f3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "livePanelLayout.findView…v_live_reservation_title)");
        this.liveTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2l3_res_0x7f0ab9f2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "livePanelLayout.findView…tv_live_reservation_time)");
        this.liveTime = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cj9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "livePanelLayout.findView…tn_live_reservation_book)");
        this.btnBook = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cj__res_0x7f0a152a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "livePanelLayout.findView…e_reservation_book_right)");
        this.btnBookRight = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cj_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "livePanelLayout.findView…ve_reservation_book_text)");
        this.btnBookText = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
    }

    public final void startOrEndAnimator(final View view, final View view2, boolean z) {
        if (z) {
            view2.setVisibility(0);
            if (this.animSet == null) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.animSet = animatorSet;
                Intrinsics.checkNotNull(animatorSet);
                ObjectAnimator duration = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.9f).setDuration(500L);
                duration.setRepeatMode(2);
                duration.setRepeatCount(-1);
                AnimatorSet.Builder builderPlay = animatorSet.play(duration);
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.9f).setDuration(500L);
                duration2.setRepeatMode(2);
                duration2.setRepeatCount(-1);
                AnimatorSet.Builder builderWith = builderPlay.with(duration2);
                ObjectAnimator duration3 = ObjectAnimator.ofFloat(view2, "scaleX", 1.0f, 1.2f).setDuration(1000L);
                duration3.setRepeatMode(1);
                duration3.setRepeatCount(-1);
                AnimatorSet.Builder builderWith2 = builderWith.with(duration3);
                ObjectAnimator duration4 = ObjectAnimator.ofFloat(view2, "scaleY", 1.0f, 1.2f).setDuration(1000L);
                duration4.setRepeatMode(1);
                duration4.setRepeatCount(-1);
                AnimatorSet.Builder builderWith3 = builderWith2.with(duration4);
                ObjectAnimator duration5 = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f).setDuration(1000L);
                duration5.setRepeatMode(1);
                duration5.setRepeatCount(-1);
                builderWith3.with(duration5);
                AnimatorSet animatorSet2 = this.animSet;
                Intrinsics.checkNotNull(animatorSet2);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardView.startOrEndAnimator.6
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        view2.setScaleX(1.0f);
                        view2.setScaleY(1.0f);
                        view2.setAlpha(1.0f);
                        view2.setVisibility(4);
                        view.setScaleX(1.0f);
                        view.setScaleY(1.0f);
                    }
                });
            }
            AnimatorSet animatorSet3 = this.animSet;
            if (animatorSet3 != null) {
                animatorSet3.start();
                return;
            }
            return;
        }
        AnimatorSet animatorSet4 = this.animSet;
        if (animatorSet4 == null) {
            return;
        }
        animatorSet4.end();
    }
}
