package com.ss.android.ugc.aweme.social.profilevisitor;

import X.C0MI7;
import X.C0W1X;
import X.C0XNL;
import X.C0XZE;
import X.C0XZF;
import X.C19270310Kk;
import X.C194969119o;
import X.C19512111Fk;
import X.C564520LyJ;
import X.InterpolatorC300840Bjz;
import X.ViewOnTouchListenerC1362880lSd;
import Y.AConsumerS107S0100000_20;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS211S0200000_4;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.SimpleUserStruct;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class VisitorEntranceView extends ConstraintLayout implements View.OnClickListener {
    public static final int A;
    public static final int B;
    public Map<Integer, View> a;
    public final SmartCircleImageView b;
    public final TextView c;
    public final TextView d;
    public int e;
    public int f;
    public SimpleUserStruct g;
    public ValueAnimator h;
    public ValueAnimator i;
    public ValueAnimator j;
    public final InterpolatorC300840Bjz k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f12711m;
    public boolean n;
    public Function0<Boolean> o;
    public final Lazy p;
    public final String q;
    public DuxPopover r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12712t;
    public boolean u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VisitorEntranceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Function0<Boolean> getBeforeShow() {
        return this.o;
    }

    private final int getIconInitSize() {
        int i = this.y;
        return this.v + i + i;
    }

    private final int getInitSize() {
        return getIconInitSize();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final int getIconTextInitSize() {
        int i = A;
        return this.v + i + (this.w * 2) + i;
    }

    private final Keva getKeva() {
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    private final int getTextInitSize() {
        int i = A;
        return B + i + (this.w * 2) + i;
    }

    private final int getVisitorThumbEntranceFinalSize() {
        int i = A;
        return this.v + i + B + (this.w * 3) + i;
    }

    private final int getNinetyNinePlusFinalSize() {
        int i = A;
        return this.v + i + B + (this.w * 3) + this.z + (this.x * 3) + i;
    }

    private final int getOneDigitFinalSize() {
        int i = A;
        return this.v + i + B + (this.w * 3) + this.z + this.x + i;
    }

    private final int getTextNinetyNinePlusFinalSize() {
        int i = A;
        return B + i + (this.w * 3) + this.z + (this.x * 3) + i;
    }

    private final int getTextOneDigitFinalSize() {
        int i = A;
        return B + i + (this.w * 3) + this.z + this.x + i;
    }

    private final int getTextTwoDigitsFinalSize() {
        int i = A;
        return B + i + (this.w * 3) + this.z + (this.x * 2) + i;
    }

    private final int getTwoDigitsFinalSize() {
        int i = A;
        return this.v + i + B + (this.w * 3) + this.z + (this.x * 2) + i;
    }

    static {
        Context context = C0XZF.LIZ;
        UIUtils.dip2Px(context, 32.0f);
        UIUtils.dip2Px(context, 66.0f);
        UIUtils.dip2Px(context, 91.0f);
        UIUtils.dip2Px(context, 99.0f);
        UIUtils.dip2Px(context, 107.0f);
        UIUtils.dip2Px(context, 48.0f);
        UIUtils.dip2Px(context, 71.0f);
        UIUtils.dip2Px(context, 79.0f);
        UIUtils.dip2Px(context, 87.0f);
        UIUtils.dip2Px(context, 82.0f);
        A = (int) UIUtils.dip2Px(context, 10.0f);
        B = (int) UIUtils.dip2Px(context, 2.0f);
    }

    private final String getVisitorText() {
        boolean z;
        if (this.f > 0) {
            z = true;
        } else {
            z = false;
        }
        String strValueOf = "99+";
        if (z) {
            Context context = getContext();
            Object[] objArr = new Object[1];
            int i = this.f;
            if (i <= 99) {
                strValueOf = String.valueOf(i);
            }
            objArr[0] = strValueOf;
            String string = context.getString(R.string.__res_0x7f116f47, objArr);
            Intrinsics.checkNotNull(string);
            return string;
        }
        Context context2 = getContext();
        Object[] objArr2 = new Object[1];
        int i2 = this.e;
        if (i2 <= 99) {
            strValueOf = String.valueOf(i2);
        }
        objArr2[0] = strValueOf;
        String string2 = context2.getString(R.string.__res_0x7f116fcc, objArr2);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final void T1() {
        Activity activity;
        if (this.u && this.f12712t && this.f > 0 && getKeva().getBoolean(this.q, true)) {
            Context context = getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                builder.LJIILL = R.string.__res_0x7f116f46;
                builder.setAutoDismissDelayMillis(6000L);
                DuxPopover duxPopoverBuild = builder.build();
                this.r = duxPopoverBuild;
                if (duxPopoverBuild != null) {
                    duxPopoverBuild.show(this, 80, true);
                }
                getKeva().storeBoolean(this.q, false);
                this.s = true;
            }
        }
    }

    public final void setBeforeShow(Function0<Boolean> function0) {
        this.o = function0;
    }

    public final void onChangeProfileVisitorStatusEvent(C0W1X event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZ) {
            AccountProxyService.userService().getCurUser().familiarVisitorUser = null;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            E1(this, view);
        } else {
            OperateMonitor.onClick(view, VisitorEntranceView.class.getName());
            E1(this, view);
        }
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final int L1(int i) {
        if (this.f12711m && this.n) {
            if (i > 99) {
                return getTextNinetyNinePlusFinalSize();
            }
            if (i >= 10) {
                return getTextTwoDigitsFinalSize();
            }
            return getTextOneDigitFinalSize();
        }
        if (i > 99) {
            return getNinetyNinePlusFinalSize();
        }
        if (i >= 10) {
            return getTwoDigitsFinalSize();
        }
        return getOneDigitFinalSize();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.pro26.VisitorEntranceView", "com_ss_android_ugc_aweme_social_profilevisitor_VisitorEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        if (f == 0.0f || f == 1.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VisitorEntranceView#setAlpha: ");
            sb.append(f);
            C0MI7.LIZ(StringBuilderCache.release(sb));
        }
    }

    public final void H1(User user) {
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator valueAnimator2 = this.i;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            return;
        }
        Q1(user);
        getLayoutParams().width = getInitSize();
        this.d.setAlpha(1.0f);
        this.c.setAlpha(0.0f);
        C0MI7.LIZ("VisitorEntranceView#doAnimation: set alpha 0f");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.j = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 164));
        }
        ValueAnimator valueAnimator3 = this.j;
        if (valueAnimator3 != null) {
            valueAnimator3.setInterpolator(this.k);
        }
        ValueAnimator valueAnimator4 = this.j;
        if (valueAnimator4 != null) {
            valueAnimator4.setDuration(250L);
        }
        ValueAnimator valueAnimator5 = this.j;
        if (valueAnimator5 != null) {
            valueAnimator5.start();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getInitSize(), L1(Math.max(this.e, this.f)));
        this.h = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new AUListenerS211S0200000_4(layoutParams, this, 25));
        }
        ValueAnimator valueAnimator6 = this.h;
        if (valueAnimator6 != null) {
            valueAnimator6.setInterpolator(this.k);
        }
        ValueAnimator valueAnimator7 = this.h;
        if (valueAnimator7 != null) {
            valueAnimator7.setDuration(300L);
        }
        ValueAnimator valueAnimator8 = this.h;
        if (valueAnimator8 != null) {
            valueAnimator8.start();
        }
        I1(50L, new ALambdaS851S0100000_20(this, 799));
        this.l = 2;
    }

    public final void Q1(User user) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0MI7.LIZ("VisitorEntranceView#showFullVisitorInfo");
        String string = null;
        if ((this.e == 0 || C194969119o.LIZIZ.LIZJ(user)) && this.f <= 0) {
            TextView textView = this.c;
            if (textView != null) {
                textView.setVisibility(8);
            }
            C0MI7.LIZ("VisitorEntranceView#showFullVisitorInfo: set visibility gone");
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f117120);
            }
            setContentDescription(string);
            return;
        }
        this.d.setVisibility(8);
        this.c.setVisibility(0);
        C0MI7.LIZ("VisitorEntranceView#showFullVisitorInfo: set visibility VISIBLE");
        this.c.setText(getVisitorText());
        StringBuilder sb = StringBuilderCache.get();
        CharSequence text = this.c.getText();
        if (text != null) {
            string = text.toString();
        }
        sb.append(string);
        sb.append("按钮");
        setContentDescription(StringBuilderCache.release(sb));
        C564520LyJ.LIZ(this.c);
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginEnd(C19270310Kk.LIZIZ.LJIILLIIL(2.0f));
        }
        C19270310Kk c19270310Kk = C19270310Kk.LIZIZ;
        setPadding(c19270310Kk.LJIILLIIL(8.0f), 0, c19270310Kk.LJIILLIIL(10.0f), 0);
        if (this.f12711m && this.n) {
            this.b.setVisibility(8);
            setPadding(c19270310Kk.LJIILLIIL(10.0f), 0, c19270310Kk.LJIILLIIL(10.0f), 0);
        }
        getLayoutParams().width = L1(Math.max(this.e, this.f));
        T1();
    }

    public final void P1(User user) {
        int lastNewVisitorCount;
        int lastNewHtsGreetCount;
        SimpleUserStruct simpleUserStruct;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        List<SimpleUserStruct> list;
        if (getVisibility() != 0) {
            return;
        }
        if (user != null) {
            lastNewVisitorCount = C19512111Fk.LIZIZ.getLastNewVisitorCount(user);
        } else {
            lastNewVisitorCount = 0;
        }
        this.e = lastNewVisitorCount;
        if (user != null) {
            lastNewHtsGreetCount = C19512111Fk.LIZIZ.getLastNewHtsGreetCount(user);
        } else {
            lastNewHtsGreetCount = 0;
        }
        this.f = lastNewHtsGreetCount;
        String string = null;
        if (user != null && (list = user.familiarVisitorUser) != null) {
            simpleUserStruct = (SimpleUserStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        } else {
            simpleUserStruct = null;
        }
        this.g = simpleUserStruct;
        if (!C19270310Kk.LIZIZ.LJ()) {
            return;
        }
        Function0<Boolean> function0 = this.o;
        if (function0 != null && function0.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C0MI7.LIZ("VisitorEntranceView#showIconOnly");
        this.b.setVisibility(0);
        this.c.setVisibility(8);
        C0MI7.LIZ("VisitorEntranceView#showInitState: set visibility gone");
        Context context = getContext();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f117120);
        }
        setContentDescription(string);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f08509b);
        lightenImageRequestBuilderLoad.callerId("visitor_entrance_view");
        lightenImageRequestBuilderLoad.into(this.b);
        lightenImageRequestBuilderLoad.display();
        if (this.f > 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f08509c);
            lightenImageRequestBuilderLoad2.callerId("visitor_entrance_view");
            lightenImageRequestBuilderLoad2.into(this.b);
            lightenImageRequestBuilderLoad2.display();
        }
        this.d.setVisibility(8);
        getLayoutParams().width = getInitSize();
        requestLayout();
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginEnd(0);
        }
        int i = this.y;
        setPadding(i, 0, i, 0);
        if ((this.e == 0 || C194969119o.LIZIZ.LIZJ(user)) && this.f <= 0) {
            this.l = 0;
            return;
        }
        int i2 = this.l;
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 != 2) {
                    return;
                }
                Q1(user);
                return;
            } else {
                I1(1000L, new ALambdaS545S0200000_20(this, user, 100));
                this.l = 1;
                return;
            }
        }
        I1(1000L, new ALambdaS545S0200000_20(this, user, 99));
        this.l = 1;
    }

    public final void I1(long j, Function0 function0) {
        Observable.just(1).delay(j, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS888S0100000_4(function0, (Function0<Unit>) 703), 79));
    }

    public static void E1(VisitorEntranceView visitorEntranceView, View view) {
        String str;
        visitorEntranceView.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("enter_method", "click");
        bundle.putString("enter_from", "personal_homepage");
        bundle.putString("notice_type", "number");
        bundle.putInt("hts_new_greet_count", visitorEntranceView.f);
        bundle.putBoolean("has_show_hts_greet_popup", visitorEntranceView.s);
        SimpleUserStruct simpleUserStruct = visitorEntranceView.g;
        String simpleName = null;
        if (simpleUserStruct != null) {
            str = simpleUserStruct.uid;
        } else {
            str = null;
        }
        bundle.putString("visitor_user_id", str);
        if (!C194969119o.LIZIZ.LIZLLL(bundle)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(visitorEntranceView.getContext(), "aweme://familiar/profilevisitor");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(visitorEntranceView.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.pro26.VisitorEntranceView", "com_ss_android_ugc_aweme_social_profilevisitor_VisitorEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisitorEntranceView(Context context, AttributeSet attributeSet, int i) {
        boolean z;
        int iDip2Px;
        RoundingParams roundingParams;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.k = new InterpolatorC300840Bjz(0.25f, 0.1f, 0.25f, 1.0f);
        this.l = -1;
        if (ScreenUtils.getScreenWidth(context) < ((int) UIUtils.dip2Px(360.0f))) {
            z = true;
        } else {
            z = false;
        }
        this.f12711m = z;
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(665));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("familiar_visitor_show_times_");
        sb.append(AccountProxyService.userService().getCurUserId());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_hts_greet_show_bubble_");
        sb2.append(AccountProxyService.userService().getCurUserId());
        this.q = StringBuilderCache.release(sb2);
        Context context2 = C0XZF.LIZ;
        this.v = (int) UIUtils.dip2Px(context2, 20.0f);
        if (ProfileLargeFontRefineExp.LIZ()) {
            iDip2Px = ProfileLargeFontModeUtil.LIZ.LIZIZ(13, 2, 3);
        } else {
            iDip2Px = (int) UIUtils.dip2Px(context2, 13.0f);
        }
        this.w = iDip2Px;
        this.x = (int) UIUtils.dip2Px(context2, 8.0f);
        this.y = (int) UIUtils.dip2Px(context2, 6.0f);
        this.z = (int) UIUtils.dip2Px(context2, 2.0f);
        C0XZE profileLargeFontModeUtil = ProfileServiceImpl.LIZ().getProfileLargeFontModeUtil();
        ViewGroup.inflate(context, R.layout.__res_0x7f0d1d83, this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ViewOnTouchListenerC1362880lSd());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
        SmartCircleImageView smartCircleImageView = (SmartCircleImageView) D1(R.id._4vx_res_0x7f0ac81c);
        this.b = smartCircleImageView;
        if (ProfileLargeFontRefineExp.LIZ() && (roundingParams = smartCircleImageView.getHierarchy().getRoundingParams()) != null) {
            roundingParams.setRoundAsCircle(false);
            smartCircleImageView.getHierarchy().setRoundingParams(roundingParams);
        }
        TextView textView = (TextView) D1(R.id._4wa_res_0x7f0ac82d);
        this.c = textView;
        TextView textView2 = (TextView) D1(R.id.lvr);
        this.d = textView2;
        if (ProfileLargeFontRefineExp.LIZ()) {
            this.v = profileLargeFontModeUtil.LIZIZ(20, 2, 4);
            this.w = profileLargeFontModeUtil.LIZIZ(13, 2, 3);
            this.x = profileLargeFontModeUtil.LIZIZ(8, 2, 3);
            this.y = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            profileLargeFontModeUtil.LJI(20, 2, 4, smartCircleImageView);
        } else {
            this.v = profileLargeFontModeUtil.LJIIIIZZ(20);
            this.w = profileLargeFontModeUtil.LJIIIIZZ(13);
            this.x = profileLargeFontModeUtil.LJIIIIZZ(8);
            this.y = profileLargeFontModeUtil.LJIIIIZZ(6);
            profileLargeFontModeUtil.LIZLLL(20, smartCircleImageView);
        }
        textView.setTextSize(0, this.w);
        textView2.setTextSize(0, this.w);
        this.z = MathKt__MathJVMKt.roundToInt(textView.getPaint().measureText(" "));
    }

    public /* synthetic */ VisitorEntranceView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
