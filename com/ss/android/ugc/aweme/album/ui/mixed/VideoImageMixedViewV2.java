package com.ss.android.ugc.aweme.album.ui.mixed;

import X.C0XNL;
import X.C1G59;
import X.C418110GKw;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.widget.HorizontalCenterLayoutManager;
import com.ss.android.ugc.aweme.property.CreateImageAlbumNoteBtnText;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class VideoImageMixedViewV2 extends FrameLayout {
    public View a;
    public RecyclerView b;
    public View c;
    public View d;
    public DmtTextView e;
    public LinearLayout f;
    public View g;
    public LinearLayout h;
    public DmtTextView i;
    public DmtTextView j;
    public boolean k;

    public final boolean getEnableBottomDocker() {
        return this.k;
    }

    public final RecyclerView getMediaSelectRecyclerView() {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
            return null;
        }
        return recyclerView;
    }

    public final View getNoteBtn() {
        DmtTextView dmtTextView = this.j;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
            return null;
        }
        return dmtTextView;
    }

    public final View getRootLayout() {
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
            return null;
        }
        return view;
    }

    public final View getSmartVideoBtn() {
        LinearLayout linearLayout = this.h;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartVideoBtn");
            return null;
        }
        return linearLayout;
    }

    public final DmtTextView getSmartVideoTextView() {
        DmtTextView dmtTextView = this.i;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartVideoTextView");
            return null;
        }
        return dmtTextView;
    }

    public final View getSureTextIconView() {
        View view = this.g;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sureTextIconView");
            return null;
        }
        return view;
    }

    public final DmtTextView getSureTextView() {
        DmtTextView dmtTextView = this.e;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sureTextView");
            return null;
        }
        return dmtTextView;
    }

    public final LinearLayout getSureTextViewContainer() {
        LinearLayout linearLayout = this.f;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sureTextContainer");
            return null;
        }
        return linearLayout;
    }

    public final boolean LIZIZ() {
        DmtTextView dmtTextView = this.j;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
            dmtTextView = null;
        }
        if (dmtTextView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void setEnableBottomDocker(boolean z) {
        this.k = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        super.dispatchTouchEvent(ev);
        return true;
    }

    public final void setSmartVideoBtnEnable(boolean z) {
        LinearLayout linearLayout = this.h;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartVideoBtn");
            linearLayout = null;
        }
        linearLayout.setEnabled(z);
    }

    public final void setNoteBtnClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        DmtTextView dmtTextView = this.j;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, onClickListener);
    }

    public final void LIZ(int i) {
        View view;
        if (i < 0) {
            return;
        }
        RecyclerView recyclerView = this.b;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
            recyclerView = null;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            view = viewHolderFindViewHolderForAdapterPosition.itemView;
        } else {
            view = null;
        }
        int i2 = 0;
        if (view == null) {
            RecyclerView recyclerView3 = this.b;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
            } else {
                recyclerView2 = recyclerView3;
            }
            int i3 = i - 1;
            if (i3 > 0) {
                i2 = i3;
            }
            recyclerView2.scrollToPosition(i2);
            return;
        }
        RecyclerView recyclerView4 = this.b;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
        } else {
            recyclerView2 = recyclerView4;
        }
        int i4 = i - 1;
        if (i4 > 0) {
            i2 = i4;
        }
        recyclerView2.smoothScrollToPosition(i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ui.mix7.vid247", "com_ss_android_ugc_aweme_album_ui_mixed_VideoImageMixedViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(boolean z) {
        if (!this.k) {
            return;
        }
        RecyclerView recyclerView = null;
        if (z) {
            RecyclerView recyclerView2 = this.b;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
                recyclerView2 = null;
            }
            if (recyclerView2.getVisibility() == 0) {
                RecyclerView recyclerView3 = this.b;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
                    recyclerView3 = null;
                }
                Object tag = recyclerView3.getTag();
                if (!(tag instanceof Boolean)) {
                    tag = null;
                }
                if (!Intrinsics.areEqual(tag, Boolean.TRUE)) {
                    return;
                }
            }
            View view = this.d;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("separateLine");
                view = null;
            }
            view.setVisibility(0);
            RecyclerView recyclerView4 = this.b;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
                recyclerView4 = null;
            }
            recyclerView4.setVisibility(0);
            RecyclerView recyclerView5 = this.b;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
            } else {
                recyclerView = recyclerView5;
            }
            recyclerView.setTag(Boolean.FALSE);
            return;
        }
        View view2 = this.d;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("separateLine");
            view2 = null;
        }
        view2.setVisibility(8);
        RecyclerView recyclerView6 = this.b;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
            recyclerView6 = null;
        }
        recyclerView6.setVisibility(8);
        RecyclerView recyclerView7 = this.b;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
        } else {
            recyclerView = recyclerView7;
        }
        recyclerView.setTag(Boolean.TRUE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoImageMixedViewV2(Context context, AttributeSet attributeSet) {
        String str;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = true;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2141, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        RecyclerView recyclerView = null;
        try {
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zj4);
            if (linearLayout != null) {
                setBackground(linearLayout.getContext().getDrawable(R.drawable.__res_0x7f08056a));
                TypedValue typedValue = new TypedValue();
                linearLayout.getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
                linearLayout.setForeground(linearLayout.getContext().getDrawable(typedValue.resourceId));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ui.mix7.vid247", "sedra1saf1", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C418110GKw.LIZIZ, e);
        }
        View view = this.a;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lpe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.a;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.a;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view3 = null;
        }
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.a_x_res_0x7f0a0c61), "findViewById(...)");
        View view4 = this.a;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.xtx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view5 = this.a;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.zj3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view6 = this.a;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.zj4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View view7 = this.a;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.zj5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View view8 = this.a;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view8 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.ym2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View view9 = this.a;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view9 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._5q_res_0x7f0a0549);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.j = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View view10 = this.a;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view10 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.ym4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.i = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        DmtTextView dmtTextView = this.j;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
            dmtTextView = null;
        }
        if (((Number) CreateImageAlbumNoteBtnText.LIZ.getValue()).intValue() == 1) {
            str = "写笔记";
        } else {
            str = "发图文";
        }
        dmtTextView.setText(str);
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new HorizontalCenterLayoutManager(context));
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setItemAnimator(null);
        RecyclerView recyclerView4 = this.b;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
        } else {
            recyclerView = recyclerView4;
        }
        recyclerView.setHasFixedSize(true);
    }
}
