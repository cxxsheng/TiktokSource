package com.bytedance.ies.ugc.classroom_host_impl.foundation;

import X.InterfaceC21285718Bo;
import X.InterfaceC21285818Bp;
import Y.AConsumerS131S0100000_44;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.classroom_host_impl.ui.activity.ClassroomAudioLessonActivity;
import com.bytedance.ies.ugc.classroom_host_impl.ui.activity.ClassroomVideoLessonActivity;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ClassroomHostApp implements IHostApp {
    public Disposable activityCreatedDisposable;
    public Disposable activityDestroyDisposable;
    public Disposable activityPauseDisposable;
    public Disposable activityResumeDisposable;
    public Disposable activityStartDisposable;
    public Disposable activityStopDisposable;
    public Disposable appBackgroundDisposable;
    public final List<InterfaceC21285718Bo> appBackgroundListeners = new ArrayList();
    public final List<InterfaceC21285818Bp> activityLifecycleListener = new ArrayList();

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public int appId() {
        return AppContextManager.INSTANCE.getAppId();
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public String channel() {
        return AppContextManager.INSTANCE.getChannel();
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public String deviceId() {
        return DeviceidManager.INSTANCE.tryGetDeviceId();
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public Activity getCurrentActivity() {
        return AppMonitor.INSTANCE.getCurrentActivity();
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public Activity getTopActivity() {
        return ActivityStack.getValidTopActivity();
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public boolean isAppBackground() {
        return AppMonitor.INSTANCE.isAppBackground();
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public long updateVersionCode() {
        return AppContextManager.INSTANCE.getUpdateVersionCode();
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public long versionCode() {
        return AppContextManager.INSTANCE.getVersionCode();
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public String versionName() {
        return AppContextManager.INSTANCE.getVersionName();
    }

    private final void unregisterAppBackgroundOb() {
        Disposable disposable = this.appBackgroundDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        this.appBackgroundDisposable = null;
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public Application application() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return (Application) applicationContext;
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public boolean isBoe() {
        return LocalTest.get().enableBoe();
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public boolean isDebug() {
        return Keva.getRepo("classroom").getBoolean("classroom_debug_switch", false);
    }

    private final void registerAppBackgroundOb() {
        if (this.appBackgroundDisposable == null) {
            this.appBackgroundDisposable = AppMonitor.INSTANCE.getAppEnterBackgroundOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 21), 11));
        }
    }

    private final void unregisterAcLifecycleOb() {
        Disposable disposable = this.activityCreatedDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.activityStartDisposable;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.activityResumeDisposable;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        Disposable disposable4 = this.activityPauseDisposable;
        if (disposable4 != null) {
            disposable4.dispose();
        }
        Disposable disposable5 = this.activityStopDisposable;
        if (disposable5 != null) {
            disposable5.dispose();
        }
        Disposable disposable6 = this.activityDestroyDisposable;
        if (disposable6 != null) {
            disposable6.dispose();
        }
        this.activityCreatedDisposable = null;
        this.activityStartDisposable = null;
        this.activityResumeDisposable = null;
        this.activityPauseDisposable = null;
        this.activityStopDisposable = null;
        this.activityDestroyDisposable = null;
    }

    private final void registerAcLifecycleOb() {
        if (this.activityCreatedDisposable == null) {
            this.activityCreatedDisposable = AppMonitor.INSTANCE.getActivityCreatedOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 15), 11));
        }
        if (this.activityStartDisposable == null) {
            this.activityStartDisposable = AppMonitor.INSTANCE.getActivityStartedOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 16), 11));
        }
        if (this.activityResumeDisposable == null) {
            this.activityResumeDisposable = AppMonitor.INSTANCE.getActivityResumedOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 17), 11));
        }
        if (this.activityPauseDisposable == null) {
            this.activityPauseDisposable = AppMonitor.INSTANCE.getActivityPausedOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 18), 11));
        }
        if (this.activityStopDisposable == null) {
            this.activityStopDisposable = AppMonitor.INSTANCE.getActivityStoppedOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 19), 11));
        }
        if (this.activityDestroyDisposable == null) {
            this.activityDestroyDisposable = AppMonitor.INSTANCE.getActivityDestoryedOb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 20), 11));
        }
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public Class<? extends FragmentActivity> getActivity(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return ClassroomAudioLessonActivity.class;
        }
        return ClassroomVideoLessonActivity.class;
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public void registerActivityLifecycle(InterfaceC21285818Bp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        registerAcLifecycleOb();
        this.activityLifecycleListener.contains(listener);
        this.activityLifecycleListener.add(listener);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public void registerAppEnterBackgroundOb(InterfaceC21285718Bo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        registerAppBackgroundOb();
        this.appBackgroundListeners.contains(listener);
        this.appBackgroundListeners.add(listener);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public void unregisterActivityLifecycle(InterfaceC21285818Bp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.activityLifecycleListener.remove(listener);
        if (this.activityLifecycleListener.isEmpty()) {
            unregisterAcLifecycleOb();
        }
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp
    public void unregisterAppEnterBackgroundOb(InterfaceC21285718Bo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.appBackgroundListeners.remove(listener);
        if (this.appBackgroundListeners.isEmpty()) {
            unregisterAppBackgroundOb();
        }
    }
}
