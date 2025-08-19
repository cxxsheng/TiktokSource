package com.ss.android.ugc.aweme.commercialize.feed.atm;

import X.C14OJ;
import X.C1532150pre;
import X.C1565890qk4;
import X.C21428618mn;
import X.InterfaceC21430118n2;
import X.InterfaceC21430218n3;
import X.InterfaceC21430418n5;
import X.InterfaceC21430518n6;
import X.InterfaceC547201xz;
import X.InterfaceC953250anw;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.atm.api.AtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.MannorSlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.feed.atm.AtmSDKExperiment;
import com.ss.android.ugc.aweme.commercialize.feed.atm.AtmSDKInitHelper;
import com.ss.android.ugc.aweme.commercialize.feed.atm.AtmSDKSettings;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AtmSDKInitHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(315));
    public static boolean LIZIZ;
    public static Fragment LIZJ;
    public static WeakReference<Fragment> LIZLLL;

    public static void LIZ(Fragment fragment) {
        if (fragment != null) {
            if (ViewLeakFixV3.LIZ()) {
                LIZLLL = new WeakReference<>(fragment);
            } else {
                LIZJ = fragment;
            }
        }
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        AtmSDK atmSDK = AtmSDK.INSTANCE;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        C1565890qk4 c1565890qk4 = new C1565890qk4();
        c1565890qk4.LIZ.LJII = new C14OJ() { // from class: com.ss.android.ugc.aweme.commercialize.feed.atm.AtmSDKInitHelper$init$1
            public Map<String, Function0<Object>> LIZ;

            @Override // X.C14OJ
            public final Map<String, Function0<Object>> LIZIZ() {
                return this.LIZ;
            }

            {
                HashMap map = new HashMap();
                map.put("is_debug", AFLambdaS339S0000000_41.get$arr$(168));
                this.LIZ = map;
            }

            @Override // X.C14OJ
            public final void LIZ(Map<String, Function0<Object>> map) {
                this.LIZ = map;
            }
        };
        c1565890qk4.LIZ.LIZ = new InterfaceC21430118n2() { // from class: X.18mm
            @Override // X.InterfaceC21430118n2
            public final void LIZ(C1795880wj1 atmAdComponentEvent) {
                Intrinsics.checkNotNullParameter(atmAdComponentEvent, "atmAdComponentEvent");
            }

            @Override // X.InterfaceC21430118n2
            public void onEvent(C1795880wj1 atmAdComponentEvent) {
                Fragment fragment2;
                Intrinsics.checkNotNullParameter(atmAdComponentEvent, "atmAdComponentEvent");
                C19818112Zc c19818112ZcLIZ = ((IAdLogService) AtmSDKInitHelper.LIZ.getValue()).LIZ(atmAdComponentEvent.LIZ, atmAdComponentEvent.LIZIZ, atmAdComponentEvent.LIZJ, atmAdComponentEvent.LJ, null, null);
                String str = atmAdComponentEvent.LIZLLL;
                if (str != null && str.length() != 0) {
                    c19818112ZcLIZ.LIZLLL(atmAdComponentEvent.LIZLLL, "refer");
                }
                Map<String, Object> map = atmAdComponentEvent.LJFF;
                if (map != null && !map.isEmpty()) {
                    c19818112ZcLIZ.LIZIZ(atmAdComponentEvent.LJFF);
                }
                c19818112ZcLIZ.LIZJ(Boolean.TRUE, "is_mannor");
                c19818112ZcLIZ.LIZJ(1, "is_from_component");
                if (ViewLeakFixV3.LIZ()) {
                    WeakReference<Fragment> weakReference = AtmSDKInitHelper.LIZLLL;
                    if (weakReference != null) {
                        fragment2 = weakReference.get();
                    } else {
                        fragment2 = null;
                    }
                } else {
                    fragment2 = AtmSDKInitHelper.LIZJ;
                }
                C1673830tYA c1673830tYALIZ = C1572980qvV.LIZ(fragment2);
                if (c1673830tYALIZ != null) {
                    c19818112ZcLIZ.LIZJ(Boolean.valueOf(MannorSlideBackExperiment.LIZ((C146D) c1673830tYALIZ.getValue())), "is_scroll_back");
                    c19818112ZcLIZ.LIZJ(Boolean.valueOf(AdComponentDirectShowExperiment.LIZ((C146D) c1673830tYALIZ.getValue(), true)), "is_direct_show");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AtmSDKInitHelper onEvent id=");
                sb.append(atmAdComponentEvent.LIZJ);
                sb.append(", label=");
                sb.append(atmAdComponentEvent.LIZIZ);
                sb.append(", refer=");
                sb.append(atmAdComponentEvent.LIZLLL);
                sb.append(", logExtra=");
                sb.append(atmAdComponentEvent.LJ);
                sb.append(", params=");
                sb.append(atmAdComponentEvent.LJFF);
                AdALogHelper.LJIIIIZZ("Spider_Mannor_ATM_SDK_Info", StringBuilderCache.release(sb));
                c19818112ZcLIZ.LJIIIZ();
            }
        };
        c1565890qk4.LIZ.LIZIZ = new InterfaceC547201xz() { // from class: X.01xY
            @Override // X.InterfaceC547201xz
            public final void LIZ(String eventName, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.feed.atm.AtmSDKInitHelper", "com.ss.android.ugc.aweme.commercialize.feed.atm.AtmSDKInitHelper$init$3", "onEventV3Any", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            }
        };
        c1565890qk4.LIZ.LJ = new InterfaceC21430518n6() { // from class: X.01ab
            @Override // X.InterfaceC21430518n6
            public final String getHostSettings() {
                Lazy lazy = AtmSDKSettings.LIZ;
                return (String) AtmSDKSettings.LIZ.getValue();
            }
        };
        c1565890qk4.LIZ.LJFF = new InterfaceC21430418n5() { // from class: X.01aa
            @Override // X.InterfaceC21430418n5
            public final String getHostAB() {
                Lazy lazy = AtmSDKExperiment.LIZ;
                return (String) AtmSDKExperiment.LIZ.getValue();
            }
        };
        String strLIZ = C1532150pre.LJ.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
        c1565890qk4.LIZ.LJI = strLIZ;
        c1565890qk4.LIZ.LIZLLL = new InterfaceC953250anw() { // from class: X.0anv
            /* JADX WARN: Type inference failed for: r0v2, types: [X.0anu] */
            @Override // X.InterfaceC953250anw
            public final C953230anu LIZ(String str) {
                IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
                if (str == null || str.length() == 0) {
                    str = CommonConstants.LIZIZ;
                }
                final IRetrofit iRetrofitBuild = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(str).build();
                return new InterfaceC953220ant() { // from class: X.0anu
                    @Override // X.InterfaceC953220ant
                    public final C953210ans LIZ() {
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        return new C953210ans(appContextManager.getAppId(), appContextManager.getVersionName());
                    }

                    @Override // X.InterfaceC953220ant
                    public final <T> T create(Class<T> clazz) {
                        Intrinsics.checkNotNullParameter(clazz, "clazz");
                        return (T) iRetrofitBuild.create(clazz);
                    }
                };
            }
        };
        c1565890qk4.LIZ.LJIIIIZZ = Intrinsics.areEqual(SpiderLocalRulesSettings.LIZ.getValue(), ProfileManager.VERSION);
        c1565890qk4.LIZ.LJIIIZ = Intrinsics.areEqual(SpiderRulesSettings.LIZ.getValue(), ProfileManager.VERSION);
        InterfaceC21430218n3 interfaceC21430218n3 = new InterfaceC21430218n3() { // from class: X.18mq
            @Override // X.InterfaceC21430218n3
            public final void error(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                CrashlyticsWrapper.log(6, tag, msg);
            }

            @Override // X.InterfaceC21430218n3
            public final void info(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                CrashlyticsWrapper.log(4, tag, msg);
            }
        };
        C21428618mn c21428618mn = c1565890qk4.LIZ;
        c21428618mn.LIZJ = interfaceC21430218n3;
        atmSDK.init(applicationContext, c21428618mn);
    }
}
