package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491270oni;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_open_poi_media {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491270oni() { // from class: X.0one
            public long d;

            /* JADX WARN: Type inference failed for: r1v16, types: [X.0ong, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Context context;
                ContextProviderFactory contextProviderFactory;
                InterfaceC1491280onj params = (InterfaceC1491280onj) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                if (C1491220ond.LIZ()) {
                    ?? r1 = new AbstractC1491270oni() { // from class: X.0ong
                        public long d;

                        @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
                        /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
                        public final void handle(InterfaceC1491280onj params2, CompletionBlock<InterfaceC1491240onf> callback2, XBridgePlatformType type2) {
                            Intrinsics.checkNotNullParameter(params2, "params");
                            Intrinsics.checkNotNullParameter(callback2, "callback");
                            Intrinsics.checkNotNullParameter(type2, "type");
                            try {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (this.d - jCurrentTimeMillis < 1000) {
                                    this.d = jCurrentTimeMillis;
                                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params2.toJSON());
                                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "params.toJSON().toString()");
                                    Context contextLIZ = C1493410orA.LIZ(getContextProviderFactory());
                                    if (contextLIZ == null) {
                                        return;
                                    }
                                    C166M c166mLJFF = HostServiceUtilsKt.LJJJJI().LJFF(contextLIZ, "//poi/open/media");
                                    c166mLJFF.LJFF("extra_poi_detail_player_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    c166mLJFF.LIZ();
                                }
                                CompletionBlock.DefaultImpls.onSuccess$default(callback2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1491240onf.class), null, 2, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.lo.br.com.met.xop7", "h", "java/lang/Exception", ProfileManager.VERSION);
                                CompletionBlock.DefaultImpls.onFailure$default(callback2, 0, null, null, 6, null);
                            }
                        }
                    };
                    r1.setProviderFactory(getContextProviderFactory());
                    r1.handle(params, callback, type);
                    return;
                }
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (this.d - jCurrentTimeMillis < 1000) {
                        this.d = jCurrentTimeMillis;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params.toJSON());
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                        if (contextProviderFactory2 == null || (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) == null || (context = (Context) contextProviderFactory.provideInstance(Context.class)) == null) {
                            XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                            if (contextProviderFactory3 != null) {
                                context = (Context) contextProviderFactory3.provideInstance(Context.class);
                            } else {
                                context = null;
                            }
                        }
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//poi/open/media");
                        smartRouteBuildRoute.withParam("extra_poi_detail_player_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        smartRouteBuildRoute.open();
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1491240onf.class), null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.xop7", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                }
            }
        };
    }
}
