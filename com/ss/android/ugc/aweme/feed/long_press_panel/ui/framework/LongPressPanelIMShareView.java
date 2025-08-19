package com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework;

import X.C0E4J;
import X.C0XNL;
import X.C1081700e97;
import X.C1081710e98;
import X.C1090930eO0;
import X.C1254720ieB;
import X.C1261570ipE;
import X.InterfaceC1082350eAA;
import X.InterfaceC1861020yQ5;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LongPressPanelIMShareView extends ConstraintLayout {
    public static final C1081700e97 x = new C1081700e97();
    public static final Lazy<Integer> y = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS300S0000000_4.get$arr$(389));
    public final boolean a;
    public View b;
    public LongPressPanelSmartCircleImageView c;
    public SmartCircleImageView d;
    public ImageView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public ImageView i;
    public ImageView j;
    public ViewStub k;
    public DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1861020yQ5 f9910m;
    public int n;
    public IMContact o;
    public final C1081710e98 p;
    public final Lazy q;
    public final LongPressEventDelegate r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9911t;
    public int u;
    public int v;
    public int w;

    public final int getActiveStatus() {
        return this.v;
    }

    public final boolean getAdaptLargeFontMode() {
        return this.a;
    }

    public final IMContact getContact() {
        return this.o;
    }

    public final int getShareState() {
        return this.w;
    }

    public final InterfaceC1861020yQ5 getStreak() {
        return this.f9910m;
    }

    public final InterfaceC1082350eAA getStreakCallback() {
        return this.p;
    }

    public final int getStreakWidth() {
        return this.n;
    }

    public final int getViewType() {
        return this.u;
    }

    private final int getScreenWidth() {
        return ((Number) this.q.getValue()).intValue();
    }

    private final GradientDrawable getStorySubscriptBackground() {
        return (GradientDrawable) this.f9911t.getValue();
    }

    public final View getItemContainer() {
        if (this.b == null) {
            this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.epc);
        }
        return this.b;
    }

    public final GradientDrawable getUserSubscriptBackground() {
        return (GradientDrawable) this.s.getValue();
    }

    public final TextView getActiveView() {
        if (this.g == null) {
            this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p3e);
        }
        return this.g;
    }

    public final ImageView getAirplaneView() {
        if (this.e == null) {
            this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p3g);
        }
        return this.e;
    }

    public final SmartCircleImageView getAvatarBGView() {
        if (this.d == null) {
            this.d = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p3i);
        }
        return this.d;
    }

    public final LongPressPanelSmartCircleImageView getAvatarView() {
        if (this.c == null) {
            this.c = (LongPressPanelSmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p3h);
        }
        return this.c;
    }

    public final DuxImageView getMultiShareSelected() {
        if (this.l == null) {
            this.l = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p3d);
        }
        return this.l;
    }

    public final ViewStub getRelationCircleAvatar() {
        if (this.k == null) {
            this.k = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vwl);
        }
        return this.k;
    }

    public final ImageView getSendMsgArrow() {
        if (this.j == null) {
            this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p3k);
        }
        return this.j;
    }

    public final TextView getSendMsgView() {
        if (this.h == null) {
            this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p3l);
        }
        return this.h;
    }

    public final TextView getTitleView() {
        if (this.f == null) {
            this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p3j);
        }
        return this.f;
    }

    public final ImageView getUserActiveStatusView() {
        if (this.i == null) {
            this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p3f);
        }
        return this.i;
    }

    static {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 68, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        new ViewGroup.MarginLayoutParams(C1081700e97.LIZLLL(), -2).setMargins(2, 0, 2, 0);
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C1081700e97.LIZIZ();
    }

    public final void D1() {
        Object parent;
        View view;
        Object parent2;
        View view2;
        LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
        SmartCircleImageView avatarBGView = getAvatarBGView();
        longPressPanelUtils.getClass();
        LongPressPanelUtils.LJIJ(longPressPanelUtils, avatarBGView, Integer.valueOf(LongPressPanelUtils.LJII()), null, null, 12);
        LongPressPanelUtils.LJIJ(longPressPanelUtils, getAvatarView(), Integer.valueOf(LongPressPanelUtils.LJII()), null, null, 12);
        LongPressPanelUtils.LJIJ(longPressPanelUtils, getRelationCircleAvatar(), Integer.valueOf(LongPressPanelUtils.LJII()), null, null, 12);
        ImageView airplaneView = getAirplaneView();
        if (airplaneView != null) {
            parent = airplaneView.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            view = (View) parent;
        } else {
            view = null;
        }
        LongPressPanelUtils.LJIJ(longPressPanelUtils, view, Integer.valueOf(LongPressPanelUtils.LIZLLL()), null, null, 12);
        LongPressPanelUtils.LJIJ(longPressPanelUtils, getAirplaneView(), Integer.valueOf(((Number) LongPressPanelUtils.LJ.getValue()).intValue()), null, null, 12);
        ImageView userActiveStatusView = getUserActiveStatusView();
        if (userActiveStatusView != null) {
            parent2 = userActiveStatusView.getParent();
        } else {
            parent2 = null;
        }
        if (parent2 instanceof ViewGroup) {
            view2 = (View) parent2;
        } else {
            view2 = null;
        }
        float f = 24;
        LongPressPanelUtils.LJIJ(longPressPanelUtils, view2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 12);
        LongPressPanelUtils.LJIJ(longPressPanelUtils, getUserActiveStatusView(), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 12);
    }

    public final void setActiveStatus(int i) {
        this.v = i;
    }

    public final void setActiveView(TextView textView) {
        this.g = textView;
    }

    public final void setAirplaneView(ImageView imageView) {
        this.e = imageView;
    }

    public final void setAvatarBGView(SmartCircleImageView smartCircleImageView) {
        this.d = smartCircleImageView;
    }

    public final void setAvatarView(LongPressPanelSmartCircleImageView longPressPanelSmartCircleImageView) {
        this.c = longPressPanelSmartCircleImageView;
    }

    public final void setContact(IMContact iMContact) {
        this.o = iMContact;
    }

    public final void setItemContainer(View view) {
        this.b = view;
    }

    public final void setMultiShareSelected(DuxImageView duxImageView) {
        this.l = duxImageView;
    }

    public final void setRelationCircleAvatar(ViewStub viewStub) {
        this.k = viewStub;
    }

    public final void setSendMsgArrow(ImageView imageView) {
        this.j = imageView;
    }

    public final void setSendMsgView(TextView textView) {
        this.h = textView;
    }

    public final void setShareState(int i) {
        this.w = i;
    }

    public final void setStreak(InterfaceC1861020yQ5 interfaceC1861020yQ5) {
        this.f9910m = interfaceC1861020yQ5;
    }

    public final void setStreakWidth(int i) {
        this.n = i;
    }

    public final void setTitleView(TextView textView) {
        this.f = textView;
    }

    public final void setUserActiveStatusView(ImageView imageView) {
        this.i = imageView;
    }

    public final void setViewType(int i) {
        this.u = i;
    }

    public final void E1(CharSequence charSequence) {
        TextView titleView;
        if (charSequence != null && (titleView = getTitleView()) != null) {
            titleView.setText(charSequence);
        }
    }

    public final void setLongClickListener(View.OnLongClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.r.LIZLLL = listener;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.fra1.LongPressPanelIMShareView", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_framework_LongPressPanelIMShareView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener aCListenerS18S0200000_4 = new ACListenerS18S0200000_4(this, onClickListener, 149);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            aCListenerS18S0200000_4 = new C0E4J(this, aCListenerS18S0200000_4);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            aCListenerS18S0200000_4 = new OnClickListenerDelegate(this, aCListenerS18S0200000_4);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(aCListenerS18S0200000_4);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Float fValueOf;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (i == 0) {
            LongPressPanelSmartCircleImageView avatarView = getAvatarView();
            if (avatarView != null) {
                fValueOf = Float.valueOf(avatarView.getScaleX());
            } else {
                fValueOf = null;
            }
            if (!Intrinsics.areEqual(fValueOf, 1.0f)) {
                C1090930eO0.LJII(1.0f, CollectionsKt__CollectionsKt.listOf((Object[]) new SmartCircleImageView[]{getAvatarView(), getAvatarBGView()}));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0e98] */
    public LongPressPanelIMShareView(Context context, LongPressPanelParams.Companion.StyleMode styleMode, boolean z) {
        int iRoundToInt;
        Object parent;
        Object parent2;
        TextView titleView;
        Object parent3;
        View view;
        Object parent4;
        View view2;
        View view3;
        ViewParent parent5;
        View view4;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        this.p = new InterfaceC1082350eAA() { // from class: X.0e98
            @Override // X.InterfaceC1082350eAA
            public final void LIZ(int i, String str) {
                if (Intrinsics.areEqual(C1070790drW.LIZ(this.LIZ.getContact()), str)) {
                    this.LIZ.setStreakWidth(i);
                }
            }
        };
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(context, 507));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d093c, this);
        x.getClass();
        LppAdaptLargeFontModeExp.LIZ.getClass();
        if (LppAdaptLargeFontModeExp.LIZ()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(iRoundToInt / 2.0f);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(C1081700e97.LIZLLL(), -2);
        marginLayoutParams.setMargins(iRoundToInt2, 0, iRoundToInt2, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
        LongPressEventDelegate longPressEventDelegate = new LongPressEventDelegate(this);
        this.r = longPressEventDelegate;
        setClickable(true);
        setClipChildren(false);
        setClipToPadding(false);
        longPressEventDelegate.LJ = new ALambdaS961S0100000_24(this, 51);
        LongPressPanelSmartCircleImageView avatarView = getAvatarView();
        if (avatarView != null) {
            ViewGroup.LayoutParams layoutParams = avatarView.getLayoutParams();
            layoutParams.width = C1081700e97.LIZIZ();
            layoutParams.height = C1081700e97.LIZIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarView, layoutParams);
        }
        SmartCircleImageView avatarBGView = getAvatarBGView();
        if (avatarBGView != null) {
            ViewGroup.LayoutParams layoutParams2 = avatarBGView.getLayoutParams();
            layoutParams2.width = C1081700e97.LIZIZ();
            layoutParams2.height = C1081700e97.LIZIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarBGView, layoutParams2);
        }
        ViewStub relationCircleAvatar = getRelationCircleAvatar();
        if (relationCircleAvatar != null) {
            ViewGroup.LayoutParams layoutParams3 = relationCircleAvatar.getLayoutParams();
            layoutParams3.width = C1081700e97.LIZIZ();
            layoutParams3.height = C1081700e97.LIZIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relationCircleAvatar, layoutParams3);
        }
        ImageView airplaneView = getAirplaneView();
        if (airplaneView != null) {
            parent = airplaneView.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view4 = (View) parent) != null) {
            float f = 18;
            view4.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            view4.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            UiSizeChangeExtKt.LJIILL(view4);
            UiSizeChangeExtKt.LJIILLIIL(view4);
        }
        ImageView airplaneView2 = getAirplaneView();
        if (airplaneView2 != null && (parent5 = airplaneView2.getParent()) != null) {
            parent2 = parent5.getParent();
        } else {
            parent2 = null;
        }
        if ((parent2 instanceof View) && (view3 = (View) parent2) != null) {
            UiSizeChangeExtKt.LJIILL(view3);
            UiSizeChangeExtKt.LJIILLIIL(view3);
        }
        ImageView userActiveStatusView = getUserActiveStatusView();
        if (userActiveStatusView != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4"));
            float f2 = 22;
            gradientDrawable.setSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            gradientDrawable.setShape(1);
            userActiveStatusView.setBackground(gradientDrawable);
        }
        if (z) {
            if (LppAdaptLargeFontModeExp.LIZLLL()) {
                if (LppAdaptLargeFontModeExp.LJ() == 1) {
                    D1();
                } else {
                    LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
                    LongPressPanelUtils.LJIJ(longPressPanelUtils, getItemContainer(), null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, 10);
                    SmartCircleImageView avatarBGView2 = getAvatarBGView();
                    Lazy lazy = LongPressPanelUtils.LJJIIJZLJL;
                    LongPressPanelUtils.LJIJ(longPressPanelUtils, avatarBGView2, Integer.valueOf(((Number) lazy.getValue()).intValue()), null, null, 12);
                    LongPressPanelUtils.LJIJ(longPressPanelUtils, getAvatarView(), Integer.valueOf(((Number) lazy.getValue()).intValue()), null, null, 12);
                    LongPressPanelUtils.LJIJ(longPressPanelUtils, getRelationCircleAvatar(), Integer.valueOf(((Number) lazy.getValue()).intValue()), null, null, 12);
                    ImageView airplaneView3 = getAirplaneView();
                    if (airplaneView3 != null) {
                        parent3 = airplaneView3.getParent();
                    } else {
                        parent3 = null;
                    }
                    if (parent3 instanceof ViewGroup) {
                        view = (View) parent3;
                    } else {
                        view = null;
                    }
                    LongPressPanelUtils.LJIJ(longPressPanelUtils, view, Integer.valueOf(LongPressPanelUtils.LJ()), null, null, 12);
                    LongPressPanelUtils.LJIJ(longPressPanelUtils, getAirplaneView(), Integer.valueOf(((Number) LongPressPanelUtils.LJII.getValue()).intValue()), null, null, 12);
                    ImageView userActiveStatusView2 = getUserActiveStatusView();
                    if (userActiveStatusView2 != null) {
                        parent4 = userActiveStatusView2.getParent();
                    } else {
                        parent4 = null;
                    }
                    if (parent4 instanceof ViewGroup) {
                        view2 = (View) parent4;
                    } else {
                        view2 = null;
                    }
                    float f3 = 26;
                    LongPressPanelUtils.LJIJ(longPressPanelUtils, view2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 12);
                    LongPressPanelUtils.LJIJ(longPressPanelUtils, getUserActiveStatusView(), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 12);
                }
                LongPressPanelUtils longPressPanelUtils2 = LongPressPanelUtils.LIZ;
                ImageView sendMsgArrow = getSendMsgArrow();
                longPressPanelUtils2.getClass();
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, sendMsgArrow, Integer.valueOf(((Number) LongPressPanelUtils.LJFF.getValue()).intValue()), null, null, 12);
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, getTitleView(), null, null, Integer.valueOf(((Number) LongPressPanelUtils.LJIIL.getValue()).intValue()), 6);
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, getActiveView(), null, null, Integer.valueOf(LongPressPanelUtils.LIZLLL()), 6);
            } else {
                D1();
                LongPressPanelUtils longPressPanelUtils3 = LongPressPanelUtils.LIZ;
                ImageView sendMsgArrow2 = getSendMsgArrow();
                longPressPanelUtils3.getClass();
                LongPressPanelUtils.LJIJ(longPressPanelUtils3, sendMsgArrow2, Integer.valueOf(((Number) LongPressPanelUtils.LIZJ.getValue()).intValue()), null, null, 12);
                LongPressPanelUtils.LJIJ(longPressPanelUtils3, getTitleView(), null, null, Integer.valueOf(LongPressPanelUtils.LIZJ()), 6);
                LongPressPanelUtils.LJIJ(longPressPanelUtils3, getActiveView(), null, null, Integer.valueOf(((Number) LongPressPanelUtils.LJIIIZ.getValue()).intValue()), 6);
            }
            LongPressPanelUtils longPressPanelUtils4 = LongPressPanelUtils.LIZ;
            TextView sendMsgView = getSendMsgView();
            longPressPanelUtils4.getClass();
            LongPressPanelUtils.LJIILLIIL(sendMsgView, null);
            LongPressPanelUtils.LJIILLIIL(getTitleView(), null);
            LongPressPanelUtils.LJIILLIIL(getActiveView(), null);
        }
        if (styleMode != null && styleMode.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK && (titleView = getTitleView()) != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            titleView.setTextColor(C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d4, context2));
        }
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(120));
        this.f9911t = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(119));
        this.u = -1;
    }
}
