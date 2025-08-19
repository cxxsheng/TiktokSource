package com.ss.android.ugc.aweme.im.incentive_chat.impl.ui;

import X.C08ZX;
import X.C0XNL;
import Y.AConsumerS92S0100000_4;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class IncentiveShareView extends FrameLayout {
    public final Integer a;
    public final C08ZX b;
    public final String[] c;
    public final Function1<Integer, Unit> d;
    public FrameLayout e;
    public View f;
    public View g;
    public View h;
    public View i;
    public SmartImageView j;
    public ViewGroup k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f10637m;
    public ImageView n;
    public ImageView o;
    public DuxTextView p;
    public DuxTextView q;
    public DuxTextView r;
    public DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<Integer, Integer> f10638t;

    public final void LIZLLL() {
        Observable<Unit> observableThrottleClick;
        Observable<Unit> observableThrottleClick2;
        Observable<Unit> observableThrottleClick3;
        Observable<Unit> observableThrottleClick4;
        try {
            View view = this.f;
            if (view != null && (observableThrottleClick4 = ViewKt.throttleClick(view, 1024L)) != null) {
                observableThrottleClick4.subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(this, 280), 17), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(361), 17));
            }
            View view2 = this.g;
            if (view2 != null && (observableThrottleClick3 = ViewKt.throttleClick(view2, 1024L)) != null) {
                observableThrottleClick3.subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(this, 281), 17), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(362), 17));
            }
            View view3 = this.h;
            if (view3 != null && (observableThrottleClick2 = ViewKt.throttleClick(view3, 1024L)) != null) {
                observableThrottleClick2.subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(this, 282), 17), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(363), 17));
            }
            View view4 = this.i;
            if (view4 != null && (observableThrottleClick = ViewKt.throttleClick(view4, 1024L)) != null) {
                observableThrottleClick.subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(this, 283), 17), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(364), 17));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.ui.inc14", "inshcl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r8 = this;
            java.lang.String[] r0 = r8.c
            int r7 = r0.length
            r4 = 0
            r5 = 4
            r2 = 1
            if (r7 < r2) goto Led
            r6 = r0[r4]
            java.util.HashMap<java.lang.Integer, java.lang.Integer> r3 = r8.f10638t
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            int r0 = LIZJ(r6)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.put(r1, r0)
            android.widget.ImageView r1 = r8.l
            if (r1 == 0) goto L26
            int r0 = LIZ(r6)
            r1.setImageResource(r0)
        L26:
            com.bytedance.dux.text.DuxTextView r1 = r8.p
            if (r1 == 0) goto L31
            java.lang.String r0 = r8.LIZIZ(r6)
            r1.setText(r0)
        L31:
            android.view.View r0 = r8.f
            if (r0 == 0) goto L38
            r0.setVisibility(r4)
        L38:
            r3 = 2
            if (r7 < r3) goto Ld7
            java.lang.String[] r0 = r8.c
            r6 = r0[r2]
            java.util.HashMap<java.lang.Integer, java.lang.Integer> r2 = r8.f10638t
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            int r0 = LIZJ(r6)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.put(r1, r0)
            android.widget.ImageView r1 = r8.f10637m
            if (r1 == 0) goto L5b
            int r0 = LIZ(r6)
            r1.setImageResource(r0)
        L5b:
            com.bytedance.dux.text.DuxTextView r1 = r8.q
            if (r1 == 0) goto L66
            java.lang.String r0 = r8.LIZIZ(r6)
            r1.setText(r0)
        L66:
            android.view.View r0 = r8.g
            if (r0 == 0) goto L6d
            r0.setVisibility(r4)
        L6d:
            r6 = 3
            if (r7 < r6) goto Lde
            java.lang.String[] r0 = r8.c
            r3 = r0[r3]
            java.util.HashMap<java.lang.Integer, java.lang.Integer> r2 = r8.f10638t
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            int r0 = LIZJ(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.put(r1, r0)
            android.widget.ImageView r1 = r8.n
            if (r1 == 0) goto L90
            int r0 = LIZ(r3)
            r1.setImageResource(r0)
        L90:
            com.bytedance.dux.text.DuxTextView r1 = r8.r
            if (r1 == 0) goto L9b
            java.lang.String r0 = r8.LIZIZ(r3)
            r1.setText(r0)
        L9b:
            android.view.View r0 = r8.h
            if (r0 == 0) goto La2
            r0.setVisibility(r4)
        La2:
            if (r7 < r5) goto Le5
            java.lang.String[] r0 = r8.c
            r3 = r0[r6]
            java.util.HashMap<java.lang.Integer, java.lang.Integer> r2 = r8.f10638t
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            int r0 = LIZJ(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.put(r1, r0)
            android.widget.ImageView r1 = r8.o
            if (r1 == 0) goto Lc4
            int r0 = LIZ(r3)
            r1.setImageResource(r0)
        Lc4:
            com.bytedance.dux.text.DuxTextView r1 = r8.s
            if (r1 == 0) goto Lcf
            java.lang.String r0 = r8.LIZIZ(r3)
            r1.setText(r0)
        Lcf:
            android.view.View r0 = r8.i
            if (r0 == 0) goto Ld6
            r0.setVisibility(r4)
        Ld6:
            return
        Ld7:
            android.view.View r0 = r8.g
            if (r0 == 0) goto Lde
            r0.setVisibility(r5)
        Lde:
            android.view.View r0 = r8.h
            if (r0 == 0) goto Le5
            r0.setVisibility(r5)
        Le5:
            android.view.View r0 = r8.i
            if (r0 == 0) goto Ld6
            r0.setVisibility(r5)
            return
        Led:
            android.view.View r0 = r8.f
            if (r0 == 0) goto L38
            r0.setVisibility(r5)
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.ui.IncentiveShareView.LJ():void");
    }

    public final void LJFF() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
        if (this.b != null) {
            SmartImageView smartImageView = this.j;
            if (smartImageView != null) {
                smartImageView.setVisibility(0);
            }
            String str = this.b.LIZ;
            if (str != null && str.length() > 0) {
                LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(this.b.LIZ);
                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.actualImageScaleType(ScaleType.FIT_XY);
                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.into(this.j);
                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.display();
            } else {
                Integer num = this.b.LIZIZ;
                if (num != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(num.intValue());
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
                    lightenImageRequestBuilderLoad.into(this.j);
                    lightenImageRequestBuilderLoad.display();
                }
            }
            ViewGroup viewGroup = this.k;
            if (viewGroup != null) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    float f = 35;
                    marginLayoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    marginLayoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    marginLayoutParams3 = marginLayoutParams2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams3);
            }
        } else {
            SmartImageView smartImageView2 = this.j;
            if (smartImageView2 != null) {
                smartImageView2.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.k;
            if (viewGroup2 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    float f2 = 25;
                    marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    marginLayoutParams3 = marginLayoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams3);
            }
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060d76);
        if (TiktokSkinHelper.isNightMode()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060d74);
        }
        Integer num2 = this.a;
        if (num2 == null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060d73);
            if (TiktokSkinHelper.isNightMode()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060d72);
            }
            FrameLayout frameLayout = this.e;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            }
        } else {
            FrameLayout frameLayout2 = this.e;
            if (frameLayout2 != null) {
                frameLayout2.setBackgroundColor(num2.intValue());
            }
        }
        DuxTextView duxTextView = this.p;
        if (duxTextView != null) {
            duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        DuxTextView duxTextView2 = this.q;
        if (duxTextView2 != null) {
            duxTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        DuxTextView duxTextView3 = this.r;
        if (duxTextView3 != null) {
            duxTextView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        DuxTextView duxTextView4 = this.s;
        if (duxTextView4 != null) {
            duxTextView4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.ui.inc14", "com_ss_android_ugc_aweme_im_incentive_chat_impl_ui_IncentiveShareView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static int LIZ(String str) {
        switch (str.hashCode()) {
            case -791770330:
                str.equals("wechat");
                return R.drawable.__res_0x7f082389;
            case 3616:
                if (!str.equals("qq")) {
                    return R.drawable.__res_0x7f082389;
                }
                return R.drawable.__res_0x7f082387;
            case 3059573:
                if (!str.equals("copy")) {
                    return R.drawable.__res_0x7f082389;
                }
                return R.drawable.__res_0x7f082386;
            case 3524221:
                if (!str.equals("scan")) {
                    return R.drawable.__res_0x7f082389;
                }
                return R.drawable.__res_0x7f082388;
            case 113011944:
                if (!str.equals("weibo")) {
                    return R.drawable.__res_0x7f082389;
                }
                return R.drawable.__res_0x7f08238a;
            default:
                return R.drawable.__res_0x7f082389;
        }
    }

    public static int LIZJ(String str) {
        switch (str.hashCode()) {
            case -791770330:
                str.equals("wechat");
                return 0;
            case 3616:
                if (!str.equals("qq")) {
                    return 0;
                }
                return 1;
            case 3059573:
                if (!str.equals("copy")) {
                    return 0;
                }
                return 3;
            case 3524221:
                if (!str.equals("scan")) {
                    return 0;
                }
                return 4;
            case 113011944:
                if (!str.equals("weibo")) {
                    return 0;
                }
                return 2;
            default:
                return 0;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final String LIZIZ(String str) {
        switch (str.hashCode()) {
            case -791770330:
                if (str.equals("wechat")) {
                    String string = getContext().getString(R.string.__res_0x7f113724);
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                break;
            case 3616:
                if (str.equals("qq")) {
                    String string2 = getContext().getString(R.string.__res_0x7f113715);
                    Intrinsics.checkNotNull(string2);
                    return string2;
                }
                break;
            case 3059573:
                if (str.equals("copy")) {
                    String string3 = getContext().getString(R.string.__res_0x7f113714);
                    Intrinsics.checkNotNull(string3);
                    return string3;
                }
                break;
            case 3524221:
                if (str.equals("scan")) {
                    String string4 = getContext().getString(R.string.__res_0x7f113716);
                    Intrinsics.checkNotNull(string4);
                    return string4;
                }
                break;
            case 113011944:
                if (str.equals("weibo")) {
                    String string5 = getContext().getString(R.string.__res_0x7f113725);
                    Intrinsics.checkNotNull(string5);
                    return string5;
                }
                break;
        }
        String string6 = getContext().getString(R.string.__res_0x7f113724);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        return string6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveShareView(Context context, Integer num, C08ZX c08zx, String[] shareList, Function1 function1, int i) throws Throwable {
        super(context, null, 0);
        num = (i & 8) != 0 ? null : num;
        c08zx = (i & 16) != 0 ? null : c08zx;
        shareList = (i & 32) != 0 ? new String[]{"wechat", "qq", "weibo", "copy"} : shareList;
        function1 = (i & 64) != 0 ? null : function1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareList, "shareList");
        this.a = num;
        this.b = c08zx;
        this.c = shareList;
        this.d = function1;
        this.f10638t = new HashMap<>();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d14a9, this, true);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpj);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpk);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpl);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpm);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpn);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpp);
        this.f10637m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpq);
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpr);
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lps);
        this.p = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpt);
        this.q = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpu);
        this.r = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpv);
        this.s = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpw);
        this.j = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpo);
        this.k = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lpi);
        try {
            LJ();
            LJFF();
            LIZLLL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.ui.inc14", "inv", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
