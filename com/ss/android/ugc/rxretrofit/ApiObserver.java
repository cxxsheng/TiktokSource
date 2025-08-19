package com.ss.android.ugc.rxretrofit;

import X.C1754270vdu;
import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.components.common.request.RequestLifeController;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class ApiObserver<T> implements Observer<T> {
    public WeakReference<Disposable> a;
    public WeakReference<LifecycleOwner> b;
    public RequestControl c;

    public void LIZIZ(ErrorType errorType) {
    }

    public abstract void LIZJ(T t2);

    @Deprecated(message = "无法自动管理生命周期，不建议使用")
    public ApiObserver() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ErrorType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ErrorType[] $VALUES;
        public static final ErrorType http404;
        public static final ErrorType socketTimeout;
        public static final ErrorType unknownHost;

        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }

        public static ErrorType[] values() {
            return (ErrorType[]) $VALUES.clone();
        }

        static {
            ErrorType errorType = new ErrorType("unknownHost", 0);
            unknownHost = errorType;
            ErrorType errorType2 = new ErrorType("socketTimeout", 1);
            socketTimeout = errorType2;
            ErrorType errorType3 = new ErrorType("http404", 2);
            http404 = errorType3;
            ErrorType[] errorTypeArr = {errorType, errorType2, errorType3};
            $VALUES = errorTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(errorTypeArr);
        }

        public static ErrorType valueOf(String str) {
            return (ErrorType) Enum.valueOf(ErrorType.class, str);
        }

        public ErrorType(String str, int i) {
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        LifecycleOwner lifecycleOwner;
        FragmentActivity fragmentActivity;
        Fragment fragment;
        WeakReference<LifecycleOwner> weakReference = this.b;
        LifecycleOwner lifecycleOwner2 = null;
        if (weakReference != null) {
            lifecycleOwner = weakReference.get();
        } else {
            lifecycleOwner = null;
        }
        if ((lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null) {
            RequestLifeController requestLifeController = (RequestLifeController) ViewModelProviders.of(fragment).get(RequestLifeController.class);
            fragment.getLifecycle().addObserver(requestLifeController);
            requestLifeController.Zk1(this);
        }
        WeakReference<LifecycleOwner> weakReference2 = this.b;
        if (weakReference2 != null) {
            lifecycleOwner2 = weakReference2.get();
        }
        if ((lifecycleOwner2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) lifecycleOwner2) != null) {
            RequestLifeController requestLifeController2 = (RequestLifeController) C1754270vdu.LIZIZ().LJJJLZIJ(fragmentActivity, RequestLifeController.class);
            fragmentActivity.getLifecycle().addObserver(requestLifeController2);
            requestLifeController2.Zk1(this);
        }
    }

    public ApiObserver(Fragment fragment) {
        if (fragment != null) {
            LIZ(fragment);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        LIZJ(obj);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.a = new WeakReference<>(d);
    }

    public ApiObserver(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            LIZ(fragmentActivity);
        }
    }

    public ApiObserver(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner != null) {
            LIZ(lifecycleOwner);
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        String stackTraceString = Log.getStackTraceString(e);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        if (TextUtils.isEmpty(stackTraceString)) {
            e.getMessage();
        }
        if (e instanceof UnknownHostException) {
            LIZIZ(ErrorType.unknownHost);
        } else {
            if (!(e instanceof SocketTimeoutException)) {
                return;
            }
            LIZIZ(ErrorType.socketTimeout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(LifecycleOwner lifecycleOwner) {
        Fragment fragment;
        FragmentActivity fragmentActivity;
        this.b = new WeakReference<>(lifecycleOwner);
        if ((lifecycleOwner instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) lifecycleOwner) != null) {
            Activity activity = (Activity) lifecycleOwner;
            if (!activity.isDestroyed() && !activity.isFinishing()) {
                RequestLifeController requestLifeController = (RequestLifeController) C1754270vdu.LIZIZ().LJJJLZIJ(fragmentActivity, RequestLifeController.class);
                fragmentActivity.getLifecycle().addObserver(requestLifeController);
                requestLifeController.Yk1(this);
            }
        }
        if ((lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null) {
            Fragment fragment2 = (Fragment) lifecycleOwner;
            if (!fragment2.isDetached() && !fragment2.isRemoving()) {
                RequestLifeController requestLifeController2 = (RequestLifeController) ViewModelProviders.of(fragment).get(RequestLifeController.class);
                fragment.getLifecycle().addObserver(requestLifeController2);
                requestLifeController2.Yk1(this);
            }
        }
    }
}
