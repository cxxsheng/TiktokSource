package com.bytedance.android.shopping.verify;

import X.C345290DYu;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.shopping.verify.api.AuthImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS26S0300100_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AuthUtils {
    public static final AuthUtils LIZ = new AuthUtils();

    public static void LIZIZ(AuthUtils authUtils, long j, CompositeDisposable compositeDisposable, int i) {
        if ((i & 2) != 0) {
            compositeDisposable = null;
        }
        authUtils.getClass();
        try {
            HashMap mapLIZJ = C345290DYu.LIZJ();
            mapLIZJ.put(C345290DYu.LIZIZ(j), Boolean.FALSE);
            String json = new Gson().toJson(mapLIZJ);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            ECSPService.INSTANCE.putString("law_hint_map", json);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ver.sho29", "seshoslawhin", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e, "LawPermissionPreHelper");
        }
        SourceType.Companion companion = SourceType.Companion;
        if (companion.isSelfGood(j) || companion.isLiveRoom(j)) {
            ECBaseHostService eCBaseHostService = ECBaseHostService.INSTANCE;
            Disposable disposableLIZ = AuthImpl.LIZ(eCBaseHostService.getIECHostUserService().getCurrentUserId(), eCBaseHostService.getIECHostAppInfo().getAppId(), null);
            if (disposableLIZ != null && compositeDisposable != null) {
                compositeDisposable.add(disposableLIZ);
            }
        }
    }

    public static void LIZ(Context context, final long j, Boolean bool, Function2 callback) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        boolean zBooleanValue;
        Boolean bool2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (bool != null) {
            callback.invoke(bool, Boolean.FALSE);
            return;
        }
        if (context == null) {
            callback.invoke(Boolean.TRUE, Boolean.FALSE);
            return;
        }
        final CompositeDisposable compositeDisposable = new CompositeDisposable();
        if (ECSettingKeys.getLAW_WINDOW_CONFIG()) {
            final ALambdaS26S0300100_42 aLambdaS26S0300100_42 = new ALambdaS26S0300100_42(j, (long) context, (Context) compositeDisposable, (CompositeDisposable) callback, (Function2<? super Boolean, ? super Boolean, Unit>) 0);
            String strLIZIZ = C345290DYu.LIZIZ(j);
            if (Intrinsics.areEqual(strLIZIZ, "unknown_type")) {
                zBooleanValue = false;
            } else {
                Boolean bool3 = (Boolean) C345290DYu.LIZJ().get(strLIZIZ);
                if (bool3 != null) {
                    zBooleanValue = bool3.booleanValue();
                } else {
                    zBooleanValue = true;
                }
            }
            final boolean z = !zBooleanValue;
            SourceType.Companion companion = SourceType.Companion;
            if (!companion.isSelfGood(j) && !companion.isLiveRoom(j)) {
                aLambdaS26S0300100_42.invoke(Boolean.valueOf(!z));
            } else {
                String strLIZIZ2 = C345290DYu.LIZIZ(j);
                if (!Intrinsics.areEqual(strLIZIZ2, "unknown_type") && (bool2 = (Boolean) C345290DYu.LIZ().get(strLIZIZ2)) != null && bool2.booleanValue()) {
                    aLambdaS26S0300100_42.invoke(Boolean.FALSE);
                } else {
                    ECBaseHostService eCBaseHostService = ECBaseHostService.INSTANCE;
                    Disposable disposableLIZIZ = AuthImpl.LIZIZ(eCBaseHostService.getIECHostUserService().getCurrentUserId(), eCBaseHostService.getIECHostAppInfo().getAppId(), new Function1<Boolean, Unit>() { // from class: com.bytedance.android.shopping.verify.AuthUtils$needToShowLawHint$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool4) {
                            if (bool4.booleanValue()) {
                                aLambdaS26S0300100_42.invoke(Boolean.FALSE);
                                long j2 = j;
                                try {
                                    HashMap mapLIZ = C345290DYu.LIZ();
                                    mapLIZ.put(C345290DYu.LIZIZ(j2), Boolean.TRUE);
                                    String json = new Gson().toJson(mapLIZ);
                                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                                    ECSPService.INSTANCE.putString("law_remote_authorized_map", json);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ver.sho29", "selawrem1aut7", "java/lang/Exception", ProfileManager.VERSION);
                                    ECExceptionMonitor.ensureNotReachHere(e, "LawPermissionPreHelper");
                                }
                            } else if (z) {
                                aLambdaS26S0300100_42.invoke(Boolean.FALSE);
                                AuthUtils.LIZIZ(AuthUtils.LIZ, j, compositeDisposable, 4);
                            } else {
                                aLambdaS26S0300100_42.invoke(Boolean.TRUE);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    if (disposableLIZIZ != null) {
                        compositeDisposable.add(disposableLIZIZ);
                    }
                }
            }
        } else {
            callback.invoke(Boolean.TRUE, Boolean.FALSE);
        }
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver(compositeDisposable) { // from class: X.03WA
                public final CompositeDisposable a;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onClearDisposable();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onClearDisposable() {
                    this.a.clear();
                }

                {
                    Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
                    this.a = compositeDisposable;
                }
            });
        }
    }
}
