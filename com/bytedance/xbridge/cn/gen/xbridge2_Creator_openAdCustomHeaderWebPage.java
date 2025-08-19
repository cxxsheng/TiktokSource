package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491720ooR;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge2_Creator_openAdCustomHeaderWebPage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491720ooR() { // from class: X.0qSh
            public final C1554520qRj LIZJ(Aweme aweme, C1555130qSi c1555130qSi) {
                String strLJFF;
                C21400218iD.LIZJ();
                C1554350qRS c1554350qRS = C1554350qRS.LIZ;
                if (c1555130qSi != null) {
                    strLJFF = c1555130qSi.LJFF();
                } else {
                    strLJFF = null;
                }
                C1554520qRj c1554520qRjLIZ = c1554350qRS.LIZ(aweme, strLJFF, "result_ad");
                if (c1555130qSi != null) {
                    String strLJI = c1555130qSi.LJI();
                    if (strLJI != null && strLJI.length() != 0) {
                        C1554560qRn c1554560qRn = c1554520qRjLIZ.LJ;
                        String strLJI2 = c1555130qSi.LJI();
                        c1554560qRn.getClass();
                        Intrinsics.checkNotNullParameter(strLJI2, "<set-?>");
                        c1554560qRn.LIZ = strLJI2;
                    }
                    c1554520qRjLIZ.LIZJ.LIZJ = c1555130qSi.LIZLLL();
                    c1554520qRjLIZ.LJI.LIZIZ = c1555130qSi.LJ();
                    String strLIZJ = c1555130qSi.LIZJ();
                    if (strLIZJ != null) {
                        c1554520qRjLIZ.LJFF.LJIILIIL = strLIZJ;
                    }
                }
                return c1554520qRjLIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v6, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Object objCreateFailure;
                Context context;
                Object obj;
                Ref.ObjectRef objectRef;
                Object objCreateFailure2;
                ?? r1;
                InterfaceC1491730ooS params = (InterfaceC1491730ooS) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Map<String, Object> aweme = params.getAweme();
                try {
                    objCreateFailure = (C1555130qSi) C345870DaQ.LIZIZ.LIZ.fromJson(params.toString(), C1555130qSi.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.ad.ope32", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    objCreateFailure = new C1555130qSi(null, params.getReferString(), false, false, null, null, null);
                }
                C1555130qSi c1555130qSi = (C1555130qSi) objCreateFailure;
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null) {
                    try {
                        objectRef = new Ref.ObjectRef();
                        try {
                            objCreateFailure2 = (Aweme) C345870DaQ.LIZIZ.LIZ.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(aweme)), Aweme.class);
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bul.br.ad.ope32", "opadlan1pag", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                            objCreateFailure2 = null;
                        }
                        r1 = (Aweme) objCreateFailure2;
                    } catch (Throwable th3) {
                        th = th3;
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.ad.ope32", "opadlan1pag", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure3 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure3);
                        obj = objCreateFailure3;
                        Result.m1865boximpl(obj);
                    }
                    if (r1 != 0) {
                        objectRef.element = r1;
                        r1.setAd(true);
                        try {
                            C1555320qT1.LIZ(LIZJ((Aweme) objectRef.element, c1555130qSi), context).execute();
                            Result.m1866constructorimpl(context);
                            obj = context;
                        } catch (Throwable th4) {
                            th = th4;
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.ad.ope32", "opadlan1pag", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure32 = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure32);
                            obj = objCreateFailure32;
                            Result.m1865boximpl(obj);
                        }
                        Result.m1865boximpl(obj);
                    }
                }
            }
        };
    }
}
