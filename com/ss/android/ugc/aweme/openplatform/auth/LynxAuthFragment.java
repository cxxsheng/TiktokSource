package com.ss.android.ugc.aweme.openplatform.auth;

import X.C0LHO;
import X.C535900KtF;
import X.InterfaceC2334751GKo;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class LynxAuthFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int l = 0;
    public boolean c;
    public boolean d;
    public AuthLevelViewModel g;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(224));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(225));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 235));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 419));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 236));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/openplatform/auth/LynxAuthFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LynxAuthFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        onEvent("viewDisappeared", new JSONObject());
    }

    public final InterfaceC2334751GKo vV() {
        return (InterfaceC2334751GKo) this.j.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        vV().release();
        AuthLevelViewModel authLevelViewModel = this.g;
        if (authLevelViewModel != null) {
            authLevelViewModel.K = null;
        }
        EventCenter.unregisterJsEventSubscriber("openplatform_auth_lynx_event", (AuthLynxJsEventSubscriber) this.k.getValue());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.c) {
            onEvent("viewAppeared", new JSONObject());
        }
        this.c = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        MetricManager metricManagerDl1;
        super.onCreate(bundle);
        AuthLevelViewModel authLevelViewModel = this.g;
        if (authLevelViewModel != null && (metricManagerDl1 = authLevelViewModel.dl1()) != null) {
            MetricManager.LJIIJJI(metricManagerDl1, "load_lynx_page", null, 6);
        }
    }

    public static JSONObject uV(Bundle bundle) {
        Set<String> setKeySet;
        JSONObject jSONObject = new JSONObject();
        if (bundle != null) {
            setKeySet = bundle.keySet();
        } else {
            setKeySet = null;
        }
        if (setKeySet == null) {
            return null;
        }
        for (String str : setKeySet) {
            try {
                jSONObject.put(str, JSONObject.wrap(bundle.get(str)));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.lyn123", "buntj", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    public final void onEvent(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        vV().sendEvent(eventName, jSONObject);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        AuthMetric authMetricAl1;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.g == null) {
            try {
                FragmentActivity activity = getActivity();
                if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.remove(this);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    return;
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.aut.lyn123", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
                C535900KtF.LIZJ("LynxAuthFragment", "onViewCreated remove fragment error", th);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx schema=");
        sb.append(this.h.getValue());
        C535900KtF.LJ("LynxAuthFragment", StringBuilderCache.release(sb));
        AuthLevelViewModel authLevelViewModel = this.g;
        if (authLevelViewModel != null && (authMetricAl1 = authLevelViewModel.al1()) != null) {
            authMetricAl1.LJII = System.currentTimeMillis();
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new LynxAuthFragment$initView$1(view, this, null), 2, null);
        if (this.d) {
            view.setFitsSystemWindows(false);
        }
    }

    public final void mobEvent(String str, Function1<? super EventJsonBuilder, Unit> function1) {
        String strLIZJ;
        String str2;
        String strLIZIZ;
        String strLIZLLL;
        AuthParams authParamsCl1;
        AuthParams authParamsCl12;
        AuthParams authParamsCl13;
        AuthParams authParamsCl14;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("params_for_special", "uc_login");
        AuthLevelViewModel authLevelViewModel = this.g;
        String strLJII = null;
        if (authLevelViewModel != null && (authParamsCl14 = authLevelViewModel.cl1()) != null) {
            strLIZJ = authParamsCl14.LIZJ();
        } else {
            strLIZJ = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", strLIZJ);
        if (C0LHO.LIZ()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventJsonBuilderNewBuilder.addValuePair("is_cold_start", str2);
        AuthLevelViewModel authLevelViewModel2 = this.g;
        if (authLevelViewModel2 != null && (authParamsCl13 = authLevelViewModel2.cl1()) != null) {
            strLIZIZ = authParamsCl13.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("auth_source", strLIZIZ);
        AuthLevelViewModel authLevelViewModel3 = this.g;
        if (authLevelViewModel3 != null && (authParamsCl12 = authLevelViewModel3.cl1()) != null) {
            strLIZLLL = authParamsCl12.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("enter_from", strLIZLLL);
        AuthLevelViewModel authLevelViewModel4 = this.g;
        if (authLevelViewModel4 != null && (authParamsCl1 = authLevelViewModel4.cl1()) != null) {
            strLJII = authParamsCl1.LJII();
        }
        eventJsonBuilderNewBuilder.addValuePair("sdk_version", strLJII);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
            function1.invoke(eventJsonBuilderNewBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.openplatform.auth.LynxAuthFragment", "com.ss.android.ugc.aweme.openplatform.auth.LynxAuthFragment", "mobEvent", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2728, viewGroup, false);
    }
}
