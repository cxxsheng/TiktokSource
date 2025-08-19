package com.ss.android.ugc.aweme.search.smart.common.api;

import X.AbstractC1213220hZF;
import X.C1212840hYd;
import X.C1213000hYt;
import X.C1213190hZC;
import X.C1213210hZE;
import X.C1213240hZH;
import X.InterfaceC1212850hYe;
import X.InterfaceC1213230hZG;
import android.util.LruCache;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYErrorCode;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.ss.android.ugc.aweme.search.smart.common.experiment.EnableDownloadPitayaPackageOpt;
import com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace;
import com.ss.android.ugc.aweme.search.smart.common.utils.SearchSmartTools;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class SearchSmartTask implements InterfaceC1212850hYe {
    public final C1212840hYd LIZ;
    public final C1213240hZH LIZIZ;
    public boolean LIZJ;

    @Override // X.InterfaceC1212850hYe
    public final void LIZIZ() {
        Map<String, C1213190hZC<C1213000hYt>> mapSnapshot = snapshot();
        Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
        Iterator<Map.Entry<String, C1213190hZC<C1213000hYt>>> it = mapSnapshot.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZ.LJIIIIZZ = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0hZH] */
    public SearchSmartTask(C1212840hYd config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new LruCache<String, C1213190hZC<C1213000hYt>>() { // from class: X.0hZH
            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, String str, C1213190hZC<C1213000hYt> c1213190hZC, C1213190hZC<C1213000hYt> c1213190hZC2) {
                super.entryRemoved(z, str, c1213190hZC, c1213190hZC2);
            }
        };
    }

    public final void LIZJ(final C1213190hZC<C1213000hYt> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        put(String.valueOf(chain.LIZ.LIZJ), chain);
        InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> interfaceC1213230hZG = new InterfaceC1213230hZG<C1213190hZC<C1213000hYt>>() { // from class: X.0hZA
            @Override // X.InterfaceC1213230hZG
            public final void LIZ(C1213190hZC result) throws JSONException {
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.LIZJ.onSuccess();
                SearchSmartTools.LIZIZ("pitaya chain success", false, false);
                chain.LIZ.LJIIL.LJFF();
            }

            @Override // X.InterfaceC1213230hZG
            public final void onFailed(int i, String str, C1213190hZC<C1213000hYt> c1213190hZC) throws JSONException {
                C1213190hZC<C1213000hYt> chain2 = c1213190hZC;
                Intrinsics.checkNotNullParameter(chain2, "chain");
                this.LIZ.LIZJ.onError(i, str);
                Lazy lazy = SearchSmartTools.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pitaya chain failed, errorCode: ");
                sb.append(i);
                sb.append(", errorMsg: ");
                sb.append(str);
                SearchSmartTools.LIZIZ(StringBuilderCache.release(sb), false, false);
                SearchSmartPitayaTrace searchSmartPitayaTrace = chain2.LIZ.LJIIL;
                searchSmartPitayaTrace.LIZJ = Integer.valueOf(i);
                searchSmartPitayaTrace.LIZLLL = str;
                chain2.LIZ.LJIIL.LJFF();
            }
        };
        if (!chain.LIZIZ.isEmpty()) {
            chain.LIZIZ.get(0).LIZ(chain, interfaceC1213230hZG);
        }
    }

    @Override // X.InterfaceC1212850hYe
    public final void LIZ(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C1213000hYt c1213000hYtLIZIZ = this.LIZ.LIZJ.LIZIZ(trigger);
        C1213210hZE c1213210hZE = new C1213210hZE(c1213000hYtLIZIZ);
        List<AbstractC1213220hZF<C1213000hYt>> handlerList = this.LIZ.LIZLLL;
        Intrinsics.checkNotNullParameter(handlerList, "handlerList");
        ((ArrayList) c1213210hZE.LIZIZ).addAll(handlerList);
        final C1213190hZC<C1213000hYt> c1213190hZC = new C1213190hZC<>(c1213000hYtLIZIZ);
        c1213190hZC.LIZIZ = c1213210hZE.LIZIZ;
        SearchSmartPitayaTrace searchSmartPitayaTrace = c1213000hYtLIZIZ.LJIIL;
        searchSmartPitayaTrace.getClass();
        searchSmartPitayaTrace.LJ = System.currentTimeMillis();
        searchSmartPitayaTrace.LIZIZ = "try_to_run_chain";
        SearchSmartTools.LIZIZ("try_to_run_chain", true, false);
        SearchSmartPitayaTrace searchSmartPitayaTrace2 = c1213000hYtLIZIZ.LJIIL;
        searchSmartPitayaTrace2.getClass();
        searchSmartPitayaTrace2.LJII = System.currentTimeMillis();
        if (((Boolean) EnableDownloadPitayaPackageOpt.LIZ.getValue()).booleanValue()) {
            c1213000hYtLIZIZ.LJIIL.LIZLLL("run_smart_chain");
            LIZJ(c1213190hZC);
        } else if (!this.LIZJ) {
            PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).queryPackage(this.LIZ.LIZ, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.search.smart.common.api.SearchSmartTask$startPipeline$1
                @Override // com.bytedance.pitaya.api.PTYPackageCallback
                public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) throws JSONException {
                    String string;
                    String string2;
                    if (z) {
                        c1213190hZC.LIZ.LJIIL.LIZLLL("run_smart_chain");
                        SearchSmartTask searchSmartTask = this;
                        searchSmartTask.LIZJ = true;
                        searchSmartTask.LIZJ(c1213190hZC);
                        return;
                    }
                    if (pTYError != null && pTYError.getCode() == PTYErrorCode.PACKAGE_NOT_FOUND.getCode()) {
                        PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).downloadPackage(this.LIZ.LIZ, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.search.smart.common.api.SearchSmartTask$startPipeline$1$onResult$1
                            @Override // com.bytedance.pitaya.api.PTYPackageCallback
                            public void onResult(boolean z2, PTYError pTYError2, PTYPackageInfo pTYPackageInfo2) {
                            }
                        });
                        c1213190hZC.LIZ.LJIIL.LIZLLL("package_not_found");
                        SearchSmartPitayaTrace searchSmartPitayaTrace3 = c1213190hZC.LIZ.LJIIL;
                        searchSmartPitayaTrace3.LIZJ = Integer.valueOf(SearchSmartPitayaTrace.ErrorCode.PACKAGE_NOT_FOUND.getErrorId());
                        searchSmartPitayaTrace3.LIZLLL = "package not ready";
                        SearchSmartTools.LIZIZ("pitaya chain failed, errMsg is package not ready", false, false);
                        c1213190hZC.LIZ.LJIIL.LJFF();
                        return;
                    }
                    c1213190hZC.LIZ.LJIIL.LIZLLL("pitaya_error");
                    SearchSmartPitayaTrace searchSmartPitayaTrace4 = c1213190hZC.LIZ.LJIIL;
                    int errorId = SearchSmartPitayaTrace.ErrorCode.PITAYA_ERROR.getErrorId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pitaya error: ");
                    String str = "";
                    if (pTYError == null || (string = Integer.valueOf(pTYError.getCode()).toString()) == null) {
                        string = "";
                    }
                    sb.append(string);
                    String strRelease = StringBuilderCache.release(sb);
                    searchSmartPitayaTrace4.LIZJ = Integer.valueOf(errorId);
                    searchSmartPitayaTrace4.LIZLLL = strRelease;
                    Lazy lazy = SearchSmartTools.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("pitaya chain failed, errMsg is pitaya error: ");
                    if (pTYError != null && (string2 = Integer.valueOf(pTYError.getCode()).toString()) != null) {
                        str = string2;
                    }
                    sb2.append(str);
                    SearchSmartTools.LIZIZ(StringBuilderCache.release(sb2), false, false);
                    c1213190hZC.LIZ.LJIIL.LJFF();
                }
            });
        } else {
            c1213000hYtLIZIZ.LJIIL.LIZLLL("run_smart_chain");
            LIZJ(c1213190hZC);
        }
    }
}
