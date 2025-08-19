package com.ss.android.ugc.aweme.commercialize.feed.loki;

import X.C08OV;
import X.C1554270qRK;
import X.C1554520qRj;
import X.C1569040qp9;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C21400218iD;
import X.C929260aBF;
import X.InterfaceC537170KvI;
import Y.AObjectS133S0300000_31;
import Y.AObjectS168S0100000_31;
import Y.AObjectS86S0200000_31;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.ad.download.api.AdDownloadServiceProvider;
import com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ILokiXBridgeMethodService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LokiXBridgeMethodServiceImpl implements ILokiXBridgeMethodService {
    public static volatile LokiXBridgeMethodServiceImpl LIZ;

    public static LokiXBridgeMethodServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (LokiXBridgeMethodServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LokiXBridgeMethodServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ILokiXBridgeMethodService
    public final void LIZJ(ContextProviderFactory contextProviderFactory) {
        Context contextLIZJ;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        final C1569040qp9 c1569040qp9 = (C1569040qp9) contextProviderFactory.provideInstance(C1569040qp9.class);
        if (c1569040qp9 != null && (contextLIZJ = c1569040qp9.LIZJ()) != null) {
            IJsAppDownloadManager iJsAppDownloadManagerCreateBridgeDownloadHandler = AdDownloadServiceProvider.getIMPL().createBridgeDownloadHandler(contextLIZJ, new JsDownloadListener() { // from class: X.0qn3
                @Override // com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener
                public final void sendJsMsg(String str, JSONObject jSONObject) {
                    ILokiBus iLokiBusLJFF = c1569040qp9.LJFF();
                    if (iLokiBusLJFF != null) {
                        Intrinsics.checkNotNull(str);
                        iLokiBusLJFF.LJ(str, jSONObject);
                    }
                }
            });
            contextProviderFactory.registerHolder(IJsAppDownloadManager.class, iJsAppDownloadManagerCreateBridgeDownloadHandler);
            Fragment fragmentLIZLLL = c1569040qp9.LIZLLL();
            if (fragmentLIZLLL != null && fragmentLIZLLL.getActivity() != null && (activity = fragmentLIZLLL.getActivity()) != null && activity.getApplication() != null) {
                C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragmentLIZLLL, 6);
                AObjectS86S0200000_31 aObjectS86S0200000_31 = new AObjectS86S0200000_31(fragmentLIZLLL, iJsAppDownloadManagerCreateBridgeDownloadHandler, 0);
                AObjectS168S0100000_31 aObjectS168S0100000_31 = new AObjectS168S0100000_31(iJsAppDownloadManagerCreateBridgeDownloadHandler, 42);
                AObjectS133S0300000_31 aObjectS133S0300000_31 = new AObjectS133S0300000_31(c1673740tY1LIZ, aObjectS86S0200000_31, aObjectS168S0100000_31, 0);
                if (c1673740tY1LIZ != null) {
                    C1673830tYA<C929260aBF> c1673830tYA = c1673740tY1LIZ.g;
                    if (c1673830tYA != null) {
                        c1673830tYA.observe(fragmentLIZLLL, aObjectS86S0200000_31, false);
                    }
                    C1673830tYA<Boolean> c1673830tYA2 = c1673740tY1LIZ.h;
                    if (c1673830tYA2 != null) {
                        c1673830tYA2.observe(fragmentLIZLLL, aObjectS168S0100000_31, false);
                    }
                    C1673830tYA<Boolean> c1673830tYA3 = c1673740tY1LIZ.d;
                    if (c1673830tYA3 != null) {
                        c1673830tYA3.observe(fragmentLIZLLL, aObjectS133S0300000_31, false);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ILokiXBridgeMethodService
    public final void LIZ(ContextProviderFactory contextProviderFactory, JSONObject params, Object obj) throws JSONException {
        InterfaceC537170KvI interfaceC537170KvI;
        Context contextLIZJ;
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        Intrinsics.checkNotNullParameter(params, "params");
        if ((obj instanceof InterfaceC537170KvI) && (interfaceC537170KvI = (InterfaceC537170KvI) obj) != null) {
            C1569040qp9 c1569040qp9 = (C1569040qp9) contextProviderFactory.provideInstance(C1569040qp9.class);
            String strOptString = params.optString("schema");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() == 0) {
                interfaceC537170KvI.onFailed(0, "schema is empty");
                return;
            }
            C1554270qRK c1554270qRK = new C1554270qRK();
            c1554270qRK.LJII(params.optString("creative_id"));
            c1554270qRK.LJIILL(params.optString("log_extra"));
            c1554270qRK.LJIJ(strOptString);
            c1554270qRK.LJIILLIIL(strOptString);
            c1554270qRK.LJJIFFI(strOptString);
            C1554520qRj c1554520qRj = c1554270qRK.LIZ;
            if (c1569040qp9 != null && (contextLIZJ = c1569040qp9.LIZJ()) != null) {
                ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LIZIZ(c1554520qRj, contextLIZJ).execute();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("msg", "success");
                interfaceC537170KvI.onSuccess(jSONObject);
            }
            interfaceC537170KvI.onFailed(0, "context is NULL");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b9  */
    /* JADX WARN: Type inference failed for: r1v47, types: [T, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.ILokiXBridgeMethodService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r19, org.json.JSONObject r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.LokiXBridgeMethodServiceImpl.LIZIZ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, org.json.JSONObject, java.lang.Object):void");
    }
}
