package com.ss.android.ugc.aweme.dito.container.ui;

import O.O;
import X.AbstractC1013820cNd;
import X.AbstractC10705040m;
import X.C1013780cNZ;
import X.C1013790cNa;
import X.C1013810cNc;
import X.C1015870cQw;
import X.C1489230okQ;
import X.C167H;
import X.C1903350zWM;
import X.C1906420zbJ;
import X.C1908480zed;
import X.C1909670zgY;
import X.C1909870zgs;
import X.C1909890zgu;
import X.C1911070zio;
import X.C1914090zng;
import X.C1914110zni;
import X.C20546515Lg;
import X.C2126308Eo;
import X.C2175708Xo;
import Y.ASListenerS25S0100000_37;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.service.LocalLifePoiMonitorService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.dito.container.api.DitoContainerApi;
import com.ss.android.ugc.aweme.dito.container.plugin.DitoContainerFmpPlugin;
import com.ss.android.ugc.aweme.dito.plugin.DitoTempoPlugin;
import com.ss.android.ugc.aweme.dito.plugin.LynxTemplateDecodePlugin;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.newdetail.plugin.JatoHardwareBoostPlugin;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class DitoContainerFragment extends DefaultDitoFragment {
    public static final /* synthetic */ int g1 = 0;
    public FpsMonitor H0;
    public boolean L0;
    public String P0;
    public String V0;

    /* renamed from: Y, reason: collision with root package name */
    public long f9563Y;
    public View Z;
    public final C1914090zng V = new C1914090zng();
    public final C1914110zni W = new C1914110zni();

    /* renamed from: X, reason: collision with root package name */
    public String f9562X = "";
    public final Lazy b1 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(185));

    @Override // com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dito/container/ui/DitoContainerFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DitoContainerFragment";
    }

    public final void IW() {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-bpea-request_real_location_poi_quick_detail", "");
        try {
            ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.0aS7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-bpea-request_real_location_poi_quick_detail"), null);
                }
            });
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void kW() {
        super.kW();
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS25S0100000_37(this, 15));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final List<AbsDitoPlugin> fW() {
        return CollectionsKt__CollectionsKt.mutableListOf(new DitoContainerFmpPlugin(), new JatoHardwareBoostPlugin(), new DitoTempoPlugin(), new LynxTemplateDecodePlugin(false));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void sW() {
        FragmentActivity activity = getActivity();
        if (!((Boolean) this.b1.getValue()).booleanValue() && activity != null) {
            new C20546515Lg(new ALambdaS868S0100000_37(this, 294), new ALambdaS868S0100000_37(this, 295)).LIZIZ(activity);
        } else {
            IW();
            HW();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void HW() {
        Map<? extends String, ? extends Object> map;
        C1013790cNa c1013790cNa = null;
        C1908480zed c1908480zed = new C1908480zed(null);
        String str = this.f9562X;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1908480zed.LIZ = str;
        Object obj = cW().z.get("request_params");
        if (TypeIntrinsics.isMutableMap(obj) && (map = (Map) obj) != null) {
            c1908480zed.LIZIZ.putAll(map);
        }
        C1013790cNa c1013790cNa2 = this.W.LIZLLL;
        if (c1013790cNa2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestBizParams");
            c1013790cNa2 = null;
        }
        GW((String) c1013790cNa2.LIZ, c1908480zed.LIZIZ);
        C1013790cNa c1013790cNa3 = this.W.LIZJ;
        if (c1013790cNa3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestDitoParams");
            c1013790cNa3 = null;
        }
        GW((String) c1013790cNa3.LIZ, c1908480zed.LIZJ);
        Map<String, Object> map2 = c1908480zed.LIZLLL;
        C1013790cNa c1013790cNa4 = this.W.LIZIZ;
        if (c1013790cNa4 != null) {
            c1013790cNa = c1013790cNa4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("requestPath");
        }
        Object obj2 = c1013790cNa.LIZ;
        Intrinsics.checkNotNull(obj2);
        map2.put("request_path", obj2);
        c1908480zed.LJFF = "main";
        c1908480zed.LIZJ.put("service_type", "main");
        DitoViewModel.LJIJ(cW(), null, c1908480zed, null, null, null, 29);
        OV().LJJJJZ(1, "initialRequest").setValue(new JSONObject());
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final C1909870zgs vV() {
        boolean z;
        long jElapsedRealtime;
        C1911070zio c1911070zio = new C1911070zio(14);
        Long lValueOf = Long.valueOf(this.f9563Y);
        long jElapsedRealtime2 = 0;
        if (lValueOf.longValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        C1013810cNc c1013810cNc = null;
        if (z) {
            jElapsedRealtime = lValueOf.longValue();
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        String str = this.f9562X;
        String str2 = this.P0;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorUUID");
            str2 = null;
        }
        DitoContainerApi ditoContainerApi = new DitoContainerApi(str2, cW());
        String str3 = this.P0;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorUUID");
            str3 = null;
        }
        if (this.f9563Y != 0) {
            jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.f9563Y;
        }
        C1906420zbJ c1906420zbJ = new C1906420zbJ(str3, jElapsedRealtime, jElapsedRealtime2, 24);
        ArrayList arrayList = new ArrayList();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new AbstractC10705040m() { // from class: X.03fu
            public final Map<String, InterfaceC10706040n> LIZ = new LinkedHashMap();

            @Override // X.InterfaceC944803fv
            public final Map<String, InterfaceC10706040n> LIZ() {
                return this.LIZ;
            }
        });
        C1013810cNc c1013810cNc2 = this.V.LIZ;
        if (c1013810cNc2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hideNavBar");
            c1013810cNc2 = null;
        }
        T t2 = c1013810cNc2.LIZ;
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(t2, bool);
        C1013810cNc c1013810cNc3 = this.V.LIZLLL;
        if (c1013810cNc3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hideLoading");
            c1013810cNc3 = null;
        }
        boolean zAreEqual2 = Intrinsics.areEqual(c1013810cNc3.LIZ, bool);
        C1013810cNc c1013810cNc4 = this.V.LJ;
        if (c1013810cNc4 != null) {
            c1013810cNc = c1013810cNc4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("hideError");
        }
        return new C1909870zgs(str, ditoContainerApi, listMutableListOf, arrayList, c1911070zio, c1906420zbJ, null, new C1909890zgu(new Pair("dito_container_sketch", new C2175708Xo(zAreEqual, zAreEqual2, Intrinsics.areEqual(c1013810cNc.LIZ, bool))), null, false, false, false, 766), false, 261568);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void CV(C1909670zgY requestBean) {
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        super.CV(requestBean);
        this.L0 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0cNa] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0cNa] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0cNa] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0cNa] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0cNa] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0cNZ] */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void oW(Bundle bundle) {
        Object objCreateFailure;
        String string;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C1914110zni c1914110zni = this.W;
        final Bundle arguments2 = getArguments();
        if (arguments2 == null) {
            arguments2 = new Bundle();
        }
        c1914110zni.getClass();
        final String str = Scene.SCENE_SERVICE;
        c1914110zni.LIZ = new AbstractC1013820cNd<String>(arguments2, str) { // from class: X.0cNa
            @Override // X.AbstractC1013820cNd
            public final String LIZJ(String string2) {
                Intrinsics.checkNotNullParameter(string2, "string");
                return string2;
            }

            {
                Intrinsics.checkNotNullParameter(arguments2, "data");
                Intrinsics.checkNotNullParameter(str, "key");
                LIZ(arguments2, str, null);
            }
        };
        final String str2 = "request_path";
        c1914110zni.LIZIZ = new AbstractC1013820cNd<String>(arguments2, str2) { // from class: X.0cNa
            @Override // X.AbstractC1013820cNd
            public final String LIZJ(String string2) {
                Intrinsics.checkNotNullParameter(string2, "string");
                return string2;
            }

            {
                Intrinsics.checkNotNullParameter(arguments2, "data");
                Intrinsics.checkNotNullParameter(str2, "key");
                LIZ(arguments2, str2, null);
            }
        };
        final String str3 = "page_id";
        new AbstractC1013820cNd<String>(arguments2, str3) { // from class: X.0cNa
            @Override // X.AbstractC1013820cNd
            public final String LIZJ(String string2) {
                Intrinsics.checkNotNullParameter(string2, "string");
                return string2;
            }

            {
                Intrinsics.checkNotNullParameter(arguments2, "data");
                Intrinsics.checkNotNullParameter(str3, "key");
                LIZ(arguments2, str3, null);
            }
        };
        final String str4 = "dito_params";
        c1914110zni.LIZJ = new AbstractC1013820cNd<String>(arguments2, str4) { // from class: X.0cNa
            @Override // X.AbstractC1013820cNd
            public final String LIZJ(String string2) {
                Intrinsics.checkNotNullParameter(string2, "string");
                return string2;
            }

            {
                Intrinsics.checkNotNullParameter(arguments2, "data");
                Intrinsics.checkNotNullParameter(str4, "key");
                LIZ(arguments2, str4, null);
            }
        };
        final String str5 = "biz_params";
        c1914110zni.LIZLLL = new AbstractC1013820cNd<String>(arguments2, str5) { // from class: X.0cNa
            @Override // X.AbstractC1013820cNd
            public final String LIZJ(String string2) {
                Intrinsics.checkNotNullParameter(string2, "string");
                return string2;
            }

            {
                Intrinsics.checkNotNullParameter(arguments2, "data");
                Intrinsics.checkNotNullParameter(str5, "key");
                LIZ(arguments2, str5, null);
            }
        };
        final String str6 = "mob_params";
        c1914110zni.LJ = new AbstractC1013820cNd<String>(arguments2, str6) { // from class: X.0cNa
            @Override // X.AbstractC1013820cNd
            public final String LIZJ(String string2) {
                Intrinsics.checkNotNullParameter(string2, "string");
                return string2;
            }

            {
                Intrinsics.checkNotNullParameter(arguments2, "data");
                Intrinsics.checkNotNullParameter(str6, "key");
                LIZ(arguments2, str6, null);
            }
        };
        C1914090zng c1914090zng = this.V;
        final Bundle arguments3 = getArguments();
        if (arguments3 == null) {
            arguments3 = new Bundle();
        }
        c1914090zng.getClass();
        Boolean bool = Boolean.FALSE;
        c1914090zng.LIZ = new C1013810cNc(arguments3, "hide_nav_bar", bool);
        final String str7 = "nav_bar_color";
        new AbstractC1013820cNd<Integer>(str7, arguments3) { // from class: X.0cNZ
            @Override // X.AbstractC1013820cNd
            public final Integer LIZJ(String string2) {
                String strRelease;
                Intrinsics.checkNotNullParameter(string2, "string");
                Integer numValueOf = null;
                try {
                    if (StringsKt__StringsJVMKt.startsWith$default(string2, "#", false, 2, null)) {
                        strRelease = string2.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strRelease, "substring(...)");
                    } else {
                        strRelease = string2;
                    }
                    int length = strRelease.length();
                    if (length != 3) {
                        if (length != 6) {
                            if (length == 8) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('#');
                                sb.append(StringsKt___StringsKt.takeLast(strRelease, 2));
                                sb.append(StringsKt___StringsKt.dropLast(strRelease, 2));
                                strRelease = StringBuilderCache.release(sb);
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("#FF");
                            sb2.append(strRelease);
                            strRelease = StringBuilderCache.release(sb2);
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("#FF");
                        sb3.append(strRelease.charAt(0));
                        sb3.append(strRelease.charAt(0));
                        sb3.append(strRelease.charAt(1));
                        sb3.append(strRelease.charAt(1));
                        sb3.append(strRelease.charAt(2));
                        sb3.append(strRelease.charAt(2));
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease));
                    return numValueOf;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.con.par1.uic2", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                    try {
                        String strReplace$default = StringsKt__StringsJVMKt.replace$default(string2, "#", "", false, 4, (Object) null);
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(applicationContext.getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(applicationContext.getResources(), strReplace$default, "color", applicationContext.getPackageName())));
                        return numValueOf;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dit.con.par1.uic2", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                        return numValueOf;
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str7, "key");
                LIZ(arguments3, str7, null);
            }
        };
        Boolean bool2 = Boolean.TRUE;
        c1914090zng.LIZIZ = new C1013810cNc(arguments3, "content_in_status_bar", bool2);
        final String str8 = "status_bar_color";
        c1914090zng.LIZJ = new AbstractC1013820cNd<Integer>(str8, arguments3) { // from class: X.0cNZ
            @Override // X.AbstractC1013820cNd
            public final Integer LIZJ(String string2) {
                String strRelease;
                Intrinsics.checkNotNullParameter(string2, "string");
                Integer numValueOf = null;
                try {
                    if (StringsKt__StringsJVMKt.startsWith$default(string2, "#", false, 2, null)) {
                        strRelease = string2.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strRelease, "substring(...)");
                    } else {
                        strRelease = string2;
                    }
                    int length = strRelease.length();
                    if (length != 3) {
                        if (length != 6) {
                            if (length == 8) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('#');
                                sb.append(StringsKt___StringsKt.takeLast(strRelease, 2));
                                sb.append(StringsKt___StringsKt.dropLast(strRelease, 2));
                                strRelease = StringBuilderCache.release(sb);
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("#FF");
                            sb2.append(strRelease);
                            strRelease = StringBuilderCache.release(sb2);
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("#FF");
                        sb3.append(strRelease.charAt(0));
                        sb3.append(strRelease.charAt(0));
                        sb3.append(strRelease.charAt(1));
                        sb3.append(strRelease.charAt(1));
                        sb3.append(strRelease.charAt(2));
                        sb3.append(strRelease.charAt(2));
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease));
                    return numValueOf;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.con.par1.uic2", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                    try {
                        String strReplace$default = StringsKt__StringsJVMKt.replace$default(string2, "#", "", false, 4, (Object) null);
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(applicationContext.getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(applicationContext.getResources(), strReplace$default, "color", applicationContext.getPackageName())));
                        return numValueOf;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dit.con.par1.uic2", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                        return numValueOf;
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str8, "key");
                LIZ(arguments3, str8, null);
            }
        };
        new C1013810cNc(arguments3, "trans_status_bar", bool);
        new C1013810cNc(arguments3, "should_full_screen", bool);
        final String str9 = MiPushMessage.KEY_TITLE;
        new AbstractC1013820cNd<String>(arguments3, str9) { // from class: X.0cNa
            @Override // X.AbstractC1013820cNd
            public final String LIZJ(String string2) {
                Intrinsics.checkNotNullParameter(string2, "string");
                return string2;
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str9, "key");
                LIZ(arguments3, str9, null);
            }
        };
        final String str10 = "title_color";
        new AbstractC1013820cNd<Integer>(str10, arguments3) { // from class: X.0cNZ
            @Override // X.AbstractC1013820cNd
            public final Integer LIZJ(String string2) {
                String strRelease;
                Intrinsics.checkNotNullParameter(string2, "string");
                Integer numValueOf = null;
                try {
                    if (StringsKt__StringsJVMKt.startsWith$default(string2, "#", false, 2, null)) {
                        strRelease = string2.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strRelease, "substring(...)");
                    } else {
                        strRelease = string2;
                    }
                    int length = strRelease.length();
                    if (length != 3) {
                        if (length != 6) {
                            if (length == 8) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('#');
                                sb.append(StringsKt___StringsKt.takeLast(strRelease, 2));
                                sb.append(StringsKt___StringsKt.dropLast(strRelease, 2));
                                strRelease = StringBuilderCache.release(sb);
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("#FF");
                            sb2.append(strRelease);
                            strRelease = StringBuilderCache.release(sb2);
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("#FF");
                        sb3.append(strRelease.charAt(0));
                        sb3.append(strRelease.charAt(0));
                        sb3.append(strRelease.charAt(1));
                        sb3.append(strRelease.charAt(1));
                        sb3.append(strRelease.charAt(2));
                        sb3.append(strRelease.charAt(2));
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease));
                    return numValueOf;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.con.par1.uic2", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                    try {
                        String strReplace$default = StringsKt__StringsJVMKt.replace$default(string2, "#", "", false, 4, (Object) null);
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(applicationContext.getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(applicationContext.getResources(), strReplace$default, "color", applicationContext.getPackageName())));
                        return numValueOf;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dit.con.par1.uic2", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                        return numValueOf;
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str10, "key");
                LIZ(arguments3, str10, null);
            }
        };
        c1914090zng.LIZLLL = new C1013810cNc(arguments3, "hide_loading", bool);
        c1914090zng.LJ = new C1013810cNc(arguments3, "hide_error", bool);
        new C1013810cNc(arguments3, "is_adjust_pan", bool2);
        final int i = 0;
        final String str11 = "theme_mode";
        new AbstractC1013820cNd<Integer>(i, str11, arguments3) { // from class: X.0cNb
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Integer, java.lang.Object] */
            @Override // X.AbstractC1013820cNd
            public final Integer LIZIZ(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof Integer)) {
                    return super.LIZIZ(value);
                }
                return value;
            }

            @Override // X.AbstractC1013820cNd
            public final Integer LIZJ(String string2) {
                Intrinsics.checkNotNullParameter(string2, "string");
                try {
                    return Integer.valueOf(Integer.parseInt(string2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.con.par1.int115", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str11, "key");
                LIZ(arguments3, str11, i);
            }
        };
        final String str12 = "status_font_mode";
        final int i2 = 0;
        new AbstractC1013820cNd<Integer>(i2, str12, arguments3) { // from class: X.0cNb
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Integer, java.lang.Object] */
            @Override // X.AbstractC1013820cNd
            public final Integer LIZIZ(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof Integer)) {
                    return super.LIZIZ(value);
                }
                return value;
            }

            @Override // X.AbstractC1013820cNd
            public final Integer LIZJ(String string2) {
                Intrinsics.checkNotNullParameter(string2, "string");
                try {
                    return Integer.valueOf(Integer.parseInt(string2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.con.par1.int115", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str12, "key");
                LIZ(arguments3, str12, i2);
            }
        };
        cW().z.put("dito_argument", arguments);
        cW().y.put("dito_trace_session_id", arguments.getString("dito_trace_session_id", C167H.LIZJ()));
        C1013790cNa c1013790cNa = this.W.LJ;
        C1013790cNa c1013790cNa2 = null;
        if (c1013790cNa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobParams");
            c1013790cNa = null;
        }
        String str13 = (String) c1013790cNa.LIZ;
        if (str13 != null) {
            try {
                objCreateFailure = new JSONObject(str13);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dit.con.ui.dit12", "inarg1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                JSONObject jSONObject = (JSONObject) objCreateFailure;
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    cW().y.put(next, jSONObject.optString(next, ""));
                }
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parser mobParams with error:");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                C2126308Eo.LIZ("ContainerFragment", StringBuilderCache.release(sb));
            }
            Result.m1865boximpl(objCreateFailure);
        }
        C1013790cNa c1013790cNa3 = this.W.LIZ;
        if (c1013790cNa3 != null) {
            c1013790cNa2 = c1013790cNa3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
        }
        T t2 = c1013790cNa2.LIZ;
        Intrinsics.checkNotNull(t2);
        this.f9562X = (String) t2;
        this.V0 = cW().y.get("btm_id");
        this.f9563Y = arguments.getLong("activity_create_timestamp", 0L);
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dito_common_container_fps_");
        sb2.append(this.f9562X);
        this.H0 = companion.create(StringBuilderCache.release(sb2));
        if (C1489230okQ.LIZ()) {
            string = LocalLifePoiMonitorService.LJIIIIZZ().getUUID();
        } else {
            string = C1903350zWM.LIZLLL.get();
        }
        if (string == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        this.P0 = string;
        String str14 = this.V0;
        if (str14 != null) {
            C1015870cQw.LJI(this, str14);
        }
    }

    public final void GW(String str, Map<String, Object> map) {
        Object objCreateFailure;
        if (str != null) {
            try {
                objCreateFailure = (Map) cW().n.fromJson(str, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01TG
                }.getType());
                if (objCreateFailure == null) {
                    objCreateFailure = new LinkedHashMap();
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dit.con.ui.dit12", "exp2jptma", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                map.putAll((Map) objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C2126308Eo.LIZ("ContainerFragment", O.C("parser requestParams with error:", thM1869exceptionOrNullimpl.getMessage()));
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        int dimensionPixelSize;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        if (window != null && Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        C1013810cNc c1013810cNc = this.V.LIZIZ;
        if (c1013810cNc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentInStatusBar");
            c1013810cNc = null;
        }
        if (Intrinsics.areEqual(c1013810cNc.LIZ, Boolean.FALSE)) {
            View view2 = this.Z;
            if (view2 != null) {
                layoutParams = view2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                } else {
                    dimensionPixelSize = 0;
                }
                layoutParams2.topMargin = dimensionPixelSize;
                View view3 = this.Z;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                }
            }
        }
        C1013780cNZ c1013780cNZ = this.V.LIZJ;
        if (c1013780cNZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBarColor");
            c1013780cNZ = null;
        }
        Integer num = (Integer) c1013780cNZ.LIZ;
        if (num != null) {
            int iIntValue = num.intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(activity.getWindow(), 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(activity.getWindow(), Integer.MIN_VALUE);
            activity.getWindow().setStatusBarColor(iIntValue);
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(activity.getWindow(), R.id.content);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, "findViewById(...)");
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setForeground(null);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        this.Z = viewOnCreateView;
        return viewOnCreateView;
    }
}
