package com.ss.android.ugc.aweme.album.ui.mixed;

import X.C0XNL;
import X.C2268221DjV;
import X.C298490BgC;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.settings.MaterialFollowupAlbumAbilityUnified;
import com.ss.android.ugc.aweme.album.widget.HorizontalCenterLayoutManager;
import com.ss.android.ugc.aweme.property.CreateImageAlbumNoteBtnText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class VideoImageMixedView extends FrameLayout {
    public static final /* synthetic */ int z = 0;
    public Map<Integer, View> a;
    public View b;
    public View c;
    public RecyclerView d;
    public DmtTextView e;
    public DmtTextView f;
    public DmtTextView g;
    public DmtTextView h;
    public DmtTextView i;
    public View j;
    public CheckBox k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public CheckBox f8594m;
    public View n;
    public FrameLayout o;
    public boolean p;
    public Boolean q;
    public Boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8595t;
    public DmtTextView u;
    public View v;
    public DuxCheckBox w;
    public TextView x;
    public TextView y;

    public final DuxCheckBox getCustomCheckBoxOrigin() {
        return this.w;
    }

    public final TextView getEcCommentCanSelectCountTv() {
        return this.y;
    }

    public final TextView getEcCommentGoToEditTv() {
        return this.x;
    }

    public final Boolean getEnableAlbumBottomDocker() {
        return this.q;
    }

    public final boolean getEnableBottomDocker() {
        return this.p;
    }

    public final Boolean getEnablePreviewBottomDocker() {
        return this.r;
    }

    public final View getBottomContainer() {
        FrameLayout frameLayout = this.o;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomContainerView");
            return null;
        }
        return frameLayout;
    }

    public final CheckBox getCheckBoxMultiple() {
        CheckBox checkBox = this.k;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBoxMultiple");
            return null;
        }
        return checkBox;
    }

    public final CheckBox getCheckBoxOrigin() {
        CheckBox checkBox = this.f8594m;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBoxOrigin");
            return null;
        }
        return checkBox;
    }

    public final View getCheckBoxWrapperMultiple() {
        View view = this.j;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBoxWrapperMultiple");
            return null;
        }
        return view;
    }

    public final View getCheckBoxWrapperOrigin() {
        View view = this.l;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBoxWrapperOrigin");
            return null;
        }
        return view;
    }

    public final RecyclerView getMediaSelectRecyclerView() {
        RecyclerView recyclerView = this.d;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
            return null;
        }
        return recyclerView;
    }

    public final View getNoteBtn() {
        DmtTextView dmtTextView = this.i;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
            return null;
        }
        return dmtTextView;
    }

    public final View getSmartVideoBtn() {
        DmtTextView dmtTextView = this.g;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartVideoTextView");
            return null;
        }
        return dmtTextView;
    }

    public final View getTemplateTextView() {
        DmtTextView dmtTextView = this.h;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateTextView");
            return null;
        }
        return dmtTextView;
    }

    public final boolean LIZJ() {
        DmtTextView dmtTextView = this.i;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
            dmtTextView = null;
        }
        if (dmtTextView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void LJ() {
        View viewLIZ = LIZ();
        if (viewLIZ != null) {
            viewLIZ.setVisibility(8);
        }
        View viewLIZ2 = LIZ();
        if (viewLIZ2 != null) {
            TimonTransmit.android_view_View_post(viewLIZ2, new Runnable() { // from class: com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedView$showCutsameMixedView$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float height;
                    View viewLIZ3 = this.a.LIZ();
                    AFLambdaS314S0000000_16 aFLambdaS314S0000000_16 = AFLambdaS314S0000000_16.get$arr$(135);
                    AFLambdaS314S0000000_16 aFLambdaS314S0000000_162 = AFLambdaS314S0000000_16.get$arr$(136);
                    View viewLIZ4 = this.a.LIZ();
                    if (viewLIZ4 != null) {
                        height = viewLIZ4.getHeight();
                    } else {
                        height = 0.0f;
                    }
                    C298490BgC.LIZ(viewLIZ3, true, aFLambdaS314S0000000_16, aFLambdaS314S0000000_162, height);
                }
            });
        }
    }

    public final View getHintTextView() {
        if (this.f8595t) {
            View view = this.v;
            Intrinsics.checkNotNull(view);
            return view;
        }
        DmtTextView dmtTextView = this.f;
        if (dmtTextView != null) {
            return dmtTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
        return null;
    }

    public final DmtTextView getSureTextView() {
        if (this.f8595t) {
            DmtTextView dmtTextView = this.u;
            Intrinsics.checkNotNull(dmtTextView);
            return dmtTextView;
        }
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 != null) {
            return dmtTextView2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sureTextView");
        return null;
    }

    public final View LIZ() {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.bottom_layout));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bottom_layout);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(R.id.bottom_layout), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void setEnableAlbumBottomDocker(Boolean bool) {
        this.q = bool;
    }

    public final void setEnableBottomDocker(boolean z2) {
        this.p = z2;
    }

    public final void setEnablePreviewBottomDocker(Boolean bool) {
        this.r = bool;
    }

    public final void setInPreview(boolean z2) {
        this.s = z2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        super.dispatchTouchEvent(ev);
        return true;
    }

    public final void setSmartVideoBtnEnable(boolean z2) {
        DmtTextView dmtTextView = this.g;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartVideoTextView");
            dmtTextView = null;
        }
        dmtTextView.setEnabled(z2);
    }

    public final void LIZIZ(int i) {
        View view;
        if (i < 0) {
            return;
        }
        RecyclerView recyclerView = this.d;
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
            RecyclerView recyclerView3 = this.d;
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
        RecyclerView recyclerView4 = this.d;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ui.mix7.VideoImageMixedView", "com_ss_android_ugc_aweme_album_ui_mixed_VideoImageMixedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(boolean z2) {
        if (!this.p) {
            return;
        }
        if (this.s && Intrinsics.areEqual(this.r, Boolean.FALSE)) {
            return;
        }
        if (!this.s && Intrinsics.areEqual(this.q, Boolean.FALSE)) {
            return;
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
            recyclerView = null;
        }
        C298490BgC.LIZ(recyclerView, z2, AFLambdaS314S0000000_16.get$arr$(137), AFLambdaS314S0000000_16.get$arr$(138), UIUtils.dip2Px(getContext(), 80.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoImageMixedView(Context context, AttributeSet attributeSet) {
        String str;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.p = true;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2140, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.b = viewInflate;
        DmtTextView dmtTextView = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rfx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.b;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_x_res_0x7f0a0c61);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.o = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2 = this.b;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view3 = this.b;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.zj3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view4 = this.b;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._4fg_res_0x7f0ac585);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (MaterialFollowupAlbumAbilityUnified.LIZ()) {
            DmtTextView dmtTextView2 = this.f;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
                dmtTextView2 = null;
            }
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        }
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
            if (MaterialFollowupAlbumAbilityUnified.LIZ()) {
                DmtTextView dmtTextView3 = this.e;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sureTextView");
                    dmtTextView3 = null;
                }
                dmtTextView3.setTextSize(2, 15.0f);
            } else {
                DmtTextView dmtTextView4 = this.e;
                if (dmtTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sureTextView");
                    dmtTextView4 = null;
                }
                C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(dmtTextView4, true);
            }
            DmtTextView dmtTextView5 = this.f;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
                dmtTextView5 = null;
            }
            dmtTextView5.setTextSize(1, 13.0f);
        }
        View view5 = this.b;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view5 = null;
        }
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ym4), "findViewById(...)");
        View view6 = this.b;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.ymu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        DmtTextView dmtTextView6 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.g = dmtTextView6;
        if (dmtTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartVideoTextView");
            dmtTextView6 = null;
        }
        dmtTextView6.setText(context.getString(R.string.__res_0x7f112231));
        View view7 = this.b;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._5q_res_0x7f0a0549);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View view8 = this.b;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view8 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.ym6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View view9 = this.b;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view9 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.did);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View view10 = this.b;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view10 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.checkbox);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.k = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View view11 = this.b;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view11 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.die);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View view12 = this.b;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view12 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.dh9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.f8594m = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View view13 = this.b;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRootView");
            view13 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.bottom_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        RecyclerView recyclerView = this.d;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new HorizontalCenterLayoutManager(context));
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setItemAnimator(null);
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSelectRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setHasFixedSize(true);
        DmtTextView dmtTextView7 = this.i;
        if (dmtTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
            dmtTextView7 = null;
        }
        if (((Number) CreateImageAlbumNoteBtnText.LIZ.getValue()).intValue() == 1) {
            str = "写笔记";
        } else {
            str = "发图文";
        }
        dmtTextView7.setText(str);
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale() > 1.0f) {
            int iDip2Px = (int) UIUtils.dip2Px(context, 4.0f);
            DmtTextView dmtTextView8 = this.e;
            if (dmtTextView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sureTextView");
            } else {
                dmtTextView = dmtTextView8;
            }
            dmtTextView.setPadding(iDip2Px, 0, iDip2Px, 0);
            getSmartVideoBtn().setPadding(iDip2Px, 0, iDip2Px, 0);
        }
    }

    public final void LIZLLL(String str, boolean z2, boolean z3) {
        DmtTextView dmtTextView = null;
        if (TextUtils.isEmpty(str)) {
            if (z2 || z3) {
                DmtTextView dmtTextView2 = this.f;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
                    dmtTextView2 = null;
                }
                dmtTextView2.setText("");
            }
        } else {
            DmtTextView dmtTextView3 = this.f;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
                dmtTextView3 = null;
            }
            dmtTextView3.setText(str);
        }
        DmtTextView dmtTextView4 = this.f;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
            dmtTextView4 = null;
        }
        DmtTextView dmtTextView5 = this.f;
        if (dmtTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
        } else {
            dmtTextView = dmtTextView5;
        }
        dmtTextView4.setContentDescription(dmtTextView.getText());
    }
}
