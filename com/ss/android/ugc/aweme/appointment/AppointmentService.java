package com.ss.android.ugc.aweme.appointment;

import X.C940490aTM;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AppointmentService {
    public final LifecycleOwner LIZ;
    public final Context LIZIZ;
    public final Lazy LIZJ;

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ((CompositeDisposable) this.LIZJ.getValue()).dispose();
    }

    public AppointmentService(Context context, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = owner;
        this.LIZIZ = context;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(705));
    }

    public static void LIZ(Context context, Map extracts) {
        Appointment.LiveFragments liveFragments;
        List<Long> list;
        Intrinsics.checkNotNullParameter(extracts, "extracts");
        Appointment.LiveFragments liveFragments2 = (Appointment.LiveFragments) extracts.get(1L);
        if ((liveFragments2 != null && (list = liveFragments2.extractItemIds) != null) || ((liveFragments = (Appointment.LiveFragments) extracts.get(3L)) != null && (list = liveFragments.extractItemIds) != null)) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "program_list_page");
            bundle.putString("ids", CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(178), 31, null));
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//aweme/detail");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
        }
    }

    public final void LIZIZ(final Appointment appointment, final Function1<? super Boolean, Unit> action) {
        Intrinsics.checkNotNullParameter(appointment, "appointment");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(this.LIZIZ, "", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.0aTN
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.LIZIZ(appointment, action);
                }
            });
            return;
        }
        if (appointment.isReserved.booleanValue()) {
            com.ss.android.ugc.aweme.appointment.api.LiveAppointmentApi.LIZ.getClass();
            Disposable disposableSubscribe = C940490aTM.LIZ().cancelOneAppointment(appointment.appointmentId, appointment.appointmentType, 10012L, null, null, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(appointment, (Appointment) action, (Function1<? super Boolean, Unit>) 77), 126), new AConsumerS109S0100000_22((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.appointment.AppointmentService$reserve$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    action.invoke(Boolean.FALSE);
                    return Unit.INSTANCE;
                }
            }, 126));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            ((CompositeDisposable) this.LIZJ.getValue()).add(disposableSubscribe);
            return;
        }
        com.ss.android.ugc.aweme.appointment.api.LiveAppointmentApi.LIZ.getClass();
        Disposable disposableSubscribe2 = C940490aTM.LIZ().makeOneAppointment(appointment.appointmentId, appointment.appointmentType, 10012L, null, null, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(appointment, (Appointment) action, (Function1<? super Boolean, Unit>) 78), 126), new AConsumerS109S0100000_22((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.appointment.AppointmentService$reserve$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                action.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            }
        }, 126));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        ((CompositeDisposable) this.LIZJ.getValue()).add(disposableSubscribe2);
    }
}
