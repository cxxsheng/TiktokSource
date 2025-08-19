package com.bytedance.locallife.poi.dito.container.ui;

import O.O;
import X.AbstractC1913430zmc;
import X.C08YI;
import X.C1015820cQr;
import X.C1903320zWJ;
import X.C1906350zbC;
import X.C1908380zeT;
import X.C1908890zfI;
import X.C1909660zgX;
import X.C1909880zgt;
import X.C1909900zgv;
import X.C1911080zip;
import X.C1912610zlI;
import X.C1912680zlP;
import X.C1913420zmb;
import X.C1913450zme;
import X.C1913460zmf;
import X.C1914080znf;
import X.C1914100znh;
import X.InterfaceC1912690zlQ;
import X.InterfaceC1916920zsF;
import X.InterfaceC1917380zsz;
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
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.plugin.JatoHardwareBoostPlugin;
import com.bytedance.locallife.biz.plugin.LynxTemplateDecodePlugin;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.DefaultDitoFragment;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.poi.dito.container.api.DitoContainerApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class DitoContainerFragment extends DefaultDitoFragment {
    public long H0;
    public View L0;
    public InterfaceC1916920zsF P0;
    public boolean V0;
    public String b1;
    public String g1;

    /* renamed from: X, reason: collision with root package name */
    public final C1914080znf f8035X = new C1914080znf();

    /* renamed from: Y, reason: collision with root package name */
    public final C1914100znh f8036Y = new C1914100znh();
    public String Z = "";
    public final Lazy p1 = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(199));

    @Override // com.bytedance.locallife.dito.common.DefaultDitoFragment, com.bytedance.locallife.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/locallife/poi/dito/container/ui/DitoContainerFragment";
    }

    @Override // com.bytedance.locallife.dito.common.DefaultDitoFragment, com.bytedance.locallife.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DitoContainerFragment";
    }

    public final void LW() {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-bpea-request_real_location_poi_quick_detail", "");
        try {
            ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.0zne
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HostServiceUtilsKt.LJJIIZI().LJIIJJI(TokenCert.Companion.with("bpea-bpea-request_real_location_poi_quick_detail"), null);
                }
            });
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void nW() {
        super.nW();
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS25S0100000_37(this, 13));
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final List<AbsDitoPlugin> jW() {
        List<AbsDitoPlugin> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new JatoHardwareBoostPlugin(), new LynxTemplateDecodePlugin(false));
        List<AbsDitoPlugin> listLJIILIIL = HostServiceUtilsKt.LJJJLL().LJIILIIL();
        if (listLJIILIIL != null) {
            listMutableListOf.addAll(listLJIILIIL);
        }
        return listMutableListOf;
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void yW() {
        FragmentActivity activity = getActivity();
        if (!((Boolean) this.p1.getValue()).booleanValue() && activity != null) {
            HostServiceUtilsKt.LJJIIZI().LJII(activity, new ALambdaS868S0100000_37(this, 197), new ALambdaS868S0100000_37(this, 198));
        } else {
            LW();
            KW();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void KW() {
        Map<? extends String, ? extends Object> map;
        C1913460zmf c1913460zmf = null;
        C1908380zeT c1908380zeT = new C1908380zeT(null, 31);
        String str = this.Z;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1908380zeT.LIZ = str;
        Object obj = eW().A.get("request_params");
        if (TypeIntrinsics.isMutableMap(obj) && (map = (Map) obj) != null) {
            c1908380zeT.LIZIZ.putAll(map);
        }
        C1913460zmf c1913460zmf2 = this.f8036Y.LIZLLL;
        if (c1913460zmf2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestBizParams");
            c1913460zmf2 = null;
        }
        JW((String) c1913460zmf2.LIZ, c1908380zeT.LIZIZ);
        C1913460zmf c1913460zmf3 = this.f8036Y.LIZJ;
        if (c1913460zmf3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestDitoParams");
            c1913460zmf3 = null;
        }
        JW((String) c1913460zmf3.LIZ, c1908380zeT.LIZJ);
        Map<String, Object> map2 = c1908380zeT.LIZLLL;
        C1913460zmf c1913460zmf4 = this.f8036Y.LIZIZ;
        if (c1913460zmf4 != null) {
            c1913460zmf = c1913460zmf4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("requestPath");
        }
        Object obj2 = c1913460zmf.LIZ;
        Intrinsics.checkNotNull(obj2);
        map2.put("request_path", obj2);
        c1908380zeT.LJFF = "main";
        c1908380zeT.LIZJ.put("service_type", "main");
        DitoViewModel.LJIJJ(eW(), null, c1908380zeT, null, null, 29);
        PV().LJJJJZI(1, "initialRequest").setValue(new JSONObject());
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final C1909880zgt wV() {
        long jElapsedRealtime;
        C1913450zme c1913450zme = null;
        C1911080zip c1911080zip = new C1911080zip(0, null, null, 14);
        Long lValueOf = Long.valueOf(this.H0);
        long jElapsedRealtime2 = 0;
        if (lValueOf.longValue() != 0) {
            jElapsedRealtime = lValueOf.longValue();
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        String str = this.Z;
        String str2 = this.b1;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorUUID");
            str2 = null;
        }
        DitoContainerApi ditoContainerApi = new DitoContainerApi(str2, eW());
        String str3 = this.b1;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorUUID");
            str3 = null;
        }
        if (this.H0 != 0) {
            jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.H0;
        }
        C1906350zbC c1906350zbC = new C1906350zbC(str3, jElapsedRealtime, jElapsedRealtime2, 0L, 24);
        ArrayList arrayList = new ArrayList();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1908890zfI());
        C1913450zme c1913450zme2 = this.f8035X.LIZ;
        if (c1913450zme2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hideNavBar");
            c1913450zme2 = null;
        }
        T t2 = c1913450zme2.LIZ;
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(t2, bool);
        C1913450zme c1913450zme3 = this.f8035X.LIZLLL;
        if (c1913450zme3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hideLoading");
            c1913450zme3 = null;
        }
        boolean zAreEqual2 = Intrinsics.areEqual(c1913450zme3.LIZ, bool);
        C1913450zme c1913450zme4 = this.f8035X.LJ;
        if (c1913450zme4 != null) {
            c1913450zme = c1913450zme4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("hideError");
        }
        return new C1909880zgt(str, ditoContainerApi, listMutableListOf, arrayList, c1911080zip, c1906350zbC, null, new C1909900zgv(new Pair("dito_container_sketch", new C08YI(zAreEqual, zAreEqual2, Intrinsics.areEqual(c1913450zme.LIZ, bool))), null, null, false, false, false, 766), false, false, false, false, 261568);
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void EV(C1909660zgX requestBean) {
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        super.EV(requestBean);
        this.V0 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0zmf] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0zmf] */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0zme] */
    /* JADX WARN: Type inference failed for: r1v14, types: [X.0zme] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0zmf] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0zmf] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0zmf] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0zme] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0zme] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0zmb] */
    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void tW(Bundle bundle) {
        Object objCreateFailure;
        InterfaceC1912690zlQ interfaceC1912690zlQLIZLLL;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C1914100znh c1914100znh = this.f8036Y;
        final Bundle arguments2 = getArguments();
        if (arguments2 == null) {
            arguments2 = new Bundle();
        }
        c1914100znh.getClass();
        final String str = Scene.SCENE_SERVICE;
        c1914100znh.LIZ = new AbstractC1913430zmc<String>(arguments2, str) { // from class: X.0zmf
            @Override // X.AbstractC1913430zmc
            public final String LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                return string;
            }

            {
                Intrinsics.checkNotNullParameter(arguments2, "data");
                Intrinsics.checkNotNullParameter(str, "key");
                LIZ(arguments2, str, null);
            }
        };
        final String str2 = "request_path";
        c1914100znh.LIZIZ = new AbstractC1913430zmc<String>(arguments2, str2) { // from class: X.0zmf
            @Override // X.AbstractC1913430zmc
            public final String LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                return string;
            }

            {
                Intrinsics.checkNotNullParameter(arguments2, "data");
                Intrinsics.checkNotNullParameter(str2, "key");
                LIZ(arguments2, str2, null);
            }
        };
        final String str3 = "page_id";
        new AbstractC1913430zmc<String>(arguments2, str3) { // from class: X.0zmf
            @Override // X.AbstractC1913430zmc
            public final String LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                return string;
            }

            {
                Intrinsics.checkNotNullParameter(arguments2, "data");
                Intrinsics.checkNotNullParameter(str3, "key");
                LIZ(arguments2, str3, null);
            }
        };
        final String str4 = "dito_params";
        c1914100znh.LIZJ = new AbstractC1913430zmc<String>(arguments2, str4) { // from class: X.0zmf
            @Override // X.AbstractC1913430zmc
            public final String LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                return string;
            }

            {
                Intrinsics.checkNotNullParameter(arguments2, "data");
                Intrinsics.checkNotNullParameter(str4, "key");
                LIZ(arguments2, str4, null);
            }
        };
        final String str5 = "biz_params";
        c1914100znh.LIZLLL = new AbstractC1913430zmc<String>(arguments2, str5) { // from class: X.0zmf
            @Override // X.AbstractC1913430zmc
            public final String LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                return string;
            }

            {
                Intrinsics.checkNotNullParameter(arguments2, "data");
                Intrinsics.checkNotNullParameter(str5, "key");
                LIZ(arguments2, str5, null);
            }
        };
        final String str6 = "mob_params";
        c1914100znh.LJ = new AbstractC1913430zmc<String>(arguments2, str6) { // from class: X.0zmf
            @Override // X.AbstractC1913430zmc
            public final String LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                return string;
            }

            {
                Intrinsics.checkNotNullParameter(arguments2, "data");
                Intrinsics.checkNotNullParameter(str6, "key");
                LIZ(arguments2, str6, null);
            }
        };
        C1914080znf c1914080znf = this.f8035X;
        final Bundle arguments3 = getArguments();
        if (arguments3 == null) {
            arguments3 = new Bundle();
        }
        c1914080znf.getClass();
        final Boolean bool = Boolean.FALSE;
        final String str7 = "hide_nav_bar";
        c1914080znf.LIZ = new AbstractC1913430zmc<Boolean>(arguments3, str7, bool) { // from class: X.0zme
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Boolean, java.lang.Object] */
            @Override // X.AbstractC1913430zmc
            public final Boolean LIZIZ(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof Boolean)) {
                    return super.LIZIZ(value);
                }
                return value;
            }

            @Override // X.AbstractC1913430zmc
            public final Boolean LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                int iHashCode = string.hashCode();
                if (iHashCode != 48) {
                    if (iHashCode != 49) {
                        if (iHashCode != 3569038) {
                            if (iHashCode != 97196323 || !string.equals("false")) {
                                return null;
                            }
                        } else if (!string.equals("true")) {
                            return null;
                        }
                    } else if (!string.equals(ProfileManager.VERSION)) {
                        return null;
                    }
                    return Boolean.TRUE;
                }
                if (!string.equals("0")) {
                    return null;
                }
                return Boolean.FALSE;
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str7, "key");
                LIZ(arguments3, str7, bool);
            }
        };
        final String str8 = "nav_bar_color";
        new AbstractC1913430zmc<Integer>(str8, arguments3) { // from class: X.0zmb
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v1 */
            /* JADX WARN: Type inference failed for: r8v2, types: [android.content.Context] */
            /* JADX WARN: Type inference failed for: r8v4 */
            @Override // X.AbstractC1913430zmc
            public final Integer LIZJ(String string) {
                ?? LIZIZ;
                Integer numValueOf;
                Resources resources;
                Resources resources2;
                String strRelease;
                Intrinsics.checkNotNullParameter(string, "string");
                Integer numValueOf2 = null;
                try {
                    if (StringsKt__StringsJVMKt.startsWith$default(string, "#", false, 2, null)) {
                        strRelease = string.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strRelease, "substring(...)");
                    } else {
                        strRelease = string;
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
                    numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease));
                    return numValueOf2;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.con.par1.uic2", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                    try {
                        String strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "#", "", false, 4, (Object) null);
                        InterfaceC1912690zlQ interfaceC1912690zlQLIZLLL2 = C1912680zlP.LIZLLL(Dito.LIZ);
                        if (interfaceC1912690zlQLIZLLL2 != null) {
                            interfaceC1912690zlQLIZLLL2.LJ();
                            LIZIZ = C1913410zma.LIZ.LIZIZ();
                        } else {
                            LIZIZ = numValueOf2;
                        }
                        if (LIZIZ != 0 && (resources2 = LIZIZ.getResources()) != null) {
                            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, strReplace$default, "color", LIZIZ.getPackageName()));
                        } else {
                            numValueOf = numValueOf2;
                        }
                        if (LIZIZ != 0 && (resources = LIZIZ.getResources()) != null) {
                            Intrinsics.checkNotNull(numValueOf);
                            numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, numValueOf.intValue()));
                            return numValueOf2;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.lo.p.dit.con.par1.uic2", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return numValueOf2;
                }
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str8, "key");
                LIZ(arguments3, str8, null);
            }
        };
        final Boolean bool2 = Boolean.TRUE;
        final String str9 = "content_in_status_bar";
        c1914080znf.LIZIZ = new AbstractC1913430zmc<Boolean>(arguments3, str9, bool2) { // from class: X.0zme
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Boolean, java.lang.Object] */
            @Override // X.AbstractC1913430zmc
            public final Boolean LIZIZ(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof Boolean)) {
                    return super.LIZIZ(value);
                }
                return value;
            }

            @Override // X.AbstractC1913430zmc
            public final Boolean LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                int iHashCode = string.hashCode();
                if (iHashCode != 48) {
                    if (iHashCode != 49) {
                        if (iHashCode != 3569038) {
                            if (iHashCode != 97196323 || !string.equals("false")) {
                                return null;
                            }
                        } else if (!string.equals("true")) {
                            return null;
                        }
                    } else if (!string.equals(ProfileManager.VERSION)) {
                        return null;
                    }
                    return Boolean.TRUE;
                }
                if (!string.equals("0")) {
                    return null;
                }
                return Boolean.FALSE;
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str9, "key");
                LIZ(arguments3, str9, bool2);
            }
        };
        final String str10 = "status_bar_color";
        c1914080znf.LIZJ = new AbstractC1913430zmc<Integer>(str10, arguments3) { // from class: X.0zmb
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v1 */
            /* JADX WARN: Type inference failed for: r8v2, types: [android.content.Context] */
            /* JADX WARN: Type inference failed for: r8v4 */
            @Override // X.AbstractC1913430zmc
            public final Integer LIZJ(String string) {
                ?? LIZIZ;
                Integer numValueOf;
                Resources resources;
                Resources resources2;
                String strRelease;
                Intrinsics.checkNotNullParameter(string, "string");
                Integer numValueOf2 = null;
                try {
                    if (StringsKt__StringsJVMKt.startsWith$default(string, "#", false, 2, null)) {
                        strRelease = string.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strRelease, "substring(...)");
                    } else {
                        strRelease = string;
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
                    numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease));
                    return numValueOf2;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.con.par1.uic2", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                    try {
                        String strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "#", "", false, 4, (Object) null);
                        InterfaceC1912690zlQ interfaceC1912690zlQLIZLLL2 = C1912680zlP.LIZLLL(Dito.LIZ);
                        if (interfaceC1912690zlQLIZLLL2 != null) {
                            interfaceC1912690zlQLIZLLL2.LJ();
                            LIZIZ = C1913410zma.LIZ.LIZIZ();
                        } else {
                            LIZIZ = numValueOf2;
                        }
                        if (LIZIZ != 0 && (resources2 = LIZIZ.getResources()) != null) {
                            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, strReplace$default, "color", LIZIZ.getPackageName()));
                        } else {
                            numValueOf = numValueOf2;
                        }
                        if (LIZIZ != 0 && (resources = LIZIZ.getResources()) != null) {
                            Intrinsics.checkNotNull(numValueOf);
                            numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, numValueOf.intValue()));
                            return numValueOf2;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.lo.p.dit.con.par1.uic2", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return numValueOf2;
                }
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str10, "key");
                LIZ(arguments3, str10, null);
            }
        };
        final String str11 = "trans_status_bar";
        new AbstractC1913430zmc<Boolean>(arguments3, str11, bool) { // from class: X.0zme
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Boolean, java.lang.Object] */
            @Override // X.AbstractC1913430zmc
            public final Boolean LIZIZ(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof Boolean)) {
                    return super.LIZIZ(value);
                }
                return value;
            }

            @Override // X.AbstractC1913430zmc
            public final Boolean LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                int iHashCode = string.hashCode();
                if (iHashCode != 48) {
                    if (iHashCode != 49) {
                        if (iHashCode != 3569038) {
                            if (iHashCode != 97196323 || !string.equals("false")) {
                                return null;
                            }
                        } else if (!string.equals("true")) {
                            return null;
                        }
                    } else if (!string.equals(ProfileManager.VERSION)) {
                        return null;
                    }
                    return Boolean.TRUE;
                }
                if (!string.equals("0")) {
                    return null;
                }
                return Boolean.FALSE;
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str11, "key");
                LIZ(arguments3, str11, bool);
            }
        };
        final String str12 = "should_full_screen";
        new AbstractC1913430zmc<Boolean>(arguments3, str12, bool) { // from class: X.0zme
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Boolean, java.lang.Object] */
            @Override // X.AbstractC1913430zmc
            public final Boolean LIZIZ(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof Boolean)) {
                    return super.LIZIZ(value);
                }
                return value;
            }

            @Override // X.AbstractC1913430zmc
            public final Boolean LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                int iHashCode = string.hashCode();
                if (iHashCode != 48) {
                    if (iHashCode != 49) {
                        if (iHashCode != 3569038) {
                            if (iHashCode != 97196323 || !string.equals("false")) {
                                return null;
                            }
                        } else if (!string.equals("true")) {
                            return null;
                        }
                    } else if (!string.equals(ProfileManager.VERSION)) {
                        return null;
                    }
                    return Boolean.TRUE;
                }
                if (!string.equals("0")) {
                    return null;
                }
                return Boolean.FALSE;
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str12, "key");
                LIZ(arguments3, str12, bool);
            }
        };
        final String str13 = MiPushMessage.KEY_TITLE;
        new AbstractC1913430zmc<String>(arguments3, str13) { // from class: X.0zmf
            @Override // X.AbstractC1913430zmc
            public final String LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                return string;
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str13, "key");
                LIZ(arguments3, str13, null);
            }
        };
        final String str14 = "title_color";
        new AbstractC1913430zmc<Integer>(str14, arguments3) { // from class: X.0zmb
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v1 */
            /* JADX WARN: Type inference failed for: r8v2, types: [android.content.Context] */
            /* JADX WARN: Type inference failed for: r8v4 */
            @Override // X.AbstractC1913430zmc
            public final Integer LIZJ(String string) {
                ?? LIZIZ;
                Integer numValueOf;
                Resources resources;
                Resources resources2;
                String strRelease;
                Intrinsics.checkNotNullParameter(string, "string");
                Integer numValueOf2 = null;
                try {
                    if (StringsKt__StringsJVMKt.startsWith$default(string, "#", false, 2, null)) {
                        strRelease = string.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strRelease, "substring(...)");
                    } else {
                        strRelease = string;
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
                    numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease));
                    return numValueOf2;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.con.par1.uic2", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                    try {
                        String strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "#", "", false, 4, (Object) null);
                        InterfaceC1912690zlQ interfaceC1912690zlQLIZLLL2 = C1912680zlP.LIZLLL(Dito.LIZ);
                        if (interfaceC1912690zlQLIZLLL2 != null) {
                            interfaceC1912690zlQLIZLLL2.LJ();
                            LIZIZ = C1913410zma.LIZ.LIZIZ();
                        } else {
                            LIZIZ = numValueOf2;
                        }
                        if (LIZIZ != 0 && (resources2 = LIZIZ.getResources()) != null) {
                            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, strReplace$default, "color", LIZIZ.getPackageName()));
                        } else {
                            numValueOf = numValueOf2;
                        }
                        if (LIZIZ != 0 && (resources = LIZIZ.getResources()) != null) {
                            Intrinsics.checkNotNull(numValueOf);
                            numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, numValueOf.intValue()));
                            return numValueOf2;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.lo.p.dit.con.par1.uic2", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return numValueOf2;
                }
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str14, "key");
                LIZ(arguments3, str14, null);
            }
        };
        final String str15 = "hide_loading";
        c1914080znf.LIZLLL = new AbstractC1913430zmc<Boolean>(arguments3, str15, bool) { // from class: X.0zme
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Boolean, java.lang.Object] */
            @Override // X.AbstractC1913430zmc
            public final Boolean LIZIZ(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof Boolean)) {
                    return super.LIZIZ(value);
                }
                return value;
            }

            @Override // X.AbstractC1913430zmc
            public final Boolean LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                int iHashCode = string.hashCode();
                if (iHashCode != 48) {
                    if (iHashCode != 49) {
                        if (iHashCode != 3569038) {
                            if (iHashCode != 97196323 || !string.equals("false")) {
                                return null;
                            }
                        } else if (!string.equals("true")) {
                            return null;
                        }
                    } else if (!string.equals(ProfileManager.VERSION)) {
                        return null;
                    }
                    return Boolean.TRUE;
                }
                if (!string.equals("0")) {
                    return null;
                }
                return Boolean.FALSE;
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str15, "key");
                LIZ(arguments3, str15, bool);
            }
        };
        final String str16 = "hide_error";
        c1914080znf.LJ = new AbstractC1913430zmc<Boolean>(arguments3, str16, bool) { // from class: X.0zme
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Boolean, java.lang.Object] */
            @Override // X.AbstractC1913430zmc
            public final Boolean LIZIZ(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof Boolean)) {
                    return super.LIZIZ(value);
                }
                return value;
            }

            @Override // X.AbstractC1913430zmc
            public final Boolean LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                int iHashCode = string.hashCode();
                if (iHashCode != 48) {
                    if (iHashCode != 49) {
                        if (iHashCode != 3569038) {
                            if (iHashCode != 97196323 || !string.equals("false")) {
                                return null;
                            }
                        } else if (!string.equals("true")) {
                            return null;
                        }
                    } else if (!string.equals(ProfileManager.VERSION)) {
                        return null;
                    }
                    return Boolean.TRUE;
                }
                if (!string.equals("0")) {
                    return null;
                }
                return Boolean.FALSE;
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str16, "key");
                LIZ(arguments3, str16, bool);
            }
        };
        final String str17 = "is_adjust_pan";
        new AbstractC1913430zmc<Boolean>(arguments3, str17, bool2) { // from class: X.0zme
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Boolean, java.lang.Object] */
            @Override // X.AbstractC1913430zmc
            public final Boolean LIZIZ(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof Boolean)) {
                    return super.LIZIZ(value);
                }
                return value;
            }

            @Override // X.AbstractC1913430zmc
            public final Boolean LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                int iHashCode = string.hashCode();
                if (iHashCode != 48) {
                    if (iHashCode != 49) {
                        if (iHashCode != 3569038) {
                            if (iHashCode != 97196323 || !string.equals("false")) {
                                return null;
                            }
                        } else if (!string.equals("true")) {
                            return null;
                        }
                    } else if (!string.equals(ProfileManager.VERSION)) {
                        return null;
                    }
                    return Boolean.TRUE;
                }
                if (!string.equals("0")) {
                    return null;
                }
                return Boolean.FALSE;
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str17, "key");
                LIZ(arguments3, str17, bool2);
            }
        };
        final int i = 0;
        final String str18 = "theme_mode";
        new AbstractC1913430zmc<Integer>(i, str18, arguments3) { // from class: X.0zmd
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Integer, java.lang.Object] */
            @Override // X.AbstractC1913430zmc
            public final Integer LIZIZ(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof Integer)) {
                    return super.LIZIZ(value);
                }
                return value;
            }

            @Override // X.AbstractC1913430zmc
            public final Integer LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                try {
                    return Integer.valueOf(Integer.parseInt(string));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.con.par1.int115", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str18, "key");
                LIZ(arguments3, str18, i);
            }
        };
        final String str19 = "status_font_mode";
        final int i2 = 0;
        new AbstractC1913430zmc<Integer>(i2, str19, arguments3) { // from class: X.0zmd
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Integer, java.lang.Object] */
            @Override // X.AbstractC1913430zmc
            public final Integer LIZIZ(Object value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!(value instanceof Integer)) {
                    return super.LIZIZ(value);
                }
                return value;
            }

            @Override // X.AbstractC1913430zmc
            public final Integer LIZJ(String string) {
                Intrinsics.checkNotNullParameter(string, "string");
                try {
                    return Integer.valueOf(Integer.parseInt(string));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.con.par1.int115", "strtva", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }

            {
                Intrinsics.checkNotNullParameter(arguments3, "data");
                Intrinsics.checkNotNullParameter(str19, "key");
                LIZ(arguments3, str19, i2);
            }
        };
        eW().A.put("dito_argument", arguments);
        String sessionId = arguments.getString("dito_trace_session_id", HostServiceUtilsKt.LJJJJL().LIZ());
        ConcurrentHashMap<String, String> concurrentHashMap = eW().z;
        Intrinsics.checkNotNullExpressionValue(sessionId, "sessionId");
        concurrentHashMap.put("dito_trace_session_id", sessionId);
        C1913460zmf c1913460zmf = this.f8036Y.LJ;
        C1913460zmf c1913460zmf2 = null;
        if (c1913460zmf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobParams");
            c1913460zmf = null;
        }
        String str20 = (String) c1913460zmf.LIZ;
        if (str20 != null) {
            try {
                objCreateFailure = new JSONObject(str20);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.p.dit.con.ui.dit12", "inarg1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                JSONObject jSONObject = (JSONObject) objCreateFailure;
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "json.keys()");
                while (itKeys.hasNext()) {
                    String it = itKeys.next();
                    ConcurrentHashMap<String, String> concurrentHashMap2 = eW().z;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    String strOptString = jSONObject.optString(it, "");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(it, \"\")");
                    concurrentHashMap2.put(it, strOptString);
                }
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null && (interfaceC1912690zlQLIZLLL = C1912680zlP.LIZLLL(Dito.LIZ)) != null) {
                interfaceC1912690zlQLIZLLL.getLogService();
                C1912610zlI c1912610zlI = C1912610zlI.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parser mobParams with error:");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                c1912610zlI.LIZIZ("ContainerFragment", StringBuilderCache.release(sb));
            }
            Result.m1865boximpl(objCreateFailure);
        }
        C1913460zmf c1913460zmf3 = this.f8036Y.LIZ;
        if (c1913460zmf3 != null) {
            c1913460zmf2 = c1913460zmf3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
        }
        T t2 = c1913460zmf2.LIZ;
        Intrinsics.checkNotNull(t2);
        this.Z = (String) t2;
        this.g1 = eW().z.get("btm_id");
        this.H0 = arguments.getLong("activity_create_timestamp", 0L);
        InterfaceC1917380zsz interfaceC1917380zszLJJ = HostServiceUtilsKt.LJJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dito_common_container_fps_");
        sb2.append(this.Z);
        this.P0 = interfaceC1917380zszLJJ.LIZ(StringBuilderCache.release(sb2));
        String string = C1903320zWJ.LIZLLL.get();
        if (string == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        }
        this.b1 = string;
        String str21 = this.g1;
        if (str21 != null) {
            C1015820cQr.LIZLLL(this, str21);
        }
    }

    public final void JW(String str, Map<String, Object> map) {
        Object objCreateFailure;
        InterfaceC1912690zlQ interfaceC1912690zlQLIZLLL;
        if (str != null) {
            try {
                objCreateFailure = (Map) eW().f7976m.fromJson(str, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01T3
                }.getType());
                if (objCreateFailure == null) {
                    objCreateFailure = new LinkedHashMap();
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.p.dit.con.ui.dit12", "exp2jptma", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                map.putAll((Map) objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null && (interfaceC1912690zlQLIZLLL = C1912680zlP.LIZLLL(Dito.LIZ)) != null) {
                interfaceC1912690zlQLIZLLL.getLogService();
                C1912610zlI.LIZ.LIZIZ("ContainerFragment", O.C("parser requestParams with error:", thM1869exceptionOrNullimpl.getMessage()));
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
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
        C1913450zme c1913450zme = this.f8035X.LIZIZ;
        if (c1913450zme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentInStatusBar");
            c1913450zme = null;
        }
        if (Intrinsics.areEqual(c1913450zme.LIZ, Boolean.FALSE)) {
            View view2 = this.L0;
            if (view2 != null) {
                layoutParams = view2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "view.context");
                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                } else {
                    dimensionPixelSize = 0;
                }
                layoutParams2.topMargin = dimensionPixelSize;
                View view3 = this.L0;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                }
            }
        }
        C1913420zmb c1913420zmb = this.f8035X.LIZJ;
        if (c1913420zmb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBarColor");
            c1913420zmb = null;
        }
        Integer num = (Integer) c1913420zmb.LIZ;
        if (num != null) {
            int iIntValue = num.intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(activity.getWindow(), 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(activity.getWindow(), Integer.MIN_VALUE);
            activity.getWindow().setStatusBarColor(iIntValue);
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(activity.getWindow(), R.id.content);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, "activity.window.findViewById(android.R.id.content)");
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setForeground(null);
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        this.L0 = viewOnCreateView;
        return viewOnCreateView;
    }
}
