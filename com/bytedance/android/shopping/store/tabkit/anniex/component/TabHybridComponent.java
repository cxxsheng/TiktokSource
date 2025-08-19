package com.bytedance.android.shopping.store.tabkit.anniex.component;

import X.C0NHP;
import X.C603250Nea;
import X.C603350Nek;
import X.C603460Nev;
import X.C603470New;
import X.C603500Nez;
import X.C603520Nf1;
import X.C603620NfB;
import X.C603880Nfb;
import X.C603900Nfd;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.widget.StatusView;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle;
import com.bytedance.android.shopping.store.tabkit.anniex.component.TabHybridComponent;
import com.bytedance.android.shopping.store.tabkit.anniex.component.TabHybridComponent$prefetchCallback$1;
import com.bytedance.android.shopping.store.tabkit.anniex.component.TabHybridComponent$prefetchCallbackV2$1;
import com.bytedance.android.shopping.store.tabkit.drainageprefetch.ECMallDrainagePreloadHelper;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitSwitchTabPref;
import com.bytedance.android.shopping.store.utils.CommonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS20S1210000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class TabHybridComponent {
    public final C603350Nek LIZ;
    public IECAnnieXComponent LIZIZ;
    public C603880Nfb LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final AtomicInteger LJFF;
    public String LJI;
    public boolean LJII;
    public final C603470New LJIIIIZZ;
    public final C603460Nev LJIIIZ;
    public final TabHybridComponent$prefetchCallbackV2$1 LJIIJ;
    public final TabHybridComponent$prefetchCallback$1 LJIIJJI;

    public final C603250Nea LJ() {
        return this.LIZ.uH();
    }

    public final C603900Nfd LJFF() {
        return this.LIZ.zV();
    }

    public final LynxView LIZ() {
        View hybridView;
        IECAnnieXComponent iECAnnieXComponent = this.LIZIZ;
        if (iECAnnieXComponent != null) {
            hybridView = iECAnnieXComponent.getHybridView();
        } else {
            hybridView = null;
        }
        if (!(hybridView instanceof LynxView)) {
            return null;
        }
        return (LynxView) hybridView;
    }

    public final String LIZLLL() {
        int i = this.LJFF.get();
        if (i != 1) {
            if (i != 2) {
                return "unknown";
            }
            return "ssr";
        }
        return "csr";
    }

    public final Map<String, Object> LIZJ() {
        if (!this.LJ) {
            return null;
        }
        C603880Nfb c603880Nfb = this.LIZJ;
        String str = c603880Nfb.LIZJ;
        String str2 = c603880Nfb.LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        NativePrefetchUtil.INSTANCE.getClass();
        C0NHP c0nhpLJII = NativePrefetchUtil.LJII(str, str2);
        if (c0nhpLJII != null) {
            linkedHashMap.put("perf_timing", c0nhpLJII.LIZ());
            linkedHashMap.put("net_detail", c0nhpLJII.LJIIIIZZ);
        }
        JSONObject jSONObjectLJI = NativePrefetchUtil.LJI(str, str2);
        if (jSONObjectLJI != null) {
            linkedHashMap.put("extra_info", jSONObjectLJI);
        }
        return linkedHashMap;
    }

    public final JSONObject LIZIZ() {
        boolean z;
        Object objCreateFailure;
        C603880Nfb c603880Nfb = this.LIZJ;
        String str = c603880Nfb.LIZJ;
        String str2 = c603880Nfb.LIZLLL;
        String bizTag = LJ().hl1().getBizTag();
        if (!ECMallDrainagePreloadHelper.LIZ(this.LIZJ.LJI) && !C603520Nf1.LIZ(bizTag)) {
            z = false;
        } else {
            z = true;
        }
        NativePrefetchUtil.INSTANCE.getClass();
        JSONObject jSONObjectLJFF = NativePrefetchUtil.LJFF(bizTag, str, str2, z);
        Object obj = null;
        if (jSONObjectLJFF == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("data", jSONObjectLJFF);
            objCreateFailure = jSONObject.putOpt("status", 1);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ann1.com3.tab12", "gnapre3dfoglpro7", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JSONObject) obj;
    }

    public final void LJII() {
        C603900Nfd c603900NfdLJFF;
        C603900Nfd c603900NfdLJFF2;
        C603880Nfb c603880Nfb = this.LIZJ;
        String str = c603880Nfb.LIZJ;
        String str2 = c603880Nfb.LIZLLL;
        NativePrefetchUtil.INSTANCE.getClass();
        C0NHP c0nhpLJII = NativePrefetchUtil.LJII(str, str2);
        if (c0nhpLJII != null) {
            Long lLIZJ = c0nhpLJII.LIZJ();
            if (lLIZJ != null) {
                long jLongValue = lLIZJ.longValue();
                C603620NfB c603620NfB = this.LIZ.h;
                if (c603620NfB != null) {
                    c603620NfB.LIZJ("t_tab_net_start_time", Long.valueOf(jLongValue));
                }
            }
            Long lLIZIZ = c0nhpLJII.LIZIZ();
            if (lLIZIZ != null) {
                long jLongValue2 = lLIZIZ.longValue();
                C603620NfB c603620NfB2 = this.LIZ.h;
                if (c603620NfB2 != null) {
                    c603620NfB2.LIZJ("t_tab_net_end_time", Long.valueOf(jLongValue2));
                }
            }
            JSONObject jSONObjectLIZ = c0nhpLJII.LIZ();
            C603900Nfd c603900NfdLJFF3 = LJFF();
            if (c603900NfdLJFF3 != null) {
                c603900NfdLJFF3.LIZ = jSONObjectLIZ;
            }
            JSONObject jSONObject = c0nhpLJII.LJIIIIZZ;
            if (jSONObject != null && (c603900NfdLJFF2 = LJFF()) != null) {
                c603900NfdLJFF2.LIZIZ = jSONObject;
            }
        }
        JSONObject jSONObjectLJI = NativePrefetchUtil.LJI(str, str2);
        if (jSONObjectLJI != null && (c603900NfdLJFF = LJFF()) != null) {
            c603900NfdLJFF.LIZJ = jSONObjectLJI;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0New] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Nev] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.android.shopping.store.tabkit.anniex.component.TabHybridComponent$prefetchCallbackV2$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.android.shopping.store.tabkit.anniex.component.TabHybridComponent$prefetchCallback$1] */
    public TabHybridComponent(C603350Nek tabFragment) {
        Intrinsics.checkNotNullParameter(tabFragment, "tabFragment");
        this.LIZ = tabFragment;
        this.LIZJ = new C603880Nfb();
        this.LJFF = new AtomicInteger(0);
        this.LJIIIIZZ = new LynxViewClient() { // from class: X.0New
            @Override // com.lynx.tasm.LynxViewClient
            public final void onFirstScreen() {
                super.onFirstScreen();
                TabHybridComponent tabHybridComponent = this.a;
                String str = tabHybridComponent.LJI;
                String type = tabHybridComponent.LIZLLL();
                boolean z = this.a.LJII;
                Intrinsics.checkNotNullParameter(type, "type");
                C603500Nez.LIZJ(str, type, "first_screen", z);
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onLynxViewAndJSRuntimeDestroy() {
                super.onLynxViewAndJSRuntimeDestroy();
                TabHybridComponent tabHybridComponent = this.a;
                if (tabHybridComponent.LJ || tabHybridComponent.LIZJ.LIZ) {
                    C603880Nfb c603880Nfb = tabHybridComponent.LIZJ;
                    String str = c603880Nfb.LIZJ;
                    String str2 = c603880Nfb.LIZLLL;
                    NativePrefetchUtil.INSTANCE.getClass();
                    NativePrefetchUtil.LJIILJJIL(str, str2);
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onLoadSuccess() {
                super.onLoadSuccess();
                C603620NfB c603620NfB = this.a.LIZ.h;
                if (c603620NfB != null) {
                    c603620NfB.LIZJ("t_tab_container_load_success", null);
                }
                TabHybridComponent tabHybridComponent = this.a;
                if (tabHybridComponent.LIZLLL) {
                    if (tabHybridComponent.LJ) {
                        C603880Nfb c603880Nfb = tabHybridComponent.LIZJ;
                        String str = c603880Nfb.LIZJ;
                        String str2 = c603880Nfb.LIZLLL;
                        NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
                        TabHybridComponent$prefetchCallbackV2$1 tabHybridComponent$prefetchCallbackV2$1 = tabHybridComponent.LJIIJ;
                        nativePrefetchUtil.getClass();
                        NativePrefetchUtil.LJ(str, str2, tabHybridComponent$prefetchCallbackV2$1);
                        return;
                    }
                    C603880Nfb c603880Nfb2 = tabHybridComponent.LIZJ;
                    if (!c603880Nfb2.LIZ) {
                        return;
                    }
                    String str3 = c603880Nfb2.LIZJ;
                    String str4 = c603880Nfb2.LIZLLL;
                    NativePrefetchUtil nativePrefetchUtil2 = NativePrefetchUtil.INSTANCE;
                    TabHybridComponent$prefetchCallback$1 tabHybridComponent$prefetchCallback$1 = tabHybridComponent.LJIIJJI;
                    nativePrefetchUtil2.getClass();
                    NativePrefetchUtil.LJ(str3, str4, tabHybridComponent$prefetchCallback$1);
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onRuntimeReady() {
                super.onRuntimeReady();
                C603620NfB c603620NfB = this.a.LIZ.h;
                if (c603620NfB != null) {
                    c603620NfB.LIZJ("t_tab_container_runtime_ready", null);
                }
                TabHybridComponent tabHybridComponent = this.a;
                if (!tabHybridComponent.LIZLLL) {
                    if (tabHybridComponent.LJ) {
                        C603880Nfb c603880Nfb = tabHybridComponent.LIZJ;
                        String str = c603880Nfb.LIZJ;
                        String str2 = c603880Nfb.LIZLLL;
                        NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
                        TabHybridComponent$prefetchCallbackV2$1 tabHybridComponent$prefetchCallbackV2$1 = tabHybridComponent.LJIIJ;
                        nativePrefetchUtil.getClass();
                        NativePrefetchUtil.LJ(str, str2, tabHybridComponent$prefetchCallbackV2$1);
                    } else {
                        C603880Nfb c603880Nfb2 = tabHybridComponent.LIZJ;
                        if (c603880Nfb2.LIZ) {
                            String str3 = c603880Nfb2.LIZJ;
                            String str4 = c603880Nfb2.LIZLLL;
                            NativePrefetchUtil nativePrefetchUtil2 = NativePrefetchUtil.INSTANCE;
                            TabHybridComponent$prefetchCallback$1 tabHybridComponent$prefetchCallback$1 = tabHybridComponent.LJIIJJI;
                            nativePrefetchUtil2.getClass();
                            NativePrefetchUtil.LJ(str3, str4, tabHybridComponent$prefetchCallback$1);
                        }
                    }
                }
                TabHybridComponent tabHybridComponent2 = this.a;
                String str5 = tabHybridComponent2.LJI;
                String type = tabHybridComponent2.LIZLLL();
                boolean z = this.a.LJII;
                Intrinsics.checkNotNullParameter(type, "type");
                C603500Nez.LIZJ(str5, type, "runtime_ready", z);
            }

            @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
            public final void onReceivedError(LynxError lynxError) {
                String msg;
                String lynxVersion;
                super.onReceivedError(lynxError);
                Integer numValueOf = null;
                if (lynxError != null) {
                    LynxEnv lynxEnvInst = LynxEnv.inst();
                    if (lynxEnvInst != null && (lynxVersion = lynxEnvInst.getLynxVersion()) != null && StringsKt__StringsJVMKt.startsWith$default(lynxVersion, "2", false, 2, null)) {
                        int errorCode = lynxError.getErrorCode();
                        if (10001 > errorCode || errorCode >= 10100) {
                            return;
                        }
                    } else {
                        int errorCode2 = lynxError.getErrorCode();
                        if (1400 > errorCode2 || errorCode2 >= 1500) {
                            return;
                        }
                    }
                    TabHybridComponent tabHybridComponent = this.a;
                    if (lynxError != null) {
                        msg = lynxError.getMsg();
                        numValueOf = Integer.valueOf(lynxError.getErrorCode());
                    } else {
                        msg = null;
                    }
                    tabHybridComponent.LJI(C603570Nf6.LIZ(308, numValueOf, msg));
                }
            }
        };
        this.LJIIIZ = new IECAnnieXLynxLifecycle.Base() { // from class: X.0Nev
            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle.Base, com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
            public final void onLoadUriSuccess(Uri uri, View view) {
                StatusView statusView;
                super.onLoadUriSuccess(uri, view);
                C603340Nej c603340Nej = this.LIZ.LIZ.g;
                if (c603340Nej != null && (statusView = c603340Nej.getStatusView()) != null) {
                    statusView.reset();
                }
                LynxView lynxViewLIZ = this.LIZ.LIZ();
                if (lynxViewLIZ != null) {
                    lynxViewLIZ.setVisibility(0);
                }
                TabHybridComponent tabHybridComponent = this.LIZ;
                String str = tabHybridComponent.LJI;
                String type = tabHybridComponent.LIZLLL();
                Intrinsics.checkNotNullParameter(type, "type");
                C603500Nez.LIZIZ(str, type, null, true);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle.Base, com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
            public final void onTemplateReady(String resFrom, boolean z) {
                C603620NfB c603620NfB;
                TabkitSwitchTabPref tabkitSwitchTabPrefLIZ;
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                super.onTemplateReady(resFrom, z);
                C603900Nfd c603900NfdLJFF = this.LIZ.LJFF();
                if (c603900NfdLJFF != null) {
                    c603900NfdLJFF.LIZLLL = resFrom;
                }
                C603350Nek c603350Nek = this.LIZ.LIZ;
                if (!c603350Nek.j && (c603620NfB = c603350Nek.h) != null && (tabkitSwitchTabPrefLIZ = c603620NfB.LIZ()) != null) {
                    tabkitSwitchTabPrefLIZ.recordTime("t_render_tab_end", null);
                }
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle.Base, com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle
            public final void onLoadFailed(View view, int i, String str) {
                C603620NfB c603620NfB;
                C603290Nee c603290Nee;
                StatusView statusView;
                super.onLoadFailed(view, i, str);
                int i2 = this.LIZ.LJFF.get();
                if (i2 != 1) {
                    if (i2 == 2) {
                        this.LIZ.LJI(C603570Nf6.LIZ(309, Integer.valueOf(i), str));
                        return;
                    }
                    return;
                }
                C603340Nej c603340Nej = this.LIZ.LIZ.g;
                if (c603340Nej != null && (statusView = c603340Nej.getStatusView()) != null) {
                    statusView.showError();
                }
                LynxView lynxViewLIZ = this.LIZ.LIZ();
                if (lynxViewLIZ != null) {
                    lynxViewLIZ.setVisibility(4);
                }
                C603350Nek c603350Nek = this.LIZ.LIZ;
                if (c603350Nek.j && (c603620NfB = c603350Nek.h) != null && (c603290Nee = c603620NfB.LIZIZ().D) != null) {
                    c603290Nee.LJ(3, null, null);
                }
                C603500Nez.LIZIZ(this.LIZ.LJI, "csr", null, false);
            }
        };
        this.LJIIJ = new NativePrefetchLepus.SyncCallback() { // from class: com.bytedance.android.shopping.store.tabkit.anniex.component.TabHybridComponent$prefetchCallbackV2$1
            @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus.SyncCallback
            public final void fail(String result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.LJII();
            }

            @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus.SyncCallback
            public final void success(String result, boolean z) {
                Intrinsics.checkNotNullParameter(result, "result");
                LynxView lynxViewLIZ = this.LIZ.LIZ();
                if (lynxViewLIZ == null) {
                    return;
                }
                this.LIZ.LJII();
                C603620NfB c603620NfB = this.LIZ.LIZ.h;
                if (c603620NfB != null) {
                    c603620NfB.LIZJ("t_tab_update_start_time", null);
                }
                TransmitHandler transmitHandler = CommonUtils.LIZ;
                CommonUtils.LIZIZ(new ALambdaS20S1210000_14(this.LIZ, z, lynxViewLIZ, result, 3));
            }
        };
        this.LJIIJJI = new NativePrefetchLepus.SyncCallback() { // from class: com.bytedance.android.shopping.store.tabkit.anniex.component.TabHybridComponent$prefetchCallback$1
            @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus.SyncCallback
            public final void fail(String result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.LJII();
            }

            @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus.SyncCallback
            public final void success(String result, boolean z) {
                String str;
                Intrinsics.checkNotNullParameter(result, "result");
                LynxView lynxViewLIZ = this.LIZ.LIZ();
                if (lynxViewLIZ != null && (str = this.LIZ.LIZJ.LIZIZ) != null && Intrinsics.areEqual(StringExtensionsKt.toJSONObject(result).optString(str), ProfileManager.VERSION)) {
                    this.LIZ.LJII();
                    C603620NfB c603620NfB = this.LIZ.LIZ.h;
                    if (c603620NfB != null) {
                        c603620NfB.LIZJ("t_tab_update_start_time", null);
                    }
                    TransmitHandler transmitHandler = CommonUtils.LIZ;
                    CommonUtils.LIZIZ(new ALambdaS20S1210000_14(this.LIZ, z, lynxViewLIZ, result, 2));
                }
            }
        };
    }

    public final void LJI(Map<String, String> map) {
        String str = this.LJI;
        if (str == null) {
            return;
        }
        boolean z = true;
        if (this.LJFF.getAndSet(1) == 1) {
            return;
        }
        if (map == null) {
            z = false;
        }
        this.LJII = z;
        IECAnnieXComponent iECAnnieXComponent = this.LIZIZ;
        if (iECAnnieXComponent != null) {
            iECAnnieXComponent.LIZ(str, this.LJIIIZ);
        }
        if (map != null) {
            IECAnnieXComponent iECAnnieXComponent2 = this.LIZIZ;
            if (iECAnnieXComponent2 != null) {
                iECAnnieXComponent2.updateBusinessGlobalProps(map);
            }
            C603500Nez.LIZIZ(str, "ssr", map, false);
        }
        String str2 = this.LJI;
        String type = LIZLLL();
        boolean z2 = this.LJII;
        Intrinsics.checkNotNullParameter(type, "type");
        C603500Nez.LIZJ(str2, type, "load_start", z2);
    }
}
