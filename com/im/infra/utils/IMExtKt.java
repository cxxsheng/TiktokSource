package com.im.infra.utils;

import X.C03V7;
import Y.AObjectS63S0200000_1;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class IMExtKt {
    public static final void LJI(View view) {
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final void LJII(View view) {
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public static final void LJJ(View view) {
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public static final int LIZLLL(Exception exc) {
        ApiException apiException;
        if ((exc instanceof ApiException) && (apiException = (ApiException) exc) != null) {
            return apiException.getErrorCode();
        }
        return -1;
    }

    public static final boolean LJIIIIZZ(View view) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public static final <T> Lazy<T> LJIIIZ(Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) initializer);
    }

    public static final long LJIJ(String str) {
        if (str == null) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static final String LJ(Exception exc) {
        Object rawResponse;
        BaseResponse baseResponse;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        ApiServerException apiServerException;
        if ((exc instanceof ApiServerException) && (apiServerException = (ApiServerException) exc) != null) {
            rawResponse = apiServerException.getRawResponse();
        } else {
            rawResponse = null;
        }
        if (!(rawResponse instanceof BaseResponse) || (baseResponse = (BaseResponse) rawResponse) == null || (serverTimeExtra = baseResponse.extra) == null) {
            return null;
        }
        return serverTimeExtra.logid;
    }

    public static final int LJFF(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            return marginLayoutParams.topMargin;
        }
        return 0;
    }

    public static final FragmentActivity LJIJJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Activity activityLJIJI = LJIJI(context);
        if (activityLJIJI instanceof FragmentActivity) {
            return (FragmentActivity) activityLJIJI;
        }
        return null;
    }

    public static final <T> Observable<T> composeNetwork(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable<T> observableObserveOn = observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static final int getBottomMargin(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            return marginLayoutParams.bottomMargin;
        }
        return 0;
    }

    public static final int getLeftMargin(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            return marginLayoutParams.leftMargin;
        }
        return 0;
    }

    public static final int getRightMargin(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            return marginLayoutParams.rightMargin;
        }
        return 0;
    }

    public static final Long safeToLong(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final <K, V> Map.Entry<K, V> LIZJ(Map<K, ? extends V> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map.entrySet().iterator().hasNext()) {
            return map.entrySet().iterator().next();
        }
        return null;
    }

    public static final Activity LJIJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() instanceof Activity) {
                Context baseContext = contextWrapper.getBaseContext();
                if (baseContext instanceof Activity) {
                    return (Activity) baseContext;
                }
                return null;
            }
        }
        return PlatformAbility.LIZIZ.getApplication().getCurrentActivity();
    }

    public static final int LJIIZILJ(int i, String str) {
        Integer intOrNull;
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return i;
    }

    public static final void setHeight(View view, int i) {
        if (view == null) {
            return;
        }
        view.getLayoutParams().height = i;
        view.requestLayout();
    }

    public static final void LJIIL(int i, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginEnd(i);
        }
    }

    public static final void LJIILIIL(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginStart(i);
        }
    }

    public static final void LJIILJJIL(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.rightMargin = i;
        }
    }

    public static final void LJIILL(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = i;
        }
    }

    public static final void LJIILLIIL(float f, final View view) {
        LinearLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams2 = view.getLayoutParams();
        }
        if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.weight = f;
        }
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1B31
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    view.requestLayout();
                }
            });
        }
    }

    public static final void autoDispose(Disposable disposable, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        if (lifecycleOwner == null) {
            return;
        }
        C03V7 c03v7 = new C03V7(lifecycleOwner);
        c03v7.b = new ALambdaS877S0100000_46(disposable, 145);
        lifecycleOwner.getLifecycle().addObserver(c03v7);
    }

    public static final void setBottomMargin(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = i;
        }
    }

    public static final void setLeftMargin(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = i;
        }
    }

    public static final <T> void setValueSafely(MutableLiveData<T> mutableLiveData, T t2) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            mutableLiveData.setValue(t2);
        } else {
            mutableLiveData.postValue(t2);
        }
    }

    public static final Object LJIJJLI(Function0 tryBlock, Function1 catchBlock) {
        Intrinsics.checkNotNullParameter(catchBlock, "catchBlock");
        Intrinsics.checkNotNullParameter(tryBlock, "tryBlock");
        try {
            return tryBlock.invoke();
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trycatch ");
            sb.append(e.getStackTrace());
            IMLog.i(StringBuilderCache.release(sb));
            catchBlock.invoke(e);
            return null;
        }
    }

    public static final int LIZIZ(Number number, Number number2) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        Intrinsics.checkNotNullParameter(number2, "number");
        if (number instanceof Double) {
            return Double.compare(number.doubleValue(), number2.doubleValue());
        }
        if (number instanceof Float) {
            return Float.compare(number.floatValue(), number2.floatValue());
        }
        if (number instanceof Integer) {
            return Intrinsics.compare(number.intValue(), number2.intValue());
        }
        if (number instanceof Long) {
            return Intrinsics.compare(number.longValue(), number2.longValue());
        }
        if (number instanceof Short) {
            return Intrinsics.compare(number.intValue(), (int) number2.shortValue());
        }
        if (number instanceof Byte) {
            return Intrinsics.compare(number.intValue(), (int) number2.byteValue());
        }
        return 0;
    }

    public static final <T> void LJIIJ(LiveData<T> liveData, LifecycleOwner lifecycleOwner, Observer<T> observer) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        liveData.observe(lifecycleOwner, new AObjectS63S0200000_1(liveData, observer, 1));
    }

    public static final void LJIIJJI(final Context context, final Function0<Unit> unit, long j) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IMExtKt_postDelaySafely");
        transmitHandler.postDelayed(new Runnable() { // from class: X.03nS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                if ((context2 instanceof Activity) && context2 != null && (!((Activity) context2).isFinishing())) {
                    unit.invoke();
                }
            }
        }, j);
    }

    public static final String LIZ(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        boolean z = false;
        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
            int length = str.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (str.charAt(i) == '?') {
                    if (i > 0) {
                        z = true;
                    }
                } else {
                    i++;
                }
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('&');
                sb.append(str2);
                sb.append('=');
                sb.append(str3);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('?');
            sb2.append(str2);
            sb2.append('=');
            sb2.append(str3);
            return StringBuilderCache.release(sb2);
        }
        return str;
    }
}
