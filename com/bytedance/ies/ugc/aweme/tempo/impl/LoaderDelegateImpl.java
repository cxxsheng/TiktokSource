package com.bytedance.ies.ugc.aweme.tempo.impl;

import X.C1868740ycX;
import X.C1868920ycp;
import X.C1868940ycr;
import X.InterfaceC1868850yci;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.EvilViewStatus;
import com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate;
import com.bytedance.ies.ugc.aweme.tempo.api.ITempoLoadListener;
import com.bytedance.ies.ugc.aweme.tempo.api.LoadResult;
import com.bytedance.ies.ugc.aweme.tempo.api.LoadStatus;
import com.bytedance.ies.ugc.aweme.tempo.api.TempoConfig;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class LoaderDelegateImpl implements ILoaderDelegate {
    public C1868740ycX LIZ;
    public TempoConfig LIZIZ;
    public EvilView LIZJ;
    public Context LIZLLL;

    public static LoaderDelegateImpl LJIIIIZZ() {
        return new LoaderDelegateImpl();
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate
    public final EvilView realView() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate
    public final void LJII() {
        EvilView evilView = this.LIZJ;
        if (evilView != null) {
            evilView.LJIILIIL();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate
    public final void LIZ() {
        EvilView evilView = this.LIZJ;
        if (evilView != null) {
            evilView.LJIIL("onCompleteShow");
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate
    public final boolean LIZJ() {
        EvilView evilView = this.LIZJ;
        if (evilView != null) {
            return evilView.getLoadFromCache();
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate
    public final void LIZLLL() {
        EvilView evilView = this.LIZJ;
        if (evilView != null) {
            evilView.LJIIL("onShow");
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate
    public final void LJ() {
        EvilView evilView = this.LIZJ;
        if (evilView != null) {
            evilView.LJIIL("onHide");
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate
    public final LoadStatus getStatus() {
        int iOrdinal;
        EvilViewStatus status;
        C1868940ycr c1868940ycr = LoadStatus.Companion;
        EvilView evilView = this.LIZJ;
        if (evilView != null && (status = evilView.getStatus()) != null) {
            iOrdinal = status.ordinal();
        } else {
            iOrdinal = -1;
        }
        c1868940ycr.getClass();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        return LoadStatus.UNKNOWN;
                    }
                    return LoadStatus.LOADED_SUCCESS;
                }
                return LoadStatus.LOADED_FAIL;
            }
            return LoadStatus.LOADING;
        }
        return LoadStatus.INIT;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0169  */
    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void load() {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.tempo.impl.LoaderDelegateImpl.load():void");
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate
    public final void LIZIZ(final ITempoLoadListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        EvilView evilView = this.LIZJ;
        if (evilView != null) {
            evilView.LJI(new InterfaceC1868850yci() { // from class: X.0ycq
                @Override // X.InterfaceC1868850yci
                public final void LIZIZ(C1017240cT9 loadResult) {
                    Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                    listener.onLoadFail();
                    listener.onLoadFail(new LoadResult(loadResult.LIZ));
                }

                @Override // X.InterfaceC1868850yci
                public final void LIZ(String str, C1017240cT9 loadResult, JSONObject metricsInfo) {
                    Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                    Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                }

                @Override // X.InterfaceC1868850yci
                public final void LIZJ(String str, C1017240cT9 loadResult, JSONObject metricsInfo) {
                    Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                    Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                    listener.LIZ(metricsInfo);
                    listener.onLoadSuccess(str, new LoadResult(loadResult.LIZ), metricsInfo);
                }
            });
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate
    public final void config(Function1<? super C1868920ycp, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C1868920ycp c1868920ycp = new C1868920ycp();
        block.invoke(c1868920ycp);
        this.LIZIZ = new TempoConfig(c1868920ycp);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C1523420pdZ r7) {
        /*
            r6 = this;
            java.lang.String r0 = "engineContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.content.Context r0 = r7.LIZ
            r6.LIZLLL = r0
            java.lang.Object r5 = r7.LIZJ
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilEngine"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            X.0ycX r5 = (X.C1868740ycX) r5
            r6.LIZ = r5
            com.bytedance.ies.ugc.aweme.evil.EvilView r1 = r6.LIZJ
            java.lang.String r4 = "poiEvilEngine"
            r3 = 0
            if (r1 != 0) goto L39
            if (r5 != 0) goto L21
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r5 = r3
        L21:
            android.content.Context r2 = r6.LIZLLL
            java.lang.String r0 = "context"
            if (r2 != 0) goto L2b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = r3
        L2b:
            r5.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.bytedance.ies.ugc.aweme.evil.EvilView r1 = new com.bytedance.ies.ugc.aweme.evil.EvilView
            r1.<init>(r2)
            r1.setEvilEngine(r5)
        L39:
            r6.LIZJ = r1
            com.bytedance.ies.ugc.aweme.tempo.impl.ETKitHelper r0 = new com.bytedance.ies.ugc.aweme.tempo.impl.ETKitHelper
            r0.<init>(r1)
            X.0ycX r0 = r6.LIZ
            if (r0 != 0) goto L64
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
        L47:
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.Class<com.ss.android.ugc.aweme.poi.service.IPoiDebugService> r0 = com.ss.android.ugc.aweme.poi.service.IPoiDebugService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.poi.service.IPoiDebugService r0 = (com.ss.android.ugc.aweme.poi.service.IPoiDebugService) r0
            if (r0 == 0) goto L62
            boolean r1 = r0.shouldShowLynxTag()
            r0 = 1
            if (r1 != r0) goto L62
        L5c:
            r3.getClass()
            X.C1873190yji.LIZIZ = r0
            return
        L62:
            r0 = 0
            goto L5c
        L64:
            r3 = r0
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.tempo.impl.LoaderDelegateImpl.LJI(X.0pdZ):void");
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate
    public final void LJFF(String name, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        EvilView evilView = this.LIZJ;
        if (evilView != null) {
            evilView.LJIIIZ(name, params);
        }
    }
}
