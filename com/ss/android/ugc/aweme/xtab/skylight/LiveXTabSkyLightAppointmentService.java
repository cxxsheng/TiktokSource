package com.ss.android.ugc.aweme.xtab.skylight;

import X.C940490aTM;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.appointment.api.LiveAppointmentApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveXTabSkyLightAppointmentService {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public CompositeDisposable LIZLLL;

    public final void LIZ(final Appointment appointment, final Function2<? super Boolean, ? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(appointment, "appointment");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(this.LIZ, this.LIZIZ, this.LIZJ, null, new AccountProxyService.OnLoginCallback() { // from class: X.0aTL
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.LIZ(appointment, action);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                    action.invoke(Boolean.FALSE, "2");
                }
            });
            return;
        }
        CompositeDisposable compositeDisposable = this.LIZLLL;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.LIZLLL = new CompositeDisposable();
        if (appointment.isReserved.booleanValue()) {
            LiveAppointmentApi.LIZ.getClass();
            Disposable disposableSubscribe = C940490aTM.LIZ().cancelOneAppointment(appointment.appointmentId, appointment.appointmentType, null, null, this.LIZIZ, this.LIZJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(appointment, (Appointment) action, (Function2<? super Boolean, ? super String, Unit>) 131), 256), new AConsumerS109S0100000_22((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.xtab.skylight.LiveXTabSkyLightAppointmentService$reserve$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    action.invoke(Boolean.FALSE, ProfileManager.VERSION);
                    return Unit.INSTANCE;
                }
            }, 256));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            CompositeDisposable compositeDisposable2 = this.LIZLLL;
            if (compositeDisposable2 != null) {
                compositeDisposable2.add(disposableSubscribe);
                return;
            }
            return;
        }
        LiveAppointmentApi.LIZ.getClass();
        Disposable disposableSubscribe2 = C940490aTM.LIZ().makeOneAppointment(appointment.appointmentId, appointment.appointmentType, null, null, this.LIZIZ, this.LIZJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(appointment, (Appointment) action, (Function2<? super Boolean, ? super String, Unit>) 132), 256), new AConsumerS109S0100000_22((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.xtab.skylight.LiveXTabSkyLightAppointmentService$reserve$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                action.invoke(Boolean.FALSE, ProfileManager.VERSION);
                return Unit.INSTANCE;
            }
        }, 256));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        CompositeDisposable compositeDisposable3 = this.LIZLLL;
        if (compositeDisposable3 == null) {
            return;
        }
        compositeDisposable3.add(disposableSubscribe2);
    }

    public LiveXTabSkyLightAppointmentService(Context mContext, String mEnterFromMerge, String mEnterMethod) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mEnterFromMerge, "mEnterFromMerge");
        Intrinsics.checkNotNullParameter(mEnterMethod, "mEnterMethod");
        this.LIZ = mContext;
        this.LIZIZ = mEnterFromMerge;
        this.LIZJ = mEnterMethod;
    }
}
