package com.ss.android.ugc.aweme.account.business.ui;

import X.C0V6E;
import X.C0VA9;
import X.C0XNL;
import X.C1632430sTO;
import X.CallableC1630120sPf;
import Y.AActionS583S0100000_19;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.utils.LifecycleHelpersKt;
import defpackage.v2;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS123S0101000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountCountDownView extends LinearLayout implements ByteXGenericLifecycleObserver {
    public static final int n;
    public Map<Integer, View> a;
    public String b;
    public int c;
    public LambdaSubscriber d;
    public boolean e;
    public final C0V6E f;
    public final C0V6E g;
    public Function0<Unit> h;
    public Function1<? super Integer, Unit> i;
    public LifecycleOwner j;
    public int k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f8448m;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            disposeRequest();
        }
    }

    public final int getCountdownTime() {
        return this.c;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void disposeRequest() {
        LambdaSubscriber lambdaSubscriber = this.d;
        if (lambdaSubscriber != null) {
            lambdaSubscriber.dispose();
        }
    }

    public final DmtTextView getActionView() {
        return (DmtTextView) LIZ(R.id.u4);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        LifecycleOwner lifecycleOwner = this.j;
        if (lifecycleOwner != null) {
            LifecycleHelpersKt.LIZJ(lifecycleOwner, this.f);
            LifecycleHelpersKt.LIZJ(lifecycleOwner, this.g);
        }
    }

    public final boolean LIZIZ() {
        if (LIZ(R.id.u4).getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final int getCurrentCountdownTime() {
        int i;
        if (!LIZIZ() && LIZ(R.id.e9m) != null && (i = this.k) > 0) {
            return i;
        }
        return n;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        if (this.i != null) {
            LifecycleHelpersKt.LIZ(this.j, this.f);
        }
        if (this.h != null) {
            LifecycleHelpersKt.LIZ(this.j, this.g);
        }
    }

    static {
        int intValue = 60;
        try {
            intValue = SettingsManager.getInstance().getIntValue("send_sms_code_time_interval", 60);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.set1.sen38", "gtiint6", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "aweme-account-throwable");
        }
        n = intValue;
    }

    public final int getCurrentCountdownTimeAfterDestroy() {
        if (LIZIZ() || this.k <= 0 || this.l <= 0) {
            return 0;
        }
        return Math.max(this.k - ((int) ((System.currentTimeMillis() - this.l) / 1000)), 0);
    }

    @Deprecated(message = "Not recommended to use")
    public final void setCountDownTime(int i) {
        this.c = i;
    }

    public final void setTickCallback(Function1<? super Integer, Unit> function1) {
        this.i = function1;
    }

    public final void setActionClickListener(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.u4), clickListener);
    }

    public final void setCountDownHint(String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        TextView textView = this.f8448m;
        if (textView != null) {
            textView.setText(hint);
        }
        TextView textView2 = this.f8448m;
        if (textView2 != null) {
            ViewExtensionsKt.LJIIIIZZ(textView2);
        }
    }

    public final View LIZ(int i) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountCountDownView", "com_ss_android_ugc_aweme_account_business_ui_AccountCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setActionEnabled(boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        ((TextView) LIZ(R.id.u4)).setEnabled(isEnabled());
        LIZ(R.id.u4).setClickable(z);
        TextView textView = (TextView) LIZ(R.id.u4);
        if (z) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823");
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }

    public final void setCountDownTextDipSize(float f) {
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9m);
        if (appCompatTextView != null) {
            appCompatTextView.setTextSize(1, f);
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9l);
        if (appCompatTextView2 != null) {
            appCompatTextView2.setTextSize(1, f);
        }
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u4);
        if (appCompatTextView3 != null) {
            appCompatTextView3.setTextSize(1, f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountCountDownView(Context context, AttributeSet attributeSet) {
        TextView textView;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.a = new LinkedHashMap();
        this.b = "";
        int i = n;
        this.c = i;
        this.f = new C0V6E();
        this.g = new C0V6E();
        this.k = i;
        this.l = -1L;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d03c9, this);
        this.f8448m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9l);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040105, R.attr.__res_0x7f04044b, R.attr.__res_0x7f04044c, R.attr.__res_0x7f040ad1, R.attr.__res_0x7f040db5});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(3);
        this.b = string == null ? "" : string;
        TextView textView2 = (TextView) LIZ(R.id.u4);
        String string2 = typedArrayObtainStyledAttributes.getString(0);
        textView2.setText(string2 != null ? string2 : "");
        String string3 = typedArrayObtainStyledAttributes.getString(2);
        if (string3 != null) {
            TextView textView3 = this.f8448m;
            if (textView3 != null) {
                textView3.setText(string3);
            }
            TextView textView4 = this.f8448m;
            if (textView4 != null) {
                ViewExtensionsKt.LJIIIIZZ(textView4);
            }
        }
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(4, -1));
        numValueOf = numValueOf.intValue() <= 0 ? null : numValueOf;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            AppCompatTextView appCompatTextView = (AppCompatTextView) LIZ(R.id.e9m);
            if (appCompatTextView != null) {
                appCompatTextView.setTextSize(0, iIntValue);
            }
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) LIZ(R.id.e9l);
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextSize(0, iIntValue);
            }
            AppCompatTextView appCompatTextView3 = (AppCompatTextView) LIZ(R.id.u4);
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextSize(0, iIntValue);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        C0VA9.LIZIZ((TextView) LIZ(R.id.u4));
        if (Build.VERSION.SDK_INT >= 28 && (textView = (TextView) LIZ(R.id.e9m)) != null) {
            textView.setScreenReaderFocusable(true);
        }
    }

    public final void LIZJ(int i, int i2, LifecycleOwner lifeCycleOwner, LifecycleOwner lifecycleOwner, Function0 function0) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        LIZ(R.id.u4).setVisibility(8);
        LIZ(R.id.e9m).setVisibility(0);
        TextView textView = this.f8448m;
        if (textView != null) {
            ViewExtensionsKt.LJIIIIZZ(textView);
        }
        LifecycleHelpersKt.LIZ(lifeCycleOwner, this);
        if (lifecycleOwner != null) {
            lifeCycleOwner = lifecycleOwner;
        }
        LifecycleHelpersKt.LIZ(lifeCycleOwner, this.f);
        LifecycleHelpersKt.LIZ(lifeCycleOwner, this.g);
        this.j = lifeCycleOwner;
        this.h = function0;
        LambdaSubscriber lambdaSubscriber = this.d;
        if (lambdaSubscriber != null) {
            Intrinsics.checkNotNull(lambdaSubscriber);
            if (!lambdaSubscriber.isDisposed()) {
                return;
            }
        }
        this.c = i2;
        C1632430sTO c1632430sTOLJIIJ = Flowable.LJIJJLI(0L, i2, 1L, TimeUnit.SECONDS).map(new AFunctionS452S0100000_19((Function1) new ALambdaS903S0100000_19(this, 321), 8)).observeOn(AndroidSchedulers.mainThread()).LJIIL(new AConsumerS106S0100000_19((Function1) new ALambdaS123S0101000_19(this, i, 3), 98)).LJIIJ(new AActionS583S0100000_19(this, 93));
        ObjectHelper.requireNonNull(0L, "item is null");
        this.d = (LambdaSubscriber) c1632430sTOLJIIJ.LJJIFFI(new CallableC1630120sPf(0L)).LJJIIZI();
    }
}
