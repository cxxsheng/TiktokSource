package com.ss.android.ugc.aweme.search.smart.rerank.handler;

import X.AbstractC1213220hZF;
import X.C1181130gjU;
import X.C1213000hYt;
import X.C1213190hZC;
import X.InterfaceC1213200hZD;
import X.InterfaceC1213230hZG;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.bean.PTYErrorCode;
import com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace;
import com.ss.android.ugc.aweme.search.smart.common.utils.SearchSmartTools;
import com.ss.android.ugc.aweme.search.smart.task.ISearchSmartTaskService;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartCallback;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartInData;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartOutData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class PitayaRequestHandler extends AbstractC1213220hZF<C1213000hYt> {
    public final InterfaceC1213200hZD LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(806));

    public PitayaRequestHandler(InterfaceC1213200hZD interfaceC1213200hZD) {
        this.LIZ = interfaceC1213200hZD;
    }

    @Override // X.AbstractC1213220hZF
    public final void LIZ(final C1213190hZC<C1213000hYt> chain, final InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> interfaceC1213230hZG) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("business name: ");
        sb.append(chain.LIZ.LIZ);
        sb.append(", trigger source: ");
        sb.append(chain.LIZ.LIZIZ);
        sb.append(", action name: ");
        sb.append(chain.LIZ.LJFF);
        C1181130gjU.LIZJ("pitaya_chain_log", StringBuilderCache.release(sb));
        if (chain.LIZ.LJIIIIZZ) {
            if (interfaceC1213230hZG != null) {
                interfaceC1213230hZG.onFailed(SearchSmartPitayaTrace.ErrorCode.REQUEST_CANCEL.getErrorId(), "cancel", chain);
                return;
            }
            return;
        }
        InterfaceC1213200hZD interfaceC1213200hZD = this.LIZ;
        if (interfaceC1213200hZD != null) {
            interfaceC1213200hZD.LIZJ();
        }
        SearchSmartPitayaTrace searchSmartPitayaTrace = chain.LIZ.LJIIL;
        searchSmartPitayaTrace.getClass();
        searchSmartPitayaTrace.LJIILIIL = System.currentTimeMillis();
        ISearchSmartTaskService iSearchSmartTaskService = (ISearchSmartTaskService) this.LIZIZ.getValue();
        C1213000hYt c1213000hYt = chain.LIZ;
        iSearchSmartTaskService.runTask(new SearchSmartInData(c1213000hYt.LJI, c1213000hYt.LJFF, c1213000hYt.LIZ, c1213000hYt.LJIIIZ, 0.0f, false, null, null, null, 464, null), new SearchSmartCallback() { // from class: X.0hZ6
            @Override // com.ss.android.ugc.aweme.search.smart.task.SearchSmartCallback
            public final void onResult(SearchSmartOutData searchSmartOutData) {
                Intrinsics.checkNotNullParameter(searchSmartOutData, "searchSmartOutData");
                JSONObject resultData = searchSmartOutData.getResultData();
                if (searchSmartOutData.getSuccess() && resultData != null) {
                    C1213000hYt c1213000hYt2 = chain.LIZ;
                    c1213000hYt2.LJIIJ = resultData;
                    SearchSmartPitayaTrace searchSmartPitayaTrace2 = c1213000hYt2.LJIIL;
                    searchSmartPitayaTrace2.getClass();
                    searchSmartPitayaTrace2.LJIILJJIL = System.currentTimeMillis();
                    searchSmartPitayaTrace2.LIZIZ = "request_success";
                    SearchSmartTools.LIZIZ("request_success", true, false);
                    chain.LIZ(interfaceC1213230hZG);
                    return;
                }
                SearchSmartPitayaTrace searchSmartPitayaTrace3 = chain.LIZ.LJIIL;
                searchSmartPitayaTrace3.getClass();
                searchSmartPitayaTrace3.LJIILJJIL = System.currentTimeMillis();
                searchSmartPitayaTrace3.LIZIZ = "request_failed";
                SearchSmartTools.LIZIZ("request_failed", true, false);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("packageName is ");
                sb2.append(chain.LIZ.LIZ);
                sb2.append(", inner errorCode is ");
                sb2.append(searchSmartOutData.getPtyErrorCode());
                sb2.append(", errorMsg is ");
                sb2.append(searchSmartOutData.getErrorMsg());
                String strRelease = StringBuilderCache.release(sb2);
                Integer ptyErrorCode = searchSmartOutData.getPtyErrorCode();
                int code = PTYErrorCode.PACKAGE_NOT_READY.getCode();
                if (ptyErrorCode != null && ptyErrorCode.intValue() == code) {
                    InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> interfaceC1213230hZG2 = interfaceC1213230hZG;
                    if (interfaceC1213230hZG2 == null) {
                        return;
                    }
                    interfaceC1213230hZG2.onFailed(SearchSmartPitayaTrace.ErrorCode.PITAYA_ERROR.getErrorId(), strRelease, chain);
                    return;
                }
                InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> interfaceC1213230hZG3 = interfaceC1213230hZG;
                if (interfaceC1213230hZG3 == null) {
                    return;
                }
                interfaceC1213230hZG3.onFailed(SearchSmartPitayaTrace.ErrorCode.REQUEST_FAILED.getErrorId(), strRelease, chain);
            }
        });
    }
}
