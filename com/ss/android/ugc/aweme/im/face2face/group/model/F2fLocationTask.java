package com.ss.android.ugc.aweme.im.face2face.group.model;

import X.C00F6;
import X.C1376650loq;
import X.C1376740loz;
import X.C1381770lx6;
import X.C15MA;
import Y.AConsumerS116S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment;
import com.ss.android.ugc.aweme.im.face2face.group.model.F2fLocationTask;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fLocationTask extends C1376650loq {
    public final LifecycleOwner a;
    public final Function0<Cert> b;
    public final Function0<Cert> c;
    public final MutableLiveData<LocationResult> d;
    public long e;
    public final boolean f;
    public long g;
    public Disposable h;
    public boolean i;
    public C1376740loz j;

    @Override // X.C1376650loq, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1376650loq
    public final void onDestroy() {
        super.onDestroy();
        this.a.getLifecycle().removeObserver(this);
        this.j = null;
    }

    @Override // X.C1376650loq
    public final void onPause() {
        super.onPause();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = null;
    }

    @Override // X.C1376650loq
    public final void onResume() {
        super.onResume();
        LIZ();
        LIZIZ();
    }

    public final void LIZ() {
        boolean z;
        if (!ActivityStack.isAppBackGround() && SimpleLocationHelper.Companion.isLocationEnabled()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            IMLog iMLog = IMLog.LIZ;
        } else {
            if (!C1381770lx6.LIZ()) {
                return;
            }
            IMLog iMLog2 = IMLog.LIZ;
            this.i = true;
            C15MA.LIZIZ(this.c.invoke(), this.j);
        }
    }

    public final void LIZIZ() {
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = Observable.interval(2000L, 1500L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 363), 80), new AConsumerS116S0100000_29((Function1) AFLambdaS356S0000000_4.get$arr$(358), 80));
    }

    @Override // X.C1376650loq
    public final void onCreate() {
        LocationResult locationResultLIZ;
        super.onCreate();
        if (C00F6.LIZ && this.f && !ActivityStack.isAppBackGround() && SimpleLocationHelper.Companion.isLocationEnabled() && (locationResultLIZ = C15MA.LIZ(this.b.invoke())) != null) {
            LIZJ(locationResultLIZ);
        }
    }

    public final void LIZJ(LocationResult locationResult) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("F2fLocationTask syncValue:");
        sb.append(locationResult.getLongitude());
        sb.append(',');
        sb.append(locationResult.getLatitude());
        IMLog.LIZ(StringBuilderCache.release(sb));
        this.d.postValue(locationResult);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0loz] */
    public F2fLocationTask(F2fGroupCreateFragment lifecycleOwner, Function0 getLocateCacheCert, Function0 locateCert) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(getLocateCacheCert, "getLocateCacheCert");
        Intrinsics.checkNotNullParameter(locateCert, "locateCert");
        this.a = lifecycleOwner;
        this.b = getLocateCacheCert;
        this.c = locateCert;
        this.d = new MutableLiveData<>();
        this.e = 10L;
        this.f = true;
        this.j = new LocationCallback() { // from class: X.0loz
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
                IMLog iMLog = IMLog.LIZ;
                this.a.i = false;
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                IMLog iMLog = IMLog.LIZ;
                F2fLocationTask f2fLocationTask = this.a;
                f2fLocationTask.i = false;
                f2fLocationTask.g = System.currentTimeMillis();
                if (locationResult != null) {
                    this.a.LIZJ(locationResult);
                }
            }
        };
    }
}
