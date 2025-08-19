package com.bytedance.ug.sdk.luckydog.task.tasktimer.view;

import O.O;
import X.AbstractC20490614zt;
import X.C0XNL;
import X.C20486614zF;
import X.C20490814zv;
import X.C20491114zy;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import defpackage.v2;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes37.dex */
public final class LuckyCommonPendantView extends AbstractC20490614zt implements WeakHandler.IHandler {
    public final WeakHandler b;
    public TimerTaskPendantState c;
    public final int d;
    public int e;
    public final C20486614zF f;
    public final Bitmap g;
    public final Bitmap h;
    public final boolean i;
    public Function0<Unit> j;
    public Function0<Unit> k;
    public final ActionTaskModel l;

    /* renamed from: m, reason: collision with root package name */
    public HashMap f8137m;

    public final View LIZIZ(int i) {
        if (this.f8137m == null) {
            this.f8137m = new HashMap();
        }
        View view = (View) this.f8137m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this.f8137m.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC20490614zt, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        QmiHandler.removeCallbacksAndMessages2(this.b, null);
    }

    public final void LJII() {
        if (this.f.LJIIIIZZ()) {
            int i = C20490814zv.LIZIZ[this.c.ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                if (i == 4) {
                    View lucky_common_pendant_progressbar = LIZIZ(R.id.p_i_res_0x7f0a6bcd);
                    Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_progressbar, "lucky_common_pendant_progressbar");
                    lucky_common_pendant_progressbar.setVisibility(8);
                    return;
                }
                return;
            }
            ProgressBar lucky_common_pendant_progressbar2 = (ProgressBar) LIZIZ(R.id.p_i_res_0x7f0a6bcd);
            Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_progressbar2, "lucky_common_pendant_progressbar");
            lucky_common_pendant_progressbar2.setProgress((this.e * 100) / this.d);
        }
    }

    public final void LJFF() {
        try {
            if (this.f.LJIIIIZZ()) {
                ProgressBar lucky_common_pendant_progressbar = (ProgressBar) LIZIZ(R.id.p_i_res_0x7f0a6bcd);
                Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_progressbar, "lucky_common_pendant_progressbar");
                lucky_common_pendant_progressbar.setVisibility(0);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(UIUtils.dip2Px(getContext(), 2.5f));
                if (!LIZLLL(this.f.LJI())) {
                    Context context = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061276));
                } else {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.f.LJI()));
                }
                ProgressBar lucky_common_pendant_progressbar2 = (ProgressBar) LIZIZ(R.id.p_i_res_0x7f0a6bcd);
                Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_progressbar2, "lucky_common_pendant_progressbar");
                lucky_common_pendant_progressbar2.setBackground(gradientDrawable);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(UIUtils.dip2Px(getContext(), 2.5f));
                if (LIZLLL(this.f.LJII())) {
                    gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.f.LJII()));
                } else {
                    Context context2 = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                    gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context2.getResources(), R.color.__res_0x7f061284));
                }
                ClipDrawable clipDrawable = new ClipDrawable(gradientDrawable2, 8388611, 1);
                ProgressBar lucky_common_pendant_progressbar3 = (ProgressBar) LIZIZ(R.id.p_i_res_0x7f0a6bcd);
                Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_progressbar3, "lucky_common_pendant_progressbar");
                lucky_common_pendant_progressbar3.setProgressDrawable(clipDrawable);
                return;
            }
            ProgressBar lucky_common_pendant_progressbar4 = (ProgressBar) LIZIZ(R.id.p_i_res_0x7f0a6bcd);
            Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_progressbar4, "lucky_common_pendant_progressbar");
            lucky_common_pendant_progressbar4.setVisibility(8);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.tasktimer.v.LuckyCommonPendantView", "setProgressColor", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setProgressColor(), ");
            sb.append(e.getMessage());
            LuckyDogLogger.e("LuckyCommonPendantView", StringBuilderCache.release(sb));
        }
    }

    public final void LJI() {
        int i;
        String strRelease;
        Object objRelease;
        long j;
        TextView lucky_common_pendant_content = (TextView) LIZIZ(R.id.p_d_res_0x7f0a6bc8);
        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_content, "lucky_common_pendant_content");
        View lucky_common_pendant_progressbar = LIZIZ(R.id.p_i_res_0x7f0a6bcd);
        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_progressbar, "lucky_common_pendant_progressbar");
        if (lucky_common_pendant_progressbar.getVisibility() == 0) {
            i = 1;
        } else {
            i = 2;
        }
        lucky_common_pendant_content.setMaxLines(i);
        int i2 = C20490814zv.LIZ[this.c.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                if (i2 == 4) {
                    TextView lucky_common_pendant_content2 = (TextView) LIZIZ(R.id.p_d_res_0x7f0a6bc8);
                    Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_content2, "lucky_common_pendant_content");
                    lucky_common_pendant_content2.setText(this.c.getTipsContext());
                    WeakHandler weakHandler = this.b;
                    String strLJIIIZ = this.f.LJIIIZ();
                    if (strLJIIIZ != null && strLJIIIZ.length() != 0) {
                        j = 30000;
                    } else {
                        j = PageSessionHandleDelay.DEFAULT;
                    }
                    weakHandler.sendEmptyMessageDelayed(1, j);
                    return;
                }
                return;
            }
            int i3 = this.d - this.e;
            int i4 = i3 / 60;
            int i5 = i3 % 60;
            if (i4 > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i4);
                sb.append(':');
                if (i5 >= 10) {
                    objRelease = Integer.valueOf(i5);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('0');
                    sb2.append(i5);
                    objRelease = StringBuilderCache.release(sb2);
                }
                sb.append(objRelease);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(i5);
                sb3.append((char) 31186);
                strRelease = StringBuilderCache.release(sb3);
            }
            TextView lucky_common_pendant_content3 = (TextView) LIZIZ(R.id.p_d_res_0x7f0a6bc8);
            Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_content3, "lucky_common_pendant_content");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.c.getTipsContext());
            sb4.append(strRelease);
            lucky_common_pendant_content3.setText(StringBuilderCache.release(sb4));
            return;
        }
        TextView lucky_common_pendant_content4 = (TextView) LIZIZ(R.id.p_d_res_0x7f0a6bc8);
        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_content4, "lucky_common_pendant_content");
        lucky_common_pendant_content4.setText(this.c.getTipsContext());
    }

    public final boolean LIZLLL(String str) {
        if (str != null && str.length() != 0 && StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null) && str.length() == 7) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null) {
            if (numValueOf.intValue() == 0) {
                View lucky_common_pendant_tips_layout = LIZIZ(R.id.p_k_res_0x7f0a6bcf);
                Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_tips_layout, "lucky_common_pendant_tips_layout");
                lucky_common_pendant_tips_layout.setVisibility(8);
            } else {
                if (numValueOf.intValue() != 1) {
                    return;
                }
                this.j.invoke();
            }
        }
    }

    @Override // X.AbstractC20490614zt, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.tasktimer.v.LuckyCommonPendantView", "com_bytedance_ug_sdk_luckydog_task_tasktimer_view_LuckyCommonPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final String LIZJ(List<String> list) {
        int i = 0;
        if (list != null && !list.isEmpty()) {
            if (list.size() > 1) {
                if (LIZLLL(list.get(0)) && LIZLLL(list.get(1))) {
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(list.get(0), "#", "", false, 4, (Object) null);
                    String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(list.get(1), "#", "", false, 4, (Object) null);
                    StringBuffer stringBuffer = new StringBuffer("#");
                    int i2 = 0;
                    while (i < strReplace$default.length()) {
                        Integer numValueOf = Integer.valueOf(new BigInteger(String.valueOf(strReplace$default.charAt(i)), 16).toString());
                        Intrinsics.checkExpressionValueIsNotNull(numValueOf, "Integer.valueOf(BigInteger(temp, 16).toString())");
                        int iIntValue = numValueOf.intValue();
                        Integer numValueOf2 = Integer.valueOf(new BigInteger(String.valueOf(strReplace$default2.charAt(i2)), 16).toString());
                        Intrinsics.checkExpressionValueIsNotNull(numValueOf2, "Integer.valueOf(BigInteger(temp, 16).toString())");
                        String hexString = Integer.toHexString(Integer.parseInt(new BigInteger(String.valueOf((iIntValue + numValueOf2.intValue()) / 2), 10).toString()));
                        Intrinsics.checkExpressionValueIsNotNull(hexString, "Integer.toHexString(Inte…er(temp, 10).toString()))");
                        stringBuffer.append(hexString);
                        i++;
                        i2++;
                    }
                    return stringBuffer.toString();
                }
                return null;
            }
            if (LIZLLL(list.get(0))) {
                return list.get(0);
            }
            return null;
        }
        return null;
    }

    public final void setIcon(boolean z) {
        Bitmap bitmap;
        Object objCreateFailure;
        RelativeLayout.LayoutParams layoutParams;
        if (C20490814zv.LIZJ[this.c.ordinal()] != 1) {
            if (z) {
                Bitmap bitmap2 = this.g;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    ImageView lucky_common_pendant_icon = (ImageView) LIZIZ(R.id.p_f_res_0x7f0a6bca);
                    Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_icon, "lucky_common_pendant_icon");
                    lucky_common_pendant_icon.setVisibility(0);
                    ((ImageView) LIZIZ(R.id.p_f_res_0x7f0a6bca)).setImageBitmap(this.g);
                } else {
                    Bitmap bitmap3 = this.h;
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        ImageView lucky_common_pendant_icon2 = (ImageView) LIZIZ(R.id.p_f_res_0x7f0a6bca);
                        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_icon2, "lucky_common_pendant_icon");
                        lucky_common_pendant_icon2.setVisibility(0);
                        ((ImageView) LIZIZ(R.id.p_f_res_0x7f0a6bca)).setImageBitmap(this.h);
                    } else {
                        ImageView lucky_common_pendant_icon3 = (ImageView) LIZIZ(R.id.p_f_res_0x7f0a6bca);
                        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_icon3, "lucky_common_pendant_icon");
                        lucky_common_pendant_icon3.setVisibility(8);
                    }
                }
                try {
                    if (this.g == null && this.h == null) {
                        LuckyDogLogger.i("LuckyCommonPendantView", "图片获取失败，重新安排关闭按钮的layout");
                        ImageView lucky_common_pendant_icon4 = (ImageView) LIZIZ(R.id.p_f_res_0x7f0a6bca);
                        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_icon4, "lucky_common_pendant_icon");
                        lucky_common_pendant_icon4.setVisibility(8);
                        LinearLayout lucky_common_pendant_content_layout = (LinearLayout) LIZIZ(R.id.p_e_res_0x7f0a6bc9);
                        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_content_layout, "lucky_common_pendant_content_layout");
                        if (lucky_common_pendant_content_layout.getLayoutParams() == null) {
                            layoutParams = new RelativeLayout.LayoutParams((int) UIUtils.dip2Px(getContext(), 16.0f), (int) UIUtils.dip2Px(getContext(), 16.0f));
                        } else {
                            LinearLayout lucky_common_pendant_content_layout2 = (LinearLayout) LIZIZ(R.id.p_e_res_0x7f0a6bc9);
                            Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_content_layout2, "lucky_common_pendant_content_layout");
                            ViewGroup.LayoutParams layoutParams2 = lucky_common_pendant_content_layout2.getLayoutParams();
                            if (layoutParams2 != null) {
                                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                            }
                        }
                        layoutParams.addRule(3, R.id.p_c_res_0x7f0a6bc7);
                        LinearLayout lucky_common_pendant_content_layout3 = (LinearLayout) LIZIZ(R.id.p_e_res_0x7f0a6bc9);
                        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_content_layout3, "lucky_common_pendant_content_layout");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lucky_common_pendant_content_layout3, layoutParams);
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.v.LuckyCommonPendantView", "seic", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    LuckyDogLogger.e("LuckyCommonPendantView", thM1869exceptionOrNullimpl.getLocalizedMessage(), thM1869exceptionOrNullimpl);
                    return;
                }
                return;
            }
            return;
        }
        View lucky_common_pendant_icon5 = LIZIZ(R.id.p_f_res_0x7f0a6bca);
        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_icon5, "lucky_common_pendant_icon");
        if (lucky_common_pendant_icon5.getVisibility() == 0 && (bitmap = this.h) != null && !bitmap.isRecycled()) {
            ((ImageView) LIZIZ(R.id.p_f_res_0x7f0a6bca)).setImageBitmap(this.h);
        }
    }

    public LuckyCommonPendantView(Context context, C20491114zy c20491114zy, FrameLayout.LayoutParams layoutParams) {
        Bitmap bitmap;
        boolean z;
        super(context);
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "LuckyCommonPendantView_<init>_mHandler");
        this.b = weakHandler;
        this.j = AFLambdaS339S0000000_41.get$arr$(98);
        this.k = AFLambdaS339S0000000_41.get$arr$(97);
        LuckyDogLogger.i("LuckyCommonPendantView", "init() is called");
        this.c = c20491114zy.LIZLLL;
        this.d = c20491114zy.LIZ;
        this.e = c20491114zy.LIZIZ;
        this.f = c20491114zy.LJ;
        Bitmap bitmap2 = c20491114zy.LJI;
        if (bitmap2 != null) {
            bitmap = bitmap2;
        } else {
            bitmap = c20491114zy.LJFF;
        }
        this.g = bitmap;
        Bitmap bitmap3 = c20491114zy.LJFF;
        this.h = bitmap3 != null ? bitmap3 : bitmap2;
        this.l = c20491114zy.LJII;
        if ((layoutParams.gravity & 3) == 3) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(this, 138));
    }

    public final void LJ(View view, List<String> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            try {
                int[] iArr = new int[2];
                iArr[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(0));
                if (list.size() > 1) {
                    iArr[1] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(list.get(1));
                } else {
                    iArr[1] = iArr[0];
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setGradientType(0);
                gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                gradientDrawable.setCornerRadius(UIUtils.dip2Px(getContext(), 6.0f));
                gradientDrawable.setColors(iArr);
                if (z) {
                    gradientDrawable.setStroke((int) UIUtils.dip2Px(getContext(), 1.5f), -1);
                }
                view.setBackground(gradientDrawable);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.tasktimer.v.LuckyCommonPendantView", "setGradientBgDrawable", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogLogger.e("LuckyCommonPendantView", O.C("setGradientBgDrawable(), ", e.getMessage()));
            }
        }
    }

    @Override // X.AbstractC20490614zt
    public final void LIZ(TimerTaskPendantState timerTaskPendantState, int i, Function0<Unit> function0, Function0<Unit> function02) {
        this.c = timerTaskPendantState;
        this.e = i;
        this.j = function0;
        this.k = function02;
        UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(this, 139));
    }
}
