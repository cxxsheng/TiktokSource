package com.ss.android.ugc.aweme.app.deprecated.services;

import X.C19781312Ky;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import com.ss.android.ugc.aweme.push.ITrackPushGdLabelManger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class TrackPushGdLabelManger implements ITrackPushGdLabelManger {
    public static volatile TrackPushGdLabelManger LIZ;

    public static TrackPushGdLabelManger LIZLLL() {
        if (LIZ == null) {
            synchronized (TrackPushGdLabelManger.class) {
                if (LIZ == null) {
                    LIZ = new TrackPushGdLabelManger();
                }
            }
        }
        return LIZ;
    }

    public static ITrackPushGdLabelManger LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITrackPushGdLabelManger.class, false);
        if (serviceFromMap != null) {
            return (ITrackPushGdLabelManger) serviceFromMap;
        }
        return LIZLLL();
    }

    public static C19781312Ky LJ(Context context) {
        if (context != null && (context instanceof FragmentActivity)) {
            return (C19781312Ky) ViewModelProviders.of((FragmentActivity) context).get(C19781312Ky.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.push.ITrackPushGdLabelManger
    public final void LIZIZ(FragmentActivity fragmentActivity) {
        IPushParamsManager iPushParamsManager;
        IPushParamsManager.Params paramsLIZIZ;
        C19781312Ky c19781312KyLJ = LJ(fragmentActivity);
        if (c19781312KyLJ != null && (iPushParamsManager = c19781312KyLJ.a) != null && (paramsLIZIZ = iPushParamsManager.LIZIZ(fragmentActivity)) != null) {
            paramsLIZIZ.setFromPush(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.push.ITrackPushGdLabelManger
    public final String W(Context context) {
        IPushParamsManager iPushParamsManager;
        IPushParamsManager.Params paramsLIZIZ;
        IPushParamsManager iPushParamsManager2;
        IPushParamsManager.Params paramsLIZIZ2;
        C19781312Ky c19781312KyLJ = LJ(context);
        if (c19781312KyLJ != null && (iPushParamsManager = c19781312KyLJ.a) != null && (paramsLIZIZ = iPushParamsManager.LIZIZ(context)) != null && paramsLIZIZ.isFromPush() && (iPushParamsManager2 = c19781312KyLJ.a) != null && (paramsLIZIZ2 = iPushParamsManager2.LIZIZ(context)) != null) {
            return paramsLIZIZ2.getGdLabel();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.push.ITrackPushGdLabelManger
    public final void LIZ(final FragmentActivity activity, final IPushParamsManager pushParamsManager) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pushParamsManager, "pushParamsManager");
        final C19781312Ky c19781312KyLJ = LJ(activity);
        if (c19781312KyLJ != null) {
            c19781312KyLJ.a = pushParamsManager;
            activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.12Kz
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    } else if (event == Lifecycle.Event.ON_STOP) {
                        onStop();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                public final void onStop() {
                    Integer numLJ;
                    C19781312Ky c19781312Ky = c19781312KyLJ;
                    IPushParamsManager iPushParamsManager = pushParamsManager;
                    if (iPushParamsManager != null) {
                        numLJ = iPushParamsManager.LJ(activity);
                    } else {
                        numLJ = null;
                    }
                    c19781312Ky.c = numLJ;
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    Integer numLJ;
                    IPushParamsManager.Params paramsLIZIZ;
                    C19781312Ky c19781312Ky = c19781312KyLJ;
                    if (c19781312Ky.b) {
                        c19781312Ky.b = false;
                        IPushParamsManager iPushParamsManager = pushParamsManager;
                        if (iPushParamsManager != null) {
                            numLJ = iPushParamsManager.LJ(activity);
                        } else {
                            numLJ = null;
                        }
                        if (Intrinsics.areEqual(numLJ, c19781312KyLJ.c)) {
                            C19781312Ky c19781312Ky2 = c19781312KyLJ;
                            FragmentActivity fragmentActivity = activity;
                            IPushParamsManager iPushParamsManager2 = c19781312Ky2.a;
                            if (iPushParamsManager2 != null && (paramsLIZIZ = iPushParamsManager2.LIZIZ(fragmentActivity)) != null) {
                                paramsLIZIZ.setFromPush(false);
                            }
                        }
                    }
                }
            });
        }
    }
}
