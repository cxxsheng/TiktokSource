package com.ss.android.ugc.aweme.im.face2face.group.model;

import X.C1232740i4j;
import X.C15MA;
import Y.AConsumerS116S0100000_29;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment;
import com.ss.android.ugc.aweme.im.face2face.group.model.F2fLocaltionFailException;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fGroupCreateLocationViewModel extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public F2fLocationTask a;
    public LocationResult b;
    public Boolean c;

    public final LocationResult Zk1() {
        LocationResult value;
        F2fLocationTask f2fLocationTask = this.a;
        if (f2fLocationTask == null || (value = f2fLocationTask.d.getValue()) == null) {
            return this.b;
        }
        return value;
    }

    public final Observable<LocationResult> Yk1() {
        LocationResult locationResultLIZ = C15MA.LIZ(TokenCert.Companion.with("bpea-familiar_face_to_face_group_getLocationCache"));
        if (locationResultLIZ != null) {
            IMLog.i("group getCacheLocation");
            Observable<LocationResult> observableDoOnNext = Observable.just(locationResultLIZ).doOnNext(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 360), 79));
            Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
            return observableDoOnNext;
        }
        Observable<LocationResult> observableDoOnNext2 = Observable.create(new ObservableOnSubscribe() { // from class: X.0lox
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<LocationResult> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C15MA.LIZIZ(TokenCert.Companion.with("bpea-familiar_face_to_face_group_tryToLocate"), new LocationCallback() { // from class: X.0loy
                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                    public final void onLocationError(LocationException locationException) {
                        Intrinsics.checkNotNullParameter(locationException, "locationException");
                        LocationCallback.DefaultImpls.onLocationError(this, locationException);
                        if (it.isDisposed()) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("group tryLocate failed ");
                        sb.append(locationException.getDetailMessage());
                        IMLog.i(StringBuilderCache.release(sb));
                        it.onError(new F2fLocaltionFailException("locate failed", locationException));
                    }

                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                    public final void onLocationSuccess(LocationResult locationResult) {
                        if (it.isDisposed()) {
                            return;
                        }
                        if (locationResult != null) {
                            IMLog.i("group tryLocate success");
                            it.onNext(locationResult);
                            it.onComplete();
                        } else {
                            IMLog.i("group tryLocate failed");
                            it.onError(new F2fLocaltionFailException("locate failed", null));
                        }
                    }
                });
            }
        }).doOnNext(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 361), 79));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext2, "doOnNext(...)");
        return observableDoOnNext2;
    }

    public final void al1(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (this.a != null) {
            return;
        }
        F2fLocationTask f2fLocationTask = new F2fLocationTask((F2fGroupCreateFragment) lifecycleOwner, AFLambdaS327S0000000_29.get$arr$(319), AFLambdaS327S0000000_29.get$arr$(320));
        f2fLocationTask.e = SettingsManager.getInstance().getLongValue("f2f_group_location_interval", 10L);
        if (fragmentActivity != null && !TextUtils.equals(C1232740i4j.LIZ(fragmentActivity).a, "im_activity_create_group")) {
            TextUtils.equals(C1232740i4j.LIZ(fragmentActivity).a, "im_create_group");
        }
        this.a = f2fLocationTask;
        TokenCert.Companion companion = TokenCert.Companion;
        companion.with("bpea-familiar_face_to_face_group_startScanTask");
        if (this.a != null) {
            companion.with("bpea-familiar_face_to_face_group_startShakeUpload");
        }
        F2fLocationTask f2fLocationTask2 = this.a;
        if (f2fLocationTask2 != null) {
            f2fLocationTask2.a.getLifecycle().addObserver(f2fLocationTask2);
        }
    }
}
