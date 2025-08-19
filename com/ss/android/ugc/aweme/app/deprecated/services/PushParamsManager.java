package com.ss.android.ugc.aweme.app.deprecated.services;

import O.O;
import X.C1298860jnN;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.deprecated.services.PushParamsManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PushParamsManager implements IPushParamsManager {
    public static volatile PushParamsManager LIZ;

    public static PushParamsManager LJII() {
        if (LIZ == null) {
            synchronized (PushParamsManager.class) {
                if (LIZ == null) {
                    LIZ = new PushParamsManager();
                }
            }
        }
        return LIZ;
    }

    public static IPushParamsManager LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPushParamsManager.class, false);
        if (serviceFromMap != null) {
            return (IPushParamsManager) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.push.IPushParamsManager
    public final IPushParamsManager.Params LIZIZ(Context context) {
        C1298860jnN c1298860jnNLJIIIZ = LJIIIZ(context);
        if (c1298860jnNLJIIIZ != null) {
            return c1298860jnNLJIIIZ.a;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.push.IPushParamsManager
    public final Integer LJ(FragmentActivity fragmentActivity) {
        C1298860jnN c1298860jnNLJIIIZ = LJIIIZ(fragmentActivity);
        if (c1298860jnNLJIIIZ != null) {
            return c1298860jnNLJIIIZ.b;
        }
        return null;
    }

    public static C1298860jnN LJIIIZ(Context context) {
        if (context != null && (context instanceof FragmentActivity)) {
            return (C1298860jnN) ViewModelProviders.of((FragmentActivity) context).get("push_params_manager_view_model_key", C1298860jnN.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.push.IPushParamsManager
    public final void LIZ(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (LIZIZ(activity) != null) {
            return;
        }
        LJIIIIZZ(activity);
        activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0jnM
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                Integer num;
                PushParamsManager pushParamsManager = this.a;
                FragmentActivity fragmentActivity = activity;
                pushParamsManager.getClass();
                C1298860jnN c1298860jnNLJIIIZ = PushParamsManager.LJIIIZ(fragmentActivity);
                Integer numValueOf = null;
                if (c1298860jnNLJIIIZ != null) {
                    num = c1298860jnNLJIIIZ.b;
                } else {
                    num = null;
                }
                Intent intent = activity.getIntent();
                if (intent != null) {
                    numValueOf = Integer.valueOf(intent.hashCode());
                }
                if (!Intrinsics.areEqual(num, numValueOf)) {
                    PushParamsManager pushParamsManager2 = this.a;
                    FragmentActivity fragmentActivity2 = activity;
                    pushParamsManager2.getClass();
                    PushParamsManager.LJIIIIZZ(fragmentActivity2);
                }
            }
        });
    }

    public static void LJIIIIZZ(FragmentActivity fragmentActivity) {
        Serializable serializableExtra;
        C1298860jnN c1298860jnNLJIIIZ;
        Integer numValueOf;
        try {
            Intent intent = fragmentActivity.getIntent();
            Unit unit = null;
            if (intent != null && (serializableExtra = intent.getSerializableExtra("push_params_manager_key")) != null && (c1298860jnNLJIIIZ = LJIIIZ(fragmentActivity)) != null) {
                Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.push.IPushParamsManager.Params");
                c1298860jnNLJIIIZ.a = (IPushParamsManager.Params) serializableExtra;
                Intent intent2 = fragmentActivity.getIntent();
                if (intent2 != null) {
                    numValueOf = Integer.valueOf(intent2.hashCode());
                } else {
                    numValueOf = null;
                }
                c1298860jnNLJIIIZ.b = numValueOf;
                IPushParamsManager.Params params = c1298860jnNLJIIIZ.a;
                if (params != null) {
                    if (params.isFromPush() && TextUtils.isEmpty(params.getGdLabel())) {
                        CrashlyticsWrapper.log("PushParamsManager", O.C("initByParams isFromPush but gdLabel is null ", params.getOriginUri()));
                    }
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.dep2.ser.pus34", "deaint2p", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.aweme.push.IPushParamsManager
    public final void LIZJ(Context context, IPushParamsManager.Params params) {
        C1298860jnN c1298860jnNLJIIIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(LIZIZ(context), params) && (c1298860jnNLJIIIZ = LJIIIZ(context)) != null) {
            c1298860jnNLJIIIZ.a = params;
        }
    }

    @Override // com.ss.android.ugc.aweme.push.IPushParamsManager
    public final Intent LIZLLL(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        IPushParamsManager.Params paramsLIZIZ = LIZIZ(context);
        if (paramsLIZIZ != null && !intent.hasExtra("push_params_manager_key")) {
            intent.putExtra("push_params_manager_key", paramsLIZIZ);
        }
        return intent;
    }

    @Override // com.ss.android.ugc.aweme.push.IPushParamsManager
    public final SmartRoute LJFF(SmartRoute router, Context context) {
        Intrinsics.checkNotNullParameter(router, "router");
        IPushParamsManager.Params paramsLIZIZ = LIZIZ(context);
        if (paramsLIZIZ != null) {
            router.withParam("push_params_manager_key", paramsLIZIZ);
        }
        return router;
    }
}
